package com.ss.android.ugc.aweme.o.oplayer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DPlayerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DPlayerScene[] $VALUES;
    public static final DPlayerScene AUDIO_WAVE_PLAYER;
    public static final DPlayerScene C1_PLAYABLE_CARD;
    public static final DPlayerScene C2FEED;
    public static final DPlayerScene COMMENT_FEED_VIDEO;
    public static final DPlayerScene COMPILATION_VIDEO;
    public static final DPlayerScene DEMO;
    public static final DPlayerScene ENT_MIX_PLAYER;
    public static final DPlayerScene FEED_PLAYER;
    public static final DPlayerScene GLOBAL_SINGLETON_PLAYER;
    public static final DPlayerScene HORIZON_PLAYER;
    public static final DPlayerScene HUBBLE_NEW_USER_SPLASH_SCREEN;
    public static final DPlayerScene HUNTER_LIVE;
    public static final DPlayerScene HUNTER_PHOTO_ALBUM;
    public static final DPlayerScene HUNTER_VIDEO;
    public static final DPlayerScene LANDSCAPE;
    public static final DPlayerScene LISTEN_PLAYER;
    public static final DPlayerScene LONG_VIDEO_LYNX;
    public static final DPlayerScene LVT_BANNER;
    public static final DPlayerScene LVT_RECOMMEND;
    public static final DPlayerScene MIX_RENDER_PLAYER;
    public static final DPlayerScene ML_CHANNEL_LIVE_PLAYING;
    public static final DPlayerScene ML_CHANNEL_LIVE_REPLAY;
    public static final DPlayerScene ML_VIDEO_CHANNEL;
    public static final DPlayerScene ML_VIDEO_CHANNEL_SMALL_WINDOW;
    public static final DPlayerScene MULTIPLE_CONTENT;
    public static final DPlayerScene NEARBY_DUAL;
    public static final DPlayerScene OPIP;
    public static final DPlayerScene PROFILE_VIDEO_COVER;
    public static final DPlayerScene RELATED_VIDEO;
    public static final DPlayerScene SEARCH_LONG_VIDEO_LYNX;
    public static final DPlayerScene VIDEO_TRANSCODE;
    public static final DPlayerScene VIDEO_TRANSCODE_ORIGIN;
    public static final DPlayerScene VR_VIDEO;
    public final String value;

    public static EnumEntries<DPlayerScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DPlayerScene[] values() {
        return (DPlayerScene[]) $VALUES.clone();
    }

    static {
        DPlayerScene dPlayerScene = new DPlayerScene("DEMO", 0, "demo");
        DEMO = dPlayerScene;
        DPlayerScene dPlayerScene2 = new DPlayerScene("LVT_BANNER", 1, "lvt_banner");
        LVT_BANNER = dPlayerScene2;
        DPlayerScene dPlayerScene3 = new DPlayerScene("LVT_RECOMMEND", 2, "lvt_recommend");
        LVT_RECOMMEND = dPlayerScene3;
        DPlayerScene dPlayerScene4 = new DPlayerScene("MULTIPLE_CONTENT", 3, "multiple_content");
        MULTIPLE_CONTENT = dPlayerScene4;
        DPlayerScene dPlayerScene5 = new DPlayerScene("LANDSCAPE", 4, "landscape");
        LANDSCAPE = dPlayerScene5;
        DPlayerScene dPlayerScene6 = new DPlayerScene("C2FEED", 5, "c2feed");
        C2FEED = dPlayerScene6;
        DPlayerScene dPlayerScene7 = new DPlayerScene("VR_VIDEO", 6, "vr_video");
        VR_VIDEO = dPlayerScene7;
        DPlayerScene dPlayerScene8 = new DPlayerScene("LONG_VIDEO_LYNX", 7, "long_video_lynx");
        LONG_VIDEO_LYNX = dPlayerScene8;
        DPlayerScene dPlayerScene9 = new DPlayerScene("SEARCH_LONG_VIDEO_LYNX", 8, "search_long_video_lynx");
        SEARCH_LONG_VIDEO_LYNX = dPlayerScene9;
        DPlayerScene dPlayerScene10 = new DPlayerScene("NEARBY_DUAL", 9, "nearby_dual");
        NEARBY_DUAL = dPlayerScene10;
        DPlayerScene dPlayerScene11 = new DPlayerScene("COMPILATION_VIDEO", 10, "compilation_video");
        COMPILATION_VIDEO = dPlayerScene11;
        DPlayerScene dPlayerScene12 = new DPlayerScene("C1_PLAYABLE_CARD", 11, "c1_playable_card");
        C1_PLAYABLE_CARD = dPlayerScene12;
        DPlayerScene dPlayerScene13 = new DPlayerScene("ML_VIDEO_CHANNEL", 12, "ml_video_channel");
        ML_VIDEO_CHANNEL = dPlayerScene13;
        DPlayerScene dPlayerScene14 = new DPlayerScene("ML_CHANNEL_LIVE_PLAYING", 13, "ml_channel_live_playing");
        ML_CHANNEL_LIVE_PLAYING = dPlayerScene14;
        DPlayerScene dPlayerScene15 = new DPlayerScene("ML_CHANNEL_LIVE_REPLAY", 14, "ml_channel_live_replay");
        ML_CHANNEL_LIVE_REPLAY = dPlayerScene15;
        DPlayerScene dPlayerScene16 = new DPlayerScene("ML_VIDEO_CHANNEL_SMALL_WINDOW", 15, "ml_video_channel_small_window");
        ML_VIDEO_CHANNEL_SMALL_WINDOW = dPlayerScene16;
        DPlayerScene dPlayerScene17 = new DPlayerScene("RELATED_VIDEO", 16, "related_video");
        RELATED_VIDEO = dPlayerScene17;
        DPlayerScene dPlayerScene18 = new DPlayerScene("PROFILE_VIDEO_COVER", 17, "profile_video_cover");
        PROFILE_VIDEO_COVER = dPlayerScene18;
        DPlayerScene dPlayerScene19 = new DPlayerScene("HUNTER_VIDEO", 18, "hunter_video");
        HUNTER_VIDEO = dPlayerScene19;
        DPlayerScene dPlayerScene20 = new DPlayerScene("HUNTER_PHOTO_ALBUM", 19, "hunter_photo_album");
        HUNTER_PHOTO_ALBUM = dPlayerScene20;
        DPlayerScene dPlayerScene21 = new DPlayerScene("HUNTER_LIVE", 20, "hunter_live");
        HUNTER_LIVE = dPlayerScene21;
        DPlayerScene dPlayerScene22 = new DPlayerScene("COMMENT_FEED_VIDEO", 21, "comment_feed_feed_video");
        COMMENT_FEED_VIDEO = dPlayerScene22;
        DPlayerScene dPlayerScene23 = new DPlayerScene("OPIP", 22, "opip");
        OPIP = dPlayerScene23;
        DPlayerScene dPlayerScene24 = new DPlayerScene("MIX_RENDER_PLAYER", 23, "mix_render_player");
        MIX_RENDER_PLAYER = dPlayerScene24;
        DPlayerScene dPlayerScene25 = new DPlayerScene("AUDIO_WAVE_PLAYER", 24, "audio_wave_player");
        AUDIO_WAVE_PLAYER = dPlayerScene25;
        DPlayerScene dPlayerScene26 = new DPlayerScene("FEED_PLAYER", 25, "feed");
        FEED_PLAYER = dPlayerScene26;
        DPlayerScene dPlayerScene27 = new DPlayerScene("GLOBAL_SINGLETON_PLAYER", 26, "global_singleton");
        GLOBAL_SINGLETON_PLAYER = dPlayerScene27;
        DPlayerScene dPlayerScene28 = new DPlayerScene("ENT_MIX_PLAYER", 27, "ent_mix_player");
        ENT_MIX_PLAYER = dPlayerScene28;
        DPlayerScene dPlayerScene29 = new DPlayerScene("VIDEO_TRANSCODE", 28, "video_transcode_page");
        VIDEO_TRANSCODE = dPlayerScene29;
        DPlayerScene dPlayerScene30 = new DPlayerScene("VIDEO_TRANSCODE_ORIGIN", 29, "video_transcode_origin_page");
        VIDEO_TRANSCODE_ORIGIN = dPlayerScene30;
        DPlayerScene dPlayerScene31 = new DPlayerScene("HORIZON_PLAYER", 30, "horizon_player");
        HORIZON_PLAYER = dPlayerScene31;
        DPlayerScene dPlayerScene32 = new DPlayerScene("HUBBLE_NEW_USER_SPLASH_SCREEN", 31, "hubble_new_user_splash_screen");
        HUBBLE_NEW_USER_SPLASH_SCREEN = dPlayerScene32;
        DPlayerScene dPlayerScene33 = new DPlayerScene("LISTEN_PLAYER", 32, "listen_player");
        LISTEN_PLAYER = dPlayerScene33;
        DPlayerScene[] dPlayerSceneArr = {dPlayerScene, dPlayerScene2, dPlayerScene3, dPlayerScene4, dPlayerScene5, dPlayerScene6, dPlayerScene7, dPlayerScene8, dPlayerScene9, dPlayerScene10, dPlayerScene11, dPlayerScene12, dPlayerScene13, dPlayerScene14, dPlayerScene15, dPlayerScene16, dPlayerScene17, dPlayerScene18, dPlayerScene19, dPlayerScene20, dPlayerScene21, dPlayerScene22, dPlayerScene23, dPlayerScene24, dPlayerScene25, dPlayerScene26, dPlayerScene27, dPlayerScene28, dPlayerScene29, dPlayerScene30, dPlayerScene31, dPlayerScene32, dPlayerScene33};
        $VALUES = dPlayerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dPlayerSceneArr);
    }

    public static DPlayerScene valueOf(String str) {
        return (DPlayerScene) Enum.valueOf(DPlayerScene.class, str);
    }

    public DPlayerScene(String str, int i, String str2) {
        this.value = str2;
    }
}
