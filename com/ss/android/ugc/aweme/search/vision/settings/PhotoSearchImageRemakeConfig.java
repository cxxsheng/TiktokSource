package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes20.dex */
public final class PhotoSearchImageRemakeConfig {

    @SerializedName("enable")
    public int enable;

    @SerializedName("enable_entrance")
    public List<String> enableEntrance;

    @SerializedName("patterns")
    public List<String> patterns;

    @SerializedName("template")
    public String template;

    public final int getEnable() {
        return this.enable;
    }

    public final List<String> getEnableEntrance() {
        return this.enableEntrance;
    }

    public final List<String> getPatterns() {
        return this.patterns;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setEnableEntrance(List<String> list) {
        this.enableEntrance = list;
    }

    public final void setPatterns(List<String> list) {
        this.patterns = list;
    }

    public final void setTemplate(String str) {
        this.template = str;
    }
}
