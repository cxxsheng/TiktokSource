package com.ss.android.ugc.aweme.life_service.im;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public final class PoiImConfig {

    @SerializedName("pigeon_config")
    public PigeonConfig LIZ = new PigeonConfig();

    @SerializedName("android_config")
    public AndroidConfig LIZIZ = new AndroidConfig();

    @SerializedName("im_goods_list_lynx_url")
    public String LIZJ = "aweme://lynxview/?should_full_screen=1&channel=lynx_governance_im_douyin&bundle=pages%2FproductList%2Ftemplate.js&dynamic=3&surl={geckoCDNBaseURL}%2Fisim%2Fdouyin%2Flynx%2Flynx_governance_im_douyin%2Fpages%2FproductList%2Ftemplate.js&kolMatch=1&shop_id={shop_id}&con_group_id={con_group_id}&conversationId={conversationId}&kolMatch=1";

    @SerializedName("im_order_list_lynx_url")
    public String LIZLLL = "aweme://lynxview/?should_full_screen=1&channel=lynx_governance_im_douyin&bundle=pages%2ForderList%2Ftemplate.js&dynamic=3&surl={geckoCDNBaseURL}%2Fisim%2Fdouyin%2Flynx%2Flynx_governance_im_douyin%2Fpages%2ForderList%2Ftemplate.js&shop_id={shop_id}&con_group_id={con_group_id}&conversationId={conversationId}";

    @SerializedName("im_report_url")
    public String LJ = "https://life.douyin.com/h5/governance/im_report_reason?hide_status_bar=0&hide_nav_bar=1&status_bar_style_type=0&status_bar_color=ffffff&loading_bgcolor=ffffff&should_full_screen=1&status_font_dark=1&trans_status_bar=1&ReportType=1&ShopID={ShopID}&PigeonID={PigeonID}&PigeonUserID={PigeonUserID}&ConversationID={ConversationID}";

    @SerializedName("im_group_goods_list_url")
    public String LJFF = "aweme://lynxview/?channel=lynx_governance_im_douyin&bundle=pages/productList/template.js&dynamic=2&surl={geckoCDNBaseURL}%2Fisim%2Fdouyin%2Flynx%2Flynx_governance_im_douyin%2Fpages%2FproductList%2Ftemplate.js&should_full_screen=1&conversationId={conversationId}&imType={imType}&chatType={chatType}&lifeAccountId={lifeAccountId}&kolMatch=2";

    @SerializedName("bullet_config")
    public DynamicSettingsConfig LJI;

    @SerializedName("support_poi_appid")
    public List<Integer> LJII;

    @SerializedName("platform_conversation_urls")
    public Map<String, String> LJIIIIZZ;

    @SerializedName("merchant_auth_config")
    public MerchantAuthConfig LJIIIZ;

    public final String getImGoodsListLynxUrl() {
        return this.LIZJ;
    }

    public final String getImGroupGoodsListUrl() {
        return this.LJFF;
    }

    public final String getImOrderListLynxUrl() {
        return this.LIZLLL;
    }

    public final String getImReportUrl() {
        return this.LJ;
    }

    public final PigeonConfig getPigeonConfig() {
        return this.LIZ;
    }

    public final AndroidConfig getAndroidConfigOrDefault() {
        AndroidConfig androidConfig = this.LIZIZ;
        if (androidConfig == null) {
            return new AndroidConfig();
        }
        return androidConfig;
    }

    public final PigeonConfig getPigeonConfigOrDefault() {
        PigeonConfig pigeonConfig = this.LIZ;
        if (pigeonConfig == null) {
            return new PigeonConfig();
        }
        return pigeonConfig;
    }
}
