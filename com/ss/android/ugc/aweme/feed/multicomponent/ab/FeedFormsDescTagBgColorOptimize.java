package com.ss.android.ugc.aweme.feed.multicomponent.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_forms_desc_tag_bg_color_optimize")
/* loaded from: classes.dex */
public final class FeedFormsDescTagBgColorOptimize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedFormsDescTagBgColorOptimize$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_forms_desc_tag_bg_color_optimize", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.multicomponent.ab.FeedFormsDescTagBgColorOptimize$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = FeedFormsDescTagBgColorOptimize.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
