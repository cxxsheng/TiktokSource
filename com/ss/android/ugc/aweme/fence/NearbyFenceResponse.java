package com.ss.android.ugc.aweme.fence;

import X.C990710bmM;
import X.C990720bmN;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes17.dex */
public final class NearbyFenceResponse extends BaseResponse {

    @SerializedName("groupon_tab_enable")
    public boolean A;

    @SerializedName("poi_half_screen_filter_config")
    public String B;

    @SerializedName("nearby_feed_dual_mode")
    public int a;

    @SerializedName("nearby_pre_mode")
    public int b;

    @SerializedName("guide_time_stamp")
    public long c;

    @SerializedName("guide_dsl")
    public String d;

    @SerializedName("enable_switch_feed_style")
    public final Boolean f;

    @SerializedName("dual_mode_by_setting")
    public final Integer g;

    @SerializedName("is_oversea_country")
    public final Integer h;

    @SerializedName("dual_button_guide")
    public final C990710bmM i;

    @SerializedName("dual_mode_for_guide_setting")
    public final Integer j;

    @SerializedName("nearby_for_guide_city_code_list")
    public final List<String> k;

    @SerializedName("full_button_guide")
    public final C990720bmN l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("search_bar_config")
    public NearbyC2SearchStyleConfig f10206m;

    @SerializedName("first_guide_model")
    public GuideTypeModel n;

    @SerializedName("second_guide_model")
    public GuideTypeModel o;

    @SerializedName("skip_query_diamond")
    public boolean p;

    @SerializedName("nearby_capsule_text")
    public String q;

    @SerializedName("collect_init_info")
    public String r;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("nearby_diamond_icon")
    public String f10207t;

    @SerializedName("nearby_preload_resource")
    public String u;

    @SerializedName("groupon_tab_init_info")
    public NearbyFenceResponse v;

    @SerializedName("groupon_page_init_info")
    public NearbyFenceResponse w;

    @SerializedName("offline_diamond_notice")
    public GuideTypeModel x;

    @SerializedName("multi_tab_enable")
    public boolean y;

    @SerializedName("page_style")
    public int z;

    @SerializedName("dual_ab_param")
    public NearbyDualAbParam e = new NearbyDualAbParam();

    @SerializedName("trans_param")
    public String s = "";

    public final String LJJLIIIJLJLI() {
        return this.r;
    }

    public final C990710bmM LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final int LJJLIIJ() {
        return this.a;
    }

    public final Integer LJJLJ() {
        return this.g;
    }

    public final Integer LJJLJLI() {
        return this.j;
    }

    public final Boolean LJJLL() {
        return this.f;
    }

    public final C990720bmN LJJZ() {
        return this.l;
    }

    public final boolean LJJZZI() {
        return this.A;
    }

    public final String LJJZZIII() {
        return this.d;
    }

    public final long LJLI() {
        return this.c;
    }

    public final boolean LJLIIL() {
        return this.y;
    }

    public final String LJLIL() {
        return this.q;
    }

    public final String LJLILLLLZI() {
        return this.f10207t;
    }

    public final GuideTypeModel LJLJJI() {
        return this.x;
    }

    public final NearbyDualAbParam LJLJJL() {
        return this.e;
    }

    public final GuideTypeModel LJLJJLL() {
        return this.n;
    }

    public final List<String> LJLJL() {
        return this.k;
    }

    public final String LJLJLJ() {
        return this.u;
    }

    public final GuideTypeModel LJLJLLL() {
        return this.o;
    }

    public final boolean LJLL() {
        return this.p;
    }

    public final NearbyFenceResponse LJLLI() {
        return this.w;
    }

    public final int LJLLILLLL() {
        return this.z;
    }

    public final String LJLLJ() {
        return this.B;
    }

    public final int LJLLL() {
        return this.b;
    }

    public final NearbyC2SearchStyleConfig LJLLLL() {
        return this.f10206m;
    }

    public final NearbyFenceResponse LJLLLLLL() {
        return this.v;
    }

    public final String LJLZ() {
        return this.s;
    }

    public final Integer LJZI() {
        return this.h;
    }
}
