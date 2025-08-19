package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1201470hGI;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.search.absettings.AsrVisualizerSettings;
import java.io.Serializable;

@ABKey("ai_voice_input_config")
/* loaded from: classes20.dex */
public final class SearchAiVoiceInputExperiment {
    public static final Config LIZ = (Config) ABManager.getInstance().getValueSafely(true, "ai_voice_input_config", 31744, Config.class, new Config());

    public static final class Config implements Serializable {
        public static final C1201470hGI Companion = new Object() { // from class: X.0hGI
        };

        @SerializedName("appkey")
        public final String appkey;

        @SerializedName("search_voice_convey_history_to_context")
        public final boolean conveyHistoryToContext;

        @SerializedName("enable")
        public final boolean enable = true;

        @SerializedName("hubble_long_press_appkey")
        public final String hubbleLongPressAppKey = "WcmdHESdzg";

        @SerializedName("press_interval")
        public final int pressInterval = 50;

        @SerializedName("input_timeout_limit")
        public final long inputTimeoutLimit = 60;

        @SerializedName("enable_audio_visualization")
        public final boolean enableAudioVisualization = true;

        @SerializedName("enable_press_inputbox_start_asr")
        public final boolean enablePressInputboxStartAsr = true;

        @SerializedName("press_inputbox_interval")
        public final int pressInputboxInterval = 450;

        @SerializedName("voice_search_max_history_item_count")
        public final int maxConveyHistoryNumber = 20;

        public final String getAppkey() {
            return this.appkey;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnableAudioVisualization() {
            return this.enableAudioVisualization;
        }

        public final boolean getEnablePressInputboxStartAsr() {
            return this.enablePressInputboxStartAsr;
        }

        public final String getHubbleLongPressAppKey() {
            return this.hubbleLongPressAppKey;
        }

        public final long getInputTimeoutLimit() {
            return this.inputTimeoutLimit;
        }

        public final int getMaxConveyHistoryNumber() {
            return this.maxConveyHistoryNumber;
        }

        public final int getPressInputboxInterval() {
            return this.pressInputboxInterval;
        }

        public final int getPressInterval() {
            return this.pressInterval;
        }

        public final boolean enableParalinguisticConvey() {
            return !LIZ();
        }

        public final boolean enableConveyHistoryToContext() {
            if (this.conveyHistoryToContext && !LIZ()) {
                return true;
            }
            return false;
        }

        public final boolean enableAudioVisualizer() {
            if (this.enableAudioVisualization && ((Boolean) AsrVisualizerSettings.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }

        public static boolean LIZ() {
            if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && AccountProxyService.userService().isLogin()) {
                return false;
            }
            return true;
        }
    }
}
