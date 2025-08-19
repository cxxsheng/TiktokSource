package com.ss.android.ugc.aweme.miniapp_impl.address;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.CityModel;
import java.util.List;

/* loaded from: classes36.dex */
public class CityListResponse extends BaseResponse {

    @SerializedName("city_list")
    public List<CityModel> a;

    public final List<CityModel> LJJLIIIJLJLI() {
        return this.a;
    }
}
