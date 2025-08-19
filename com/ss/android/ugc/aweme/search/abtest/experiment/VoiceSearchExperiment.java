package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1168140gOX;
import X.C1172730gVw;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("voice_search_config")
/* loaded from: classes20.dex */
public final class VoiceSearchExperiment {
    public static final Config LIZ = (Config) ABManager.getInstance().getValueSafely(true, "voice_search_config", 31744, Config.class, new Config());

    public static final class AvailableSceneConfig implements Serializable {

        @SerializedName("entrance_style")
        public final String entranceStyle;

        @SerializedName("panel_style")
        public final String panelStyle;

        public final String getEntranceStyle() {
            return this.entranceStyle;
        }

        public final String getPanelStyle() {
            return this.panelStyle;
        }

        public AvailableSceneConfig() {
            this(null, null);
        }

        public AvailableSceneConfig(String str, String str2) {
            this.entranceStyle = str;
            this.panelStyle = str2;
        }
    }

    public static final class Config implements Serializable {
        public static final C1172730gVw Companion = new Object() { // from class: X.0gVw
        };
        public static final Lazy<Map<String, AvailableSceneConfig>> realAvailableScene$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(578));

        @SerializedName("opt_finished_signal")
        public final boolean optFinishedSignal;

        @SerializedName("prefetch_strategy")
        public final int prefetchStrategy;

        @SerializedName("enable")
        public final boolean enable = true;

        @SerializedName("available_scene")
        public Map<String, AvailableSceneConfig> availableScene = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_keyboard", new AvailableSceneConfig(null, null)), TuplesKt.to("search_res_bottom", new AvailableSceneConfig("colorful_image_text", "normal_full_panel")));

        @SerializedName("guide_word_strategy")
        public final boolean guideWordStrategy = true;

        @SerializedName("press_interval")
        public final int pressInterval = 450;

        @SerializedName("prefetch_support_research")
        public final boolean prefetchSupportResearch = true;

        @SerializedName("audio_cache_duration")
        public final int audioCacheDuration = 40;

        @SerializedName("opt_hotspot")
        public final boolean optHotspot = true;

        @SerializedName("sug_available_scope")
        public final List<String> sugAvailableList = CollectionsKt__CollectionsJVMKt.listOf(LiveAudienceAvatarConfig.DEFAULT);

        @SerializedName("enable_penetrate_history_words")
        public final boolean enablePenetrateHistoryWords = true;

        public final int getAudioCacheDuration() {
            return this.audioCacheDuration;
        }

        public final Map<String, AvailableSceneConfig> getAvailableScene() {
            return this.availableScene;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final boolean getEnablePenetrateHistoryWords() {
            return this.enablePenetrateHistoryWords;
        }

        public final boolean getGuideWordStrategy() {
            return this.guideWordStrategy;
        }

        public final boolean getOptFinishedSignal() {
            return this.optFinishedSignal;
        }

        public final boolean getOptHotspot() {
            return this.optHotspot;
        }

        public final int getPrefetchStrategy() {
            return this.prefetchStrategy;
        }

        public final boolean getPrefetchSupportResearch() {
            return this.prefetchSupportResearch;
        }

        public final int getPressInterval() {
            return this.pressInterval;
        }

        public final List<String> getSugAvailableList() {
            return this.sugAvailableList;
        }

        public final boolean canSoftVadPrefetch() {
            if (this.prefetchStrategy == 1) {
                return true;
            }
            return false;
        }

        public final void setAvailableScene(Map<String, AvailableSceneConfig> map) {
            this.availableScene = map;
        }

        public final boolean enableMidFullPageEntrance(Context context) {
            String strLJJ = C1168140gOX.LJJ(context);
            AvailableSceneConfig sceneConfig = getSceneConfig("search_mid_full_page");
            if (Intrinsics.areEqual(strLJJ, LiveAudienceAvatarConfig.DEFAULT) && sceneConfig != null) {
                return true;
            }
            return false;
        }

        public final boolean enableResBottomEntrance(Context context) {
            String strLJJ = C1168140gOX.LJJ(context);
            AvailableSceneConfig sceneConfig = getSceneConfig("search_res_bottom");
            if (Intrinsics.areEqual(strLJJ, LiveAudienceAvatarConfig.DEFAULT) && sceneConfig != null) {
                return true;
            }
            return false;
        }

        public final boolean enableSug(String bizType) {
            Intrinsics.checkNotNullParameter(bizType, "bizType");
            List<String> list = this.sugAvailableList;
            if (list == null || !list.contains(bizType)) {
                return false;
            }
            return true;
        }

        public final AvailableSceneConfig getSceneConfig(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Companion.getClass();
            return realAvailableScene$delegate.getValue().get(name);
        }
    }
}
