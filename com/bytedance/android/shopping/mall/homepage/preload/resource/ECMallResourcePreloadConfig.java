package com.bytedance.android.shopping.mall.homepage.preload.resource;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECMallResourcePreloadConfig implements Serializable {

    @SerializedName("default_async_enable")
    public final Boolean defaultAsyncEnable;

    @SerializedName("default_delay")
    public final Long defaultDelay;

    @SerializedName("default_max_age")
    public final Integer defaultMaxAge;

    @SerializedName("event_execute_enable")
    public final boolean eventExecuteEnable;

    @SerializedName("item_config_map")
    public final Map<String, ItemConfig> itemConfigMap;

    @SerializedName("once_execute_enable")
    public final boolean onceExecuteEnable;

    public static final class ItemConfig implements Serializable {

        @SerializedName("accessible_pages")
        public final List<String> accessiblePages;

        @SerializedName("async_enable")
        public final Boolean asyncEnable;

        @SerializedName("delay")
        public final Long delay;

        @SerializedName("end_timestamp")
        public final Long endTimestamp;

        @SerializedName("max_age")
        public final Integer maxAge;

        @SerializedName("predecode_enable")
        public final Boolean predecodeEnable;

        @SerializedName(Scene.SCENE_SERVICE)
        public final String scene;

        @SerializedName("start_timestamp")
        public final Long startTimestamp;

        @SerializedName("type")
        public final Integer type;

        @SerializedName("url")
        public final String url;

        public final List<String> getAccessiblePages() {
            return this.accessiblePages;
        }

        public final Boolean getAsyncEnable() {
            return this.asyncEnable;
        }

        public final Long getDelay() {
            return this.delay;
        }

        public final Long getEndTimestamp() {
            return this.endTimestamp;
        }

        public final Integer getMaxAge() {
            return this.maxAge;
        }

        public final Boolean getPredecodeEnable() {
            return this.predecodeEnable;
        }

        public final String getScene() {
            return this.scene;
        }

        public final Long getStartTimestamp() {
            return this.startTimestamp;
        }

        public final Integer getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    public final Boolean getDefaultAsyncEnable() {
        return this.defaultAsyncEnable;
    }

    public final Long getDefaultDelay() {
        return this.defaultDelay;
    }

    public final Integer getDefaultMaxAge() {
        return this.defaultMaxAge;
    }

    public final boolean getEventExecuteEnable() {
        return this.eventExecuteEnable;
    }

    public final Map<String, ItemConfig> getItemConfigMap() {
        return this.itemConfigMap;
    }

    public final boolean getOnceExecuteEnable() {
        return this.onceExecuteEnable;
    }
}
