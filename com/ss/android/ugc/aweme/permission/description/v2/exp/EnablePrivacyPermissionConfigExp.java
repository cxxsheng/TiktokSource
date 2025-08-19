package com.ss.android.ugc.aweme.permission.description.v2.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_privacy_permission_config")
/* loaded from: classes.dex */
public final class EnablePrivacyPermissionConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EnablePrivacyPermissionConfigExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.permission.description.v2.exp.EnablePrivacyPermissionConfigExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_privacy_permission_config", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.per.description.v2.exp1.EnablePrivacyPermissionConfigExp$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
