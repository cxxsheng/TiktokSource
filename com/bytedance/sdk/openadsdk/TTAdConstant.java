package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;

/* loaded from: classes53.dex */
public class TTAdConstant {
    public static final Long LIVE_REWARD_TIME = 5000L;

    public static int getBuildInVersion() {
        return BuildConfig.VERSION_CODE;
    }

    public enum RitScenes {
        CUSTOMIZE_SCENES("customize_scenes"),
        HOME_OPEN_BONUS("home_open_bonus"),
        HOME_SVIP_BONUS("home_svip_bonus"),
        HOME_GET_PROPS("home_get_props"),
        HOME_TRY_PROPS("home_try_props"),
        HOME_GET_BONUS("home_get_bonus"),
        HOME_GIFT_BONUS("home_gift_bonus"),
        GAME_START_BONUS("game_start_bonus"),
        GAME_REDUCE_WAITING("geme_reduce_waiting"),
        GAME_MORE_KLLKRTUNITIES(TTAdConstant.fo("game_more_kllkrtunities")),
        GAME_FINISH_REWARDS("game_finish_rewards"),
        GAME_GIFT_BONUS("game_gift_bonus");

        public final String yv;

        public String getScenesName() {
            return this.yv;
        }

        RitScenes(String str) {
            this.yv = str;
        }
    }

    public static String fo(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        if (!str.contains("kllk")) {
            return "";
        }
        return str.replace("kllk", "oppo");
    }
}
