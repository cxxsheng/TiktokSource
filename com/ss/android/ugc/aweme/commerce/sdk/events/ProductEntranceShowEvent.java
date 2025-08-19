package com.ss.android.ugc.aweme.commerce.sdk.events;

import X.C0DPF;
import X.C0O4A;
import X.C0O4D;
import X.C1027390cjW;
import X.C1028660clZ;
import X.C344140DUj;
import X.InterfaceC344160DUl;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ProductEntranceShowEvent extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public Integer LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public Map<String, String> LJJJJLI;
    public String LJJJJLL;
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public Map<String, String> LJJJLZIJ;
    public String LJJJZ;
    public Map<String, ? extends Object> LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;

    public ProductEntranceShowEvent() {
        this(0);
    }

    static {
        new Object() { // from class: X.0cjJ
        };
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        Map<String, String> map = this.LJJJLZIJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                InterfaceC344160DUl.LIZ.getClass();
                LIZJ(key, value, C344140DUj.LIZIZ);
            }
        }
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        String string2 = null;
        LIZJ("room_id", null, c0dpf);
        LIZJ("enter_from", this.LJIIIIZZ, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("commodity_id", this.LJI, c0dpf);
        Long l = this.LJII;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("carrier_type", null, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIIIZ, this.LJFF), c0dpf);
        LIZJ("is_self", null, c0dpf);
        LIZJ("from_group_id", null, c0dpf);
        LIZJ("button_status", null, c0dpf);
        LIZJ("refer_commodity_id", null, c0dpf);
        Long l2 = this.LJIIJ;
        if (l2 != null) {
            string2 = l2.toString();
        }
        LIZJ("feed_count", string2, c0dpf);
        LIZJ("order", this.LJIIJJI, c0dpf);
        LIZJ("search_id", C1028660clZ.LIZ(this.LJIIIIZZ), c0dpf);
        LIZJ("search_method", this.LJIIL, c0dpf);
        LIZJ("product_id", this.LJIIZILJ, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIILL, c0dpf);
        LIZJ("previous_page", this.LJIILLIIL, c0dpf);
        LIZJ("search_params", this.LJJIFFI, c0dpf);
        LIZJ("display_rank", this.LJJII, c0dpf);
        if (C1027390cjW.LIZ(this.LJJIII)) {
            LIZJ("cid", this.LJJIII, c0dpf);
        }
        LIZJ("ad_type", this.LJJIIJ, c0dpf);
        LIZJ("comment_number", this.LJIJJLI, c0dpf);
        LIZJ("ecom_icon", this.LJJIIJZLJL, c0dpf);
        LIZJ("outflow_order", this.LJJIJIIJIL, c0dpf);
        LIZJ("inflow_order", this.LJJIJIL, c0dpf);
        LIZJ("click_order", this.LJJIL, c0dpf);
        LIZJ("draw_order", this.LJJIZ, c0dpf);
        LIZJ("entrance_type", this.LJJIJLIJ, c0dpf);
        LIZJ("tab_id", this.LJJIJL, c0dpf);
        LIZJ("enter_method", this.LJJJ, c0dpf);
        LIZJ("recommend_info", this.LJJJI, c0dpf);
        LIZJ("resource_id", this.LJJJIL, c0dpf);
        LIZJ("product_title", this.LJJIIZ, c0dpf);
        LIZJ("request_id", this.LJJJJ, c0dpf);
        LIZJ("page_name", this.LJJJJLL, c0dpf);
        LIZJ("friends_ecom_tag", this.LJJJJZ, c0dpf);
        LIZJ("aweme_id", this.LJIL, c0dpf);
        LIZJ("star_atlas_log_extra", this.LJJ, c0dpf);
        LIZJ("is_from_ad", this.LJJI, c0dpf);
        LIZJ("sub_product_id", this.LJJJZ, c0dpf);
        LIZJ("anchor_type", this.LJJLI, c0dpf);
        LIZJ("anchor_suffix_info", this.LJJLIIIJL, c0dpf);
        LIZJ("func_text", this.LJJLIIIJLJLI, c0dpf);
        Map<String, String> map2 = this.LJJJJLI;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                String str3 = map2.get(str2);
                InterfaceC344160DUl.LIZ.getClass();
                LIZJ(str2, str3, C344140DUj.LIZIZ);
            }
        }
        String str4 = this.LJJJJI;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf2 = C344140DUj.LIZIZ;
        LIZJ("ecom_group_type", str4, c0dpf2);
        Integer num = this.LJIJJ;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 9) {
                LIZJ("comment_type", "3", c0dpf2);
            } else if (iIntValue < 12) {
                LIZJ("comment_type", "2", c0dpf2);
            } else {
                LIZJ("comment_type", ProfileManager.VERSION, c0dpf2);
            }
        }
        LIZJ("comment_id", this.LJIJI, c0dpf2);
        LIZJ("good_comment_percentage", this.LJIJ, c0dpf2);
        C0O4D.LIZ.getClass();
        LIZJ("video_flow_target", this.LJJJJIZL, c0dpf2);
        LIZJ("cart_product_cnt", this.LJJJJJ, c0dpf2);
        LIZJ("product_title_type", this.LJJJJJL, c0dpf2);
        LIZJ("is_price_show", this.LJJJJL, c0dpf2);
        LIZJ("ecom_json_str", this.LJIILIIL, c0dpf2);
        LIZJ("ecom_pitaya_json_str", this.LJIILJJIL, c0dpf2);
        LIZJ("video_action_type", this.LJJJJZI, c0dpf2);
        if (C1027390cjW.LIZ(this.LJJJLIIL)) {
            LIZJ("draw_order_search", this.LJJJLIIL, c0dpf2);
        }
        LIZJ("is_enter_inflow_for_pitaya", this.LJJJLL, c0dpf2);
        String str5 = this.LJJIIZI;
        if (str5 != null) {
            LIZJ("ecom_tuwen_type", str5, c0dpf2);
            LIZJ("ecom_tuwen_post_type", this.LJJIJ, c0dpf2);
            LIZJ("ecom_tuwen_guide_info", this.LJJIJIIJI, c0dpf2);
        }
        Map<String, ? extends Object> map3 = this.LJJL;
        if (map3 != null) {
            for (Map.Entry<String, ? extends Object> entry2 : map3.entrySet()) {
                LIZIZ(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        String str6 = this.LJJLIIIJ;
        if (str6 != null) {
            PhotosService.LIZIZ.LJJLIIIJJIZ(str6, new ProductEntranceShowEvent$buildParams$7$1(this));
        }
        String str7 = this.LJJLIIIIJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf3 = C344140DUj.LIZIZ;
        LIZJ("price_info", str7, c0dpf3);
        LIZJ("standard_track_param", this.LJJLIIIJILLIZJL, c0dpf3);
        LIZJ("standard_product_marketing_param", this.LJJLIIIJJI, c0dpf3);
        LIZJ("shop_anchor_libra_tag", this.LJJLIIIJLLLLLLLZ, c0dpf3);
        LIZJ("shop_anchor_upload_from", this.LJJLIIJ, c0dpf3);
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LIZIZ("user_id", this.LJJLIIIJJIZ);
        }
    }

    public /* synthetic */ ProductEntranceShowEvent(int i) {
        this("product_entrance_show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductEntranceShowEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
