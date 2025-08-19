package com.bytedance.android.livesdk.livecommerce.network.response;

import X.C05Q2;
import X.C0OIQ;
import X.C0OJ8;
import X.C0OJB;
import X.C0OKM;
import X.C0UVP;
import X.C1279304sm;
import X.C1356905Cq;
import X.C1912900zll;
import X.C2345101GkD;
import X.C2345201GkN;
import X.C2347211Gnc;
import X.C617060O2b;
import X.C619960ODf;
import X.C619970ODg;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class ECPromotionList extends ECApiData {

    @SerializedName("list_banner")
    public C2345101GkD A;

    @SerializedName("author_room_data_strategy")
    public int B;

    @SerializedName("author_bubble_info")
    public C617060O2b C;

    @SerializedName("promotion_background")
    public C2345201GkN D;

    @SerializedName("search_button_style")
    public int E;

    @SerializedName("search_schema")
    public String F;

    @SerializedName("show_cart_num")
    public int G;

    @SerializedName("im")
    public C619960ODf H;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("bottom_title")
    public String f6826J;

    @SerializedName("bottom_recommend_title")
    public String K;

    @SerializedName("bottom_info")
    public C0OKM L;

    @SerializedName("skin")
    public C619970ODg M;

    @SerializedName("lite_list_style")
    public int N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("author_reputation")
    public C0OIQ f6827O;

    @SerializedName("author_shop_window_info")
    public C0OJB P;

    @SerializedName("author_shop_info")
    public C0OJ8 Q;

    @SerializedName("commentary_video_auth")
    public boolean R;

    @SerializedName("replay_flow")
    public C1356905Cq S;

    @SerializedName("room_cart")
    public C2347211Gnc T;

    @SerializedName("author_order_limit")
    public C05Q2 U;

    @SerializedName("total")
    public int a;

    @SerializedName("goods_card_strategy")
    public int b;

    @SerializedName("server_time")
    public long c;

    @SerializedName("promotions")
    public List<ECPromotion> d;

    @SerializedName("current_promotion_id")
    public String e;

    @SerializedName("use_benefit_label")
    public boolean f;

    @SerializedName("sell_point_style")
    public int g;

    @SerializedName("sec_kill_style")
    public int h;

    @SerializedName("categories")
    public List<PromotionCategory> i;

    @SerializedName("ignore_categories")
    public List<String> j;

    @SerializedName("room_type")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("entries")
    public List<ECPromotionEntry> f6828m;

    @SerializedName("entries_style")
    public int n;

    @SerializedName("live_store")
    public C0UVP o;

    @SerializedName("show_cart")
    public int p;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1912900zll q;

    @SerializedName("apply_resp")
    public JsonObject r;

    @SerializedName("flash_total")
    public int s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("extra_param")
    public String f6829t;

    @SerializedName("ask_explain_auth")
    public boolean u;
    public transient List<ECUIPromotion> uiPromotionList;

    @SerializedName("ask_explain_pop_info")
    public C1279304sm v;

    @SerializedName("anchor_tags")
    public Map<String, List<ECRitTag>> w;

    @SerializedName("list_top_data")
    public ECPromotionListTopData x;

    @SerializedName("minimum_guarantee_address")
    public int y;

    @SerializedName("hourly_purchase_shop_id")
    public String z;

    @SerializedName("show_category_product_count")
    public int k = 4;

    @SerializedName("expire_time")
    public long I = -1;
}
