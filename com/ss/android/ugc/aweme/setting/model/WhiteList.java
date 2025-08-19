package com.ss.android.ugc.aweme.setting.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes12.dex */
public class WhiteList {

    @SerializedName("long_whitelist")
    public String[] longWhiteList;

    @SerializedName("short_whitelist")
    public String[] shortWhiteList;

    public final String[] LIZ() {
        if (this.longWhiteList == null) {
            this.longWhiteList = new String[0];
        }
        return this.longWhiteList;
    }

    public final String[] LIZIZ() {
        if (this.shortWhiteList == null) {
            this.shortWhiteList = new String[0];
        }
        return this.shortWhiteList;
    }
}
