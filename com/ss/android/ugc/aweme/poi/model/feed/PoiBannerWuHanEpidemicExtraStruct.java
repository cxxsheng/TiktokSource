package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class PoiBannerWuHanEpidemicExtraStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("epidemic_extension_list")
    public List<Object> epidemicExtensionList;

    @SerializedName("epidemic_live")
    public PoiBannerWuHanEpidemicLiveStruct epidemicLive;

    @SerializedName("epidemic_update_time")
    public String epidemicUpdateTime;

    @SerializedName("schema_title")
    public String schemaTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getDescription() {
        return this.description;
    }

    public List<Object> getEpidemicExtensionList() {
        return this.epidemicExtensionList;
    }

    public PoiBannerWuHanEpidemicLiveStruct getEpidemicLive() {
        return this.epidemicLive;
    }

    public String getEpidemicUpdateTime() {
        return this.epidemicUpdateTime;
    }

    public String getSchemaTitle() {
        return this.schemaTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEpidemicLive(PoiBannerWuHanEpidemicLiveStruct poiBannerWuHanEpidemicLiveStruct) {
        this.epidemicLive = poiBannerWuHanEpidemicLiveStruct;
    }

    public void setEpidemicUpdateTime(String str) {
        this.epidemicUpdateTime = str;
    }

    public void setSchemaTitle(String str) {
        this.schemaTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
