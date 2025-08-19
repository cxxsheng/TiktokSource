package com.ss.android.ugc.aweme.poi.model;

import X.C1334220kiP;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiCpsSignModalStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiListBanner;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes38.dex */
public class SearchPOI extends BaseResponse {

    @SerializedName("life_govern_notice")
    public LifeGovernNotice A;

    @SerializedName("search_extra")
    public String B;

    @SerializedName("poi_list")
    public List<PoiStruct> a;

    @SerializedName("select_first_recommend")
    public boolean b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("page")
    public int d;

    @SerializedName("current_loc")
    public PoiStruct e;

    @SerializedName("current_locs")
    public List<PoiStruct> f;

    @SerializedName("log_pb")
    public LogPbBean g;

    @SerializedName("poi_activity")
    public PoiActivityStruct h;

    @SerializedName("enable_global_search")
    public boolean i;

    @SerializedName("is_oversea")
    public boolean j;

    @SerializedName("has_posted")
    public boolean k;

    @SerializedName("poi_aweme_tag")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("cps_banner")
    public PoiClassRankBannerStruct f11702m;
    public String n;

    @SerializedName("hit_select_rule")
    public String o;

    @SerializedName("show_guide")
    public boolean p;

    @SerializedName("guide_info")
    public C1334220kiP q;

    @SerializedName("default_text")
    public String r;

    @SerializedName("poi_anchor_tab_list")
    public List<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("poi_anchor_tab_open_default")
    public Integer f11703t;

    @SerializedName("poi_anchor_tab_search_hint")
    public String u;

    @SerializedName("store_banner")
    public PoiClassRankBannerStruct v;

    @SerializedName("poi_combo_banner")
    public PoiListBanner w;

    @SerializedName("cps_sign_modal")
    public PoiCpsSignModalStruct x;

    @SerializedName("post_role")
    public int y;

    @SerializedName("poi_search_range")
    public List<Integer> z;

    public final PoiClassRankBannerStruct LJJLIIIJLLLLLLLZ() {
        return this.f11702m;
    }

    public final PoiCpsSignModalStruct LJJLIIJ() {
        return this.x;
    }

    public final List<PoiStruct> LJJLJ() {
        return this.f;
    }

    public final PoiStruct LJJLJLI() {
        return this.e;
    }

    public final String LJJLL() {
        return this.o;
    }

    public final LifeGovernNotice LJJZ() {
        return this.A;
    }

    public final boolean LJJZZI() {
        return this.p;
    }

    public final PoiActivityStruct LJJZZIII() {
        return this.h;
    }

    public final List<Integer> LJLI() {
        return this.s;
    }

    public final String LJLIIL() {
        return this.l;
    }

    public final PoiListBanner LJLIL() {
        return this.w;
    }

    public final String LJLILLLLZI() {
        return this.B;
    }

    public final C1334220kiP LJLJJI() {
        return this.q;
    }

    public final String LJLJJL() {
        return this.u;
    }

    public final PoiClassRankBannerStruct LJLJL() {
        return this.v;
    }

    public final int LJLJLJ() {
        return this.y;
    }

    public final boolean LJLJLLL() {
        return this.i;
    }

    public final boolean LJLL() {
        return this.j;
    }

    public final boolean LJLLI() {
        return this.b;
    }

    public final LogPbBean getLogPb() {
        return this.g;
    }

    public final int getPage() {
        return this.d;
    }

    public final List<PoiStruct> getPoiList() {
        return this.a;
    }

    public final boolean isHasMore() {
        return this.c;
    }

    public final List<Integer> LJLJJLL() {
        List<Integer> list = this.z;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public final void LJLLILLLL(boolean z) {
        this.p = z;
    }

    public final void LJLLJ(C1334220kiP c1334220kiP) {
        this.q = c1334220kiP;
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setPage(int i) {
        this.d = i;
    }

    public static SearchPOI LJJLIIIJLJLI(SearchPOI searchPOI) {
        SearchPOI searchPOI2 = new SearchPOI();
        searchPOI2.a = searchPOI.a;
        searchPOI2.c = searchPOI.c;
        searchPOI2.d = searchPOI.d;
        searchPOI2.e = searchPOI.e;
        searchPOI2.g = searchPOI.g;
        searchPOI2.h = searchPOI.h;
        searchPOI2.i = searchPOI.i;
        searchPOI2.j = searchPOI.j;
        searchPOI2.k = searchPOI.k;
        searchPOI2.l = searchPOI.l;
        searchPOI2.b = searchPOI.b;
        searchPOI2.o = searchPOI.o;
        searchPOI2.f11702m = searchPOI.f11702m;
        searchPOI2.p = searchPOI.p;
        searchPOI2.q = searchPOI.q;
        searchPOI2.r = searchPOI.r;
        searchPOI2.s = searchPOI.s;
        searchPOI2.v = searchPOI.v;
        searchPOI2.w = searchPOI.w;
        searchPOI2.x = searchPOI.x;
        searchPOI2.u = searchPOI.u;
        searchPOI2.f11703t = searchPOI.f11703t;
        searchPOI2.A = searchPOI.A;
        searchPOI2.z = searchPOI.z;
        return searchPOI2;
    }
}
