package com.ss.android.ugc.aweme.ad.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("adjust_ad_digg_old_style")
/* loaded from: classes.dex */
public final class AdjustAdCommentViewOldStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdjustAdCommentViewOldStyle$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.settings.AdjustAdCommentViewOldStyle$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "adjust_ad_digg_old_style", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.set1.AdjustAdCommentViewOldStyle$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdjustAdCommentViewOldStyle.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
