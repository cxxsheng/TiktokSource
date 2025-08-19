package com.ss.android.ugc.aweme.analysis;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class Analysis {
    public String category;
    public String eventName;
    public JSONObject ext_json;
    public long ext_value;
    public Map<String, String> extraParams;
    public String labelName;
    public JSONObject opt_json;
    public long value;

    public String getCategory() {
        return this.category;
    }

    public String getEventName() {
        return this.eventName;
    }

    public JSONObject getExt_json() {
        return this.ext_json;
    }

    public long getExt_value() {
        return this.ext_value;
    }

    public Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public String getLabelName() {
        return this.labelName;
    }

    public JSONObject getOpt_json() {
        return this.opt_json;
    }

    public long getValue() {
        return this.value;
    }

    public Analysis setCategory(String str) {
        this.category = str;
        return this;
    }

    public Analysis setEventName(String str) {
        this.eventName = str;
        return this;
    }

    public Analysis setExt_json(JSONObject jSONObject) {
        this.ext_json = jSONObject;
        return this;
    }

    public Analysis setExt_value(long j) {
        this.ext_value = j;
        return this;
    }

    public Analysis setExtraParams(Map<String, String> map) {
        this.extraParams = map;
        return this;
    }

    public Analysis setLabelName(String str) {
        this.labelName = str;
        return this;
    }

    public Analysis setOpt_json(JSONObject jSONObject) {
        this.opt_json = jSONObject;
        return this;
    }

    public Analysis setValue(long j) {
        this.value = j;
        return this;
    }
}
