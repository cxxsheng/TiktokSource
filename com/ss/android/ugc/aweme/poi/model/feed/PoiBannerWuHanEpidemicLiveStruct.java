package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes.dex */
public class PoiBannerWuHanEpidemicLiveStruct implements Serializable {

    @SerializedName("count_description")
    public String countDescription;

    @SerializedName("epidemic_live_tag")
    public String epidemicLiveTag;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getCountDescription() {
        return this.countDescription;
    }

    public String getEpidemicLiveTag() {
        return this.epidemicLiveTag;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCountDescription(String str) {
        this.countDescription = str;
    }

    public void setEpidemicLiveTag(String str) {
        this.epidemicLiveTag = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
