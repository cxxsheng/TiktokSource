package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class FeAnchorAdConf {

    @SerializedName("ad_tcm_schema")
    public String adTcmSchema;

    @SerializedName("ad_video_authorization")
    public String adVideoAuthorization;

    public String getAdTcmSchema() throws NullValueException {
        String str = this.adTcmSchema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getAdVideoAuthorization() throws NullValueException {
        String str = this.adVideoAuthorization;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
