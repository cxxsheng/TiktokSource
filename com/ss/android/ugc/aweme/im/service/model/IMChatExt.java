package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.text.DecimalFormat;

/* loaded from: classes29.dex */
public class IMChatExt implements Serializable {
    public static final DecimalFormat GPS_FMT = new DecimalFormat("##0.000000");

    @SerializedName("ext")
    public String ext = "";

    @SerializedName("location")
    public String location = "";

    @SerializedName("commerce_scene")
    public String commerceScene = "";

    @SerializedName("object_id")
    public String objectId = "";

    @SerializedName("ad_extra_data")
    public String adExtraData = "";

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene = "";

    @SerializedName("action_scene")
    public String actionScene = "";

    @SerializedName("cs_biz_params")
    public String csBizParams = "";

    public void setLoc(Double d, Double d2) {
        if (this.location == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        DecimalFormat decimalFormat = GPS_FMT;
        sb.append(decimalFormat.format(d));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(decimalFormat.format(d2));
        this.location = StringBuilderCache.release(sb);
    }
}
