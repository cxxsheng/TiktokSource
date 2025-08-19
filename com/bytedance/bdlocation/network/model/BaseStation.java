package com.bytedance.bdlocation.network.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes41.dex */
public class BaseStation {
    public long baseStationGap;

    @SerializedName("current")
    public BssInfo current;

    @SerializedName("neighboring")
    public List<BssInfo> neighboring;
}
