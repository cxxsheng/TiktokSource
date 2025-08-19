package com.bytedance.ies.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_cmd_integrity_check_limit")
/* loaded from: classes.dex */
public final class IMSDKCheckCmdMsgIntegrityLimitSetting {

    @Group(isDefault = true, value = "默认校验30条")
    public static final int DEFAULT = 30;
    public static final IMSDKCheckCmdMsgIntegrityLimitSetting INSTANCE = new IMSDKCheckCmdMsgIntegrityLimitSetting();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((IMSDKCheckCmdMsgIntegrityLimitSetting$value$2) new Function0<Integer>() { // from class: com.bytedance.ies.im.core.exp.IMSDKCheckCmdMsgIntegrityLimitSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 30;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "im_cmd_integrity_check_limit", 31744, 30);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.IMSDKCheckCmdMsgIntegrityLimitSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
