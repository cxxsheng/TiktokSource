package com.bytedance.android.livesdkapi.depend.model.live.vs;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class BusinessConfigure implements Serializable {

    @SerializedName("BusinessID")
    public long businessId;

    @SerializedName("BusType")
    public long businessType;
    public long delayMills;

    @SerializedName("DelaySecond")
    public int delaySecond;

    @SerializedName("DelType")
    public long deliveryType;

    @SerializedName("DisplaySecond")
    public int displaySecond;
    public long expectedShowTS;

    @SerializedName("PreciseTime")
    public long preciseTime;
    public long remainDelayMills;

    @SerializedName("ResConfig")
    public BusinessResourceConfigure resourceConfig;
}
