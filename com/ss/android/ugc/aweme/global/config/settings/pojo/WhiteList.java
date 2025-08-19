package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class WhiteList {

    @SerializedName("short_whitelist")
    public List<String> shortWhitelist = new ArrayList();

    @SerializedName("long_whitelist")
    public List<String> longWhitelist = new ArrayList();

    public List<String> getLongWhitelist() {
        return this.longWhitelist;
    }

    public List<String> getShortWhitelist() {
        return this.shortWhitelist;
    }
}
