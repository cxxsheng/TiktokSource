package com.ss.android.ugc.aweme.permission.description.experiments;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("privacy_text_mutual_follow_update")
/* loaded from: classes.dex */
public final class PermissionTextMutualFollowUpdate {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PermissionTextMutualFollowUpdate$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextMutualFollowUpdate$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "privacy_text_mutual_follow_update", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.per.description.exp4.PermissionTextMutualFollowUpdate$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
