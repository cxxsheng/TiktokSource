package com.bytedance.bdlocation.entity.gis;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class EncryptedBDGisResult {

    @SerializedName("data")
    public String data;

    @SerializedName("err_no")
    public int errorCode;

    @SerializedName("err_msg")
    public String errorMessage;

    @SerializedName("err_tip")
    public String errorTips;
}
