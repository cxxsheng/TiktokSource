package com.ss.android.ugc.aweme.specact.common;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("campaign_page_release_strategy")
/* loaded from: classes37.dex */
public final class CampaignPageReleaseStrategy {

    @Group(isDefault = true, value = "default")
    public static final StrategyConfig LIZ = new StrategyConfig(null, null, null, null, 5000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS339S0000000_41.get$arr$(646));

    public static final class CommonSceneList {

        @SerializedName("js_call")
        public final SceneConfig jsCall;

        public final CommonSceneList copy(SceneConfig sceneConfig) {
            return new CommonSceneList(sceneConfig);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CommonSceneList) && Intrinsics.areEqual(this.jsCall, ((CommonSceneList) obj).jsCall);
        }

        public int hashCode() {
            SceneConfig sceneConfig = this.jsCall;
            if (sceneConfig == null) {
                return 0;
            }
            return sceneConfig.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommonSceneList(jsCall=");
            sb.append(this.jsCall);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final SceneConfig getJsCall() {
            return this.jsCall;
        }

        public CommonSceneList() {
            this(null);
        }

        public CommonSceneList(SceneConfig sceneConfig) {
            this.jsCall = sceneConfig;
        }
    }

    public static final class SceneConfig {

        @SerializedName("memory_level")
        public final String memoryLevel;

        @SerializedName("release_strategy")
        public final int releaseStrategy;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.releaseStrategy), this.memoryLevel};
        }

        public final SceneConfig copy(int i, String memoryLevel) {
            Intrinsics.checkNotNullParameter(memoryLevel, "memoryLevel");
            return new SceneConfig(i, memoryLevel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SceneConfig) {
                return CheckNpe.checkEqual(((SceneConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CampaignPageReleaseStrategy$SceneConfig:%s,%s", getObjects());
        }

        public final String getMemoryLevel() {
            return this.memoryLevel;
        }

        public final int getReleaseStrategy() {
            return this.releaseStrategy;
        }

        public SceneConfig() {
            this(0, "");
        }

        public SceneConfig(int i, String memoryLevel) {
            Intrinsics.checkNotNullParameter(memoryLevel, "memoryLevel");
            this.releaseStrategy = i;
            this.memoryLevel = memoryLevel;
        }
    }

    public static final class StrategyConfig {

        @SerializedName("campaign_page_release_scene")
        public final CommonSceneList commonSceneList;

        @SerializedName("campaign_memory_monitor_time_interval")
        public final int memMonitorInterval;

        @SerializedName("campaign_page_release_memory_threshold")
        public final JsonObject memoryThreshold;

        @SerializedName("xtab_target_page_memory_config")
        public final JsonObject targetPageMemConfig;

        @SerializedName("xtab_campaign_page_release_scene")
        public final XTabSceneList xTabSceneList;

        public final StrategyConfig copy(XTabSceneList xTabSceneList, JsonObject jsonObject, CommonSceneList commonSceneList, JsonObject jsonObject2, int i) {
            return new StrategyConfig(xTabSceneList, jsonObject, commonSceneList, jsonObject2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StrategyConfig)) {
                return false;
            }
            StrategyConfig strategyConfig = (StrategyConfig) obj;
            return Intrinsics.areEqual(this.xTabSceneList, strategyConfig.xTabSceneList) && Intrinsics.areEqual(this.targetPageMemConfig, strategyConfig.targetPageMemConfig) && Intrinsics.areEqual(this.commonSceneList, strategyConfig.commonSceneList) && Intrinsics.areEqual(this.memoryThreshold, strategyConfig.memoryThreshold) && this.memMonitorInterval == strategyConfig.memMonitorInterval;
        }

        public int hashCode() {
            XTabSceneList xTabSceneList = this.xTabSceneList;
            int iHashCode = (xTabSceneList == null ? 0 : xTabSceneList.hashCode()) * 31;
            JsonObject jsonObject = this.targetPageMemConfig;
            int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            CommonSceneList commonSceneList = this.commonSceneList;
            int iHashCode3 = (iHashCode2 + (commonSceneList == null ? 0 : commonSceneList.hashCode())) * 31;
            JsonObject jsonObject2 = this.memoryThreshold;
            return ((iHashCode3 + (jsonObject2 != null ? jsonObject2.hashCode() : 0)) * 31) + this.memMonitorInterval;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StrategyConfig(xTabSceneList=");
            sb.append(this.xTabSceneList);
            sb.append(", targetPageMemConfig=");
            sb.append(this.targetPageMemConfig);
            sb.append(", commonSceneList=");
            sb.append(this.commonSceneList);
            sb.append(", memoryThreshold=");
            sb.append(this.memoryThreshold);
            sb.append(", memMonitorInterval=");
            sb.append(this.memMonitorInterval);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final CommonSceneList getCommonSceneList() {
            return this.commonSceneList;
        }

        public final int getMemMonitorInterval() {
            return this.memMonitorInterval;
        }

        public final JsonObject getMemoryThreshold() {
            return this.memoryThreshold;
        }

        public final JsonObject getTargetPageMemConfig() {
            return this.targetPageMemConfig;
        }

        public final XTabSceneList getXTabSceneList() {
            return this.xTabSceneList;
        }

        public StrategyConfig() {
            this(null, null, null, null, 5000);
        }

        public StrategyConfig(XTabSceneList xTabSceneList, JsonObject jsonObject, CommonSceneList commonSceneList, JsonObject jsonObject2, int i) {
            this.xTabSceneList = xTabSceneList;
            this.targetPageMemConfig = jsonObject;
            this.commonSceneList = commonSceneList;
            this.memoryThreshold = jsonObject2;
            this.memMonitorInterval = i;
        }
    }

    public static final class XTabSceneList {

        @SerializedName("native_call")
        public final SceneConfig nativeCall;

        @SerializedName("page_hide")
        public final SceneConfig pageHide;

        public final XTabSceneList copy(SceneConfig sceneConfig, SceneConfig sceneConfig2) {
            return new XTabSceneList(sceneConfig, sceneConfig2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XTabSceneList)) {
                return false;
            }
            XTabSceneList xTabSceneList = (XTabSceneList) obj;
            return Intrinsics.areEqual(this.pageHide, xTabSceneList.pageHide) && Intrinsics.areEqual(this.nativeCall, xTabSceneList.nativeCall);
        }

        public int hashCode() {
            SceneConfig sceneConfig = this.pageHide;
            int iHashCode = (sceneConfig == null ? 0 : sceneConfig.hashCode()) * 31;
            SceneConfig sceneConfig2 = this.nativeCall;
            return iHashCode + (sceneConfig2 != null ? sceneConfig2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XTabSceneList(pageHide=");
            sb.append(this.pageHide);
            sb.append(", nativeCall=");
            sb.append(this.nativeCall);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final SceneConfig getNativeCall() {
            return this.nativeCall;
        }

        public final SceneConfig getPageHide() {
            return this.pageHide;
        }

        public XTabSceneList() {
            this(null, null);
        }

        public XTabSceneList(SceneConfig sceneConfig, SceneConfig sceneConfig2) {
            this.pageHide = sceneConfig;
            this.nativeCall = sceneConfig2;
        }
    }

    public static StrategyConfig LIZJ() {
        return (StrategyConfig) LIZIZ.getValue();
    }

    public static String LIZ(String activityName) {
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        JsonObject targetPageMemConfig = LIZJ().getTargetPageMemConfig();
        if (targetPageMemConfig == null || (jsonElement = targetPageMemConfig.get(activityName)) == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    public static Integer LIZIZ(String level) {
        Object objCreateFailure;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(level, "level");
        Object obj = null;
        try {
            JsonObject memoryThreshold = LIZJ().getMemoryThreshold();
            if (memoryThreshold != null) {
                jsonElement = memoryThreshold.get(level);
            } else {
                jsonElement = null;
            }
            if (jsonElement == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = Integer.valueOf(jsonElement.getAsInt());
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.com.cam25", "gmem2thr1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }
}
