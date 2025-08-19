package com.ss.android.ugc.aweme.feed.detail_page_panel.config;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("dpp_load_more_preload_count")
/* loaded from: classes.dex */
public final class DetailPagePanelFeedPreloadCountConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DetailPagePanelFeedPreloadCountConfig$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelFeedPreloadCountConfig$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(SettingsManager.getInstance().getIntValue("dpp_load_more_preload_count", 9));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.con1.DetailPagePanelFeedPreloadCountConfig$count$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = DetailPagePanelFeedPreloadCountConfig.LIZ;
                objCreateFailure = 9;
            }
            int iIntValue = ((Number) objCreateFailure).intValue() - 4;
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            return Integer.valueOf(iIntValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
