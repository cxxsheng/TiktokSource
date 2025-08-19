package com.ss.android.ugc.aweme.commercialize.anchors.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_anchor_large_screen_compat_rotate_close_land_page_exp")
/* loaded from: classes.dex */
public final class FeedAnchorLargeScreenCompatRotateCloseLandPageExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedAnchorLargeScreenCompatRotateCloseLandPageExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.anchors.settings.FeedAnchorLargeScreenCompatRotateCloseLandPageExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_anchor_large_screen_compat_rotate_close_land_page_exp", 31744, true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.set1.FeedAnchorLargeScreenCompatRotateCloseLandPageExp$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
