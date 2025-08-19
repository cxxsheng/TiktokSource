package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.feed.PoiOptionStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiClassRankStruct implements Serializable {

    @SerializedName("backend_type")
    public PoiBackendType backendType;

    @SerializedName("business_area_option")
    public PoiOptionStruct businessAreaOption;

    @SerializedName("can_switch")
    public int canSwitch;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("class_option")
    public PoiOptionStruct classOption;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("district_code")
    public String districtCode;

    @SerializedName("poi_class_code")
    public long poiClassCode;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("rank_code")
    public String rankCode;

    @SerializedName("rank_value")
    public long rankValue;
}
