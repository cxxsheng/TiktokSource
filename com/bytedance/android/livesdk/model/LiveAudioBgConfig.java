package com.bytedance.android.livesdk.model;

import X.C0Q77;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LIVE_LOCAL_DEFAULT_THEME_RES;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public class LiveAudioBgConfig {

    @SerializedName("audio_bg_even")
    public String LIZ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_o.png";

    @SerializedName("audio_bg_odd")
    public String LIZIZ = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/live_bg/live_audio_bg_j.png";

    public static IVoiceLiveTheme defaultVoiceLiveTheme() {
        return LIVE_LOCAL_DEFAULT_THEME_RES.INSTANCE.getValue().LIZJ();
    }

    public static boolean useStaticBackground(boolean z) {
        float f;
        C0Q77 value = new SettingKey<C0Q77>() { // from class: X.0Q78
            {
                new C0Q77(7.41f, 5.5f);
                new C0Q77(7.41f, 5.5f);
            }
        }.getValue();
        if (z) {
            f = value.LIZ;
        } else {
            f = value.LIZIZ;
        }
        float score = DeviceScoreHelper.getScore(z);
        if (score <= 0.0f || score >= f) {
            return false;
        }
        return true;
    }

    public static String getBackgroundByUserId(LiveAudioBgConfig liveAudioBgConfig, String str) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) % 2 != 0) {
            return liveAudioBgConfig.LIZIZ;
        }
        return liveAudioBgConfig.LIZ;
    }
}
