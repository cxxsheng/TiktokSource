package com.ss.android.ugc.aweme.mix.playback;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("playback_publish_url")
/* loaded from: classes.dex */
public final class PlaybackPublishUrlSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.mix.playback.PlaybackPublishUrlSetting$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("playback_publish_url", "sslocal://webcast_webview?type=fullscreen&web_bg_color=%23ff161823&status_bar_color=white&hide_nav_bar=1&hide_status_bar=0&forbid_right_back=1&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Fh5%2Fdouyin_h5_anchor%2Ftemplate%2Fpages%2Fanchor_center_pages%2Flive_publish%2Findex.html%3Fenter_from%3Dlive_replay_compilation");
        }
    });
}
