package com.ss.android.ugc.aweme.experiment;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlinx.coroutines.CoroutineScopeKt;

@SettingsKey("playlet_episode_select_recommend_tab_schema")
/* loaded from: classes6.dex */
public final class PlayletSegmentTabConfigExp {

    @Group(isDefault = true, value = "展示多tab")
    public static final PlayletSegmentTabConfig[] LIZ;

    static {
        PlayletSegmentTabConfig playletSegmentTabConfig = new PlayletSegmentTabConfig();
        playletSegmentTabConfig.setEpisode(1);
        playletSegmentTabConfig.setTabName("选集");
        playletSegmentTabConfig.setType(1);
        PlayletSegmentTabConfig playletSegmentTabConfig2 = new PlayletSegmentTabConfig();
        playletSegmentTabConfig2.setEpisode(0);
        playletSegmentTabConfig2.setTabName("简介");
        playletSegmentTabConfig2.setScheme("sslocal://annie_redirect?entry=playlet_episode_profile");
        playletSegmentTabConfig2.setType(2);
        PlayletSegmentTabConfig playletSegmentTabConfig3 = new PlayletSegmentTabConfig();
        playletSegmentTabConfig3.setEpisode(0);
        playletSegmentTabConfig3.setTabName("相关视频");
        playletSegmentTabConfig3.setScheme("ssslocal://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fplaylet_lynx_douyin%2Fpages%2Fplaylet_episode_relative_card%2Ftemplate.js&pad_use_phone_size=0&enable_pad_adapter=1&screen_size_adaptation=1&enable_prefetch=1&enable_preload=all&mix_container_type=annie&bdhm_pid=playlet_lynx_playlet_relative_card&bdhm_bid=ife_webcast_vs_fe_playlet");
        playletSegmentTabConfig3.setType(3);
        PlayletSegmentTabConfig playletSegmentTabConfig4 = new PlayletSegmentTabConfig();
        playletSegmentTabConfig4.setEpisode(0);
        playletSegmentTabConfig4.setTabName("更多短剧");
        playletSegmentTabConfig4.setScheme("sslocal://lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fplaylet_center_douyin%2Fpages%2Fplaylet_category%2Ftemplate.js&mix_container_type=annie&enable_preload=all&enable_prefetch=1&hide_nav_bar=1&should_full_screen=1&type=fullscreen&trans_status_bar=1&enable_pad_adapter=1&pad_ratio=1&category_from=episode_panel&enable_na_prefetch=1&bdhm_pid=playlet_center_playlet_category_episode&bdhm_bid=ife_webcast_vs_fe_playlet");
        playletSegmentTabConfig4.setType(4);
        LIZ = new PlayletSegmentTabConfig[]{playletSegmentTabConfig, playletSegmentTabConfig2, playletSegmentTabConfig3, playletSegmentTabConfig4};
    }

    @JvmStatic
    public static final Object LIZ(Context context, Continuation<? super PlayletSegmentTabConfig[]> continuation) {
        Context applicationContext;
        IAnnieXRedirectProcessor iAnnieXRedirectProcessorLJFF;
        Application application;
        SettingsManager settingsManager = SettingsManager.getInstance();
        PlayletSegmentTabConfig[] playletSegmentTabConfigArr = LIZ;
        PlayletSegmentTabConfig[] playletSegmentTabConfigArr2 = (PlayletSegmentTabConfig[]) settingsManager.getValueSafely("playlet_episode_select_recommend_tab_schema", PlayletSegmentTabConfig[].class, playletSegmentTabConfigArr);
        if (playletSegmentTabConfigArr2 != null) {
            playletSegmentTabConfigArr = playletSegmentTabConfigArr2;
        }
        if (playletSegmentTabConfigArr == null) {
            return null;
        }
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            AnnieX.INSTANCE.getClass();
            iAnnieXRedirectProcessorLJFF = AnnieX.LJFF(application);
        } else {
            iAnnieXRedirectProcessorLJFF = null;
        }
        return CoroutineScopeKt.coroutineScope(new PlayletSegmentTabConfigExp$getValueWithRedirect$2(playletSegmentTabConfigArr, iAnnieXRedirectProcessorLJFF, null), continuation);
    }
}
