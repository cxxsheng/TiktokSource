package com.ss.android.ugc.aweme.minigame_api.merge.feed;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@SettingsKey("mgl_feed_card_config")
/* loaded from: classes44.dex */
public final class MglFeedCardConfigUtil {
    public static final MglFeedCardConfigUtil INSTANCE = new MglFeedCardConfigUtil();
    public static volatile MglFeedCardConfig config;

    @Group
    public static JSONObject value;

    public final MglFeedCardConfig getConfig() {
        return config;
    }

    public final JSONObject getValue() {
        return value;
    }

    public final void setConfig(MglFeedCardConfig mglFeedCardConfig) {
        config = mglFeedCardConfig;
    }

    public final void setValue(JSONObject jSONObject) {
        value = jSONObject;
    }

    @JvmStatic
    public static final void getConfig(Function1<? super MglFeedCardConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (config != null) {
            MglFeedCardConfig mglFeedCardConfig = config;
            if (mglFeedCardConfig != null) {
                block.invoke(mglFeedCardConfig);
                return;
            }
            return;
        }
        MglFeedCardConfig mglFeedCardConfig2 = new MglFeedCardConfig(false, false, false, new CardDislikeConfig(true, 2, true, true, 3, true, 5), new CardShowConfig(3, 3, true, true), new CardSkipConfig(true, 2000L), new CardExpireTimeConfig(true, 0, 7), new CardStorageConfig(true));
        try {
            JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("mgl_feed_card_config", JsonElement.class, null);
            if (jsonElement != null && jsonElement.isJsonObject()) {
                JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonElement);
                mglFeedCardConfig2.setEnable(jSONObjectLIZIZ.optBoolean("enable", false));
                mglFeedCardConfig2.setPreload(jSONObjectLIZIZ.optBoolean("preload", false));
                mglFeedCardConfig2.setForceInsert(jSONObjectLIZIZ.optBoolean("force_insert", false));
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("disable_config");
                if (jSONObjectOptJSONObject != null) {
                    mglFeedCardConfig2.getDisableConfig().setDisableCurrentShowCardCtr(jSONObjectOptJSONObject.optBoolean("disable_current_show_card_ctr", true));
                    mglFeedCardConfig2.getDisableConfig().setDisableCurrentShowCardCount(jSONObjectOptJSONObject.optInt("disable_show_card_count", 2));
                    mglFeedCardConfig2.getDisableConfig().setDisableShowCardDislikeCtr(jSONObjectOptJSONObject.optBoolean("disable_show_card_dislike_ctr", true));
                    mglFeedCardConfig2.getDisableConfig().setDisableShowCardSevenDayDislikeCtr(jSONObjectOptJSONObject.optBoolean("disable_show_card_seven_day_dislike_ctr", true));
                    mglFeedCardConfig2.getDisableConfig().setDisableShowCardSevenDayDislikeCount(jSONObjectOptJSONObject.optInt("disable_show_card_seven_day_dislike_count", 3));
                    mglFeedCardConfig2.getDisableConfig().setDisableShowCardDislikeCountCtr(jSONObjectOptJSONObject.optBoolean("dislike_show_card_dislike_count_ctr", true));
                    mglFeedCardConfig2.getDisableConfig().setDisableShowCardDislikeCountCount(jSONObjectOptJSONObject.optInt("dislike_show_card_dislike_count_count", 5));
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZIZ.optJSONObject("show_config");
                if (jSONObjectOptJSONObject2 != null) {
                    mglFeedCardConfig2.getShowConfig().setShowPage(jSONObjectOptJSONObject2.optInt("show_page", 3));
                    mglFeedCardConfig2.getShowConfig().setShowNum(jSONObjectOptJSONObject2.optInt("show_num", 3));
                    mglFeedCardConfig2.getShowConfig().setShowDisableAd(jSONObjectOptJSONObject2.optBoolean("show_disable_ad", true));
                    mglFeedCardConfig2.getShowConfig().setShowDisableCustomCard(jSONObjectOptJSONObject2.optBoolean("show_disable_custom_card", true));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectLIZIZ.optJSONObject("skip_config");
                if (jSONObjectOptJSONObject3 != null) {
                    mglFeedCardConfig2.getSkipConfig().setSkipCtr(jSONObjectOptJSONObject3.optBoolean("skip_config", true));
                    mglFeedCardConfig2.getSkipConfig().setSkipThreshold(jSONObjectOptJSONObject3.optLong("skip_threshold", 2000L));
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectLIZIZ.optJSONObject("expire_time_config");
                if (jSONObjectOptJSONObject4 != null) {
                    mglFeedCardConfig2.getExpireTimeConfig().setExpireCtr(jSONObjectOptJSONObject4.optBoolean("expire_ctr", true));
                    mglFeedCardConfig2.getExpireTimeConfig().setStartHour(jSONObjectOptJSONObject4.optInt("start_hour", 0));
                    mglFeedCardConfig2.getExpireTimeConfig().setEndHour(jSONObjectOptJSONObject4.optInt("end_hour", 7));
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectLIZIZ.optJSONObject("storage_config");
                if (jSONObjectOptJSONObject5 != null) {
                    mglFeedCardConfig2.getStorageConfig().setClearTargetUserTimestamp(jSONObjectOptJSONObject5.optBoolean("clear_target_user_time", true));
                }
                config = mglFeedCardConfig2;
                value = jSONObjectLIZIZ;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min14.me.f.MglFeedCardConfigUtil", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        block.invoke(mglFeedCardConfig2);
    }
}
