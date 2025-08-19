package com.bytedance.minigame.merge.appbase.service.protocol.extra.entity;

/* loaded from: classes52.dex */
public interface LaunchAppCallback {
    void onLaunchAppFail(FailReason failReason, Throwable th);

    void onLaunchAppSuccess();

    /* loaded from: classes49.dex */
    public enum FailReason {
        NO_SUCH_APP("noSuchApp"),
        LAUNCH_FAILED("launchFailed"),
        EXCEPTION_OCCURRED("exceptionOccurred");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        FailReason(String str) {
            this.value = str;
        }
    }
}
