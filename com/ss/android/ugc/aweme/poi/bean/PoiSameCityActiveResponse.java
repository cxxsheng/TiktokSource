package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;

/* loaded from: classes17.dex */
public class PoiSameCityActiveResponse extends BaseResponse {

    @SerializedName("current_city")
    public NearbyCities.CityBean a;

    @SerializedName("current_city_groupon_tab")
    public NearbyCities.CityBean b;

    @SerializedName("current_city_groupon_page")
    public NearbyCities.CityBean c;

    @SerializedName("active_id")
    public String d;

    @SerializedName("active_description")
    public String e;

    @SerializedName("current_position_name")
    public String f;

    public final NearbyCities.CityBean LJJLIIIJLJLI() {
        return this.a;
    }

    public final NearbyCities.CityBean LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final NearbyCities.CityBean LJJLIIJ() {
        return this.b;
    }
}
