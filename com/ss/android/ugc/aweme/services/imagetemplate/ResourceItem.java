package com.ss.android.ugc.aweme.services.imagetemplate;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class ResourceItem {

    @SerializedName("embed")
    public String embed;

    @SerializedName("id")
    public String id;

    @SerializedName("is_buildin")
    public int isBuildin;

    @SerializedName("type")
    public Integer type;

    public final String getEmbed() {
        return this.embed;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getType() {
        return this.type;
    }

    public final int isBuildin() {
        return this.isBuildin;
    }

    public ResourceItem() {
        this(null, null, 0, null);
    }

    public final void setBuildin(int i) {
        this.isBuildin = i;
    }

    public final void setEmbed(String str) {
        this.embed = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public ResourceItem(Integer num, String str, int i, String str2) {
        this.type = num;
        this.id = str;
        this.isBuildin = i;
        this.embed = str2;
    }
}
