package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class Gift {

    @SerializedName("count")
    public int count;

    @SerializedName("diamond_count")
    public int diamondCount;

    @SerializedName("name")
    public String name = "";

    @SerializedName("url")
    public String url = "";

    public final int LIZ() {
        return this.count;
    }

    public final String LIZIZ() {
        return this.url;
    }
}
