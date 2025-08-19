package com.ss.android.ugc.aweme.ad;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_ad_preview_not_show_ad_widget")
/* loaded from: classes.dex */
public final class LiveAdPreviewNotShowAdWidgetAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveAdPreviewNotShowAdWidgetAB$config$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.LiveAdPreviewNotShowAdWidgetAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "live_ad_preview_not_show_ad_widget", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.LiveAdPreviewNotShowAdWidgetAB$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = LiveAdPreviewNotShowAdWidgetAB.LIZ;
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
