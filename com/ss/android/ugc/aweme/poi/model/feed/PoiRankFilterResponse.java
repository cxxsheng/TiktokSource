package com.ss.android.ugc.aweme.poi.model.feed;

import X.C365401Nh;
import X.C365701Nk;
import X.C410980FxF;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public class PoiRankFilterResponse extends BaseResponse {

    @SerializedName("poi_info_list")
    public List<C410980FxF> a;

    @SerializedName("poi_rank_banner")
    public PoiClassRankBannerStruct b;

    @SerializedName("rank_poi_list")
    public List<C410980FxF> c;

    @SerializedName("poi_city_option")
    public C365701Nk d;

    @SerializedName("poi_backend_option")
    public C365401Nh e;

    @SerializedName("has_more")
    public boolean f;

    @SerializedName("cursor")
    public long g;

    public final List<C410980FxF> LJJLIIIJLJLI() {
        return this.c;
    }
}
