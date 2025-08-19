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

/* loaded from: classes18.dex */
public final class ProductEntranceClickEvent extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Integer LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public Integer LJIJI;
    public String LJIJJ;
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
    public String LJJJJLI;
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

    static {
        new Object() { // from class: X.0chY
        };
    }

    public ProductEntranceClickEvent() {
        super("product_entrance_click");
    }

    @Override // X.C0O4A
    public final void LJ() {
        String string;
        Map<String, String> map = this.LJJJLZIJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                LIZIZ(entry.getKey(), entry.getValue());
            }
        }
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("group_id", str, c0dpf);
        LIZJ("enter_from", this.LJIIIZ, c0dpf);
        LIZJ("previous_page", this.LJJ, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("room_id", null, c0dpf);
        LIZJ("commodity_id", this.LJI, c0dpf);
        Long l = this.LJII;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZJ("commodity_type", string, c0dpf);
        LIZJ("carrier_type", this.LJIIIIZZ, c0dpf);
        LIZJ("destination", null, c0dpf);
        LIZJ("draw_order", this.LJIIJJI, c0dpf);
        LIZJ("recommend_info", this.LJIIL, c0dpf);
        LIZJ("is_self", null, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJIILIIL, this.LJFF), c0dpf);
        LIZJ("enter_method", this.LJIIJ, c0dpf);
        LIZJ("search_id", C1028660clZ.LIZ(this.LJIIIZ), c0dpf);
        LIZJ("search_method", this.LJIILJJIL, c0dpf);
        LIZJ("ecom_entrance_form", this.LJIILL, c0dpf);
        LIZJ("product_id", this.LJIILLIIL, c0dpf);
        LIZJ("comment_number", this.LJIJJ, c0dpf);
        LIZJ("search_params", this.LJIJJLI, c0dpf);
        Integer num = this.LJIJI;
        String str2 = ProfileManager.VERSION;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 9) {
                LIZJ("comment_type", "3", c0dpf);
            } else if (iIntValue < 12) {
                LIZJ("comment_type", "2", c0dpf);
            } else {
                LIZJ("comment_type", ProfileManager.VERSION, c0dpf);
            }
        }
        LIZJ("comment_id", this.LJIJ, c0dpf);
        LIZJ("good_comment_percentage", this.LJIIZILJ, c0dpf);
        LIZJ("display_rank", this.LJIL, c0dpf);
        C0O4D.LIZ.getClass();
        if (C1027390cjW.LIZ(this.LJJI)) {
            LIZJ("cid", this.LJJI, c0dpf);
        }
        LIZJ("ad_type", this.LJJIFFI, c0dpf);
        LIZJ("product_detail", this.LJJII, c0dpf);
        LIZJ("product_title", this.LJJIIJ, c0dpf);
        String str3 = this.LJJII;
        if (str3 == null || str3.length() == 0) {
            str2 = "0";
        }
        LIZJ("product_detail_click", str2, c0dpf);
        LIZJ("ecom_icon", this.LJJIII, c0dpf);
        LIZJ("outflow_order", this.LJJIIZI, c0dpf);
        LIZJ("inflow_order", this.LJJIJ, c0dpf);
        LIZJ("tab_id", this.LJJIJIIJI, c0dpf);
        LIZJ("entrance_type", this.LJJIJIIJIL, c0dpf);
        LIZJ("click_order", this.LJJIJIL, c0dpf);
        LIZJ("request_id", this.LJJIJL, c0dpf);
        LIZJ("ecom_group_type", this.LJJIIJZLJL, c0dpf);
        LIZJ("video_flow_target", this.LJJIIZ, c0dpf);
        LIZJ("cart_product_cnt", this.LJJIJLIJ, c0dpf);
        LIZJ("product_title_type", this.LJJJIL, c0dpf);
        LIZJ("is_price_show", this.LJJJJI, c0dpf);
        LIZJ("is_picture_show", this.LJJJJIZL, c0dpf);
        LIZJ("page_name", this.LJJJJL, c0dpf);
        LIZJ("order", this.LJJJJLI, c0dpf);
        LIZJ("friends_ecom_tag", this.LJJJJLL, c0dpf);
        LIZJ("video_action_type", this.LJJJJJ, c0dpf);
        if (C1027390cjW.LIZ(this.LJJJJJL)) {
            LIZJ("draw_order_search", this.LJJJJJL, c0dpf);
        }
        LIZJ("ecom_json_str", this.LJJJ, c0dpf);
        LIZJ("ecom_pitaya_json_str", this.LJJJI, c0dpf);
        LIZJ("star_atlas_log_extra", this.LJJIL, c0dpf);
        LIZJ("is_from_ad", this.LJJIZ, c0dpf);
        String str4 = this.LJJJJZ;
        if (str4 != null) {
            LIZJ("ecom_tuwen_type", str4, c0dpf);
            LIZJ("ecom_tuwen_post_type", this.LJJJJZI, c0dpf);
            LIZJ("ecom_tuwen_click_area", this.LJJJLIIL, c0dpf);
            LIZJ("ecom_tuwen_click_frame", this.LJJJJ, c0dpf);
            LIZJ("ecom_tuwen_guide_info", this.LJJJLL, c0dpf);
        }
        LIZIZ("sub_product_id", this.LJJJZ);
        Map<String, ? extends Object> map2 = this.LJJL;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry2 : map2.entrySet()) {
                LIZIZ(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        String str5 = this.LJJLI;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf2 = C344140DUj.LIZIZ;
        LIZJ("anchor_type", str5, c0dpf2);
        String str6 = this.LJJLIIIIJ;
        if (str6 != null) {
            PhotosService.LIZIZ.LJJLIIIJJIZ(str6, new ProductEntranceClickEvent$buildParams$6$1(this));
        }
        LIZJ("price_info", this.LJJLIIIJ, c0dpf2);
        LIZJ("delivery_info", this.LJJLIIIJILLIZJL, c0dpf2);
        LIZJ("standard_track_param", this.LJJLIIIJJI, c0dpf2);
        LIZJ("standard_product_marketing_param", this.LJJLIIIJJIZ, c0dpf2);
        LIZJ("anchor_suffix_info", this.LJJLIIIJLJLI, c0dpf2);
        LIZJ("func_text", this.LJJLIIIJLLLLLLLZ, c0dpf2);
        LIZJ("click_area", this.LJJLIIJ, c0dpf2);
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LIZIZ("user_id", this.LJJLIIIJL);
        }
    }
}
