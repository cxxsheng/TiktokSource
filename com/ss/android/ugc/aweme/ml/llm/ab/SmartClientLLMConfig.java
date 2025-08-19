package com.ss.android.ugc.aweme.ml.llm.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes36.dex */
public final class SmartClientLLMConfig extends SmartSceneConfig {

    @SerializedName("clean_resource_before_download")
    public final boolean cleanResourceBeforeDownload;

    @SerializedName("force_delete")
    public final boolean forceDelete;

    @SerializedName("open_for_test")
    public final boolean openForTest;

    @SerializedName("scene_config")
    public final Map<String, SceneConfig> sceneConfigMap;

    public static final class DownloadConfig {

        @SerializedName("download_at_forward")
        public final boolean downloadAtForward;

        @SerializedName("network_level_check")
        public final List<Integer> networkLevelCheck;

        @SerializedName("delete_time")
        public final long deleteTime = 604800000;

        @SerializedName("storage_size")
        public final long storageSize = 32212254720L;

        @SerializedName("memory_size")
        public final long memorySize = 8589934592L;

        public final long getDeleteTime() {
            return this.deleteTime;
        }

        public final boolean getDownloadAtForward() {
            return this.downloadAtForward;
        }

        public final long getMemorySize() {
            return this.memorySize;
        }

        public final List<Integer> getNetworkLevelCheck() {
            return this.networkLevelCheck;
        }

        public final long getStorageSize() {
            return this.storageSize;
        }
    }

    public static final class EngineConfig {

        @SerializedName("load_params")
        public final Map<String, String> loadParams = MapsKt__MapsKt.emptyMap();

        @SerializedName("inference_params")
        public final Map<String, String> inferenceParams = MapsKt__MapsKt.emptyMap();

        public final Map<String, String> getInferenceParams() {
            return this.inferenceParams;
        }

        public final Map<String, String> getLoadParams() {
            return this.loadParams;
        }
    }

    public static final class ResourceConfig {

        @SerializedName("download_config")
        public final DownloadConfig downloadConfig;

        @SerializedName("model_name")
        public final String modelName;

        @SerializedName("model_size")
        public final Long modelSize;

        @SerializedName("model_url")
        public final String modelUrl;

        @SerializedName("preload_before_forward")
        public final boolean preloadBeforeForward;

        @SerializedName("release_after_forward")
        public final boolean releaseAfterForward = true;

        @SerializedName("release_for_idl_time")
        public final long releaseForIdleTime = 600000;

        public final DownloadConfig getDownloadConfig() {
            return this.downloadConfig;
        }

        public final String getModelName() {
            return this.modelName;
        }

        public final Long getModelSize() {
            return this.modelSize;
        }

        public final String getModelUrl() {
            return this.modelUrl;
        }

        public final boolean getPreloadBeforeForward() {
            return this.preloadBeforeForward;
        }

        public final boolean getReleaseAfterForward() {
            return this.releaseAfterForward;
        }

        public final long getReleaseForIdleTime() {
            return this.releaseForIdleTime;
        }
    }

    public static final class SceneConfig {

        @SerializedName("engine_config")
        public final EngineConfig engineConfig;

        @SerializedName("resource_config")
        public final ResourceConfig resourceConfig;

        public final EngineConfig getEngineConfig() {
            return this.engineConfig;
        }

        public final ResourceConfig getResourceConfig() {
            return this.resourceConfig;
        }
    }

    public final boolean getCleanResourceBeforeDownload() {
        return this.cleanResourceBeforeDownload;
    }

    public final boolean getForceDelete() {
        return this.forceDelete;
    }

    public final boolean getOpenForTest() {
        return this.openForTest;
    }

    public final Map<String, SceneConfig> getSceneConfigMap() {
        return this.sceneConfigMap;
    }

    public SmartClientLLMConfig() {
        setScene("smart_client_llm");
        this.outType = "classify";
        this.cleanResourceBeforeDownload = true;
    }
}
