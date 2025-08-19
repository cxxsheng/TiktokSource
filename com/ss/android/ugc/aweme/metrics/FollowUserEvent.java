package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C1066960dlL;
import X.C16EO;
import X.C19258610Fx;
import X.C1992407kV;
import X.C1992607kX;
import X.C1AI0;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C21629919eA;
import X.C2253641D2p;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS327S0100000_38;
import Y.AObjectS753S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class FollowUserEvent extends CommonMetricsEvent<FollowUserEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public boolean LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public final int LJJZZIII;
    public int LJL;
    public int LJLI;
    public final String LJLIIIL;
    public int LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public String LJLJJLL;
    public String LJLJL;
    public int LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public String LJLLI;
    public String LJLLILLLL;
    public String LJLLJ;
    public int LJLLL;
    public int LJLLLL;
    public int LJLLLLLL;
    public String LJLZ;
    public int LJZ;
    public String LJZI;
    public String LJZL;
    public String LL;
    public String LLD;
    public int LLF;
    public boolean LLFF;
    public int LLFFF;
    public String LLFII;
    public String LLFZ;
    public String LLI;
    public String LLIFFJFJJ;
    public int LLII;
    public String LLIIII;
    public Integer LLIIIILZ;

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    public FollowUserEvent() {
        super("follow");
        this.LJJZZIII = -1;
        this.LJL = -1;
        this.LJLI = -1;
        this.LJLIIIL = "";
        this.LJLIIL = -1;
        this.LJLIL = "";
        this.LJLILLLLZI = "";
        this.LJLJI = "";
        this.LJLJJI = "";
        this.LJLJL = "";
        this.LJLJLLL = "";
        this.LJLLLL = -1;
        this.LJLLLLLL = -1;
        this.LJZL = "";
        this.LLFII = "";
        this.LLII = -1;
        this.LJFF = PoiMobParamsService.LIZJ().LIZ("video_follow");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        HashMap map;
        LJII();
        String str = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("scene_id", str, c8398039t);
        LJ("previous_page", this.LJJJJZI, c8398039t);
        LJ("home_enter_page", this.LJJJJZI, c8398039t);
        LJ("previous_page_position", this.LJJJLIIL, c8398039t);
        LJ("enter_method", this.LJJLI, c8398039t);
        String str2 = this.LJJJLL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("to_user_id", str2, c1992407kV);
        LJ("author_id", this.LLFII, c1992407kV);
        LJ("follow_type", this.LJJZ, c8398039t);
        LJ("page_status", this.LJJLIIIIJ, c8398039t);
        LJ("request_id", this.LJJJLZIJ, c1992407kV);
        LJ("enter_type", this.LJJL, c8398039t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJLIIIJILLIZJL);
        sb.append("");
        LIZLLL("is_reposted", StringBuilderCache.release(sb));
        LIZLLL("repost_from_group_id", this.LJJLIIIJJI);
        LIZLLL("repost_from_user_id", this.LJJLIIIJJIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJZ);
        sb2.append("");
        LIZLLL("is_head_button", StringBuilderCache.release(sb2));
        LIZLLL("is_friend_watching", C2253641D2p.LIZIZ.LJJZ(this.LJJIIZ));
        if ("follow".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LJLLL));
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LJ("enter_from_request", this.LJJJZ, c1992407kV);
        }
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LIZLLL("homepage_user_id", this.LJLIIIL);
        }
        int i = this.LJLIIL;
        if (i > -1) {
            LIZLLL("impr_order", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LJLIL)) {
            LIZLLL("rec_reason", this.LJLIL);
        }
        if (!TextUtils.isEmpty(this.LJLILLLLZI)) {
            LIZLLL("log_pb", this.LJLILLLLZI);
        }
        if (!TextUtils.isEmpty(this.LJLJLLL)) {
            LIZLLL("from_page", this.LJLJLLL);
        }
        if (C16EO.LJJJJIZL(this.LIZJ) || "homepage_hot".equals(this.LJJJJZI) || "potential_friends".equals(this.LJJJJZI) || "homepage_familiar".equals(this.LJJJJZI) || "landscape_mode".equals(this.LJJJJZI) || "homepage_long_video".equals(this.LJJJJZI) || "long_video_detail_page".equals(this.LJJJJZI)) {
            LIZJ(this.LJJJLZIJ);
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        if (iAdAppendLogServiceLJIIIIZZ != null) {
            iAdAppendLogServiceLJIIIIZZ.LIZJ(this.LJJIIZ, this);
        }
        TextUtils.equals(this.LIZ, "follow_cancel");
        if (C1992607kX.LIZIZ().LIZJ(this.LJJIIJZLJL)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLZ)) {
            LJ("account_type", this.LJLZ, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LJ("rule_id", this.LJJLIIIJL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("impr_type", this.LJJLIIIJLJLI, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LJ("compilation_id", this.LJJLIIIJLLLLLLLZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LLIIII)) {
            LIZLLL("second_previous_page", this.LLIIII);
        }
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("card_type", this.LJJLJ, c8398039t);
        }
        String str3 = "0";
        if (this.LJJLJLI) {
            LIZLLL("is_gold_coins_show", ProfileManager.VERSION);
        } else {
            LIZLLL("is_gold_coins_show", "0");
        }
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            LIZLLL("video_type", this.LJJLIL);
            LIZLLL("history_or_rec", String.valueOf(C16EO.LJJIJLIJ(this.LJJIIZ)));
        }
        if (!TextUtils.isEmpty(this.LJJLL)) {
            LIZLLL("rec_user_type", this.LJJLL);
        }
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("search_keyword", this.LJJLIIJ);
        }
        if (TextUtils.equals(this.LIZJ, "others_homepage") && !TextUtils.isEmpty(this.LJJI)) {
            LJ("rec_type", this.LJJI, c8398039t);
        }
        int i2 = this.LJJZZIII;
        if (i2 != -1) {
            LIZLLL("is_child_mode", String.valueOf(i2));
        }
        int i3 = this.LJL;
        if (i3 != -1) {
            LIZLLL("relation_with_owner", String.valueOf(i3));
        }
        int i4 = this.LJLI;
        if (i4 > -1) {
            LIZLLL("followee_fans_num", String.valueOf(i4));
        } else if (i4 == -2) {
            LIZLLL("followee_fans_num", "");
        }
        Aweme aweme = this.LJJIIZ;
        if (aweme != null) {
            LIZLLL("is_note", AwemeUtilKt.LJFF(aweme));
        }
        if (this.LJLJLJ == 63) {
            LIZLLL("is_live_record", ProfileManager.VERSION);
        }
        if (this.LJLJLJ == 64) {
            LIZLLL("is_watched_record", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJLJL)) {
            LIZLLL("from_group_id", this.LJLJL);
        }
        if (!TextUtils.isEmpty(this.LLFZ)) {
            LIZLLL("follow_time", this.LLFZ);
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        if (!TextUtils.isEmpty(this.LJJZZI)) {
            LIZLLL("extra_ad_type", this.LJJZZI);
        }
        if (!TextUtils.isEmpty(this.LJJIL)) {
            LIZLLL("search_id", this.LJJIL);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI)) {
            LIZLLL("search_result_id", this.LJJIIZI);
        }
        if (!TextUtils.isEmpty(this.LJLL)) {
            LIZLLL("circle_name", this.LJLL);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LIZLLL("task_id", this.LJJLIIIJ);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJLJLJ));
        if (!TextUtils.isEmpty(this.LJLJJL)) {
            LIZLLL("is_trailer_prop", this.LJLJJL);
        }
        if (!TextUtils.isEmpty(this.LJLJJLL)) {
            LIZLLL("trailer_prop_status", this.LJLJJLL);
        }
        int i5 = this.LJLLLL;
        if (i5 > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i5));
        }
        if (!TextUtils.isEmpty(this.LJLLILLLL)) {
            LIZLLL("follow_group_type", this.LJLLILLLL);
        }
        if (!TextUtils.isEmpty(this.LJLLJ)) {
            LIZLLL("follow_group_name", this.LJLLJ);
        }
        AwemePaasTargetUtilsKt.call(new AObjectS327S0100000_38(this, 10));
        if (!TextUtils.isEmpty(this.LJLLI)) {
            LIZLLL("city_code", this.LJLLI);
        }
        int i6 = this.LJLLLLLL;
        if (i6 != -1) {
            LIZLLL("relation_tag", String.valueOf(i6));
        }
        if (!TextUtils.isEmpty(this.LJLJI)) {
            LIZLLL("group_type", this.LJLJI);
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LIZLLL("chat_type", this.LJLJJI);
        }
        C21629919eA.LIZ(AppMonitor.INSTANCE.getCurrentActivity(), this);
        if (this.LJJIIZ != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIIZ.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIIZ.boostHistoryId);
        }
        if (C21629519e6.LJJJIL(this.LJJIIZ)) {
            appendExtraParams(PhotosService.LIZIZ.LIZLLL(this.LJJIIZ));
            appendExtraParams(FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJFF(this.LJJIIZ));
        }
        if (!TextUtils.isEmpty(this.LJZI)) {
            LIZLLL("account_type", this.LJZI);
        }
        if (!TextUtils.isEmpty(this.LJZL)) {
            LIZLLL("is_familiar", this.LJZL);
        }
        if (!TextUtils.isEmpty(this.LL)) {
            LIZLLL("message_fans_from", this.LL);
        }
        if (!TextUtils.isEmpty(this.LLD)) {
            LIZLLL("message_fans_from_pre", this.LLD);
        }
        if (this.LLFF) {
            LIZLLL("is_fans_from_contact", ProfileManager.VERSION);
        }
        LIZLLL("is_follow_card", String.valueOf(this.LLF));
        int i7 = this.LLFFF;
        if (i7 != 0) {
            LIZLLL("single_follow_card", String.valueOf(i7));
        }
        if (CommonFeedServiceImpl.LJJJ().LJJIJ(this.LJJIIZ)) {
            LIZLLL("preferences_content", String.valueOf(CommonFeedServiceImpl.LJJJ().LJJIZ(this.LJJIIZ)));
        }
        if (TextUtils.equals(this.LIZJ, "homepage_learn")) {
            C19258610Fx routeParams = C1AI0.LIZIZ.getRouteParams();
            String str4 = routeParams.b;
            if (str4 != null) {
                LIZLLL("previous_enter_from", str4);
            }
            String str5 = routeParams.c;
            if (str5 != null) {
                LIZLLL("previous_enter_method", str5);
            }
            String str6 = routeParams.d;
            if (str6 != null) {
                LIZLLL("from_group_id", str6);
            }
        }
        if ("homepage_hot".equals(this.LIZJ) || "homepage_familiar".equals(this.LIZJ)) {
            if (IMProxy.get().getExperimentService().LJJLJLI(this.LJJIIZ, this.LIZJ)) {
                str3 = ProfileManager.VERSION;
            }
            LIZLLL("is_unread_share", str3);
        }
        SchoolService schoolService = SchoolService.INSTANCE;
        Aweme aweme2 = this.LJJIIZ;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = this.LIZJ;
        schoolService.LJ(aweme2, new C2025707ps(c2025607pr), new AObjectS753S0100000_44(this, 6));
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.getAnchorInfo() != null && this.LJJIIZ.getAnchorType() == 11002 && this.LJJIIZ.getAnchorInfo().getLogExtra() != null) {
            try {
                map = (HashMap) GsonUtil.fromJson(this.LJJIIZ.getAnchorInfo().getLogExtra(), HashMap.class);
            } catch (JsonSyntaxException | ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.fol24", "bup", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = new HashMap();
            }
            for (Map.Entry entry : map.entrySet()) {
                LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!TextUtils.isEmpty(this.LLI)) {
            LIZLLL("from_follow_for_traffic", this.LLI);
        }
        Integer num = this.LLIIIILZ;
        if (num != null) {
            LIZLLL("is_from_phone_num", String.valueOf(num));
        }
        int i8 = this.LLII;
        if (i8 > -1) {
            LIZLLL("is_friend", String.valueOf(i8));
        }
    }

    public FollowUserEvent(String str) {
        super(str);
        this.LJJZZIII = -1;
        this.LJL = -1;
        this.LJLI = -1;
        this.LJLIIIL = "";
        this.LJLIIL = -1;
        this.LJLIL = "";
        this.LJLILLLLZI = "";
        this.LJLJI = "";
        this.LJLJJI = "";
        this.LJLJL = "";
        this.LJLJLLL = "";
        this.LJLLLL = -1;
        this.LJLLLLLL = -1;
        this.LJZL = "";
        this.LLFII = "";
        this.LLII = -1;
        this.LJFF = PoiMobParamsService.LIZJ().LIZ("video_follow");
        this.LJII = true;
    }

    public final void LJJJJIZL(int i, Aweme aweme) {
        int followStatus;
        String str;
        String str2;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJIIJZLJL = aweme.getAid();
            this.LJJJLZIJ = AbstractC20793016Ib.LJIIZILJ(i, aweme);
            this.LJJJLL = aweme.getAuthorUid();
            this.LLFII = aweme.getAuthorUid();
            this.LJJLIIIJLJLI = C16EO.LJIIJ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJJLIIIJLLLLLLLZ = aweme.getMixInfo().mixId;
            }
            this.LJJLIL = C16EO.LJIIL(aweme);
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            this.LJJII = aweme.getFolderId();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str2 = "fast_video";
                } else {
                    str2 = "fast_photo";
                }
                this.LJJIII = str2;
            }
            if ((TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot")) && aweme.getNearbyCircleTip() != null && !TextUtils.isEmpty(aweme.getNearbyCircleTip().circleTitle)) {
                this.LJLL = aweme.getNearbyCircleTip().circleTitle;
            }
            this.LJLJLJ = aweme.getAwemeType();
            if (aweme.getAuthor() != null) {
                followStatus = aweme.getAuthor().getFollowStatus();
            } else {
                followStatus = -1;
            }
            this.LJLLLLLL = followStatus;
            if (aweme.isFamiliar()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            this.LJZL = str;
        }
    }
}
