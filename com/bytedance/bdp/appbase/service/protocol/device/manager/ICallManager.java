package com.bytedance.bdp.appbase.service.protocol.device.manager;

import com.bytedance.bdp.appbase.context.service.operate.ExtendOperateListener;

/* loaded from: classes4.dex */
public interface ICallManager {
    void jumpPhoneCallPage(String str, ExtendOperateListener<CallPhoneError> extendOperateListener);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallPhoneError {
        public static final /* synthetic */ CallPhoneError[] $VALUES;
        public static final CallPhoneError ERROR_TIMEOUT;

        public static CallPhoneError valueOf(String str) {
            return (CallPhoneError) Enum.valueOf(CallPhoneError.class, str);
        }

        public static CallPhoneError[] values() {
            return (CallPhoneError[]) $VALUES.clone();
        }

        static {
            CallPhoneError callPhoneError = new CallPhoneError();
            ERROR_TIMEOUT = callPhoneError;
            $VALUES = new CallPhoneError[]{callPhoneError};
        }
    }
}
