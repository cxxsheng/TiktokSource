package com.bytedance.android.livesdkapi.depend.model.live;

import X.C04P2;
import X.C17NH;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public enum LiveMode implements C17NH {
    VIDEO("general", false, true, UGCMonitor.TYPE_VIDEO),
    AUDIO("general", false, false, "audio"),
    THIRD_PARTY("thirdparty", true, false, "third_party"),
    GAME_GUIDE("game_guide", false, false, "game_guide"),
    SCREEN_RECORD("game", true, false, "game"),
    MEDIA("media", isStreamingBackgroundForMedia(), isUserCameraForMedia(), "media"),
    OFFICIAL_ACTIVITY("official_activity", false, false, "official_activity"),
    ACQUAINTANCE("acquaintance", false, false, "acquaintance"),
    UNDEFINED("undefined", false, false, "undefined");


    @SerializedName("isStreamingBackground")
    public final boolean isStreamingBackground;

    @SerializedName("isUsingCamera")
    public final boolean isUsingCamera;

    @SerializedName("logStreamingType")
    public final String logStreamingType;

    @SerializedName("sceneName")
    public final String sceneName;

    public static boolean isStreamingBackgroundForMedia() {
        return false;
    }

    public static boolean isUserCameraForMedia() {
        return true;
    }

    @Override // X.C17NH
    public String getLogStreamingType() {
        return this.logStreamingType;
    }

    @Override // X.C17NH
    public String getSceneName() {
        return this.sceneName;
    }

    @Override // X.C17NH
    public boolean isStreamingBackground() {
        return this.isStreamingBackground;
    }

    @Override // X.C17NH
    public boolean isUsingCamera() {
        return this.isUsingCamera;
    }

    public int getIndex() {
        return ordinal();
    }

    public static LiveMode createBySchemeStartSource(String str) {
        if (str == null || str.isEmpty() || !TextUtils.equals(str, ProfileManager.VERSION)) {
            return null;
        }
        return AUDIO;
    }

    public static LiveMode valueOf(int i) {
        if (i >= 0 && i < values().length) {
            return values()[i];
        }
        return UNDEFINED;
    }

    public static long convertLiveModeToLong(LiveMode liveMode) {
        if (liveMode == null) {
            return 0L;
        }
        int i = C04P2.LIZ[liveMode.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        return 0L;
                    }
                    return 1L;
                }
                return 4L;
            }
            return 3L;
        }
        return 2L;
    }

    public static String convertLiveModeToString(LiveMode liveMode) {
        switch (C04P2.LIZ[liveMode.ordinal()]) {
            case 1:
                return "video_live";
            case 2:
                return "media";
            case 3:
                return "voice_live";
            case 4:
                return "game";
            case 5:
                return "third_party";
            case 6:
                return "official_activity";
            case 7:
                return "acquaintance";
            default:
                return "undefined";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static LiveMode createBySchemeLiveScene(String str) {
        if (str != null && !str.isEmpty()) {
            switch (str.hashCode()) {
                case -1820761141:
                    if (str.equals("external")) {
                        return THIRD_PARTY;
                    }
                    break;
                case -411550205:
                    if (str.equals("acquaintance")) {
                        return ACQUAINTANCE;
                    }
                    break;
                case 3165170:
                    if (str.equals("game")) {
                        return SCREEN_RECORD;
                    }
                    break;
                case 93166550:
                    if (str.equals("audio")) {
                        return AUDIO;
                    }
                    break;
                case 112202875:
                    if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                        return VIDEO;
                    }
                    break;
            }
        }
        return null;
    }

    LiveMode(String str, boolean z, boolean z2, String str2) {
        this.logStreamingType = str;
        this.isStreamingBackground = z;
        this.isUsingCamera = z2;
        this.sceneName = str2;
    }
}
