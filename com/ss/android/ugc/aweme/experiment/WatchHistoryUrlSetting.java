package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("watch_history_url")
/* loaded from: classes.dex */
public final class WatchHistoryUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WatchHistoryUrlSetting$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.WatchHistoryUrlSetting$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "aweme://lynxview/?hide_nav_bar=1&should_full_screen=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_arch%2Ffe_lynx_history%2Ftemplate.js&channel=fe_lynx_history&bundle=template.js&dynamic=1&fallback_url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Ffe_lynx_main_web%2Flong_video_history%2Findex.html%3Fhide_nav_bar%3D1&use_bdx=1&use_gecko_first=1&use_bdx_since=16.9.0&trans_status_bar=1&enable_prefetch=1";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("watch_history_url", "aweme://lynxview/?hide_nav_bar=1&should_full_screen=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_arch%2Ffe_lynx_history%2Ftemplate.js&channel=fe_lynx_history&bundle=template.js&dynamic=1&fallback_url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Ffe_lynx_main_web%2Flong_video_history%2Findex.html%3Fhide_nav_bar%3D1&use_bdx=1&use_gecko_first=1&use_bdx_since=16.9.0&trans_status_bar=1&enable_prefetch=1");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.WatchHistoryUrlSetting$schema$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = WatchHistoryUrlSetting.LIZ;
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
