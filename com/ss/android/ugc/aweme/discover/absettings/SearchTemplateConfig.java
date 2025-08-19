package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchTemplateConfig implements Serializable {

    @SerializedName("priority")
    public int priority = 1;

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("template_strategy")
    public int templateStrategy;

    public final int getPriority() {
        return this.priority;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getTemplateStrategy() {
        return this.templateStrategy;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTemplateStrategy(int i) {
        this.templateStrategy = i;
    }
}
