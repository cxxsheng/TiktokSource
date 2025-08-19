package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class SideBarCaptionComponentInfo implements Serializable {

    @SerializedName("component_id")
    public String componentId;

    @SerializedName("icon_dark")
    public String iconDark;

    @SerializedName("icon_light")
    public String iconLight;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getComponentId() {
        return this.componentId;
    }

    public final String getIconDark() {
        return this.iconDark;
    }

    public final String getIconLight() {
        return this.iconLight;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setIconDark(String str) {
        this.iconDark = str;
    }

    public final void setIconLight(String str) {
        this.iconLight = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
