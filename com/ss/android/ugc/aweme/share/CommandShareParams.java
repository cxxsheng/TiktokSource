package com.ss.android.ugc.aweme.share;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes38.dex */
public final class CommandShareParams implements Serializable {

    @SerializedName("extra_params")
    public String extraParams;

    @SerializedName("life_share_ext")
    public String lifeShareExt;

    @SerializedName("object_id")
    public String objectId;

    @SerializedName("object_names")
    public ArrayList<String> objectNames;

    @SerializedName("schema_type")
    public int schemaType = 5;

    @SerializedName("share_scene")
    public String shareScene;

    @SerializedName("share_url")
    public String shareUrl;

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final String getLifeShareExt() {
        return this.lifeShareExt;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final ArrayList<String> getObjectNames() {
        return this.objectNames;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getShareScene() {
        return this.shareScene;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }

    public final void setLifeShareExt(String str) {
        this.lifeShareExt = str;
    }

    public final void setObjectId(String str) {
        this.objectId = str;
    }

    public final void setObjectNames(ArrayList<String> arrayList) {
        this.objectNames = arrayList;
    }

    public final void setSchemaType(int i) {
        this.schemaType = i;
    }

    public final void setShareScene(String str) {
        this.shareScene = str;
    }

    public final void setShareUrl(String str) {
        this.shareUrl = str;
    }
}
