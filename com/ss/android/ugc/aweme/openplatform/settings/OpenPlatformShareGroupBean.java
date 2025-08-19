package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class OpenPlatformShareGroupBean {

    @SerializedName("fan_group_url_host")
    public final String fanGroupUrlHost;

    @SerializedName("fan_group_url_path")
    public final String fanGroupUrlPath;

    public final String getFanGroupUrlHost() {
        return this.fanGroupUrlHost;
    }

    public final String getFanGroupUrlPath() {
        return this.fanGroupUrlPath;
    }

    public OpenPlatformShareGroupBean() {
        this("/social/page/social_stable/pages/fan_group/index.html?disableBounces=1&hide_nav_bar=1&hide_loading=1&enter_from=dy_open&enter_method=click_inner_dy_open", "fe.amemv.com");
    }

    public OpenPlatformShareGroupBean(String str, String str2) {
        this.fanGroupUrlPath = str;
        this.fanGroupUrlHost = str2;
    }
}
