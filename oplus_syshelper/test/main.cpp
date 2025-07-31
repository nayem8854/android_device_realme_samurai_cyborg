#include <android-base/logging.h>
#include <android/binder_manager.h>
#include <android/binder_process.h>

#include <signal.h>
#include <unistd.h>
#include <iostream>

#include <aidl/vendor/oplus/aidl/syshelper/IUdfpsHelper.h>
#include <aidl/vendor/oplus/aidl/syshelper/IUdfpsCallback.h>
#include <aidl/vendor/oplus/aidl/syshelper/BnUdfpsCallback.h>

using aidl::vendor::oplus::aidl::syshelper::IUdfpsHelper;
using aidl::vendor::oplus::aidl::syshelper::IUdfpsCallback;

class OplusUdfpsHelperCallback : public ::aidl::vendor::oplus::aidl::syshelper::BnUdfpsCallback {
   public:
    OplusUdfpsHelperCallback() {};

    ::ndk::ScopedAStatus onUdfpsTouchStatusChanged(bool in_isDown) override {
        LOG(INFO) << "onUdfpsTouchStatusChanged " << in_isDown;
        return ::ndk::ScopedAStatus::fromExceptionCode(EX_NULL_POINTER);
    }
};

int main() {
    ABinderProcess_setThreadPoolMaxThreadCount(5);
    std::string instanceName = std::string() + IUdfpsHelper::descriptor + "/default";
    bool isSupportOplusSysHelper = AServiceManager_isDeclared(instanceName.c_str());
    if (!isSupportOplusSysHelper) {
        LOG(FATAL) << "Oplus System Helper is NOT Declared!!";
    }
    std::shared_ptr<IUdfpsHelper> udfpsHelper = IUdfpsHelper::fromBinder(ndk::SpAIBinder(AServiceManager_waitForService(instanceName.c_str())));
    const std::shared_ptr<IUdfpsCallback> callback = ndk::SharedRefBase::make<OplusUdfpsHelperCallback>();
    auto ret = udfpsHelper->registerCallback(callback);
    LOG(INFO) << ret.getDescription();

    ABinderProcess_startThreadPool();
    ABinderProcess_joinThreadPool();
    return 0;
}
