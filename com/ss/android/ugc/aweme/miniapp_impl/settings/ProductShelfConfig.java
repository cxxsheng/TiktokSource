package com.ss.android.ugc.aweme.miniapp_impl.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class ProductShelfConfig {

    @SerializedName("anchor_product_mount_button_timeout_time")
    public final int LIZ = 5000;

    @SerializedName("anchor_product_shelf_intro_img_url")
    public final String LIZIZ = "https://lf3-static.bytednsdoc.com/obj/eden-cn/wllkeh7nuptvhfnuvog/live_nativeapp_shelf/live_nativeapp_shelf_product_guide.png";

    public final String getIntroImg() {
        return this.LIZIZ;
    }

    public final int getTimeoutTime() {
        return this.LIZ;
    }
}
