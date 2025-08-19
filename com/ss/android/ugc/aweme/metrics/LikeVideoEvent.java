package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C03CW;
import X.C1027220cjF;
import X.C1066960dlL;
import X.C1083780eCT;
import X.C1093450eS4;
import X.C1093580eSH;
import X.C10W6;
import X.C1322560kPb;
import X.C142S;
import X.C1690690tzM;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C19PS;
import X.C20191713sm;
import X.C21629519e6;
import X.C21629919eA;
import X.C2378609Dp;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class LikeVideoEvent extends CommonMetricsEvent<LikeVideoEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public int LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public final int LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public boolean LJJLIL;
    public int LJJLJ;
    public String LJJLJLI;
    public int LJJLL;
    public long LJJZ;
    public final String LJJZZI;
    public String LJJZZIII;
    public int LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public int LJLIL;
    public int LJLILLLLZI;
    public long LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public String LJLJJLL;
    public int LJLJL;
    public HashMap<String, String> LJLJLJ;

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    public LikeVideoEvent() {
        super("like");
        this.LJJLIIIJJI = 1;
        this.LJJLIIIJLLLLLLLZ = -1;
        this.LJJZZI = "0";
        this.LJLIL = -1;
        this.LJLJI = -1L;
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_like");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        HashMap map;
        LJII();
        String str2 = this.LJJJJZI;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str2, c1992407kV);
        LJ("author_id", this.LJJJLIIL, c1992407kV);
        LIZLLL("pinch_zoom", String.valueOf(this.LJLILLLLZI));
        LJ("request_id", this.LJJJLL, c1992407kV);
        String str3 = this.LJJL;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("previous_page", str3, c8398039t);
        LJ("previous_page_position", this.LJJLI, c8398039t);
        LJ("duration", String.valueOf(this.LJJZ), c8398039t);
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJJLL);
        }
        TextUtils.equals(this.LIZ, "like_cancel");
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJJZI)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIIJ)) {
            LJ("impr_type", this.LJJLIIIIJ, c8398039t);
        }
        if ("like".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LJJLJ));
            AdAppendLogUtils.LJIIIIZZ().LJI(this.LJJIIZ, this);
        }
        LIZLLL("double_click_interval", String.valueOf(this.LJLJI));
        String str4 = "0";
        if (!this.LJJLIL) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("is_text_empty", str);
        if (C16EO.LJJIZ(this.LIZJ)) {
            if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
                LJ("enter_method", this.LJJLIIIJ, c8398039t);
            }
            if (!TextUtils.isEmpty(this.LJJLIIIJILLIZJL)) {
                LJ("content_type", this.LJJLIIIJILLIZJL, c8398039t);
            }
            LJ("enter_fullscreen", String.valueOf(this.LJJLIIIJJI), c8398039t);
            LIZLLL("notice_type", C142S.LIZ);
            LIZLLL("show_cnt", String.valueOf(C142S.LIZJ));
            LIZLLL("yellow_dot_logid", C142S.LJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LJ("is_reposted", ProfileManager.VERSION, c8398039t);
            LJ("repost_from_group_id", this.LJJLIIIJJIZ, c8398039t);
            LJ("repost_from_user_id", this.LJJLIIIJL, c8398039t);
        }
        Aweme aweme = this.LJJIIZ;
        if (aweme != null && !TextUtils.isEmpty(aweme.diggBtnType)) {
            LIZLLL("digg_btn_type", this.LJJIIZ.diggBtnType);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("enter_method", this.LJJLIIIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("compilation_id", this.LJJLIIIJLJLI, c8398039t);
        }
        if (this.LJJLIIIJLLLLLLLZ != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJLIIIJLLLLLLLZ);
            sb.append("");
            LJ("is_logged_in", StringBuilderCache.release(sb), c8398039t);
        }
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            LIZLLL("creation_id", this.LJIIIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLJLI)) {
            LIZLLL("follow_status", this.LJJLJLI);
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LIZLLL("from_group_id", this.LJJZZIII);
        }
        appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJI(this.LJJIIZ));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJJLL);
        sb2.append("");
        LIZLLL("relation_tag", StringBuilderCache.release(sb2));
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            LIZLLL("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (C19PS.LIZIZ(this.LJJIIZ)) {
            LIZLLL("is_fresh", ProfileManager.VERSION);
        }
        C2378609Dp.LIZIZ(this, this.LJJIIZ);
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && aweme2.seriesPaidInfo != null) {
            LIZLLL("payment_status", String.valueOf(aweme2.getSeriesPaidStatus()));
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJL));
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.getRelationLabel() != null && this.LJJIIZ.getRelationLabel().getType() == 102) {
            LIZLLL("account_type", "at");
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        if (iAdAppendLogServiceLJIIIIZZ != null) {
            iAdAppendLogServiceLJIIIIZZ.LIZJ(this.LJJIIZ, this);
        }
        if (!TextUtils.isEmpty(this.LJLI)) {
            LIZLLL("is_trailer_prop", this.LJLI);
        }
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LIZLLL("trailer_prop_status", this.LJLIIIL);
        }
        String str5 = this.LJLIIL;
        if (str5 != null) {
            LIZLLL("is_publish_at_video", str5);
        }
        int i = this.LJLIL;
        if (i > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LJJJJZ) && TextUtils.equals(this.LIZJ, "homepage_fresh")) {
            LIZLLL("is_insert", this.LJJJJZ);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        LIZLLL("background_mode_on", this.LJJZZI);
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.isAppBackground()) {
            str4 = ProfileManager.VERSION;
        }
        LIZLLL("is_background_mode", str4);
        C21629919eA.LIZ(appMonitor.getCurrentActivity(), this);
        if (this.LJJIIZ != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIIZ.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIIZ.boostHistoryId);
        }
        Aweme aweme4 = this.LJJIIZ;
        if (aweme4 != null && aweme4.chanFeedVideo != null && TextUtils.equals(this.LIZJ, "homepage_mediumvideo")) {
            String str6 = this.LJJIIZ.chanFeedVideo.yummeBoostId;
            if (!TextUtils.isEmpty(str6)) {
                LIZLLL("boost_task_id", str6);
            }
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("pre_enter_from", null);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("pre_enter_method", null);
        }
        if (C20191713sm.LIZJ()) {
            LIZLLL("previous_enter_from", C20191713sm.LIZ);
            LIZLLL("previous_enter_method", MobEventParamsKey.EnterMethod.getValue());
            LIZLLL("from_group_id", C20191713sm.LIZJ);
        }
        if (C21629519e6.LJJJIL(this.LJJIIZ) && TextUtils.equals(this.LIZJ, "general_search")) {
            LIZLLL("token_type", null);
        }
        LIZ(new C03CW(this.LJJIIZ, this.LIZJ));
        LIZ(new C1083780eCT(this.LJJIIZ, this.LIZJ));
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("sort_method", this.LJJLIIJ);
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        if (C1093450eS4.LIZIZ(this.LIZJ)) {
            LIZLLL("is_auto_slide_on", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LIZLLL("friends_ecom_tag", this.LJLJJI);
        }
        if (!TextUtils.isEmpty(this.LJLJJLL)) {
            LIZLLL("shop_id", this.LJLJJLL);
        }
        if (!TextUtils.isEmpty(this.LJLJJL)) {
            LIZLLL("tag_video_type", this.LJLJJL);
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LIZLLL("page_name", this.LJJJZ);
        }
        Aweme aweme5 = this.LJJIIZ;
        if (aweme5 != null && aweme5.getAnchorInfo() != null && this.LJJIIZ.getAnchorType() == 11002 && this.LJJIIZ.getAnchorInfo().getLogExtra() != null) {
            try {
                map = (HashMap) GsonUtil.fromJson(this.LJJIIZ.getAnchorInfo().getLogExtra(), HashMap.class);
            } catch (JsonSyntaxException | ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.lik3", "bup", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = new HashMap();
            }
            for (Map.Entry entry : map.entrySet()) {
                LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        HashMap<String, String> map2 = this.LJLJLJ;
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, String> entry2 : this.LJLJLJ.entrySet()) {
                LIZLLL(entry2.getKey(), entry2.getValue());
            }
        }
        if (this.LJLJL == 1) {
            LIZLLL("is_note", ProfileManager.VERSION);
        }
    }

    public LikeVideoEvent(String str) {
        super(str);
        this.LJJLIIIJJI = 1;
        this.LJJLIIIJLLLLLLLZ = -1;
        this.LJJZZI = "0";
        this.LJLIL = -1;
        this.LJLJI = -1L;
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_like");
        this.LJII = true;
    }

    public final void LJJJJIZL(Aweme aweme) {
        String strLJJIIZ;
        int followStatus;
        String str;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJL = aweme.getAwemeType();
            this.LJJJJZI = aweme.getAid();
            this.LJJJLIIL = AbstractC20793016Ib.LJIILL(aweme);
            if (TextUtils.isEmpty(C16EO.LJJIIZ(this.LJJJLZIJ, aweme))) {
                strLJJIIZ = aweme.getRequestId();
            } else {
                strLJJIIZ = C16EO.LJJIIZ(this.LJJJLZIJ, aweme);
            }
            this.LJJJLL = strLJJIIZ;
            this.LJJLIIIIJ = C16EO.LJIIJ(aweme);
            this.LJJLIIIJILLIZJL = C16EO.LJIIIIZZ(aweme);
            this.LJJLIIIJJIZ = aweme.getRepostFromGroupId();
            this.LJJLIIIJL = aweme.getRepostFromUserId();
            if (aweme.getMixInfo() != null) {
                this.LJJLIIIJLJLI = aweme.getMixInfo().mixId;
            }
            C10W6.LJIIL(aweme);
            C16EO.LJIIL(aweme);
            C16EO.LJIIJJI(aweme);
            String str2 = "";
            this.LJJLJLI = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAuthor() == null) {
                followStatus = -2;
            } else {
                followStatus = aweme.getAuthor().getFollowStatus();
            }
            this.LJJLL = followStatus;
            this.LJJII = aweme.getFolderId();
            if (aweme.getEcomFriendBoughtLabel() != null) {
                str2 = aweme.getEcomFriendBoughtLabel().labelText;
            }
            this.LJLJJI = str2;
            this.LJLJJL = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
            this.LJLJJLL = C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str = "fast_video";
                } else {
                    str = "fast_photo";
                }
                this.LJJIII = str;
            }
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, this);
            if (C1322560kPb.LIZIZ(aweme)) {
                LIZLLL("preferences_content", String.valueOf(C1322560kPb.LIZ(aweme)));
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                LIZLLL("log_extra", awemeRawAdLIZIZ.getLogExtra());
                LIZLLL("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            }
            aweme.isFamiliar();
            this.LJLJL = aweme.publishWay;
        }
    }
}
