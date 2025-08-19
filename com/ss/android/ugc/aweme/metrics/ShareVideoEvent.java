package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C03CW;
import X.C1027220cjF;
import X.C1066960dlL;
import X.C1082850eAy;
import X.C1093580eSH;
import X.C10W6;
import X.C1146530fpg;
import X.C1699130uCy;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C19PS;
import X.C1AI0;
import X.C1ISK;
import X.C8398039t;
import X.InterfaceC1067380dm1;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class ShareVideoEvent extends CommonMetricsEvent<ShareVideoEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public int LJJL;
    public Aweme LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public boolean LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public boolean LJJLIIJ;
    public int LJJLIL;
    public String LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    public ShareVideoEvent() {
        super("share_video");
        this.LJJJLL = "normal_share";
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ(UGCMonitor.TYPE_VIDEO);
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        String str2;
        for (Map.Entry<String, String> entry : C1027220cjF.LIZIZ().getCommerceEventParams(this.LJJLI).entrySet()) {
            LIZLLL(entry.getKey(), entry.getValue());
        }
        LJII();
        String str3 = this.LJJJJZ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str3, c1992407kV);
        LJ("author_id", this.LJJJJZI, c1992407kV);
        String str4 = this.LJJJLIIL;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("platform", str4, c8398039t);
        LJ("content_type", this.LJJJLZIJ, c8398039t);
        LJ("share_mode", this.LJJJZ, c8398039t);
        LJ("reflow_flag", String.valueOf(0), c8398039t);
        LJ("enter_method", this.LJJJLL, c8398039t);
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(C16EO.LJJIJ(this.LJJLI));
        }
        if (this.LJJL != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJL);
            sb.append("");
            LJ("is_long_item", StringBuilderCache.release(sb), c8398039t);
        }
        Aweme aweme = this.LJJLI;
        if (aweme != null && aweme.getStatus() != null) {
            LIZLLL("is_video_close_friend_visible", String.valueOf(C1ISK.LIZIZ.LJIIIIZZ(this.LJJLI) ? 1 : 0));
        }
        LIZLLL("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(this.LJJLI));
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
        Aweme aweme2 = this.LJJLI;
        c1093580eSH.LJFF().LIZJ();
        appendExtraParams(interfaceC1067380dm1LJFF.LJ(aweme2, "list"));
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJJZ)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        } else {
            LJ("previous_page", this.LJJLIIIIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, c8398039t);
        }
        LJ("sector", null, c8398039t);
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("impr_type", this.LJJLIIIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJJLIIIJILLIZJL);
            sb2.append("");
            LJ("is_reposted", StringBuilderCache.release(sb2), c8398039t);
            LJ("repost_from_group_id", this.LJJLIIIJJI, c8398039t);
            LJ("repost_from_user_id", this.LJJLIIIJJIZ, c8398039t);
        }
        String str5 = "0";
        if (!this.LJJLIIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("is_horizontal_screen", str);
        LJ("request_id", C16EO.LJJIJ(this.LJJLI), c1992407kV);
        LIZLLL("pinch_zoom", String.valueOf(0));
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            if (this.LJJLIIIJL) {
                str2 = "follow";
            } else {
                str2 = "unfollow";
            }
            LIZLLL("relation_type", str2);
            LIZLLL("video_type", this.LJJLIIIJLJLI);
            LIZLLL("rec_uid", this.LJJLIIIJLLLLLLLZ);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            LIZLLL("creation_id", this.LJIIIZ);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("share_form", null);
        }
        if ("share_video".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LJJLIL));
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (C19PS.LIZIZ(this.LJJIIZ)) {
            LIZLLL("is_fresh", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        if (this.LJJLI.isEcomVideo().booleanValue()) {
            str5 = ProfileManager.VERSION;
        }
        LIZLLL("is_ecom_video", str5);
        LIZLLL("ecom_json_str", this.LJJLI.getEcomJsonStr());
        LIZLLL("ecom_pitaya_json_str", AwemeRawAdExtensions.LIZ(this.LJJLI));
        Aweme aweme3 = this.LJJLI;
        if (aweme3 != null && aweme3.getPromotion() != null) {
            appendExtraParams(this.LJJLI.getPromotion().getPriceTrackerParam());
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("circle_name", null);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("sub_page", null);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("pre_enter_from", null);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("pre_enter_method", null);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("is_self_publish", null);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("is_mask", null);
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LIZLLL("friends_ecom_tag", this.LJJZZIII);
            if (!TextUtils.isEmpty(this.LJL)) {
                LIZLLL("shop_id", this.LJL);
            }
            if (!TextUtils.isEmpty(this.LJLI)) {
                LIZLLL("tag_video_type", this.LJLI);
            }
        }
        if (!C1146530fpg.LIZIZ(this.LIZJ) && TextUtils.equals(this.LIZJ, "homepage_learn")) {
            C1AI0 c1ai0 = C1AI0.LIZIZ;
            if (!C1146530fpg.LIZIZ(c1ai0.getRouteParams().b)) {
                LIZLLL("previous_enter_from", c1ai0.getRouteParams().b);
            }
            if (!C1146530fpg.LIZIZ(c1ai0.getRouteParams().c)) {
                LIZLLL("previous_enter_method", c1ai0.getRouteParams().c);
            }
            if (!C1146530fpg.LIZIZ(c1ai0.getRouteParams().d)) {
                LIZLLL("from_group_id", c1ai0.getRouteParams().d);
            }
        }
        LIZ(new C03CW(this.LJJIIZ, this.LIZJ));
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(this.LJJLI, this);
        AdAppendLogUtils.LJIIIIZZ().LIZJ(this.LJJLI, this);
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJLI));
        LIZLLL("tab", this.LJJLJLI);
        LIZLLL("genre", this.LJJLJ);
        LIZLLL("detail_rank", this.LJJLL);
        LIZLLL("rank_code", this.LJJZ);
        LIZLLL("list_cnt", SimplePoiInfoStruct.convertTrackerIndex(this.LJJZZI));
        if (C1699130uCy.LJIIJJI(this.LJJLI)) {
            LIZLLL("playlist_id", this.LJJLI.getMixId());
        }
        LJIIIIZZ();
        Aweme aweme4 = this.LJJLI;
        if (aweme4 != null) {
            LIZLLL("category_da", String.valueOf(aweme4.categoryDa));
        }
        C1082850eAy.LIZ(this.LJIILIIL);
    }

    public final void LJJJJIZL(Aweme aweme) {
        String str;
        String str2;
        String str3;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJLI = aweme;
            this.LJJJJZ = aweme.getAid();
            this.LJJJJZI = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJJLZIJ = C16EO.LJIIIIZZ(aweme);
            this.LJJLIIIJ = C16EO.LJIIJ(aweme);
            this.LJJLIIIJILLIZJL = aweme.isForwardAweme() ? 1 : 0;
            this.LJJLIIIJJI = aweme.getRepostFromGroupId();
            this.LJJLIIIJJIZ = aweme.getRepostFromUserId();
            this.LJJLIIIJL = C10W6.LJIIL(aweme);
            this.LJJLIIIJLJLI = C16EO.LJIIL(aweme);
            this.LJJLIIIJLLLLLLLZ = C16EO.LJIIJJI(aweme);
            this.LJJII = aweme.getFolderId();
            this.LJJLIL = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (aweme.getEcomFriendBoughtLabel() == null) {
                str = "";
            } else {
                str = aweme.getEcomFriendBoughtLabel().labelText;
            }
            this.LJJZZIII = str;
            this.LJL = C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
            this.LJLI = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str3 = "fast_video";
                } else {
                    str3 = "fast_photo";
                }
                this.LJJIII = str3;
            }
            if (aweme.isAd()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            LIZLLL("is_ad", str2);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                LIZLLL("log_extra", awemeRawAdLIZIZ.getLogExtra());
                LIZLLL("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            }
            SimplePoiInfoStruct simplePoiInfoStruct = aweme.getSimplePoiInfoStruct();
            if (simplePoiInfoStruct != null) {
                this.LJJLJ = simplePoiInfoStruct.getGenre();
                this.LJJLJLI = simplePoiInfoStruct.getTab();
                this.LJJLL = simplePoiInfoStruct.getDetailRank();
                this.LJJZ = simplePoiInfoStruct.getRankCode();
                this.LJJZZI = simplePoiInfoStruct.getIndex();
            }
        }
    }
}
