package com.ss.edgeai.remote;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes47.dex */
public class Response {

    public static class Config {

        @SerializedName("event_rules")
        public List<EventRule> eventRules;

        @SerializedName("trigger_events")
        public List<TriggerEvent> triggerEvents;
    }

    public static class ConstValueRuleContent {

        @SerializedName("value")
        public Float value;
    }

    public static class EventFilter {

        @SerializedName("name")
        public String name;

        @SerializedName("value")
        public String value;
    }

    public static class EventRule {

        @SerializedName("const_rule")
        public ConstValueRuleContent constRule;

        @SerializedName("event_name")
        public String eventName;

        @SerializedName("filters")
        public List<EventFilter> filters;

        @SerializedName("input_name")
        public String inputName;

        @SerializedName("mapping_rule")
        public MapValueRuleContent mappingRule;

        @SerializedName("one_hot_rule")
        public OneHotValueRuleContent oneHotRule;

        @SerializedName("param_name")
        public String paramName;

        @SerializedName("type")
        public String type;
    }

    public static class EventRuleType {
    }

    public static class InputPreprocessConfig {

        @SerializedName("name")
        public String name;

        @SerializedName("standardscaler")
        public JsonObject standardscaler;
    }

    public static class MapValueRuleContent {
        public List<String> keys;
        public List<Float> values;
    }

    public static class Model {

        @SerializedName("file_url")
        public ModelFileUrl fileUrl;

        @SerializedName("name")
        public String name;

        @SerializedName("schema")
        public ModelSchema schema;

        @SerializedName("status")
        public int status;

        @SerializedName("type")
        public int type;

        @SerializedName("version")
        public String version;
    }

    public static class ModelFileUrl {

        @SerializedName("uri")
        public String uri;

        @SerializedName("url_list")
        public List<String> urlList;
    }

    public static class ModelList {

        @SerializedName("cloud_info_list")
        public List<ModelSchemaItem> cloudInfoList;

        @SerializedName("model_list")
        public List<Model> modelList;
    }

    public static class ModelSchema {

        @SerializedName("in")
        public ModelSchemaIn in;

        @SerializedName("out")
        public ModelSchemaOut out;
    }

    public static class ModelSchemaIn {

        @SerializedName("key_list")
        public List<ModelSchemaItem> keyList;

        @SerializedName("preprocess")
        public List<InputPreprocessConfig> preprocess;
    }

    public static class ModelSchemaItem {

        @SerializedName("key")
        public String key;

        @SerializedName("required")
        public boolean required;

        @SerializedName("value")
        public String value;

        @SerializedName("value_source")
        public int valueSource;

        @SerializedName("value_type")
        public String valueType;
    }

    public static class ModelSchemaOut {

        @SerializedName("default_value")
        public String defaultValue;

        @SerializedName("index")
        public int index;

        @SerializedName("value_size")
        public int valueSize;

        @SerializedName("value_type")
        public String valueType;
    }

    public static class OneHotValueRuleContent {

        @SerializedName("enums")
        public List<String> enums;

        @SerializedName("other")
        public String other;
    }

    public static class TriggerEvent {

        @SerializedName("algorithm_name")
        public String algorithmName;

        @SerializedName("event_constraints")
        public List<EventFilter> constraints;

        @SerializedName("event_name")
        public String eventName;

        @SerializedName("task_name")
        public String taskName;
    }
}
