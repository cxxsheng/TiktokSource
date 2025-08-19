package com.ss.android.ugc.aweme.longervideo.landscape.home.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("landscape_timing_close_schema")
/* loaded from: classes.dex */
public final class LandscapeTimingCloseConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LandscapeTimingCloseConfig$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeTimingCloseConfig$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            Lazy lazy = LandscapeTimingCloseConfig.LIZ;
            String str = (String) settingsManager.getValueSafely("landscape_timing_close_schema", String.class, "aweme://webview_popup/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Flandscape_time_shutdown_popup_refactored%2Findex.html&gravity=right&height_percent=100&enable_pull_down_close=1&mask_bg_color=00000000&radius=0&close_by_mask=1&use_bdx=1&hybrid_sdk_version=bullet&aweme_use_new=1&width_percent=100");
            if (str == null) {
                return "aweme://webview_popup/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Flandscape_time_shutdown_popup_refactored%2Findex.html&gravity=right&height_percent=100&enable_pull_down_close=1&mask_bg_color=00000000&radius=0&close_by_mask=1&use_bdx=1&hybrid_sdk_version=bullet&aweme_use_new=1&width_percent=100";
            }
            return str;
        }
    });
}
