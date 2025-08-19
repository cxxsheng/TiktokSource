package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C1056340dUD;
import X.C1066960dlL;
import X.C1093580eSH;
import X.C10W6;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C2025607pr;
import X.C2025707ps;
import X.C21629519e6;
import X.C21629919eA;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS333S0100000_44;
import Y.AObjectS753S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class EnterPersonalDetailEvent extends AbsDetailEnterEvent<EnterPersonalDetailEvent> {
    public Aweme LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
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
    public String LJJLIL;
    public String LJJLJ;
    public int LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public int LJJZZI;
    public boolean LJJZZIII;
    public String LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public int LJLIL;
    public String LJLILLLLZI;
    public int LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public int LJLJJLL;
    public String LJLJL;
    public String LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public boolean LJLLI;
    public boolean LJLLILLLL;
    public String LJLLJ;
    public String LJLLL;
    public String LJLLLL;
    public String LJLLLLLL;
    public String LJLZ;
    public String LJZ;
    public int LJZI;
    public final String LJZL;
    public int LL;
    public String LLD;
    public int LLF;
    public int LLFF;
    public int LLFFF;
    public boolean LLFII;
    public String LLFZ;
    public String LLI;
    public String LLIFFJFJJ;
    public String LLII;
    public String LLIIII;
    public String LLIIIILZ;
    public String LLIIIJ;
    public String LLIIIL;
    public String LLIIIZ;
    public String LLIIJI;
    public String LLIIJLIL;
    public String LLIIL;
    public String LLIILII;
    public int LLIILZL;
    public boolean LLIIZ;
    public boolean LLIL;
    public boolean LLILII;
    public boolean LLILIL;
    public String LLILL;
    public String LLILLIZIL;
    public String LLILLJJLI;
    public Boolean LLILLL;
    public int LLILZ;

    public EnterPersonalDetailEvent() {
        super("enter_personal_detail");
        this.LJLIL = -1;
        this.LJLJI = -1;
        this.LJZI = -1;
        this.LJZL = "";
        this.LL = -1;
        this.LLI = "";
        this.LLIFFJFJJ = "";
        this.LLII = "";
        this.LLIIII = "";
        this.LLIIIILZ = "";
        this.LLIIIJ = "";
        this.LLIIIL = "";
        this.LLIIIZ = "";
        this.LLIIJI = "";
        this.LLIIJLIL = "";
        this.LLIIL = "";
        this.LLILZ = -1;
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        LJII();
        if (TextUtils.equals(this.LIZJ, "unread_folder")) {
            LIZLLL("content_cnt", String.valueOf(this.LLF));
            LIZLLL("current_index", String.valueOf(this.LLFF));
            LIZLLL("from_index", String.valueOf(this.LLFFF));
            if (this.LLFII) {
                LJ("enter_play_method", "auto_play", InterfaceC1992507kW.LIZ);
            } else {
                LJ("enter_play_method", "manul_play", InterfaceC1992507kW.LIZ);
            }
        }
        String str8 = this.LJJJZ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str8, c1992407kV);
        LJ("author_id", this.LJJL, c1992407kV);
        LJ("to_user_id", this.LJJLI, c1992407kV);
        if (!TextUtils.isEmpty(this.LJLJLLL)) {
            LIZLLL("is_now", this.LJLJLLL);
        }
        LJ("request_id", this.LJJLIIIJILLIZJL, c1992407kV);
        appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJ(this.LJJJLZIJ, null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJLJLI);
        sb.append("");
        LIZLLL("is_reposted", StringBuilderCache.release(sb));
        LIZLLL("repost_from_group_id", this.LJJLL);
        LIZLLL("repost_from_user_id", this.LJJZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJJZZI);
        sb2.append("");
        LIZLLL("is_original_author_homepage", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJLJJLL);
        sb3.append("");
        LIZLLL("relation_tag", StringBuilderCache.release(sb3));
        String str9 = this.LJLJL;
        if (str9 != null) {
            LIZLLL("second_page", str9);
        }
        Aweme aweme = this.LJJIIZ;
        if (aweme != null && aweme.getStatus() != null) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LJJIJIL(this.LJJIIZ) && !privacyPermissionService.LIZ(this.LJJIIZ)) {
                i = 0;
            } else {
                i = 1;
            }
            LIZLLL("is_video_close_friend_visible", String.valueOf(i));
        }
        LIZLLL("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(this.LJJIIZ));
        String str10 = "0";
        if (!this.LJLLI) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("is_live_record", str);
        if (!this.LJLLILLLL) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        LIZLLL("is_watched_record", str2);
        LIZLLL("is_friend_watching", this.LLIFFJFJJ);
        LIZLLL("follow_time", this.LLILL);
        LIZLLL("school_tag_type", this.LLILLIZIL);
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJZ)) {
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        } else if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LJ("previous_page", this.LJJLIIIJLLLLLLLZ, InterfaceC1992507kW.LIZ);
        }
        String str11 = this.LJJLIIJ;
        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
        LJ("previous_page_position", str11, c8398039t2);
        "poi_page".equalsIgnoreCase(this.LIZJ);
        if (C16EO.LJJJJIZL(this.LIZJ) && !TextUtils.isEmpty(this.LJJLIIIJILLIZJL)) {
            LIZJ(this.LJJLIIIJILLIZJL);
        }
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null) {
            LIZLLL("clue_is_biz_account", AwemeUtilKt.LIZ(aweme2));
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LJ(this.LJJLIIIJJIZ, this.LJJLIIIJL, c8398039t2);
        }
        String str12 = this.LJLLLLLL;
        if (str12 != null) {
            LIZLLL("second_info_label", str12);
        }
        if (!TextUtils.isEmpty(this.LJLZ)) {
            LIZLLL("realtime_status", this.LJLZ);
        }
        if (!TextUtils.isEmpty(this.LJZ)) {
            LIZLLL("is_top", this.LJZ);
        }
        if (!TextUtils.isEmpty(this.LLIILII)) {
            LIZLLL("is_special_follow", this.LLIILII);
        }
        if (!TextUtils.isEmpty(this.LJJJJI)) {
            LIZLLL(Scene.SCENE_SERVICE, this.LJJJJI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIIJ)) {
            LIZLLL("rec_uid", this.LJJLIIIIJ);
        }
        int i2 = this.LJLIL;
        if (i2 > -1) {
            LIZLLL("impr_order", String.valueOf(i2));
        }
        int i3 = this.LJLJI;
        if (i3 > -1) {
            LIZLLL("rec_user_fans_num", String.valueOf(i3));
        }
        if (!TextUtils.isEmpty(this.LJLILLLLZI)) {
            LIZLLL("rec_reason", this.LJLILLLLZI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LIZLLL("req_id", this.LJJLIIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            LJ("playlist_type", this.LJJLIIIJJI, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("scene_id", this.LJJLIIIJLJLI, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LLFZ)) {
            LIZLLL("is_online", this.LLFZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LJ("impr_type", this.LJJLIL, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("compilation_id", this.LJJLJ, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LJ("card_type", this.LJLIIIL, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJLJLJ)) {
            LJ("from_group_id", this.LJLJLJ, c8398039t2);
        }
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            LIZLLL("video_type", this.LJL);
            LIZLLL("rec_uid", this.LJLI);
        }
        if (this.LJJZZIII) {
            str3 = "follow";
        } else {
            str3 = "unfollow";
        }
        LIZLLL("relation_type", str3);
        if (!TextUtils.isEmpty(this.LJLIIL)) {
            LJ("rec_user_type", this.LJLIIL, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LJ("comment_id", this.LJLJJI, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJLJJL)) {
            LIZLLL("follow_status", this.LJLJJL);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(this.LLD)) {
            LIZLLL("interact_video_progress", this.LLD);
        }
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        if (TextUtils.equals(this.LIZJ, "general_search") || TextUtils.equals(this.LIZJ, "search_result") || TextUtils.equals(this.LIZJ, "trending_page")) {
            if (!TextUtils.isEmpty(this.LJLL)) {
                LIZLLL("user_tag", this.LJLL);
            } else {
                LIZLLL("user_tag", "");
            }
            if (!TextUtils.isEmpty(this.LJJIL)) {
                LIZLLL("search_id", this.LJJIL);
            }
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        if (!TextUtils.isEmpty(this.LJLLLL)) {
            LIZLLL("with_decoration", this.LJLLLL);
        }
        if (!TextUtils.isEmpty(this.LJLLJ)) {
            LIZLLL("is_trailer_prop", this.LJLLJ);
        }
        if (!TextUtils.isEmpty(this.LJLLL)) {
            LIZLLL("trailer_prop_status", this.LJLLL);
        }
        int i4 = this.LJZI;
        if (i4 > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i4));
        }
        int i5 = this.LL;
        if (i5 >= 0) {
            LIZLLL("aweme_type", String.valueOf(i5));
        }
        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 15));
        C21629919eA.LIZ(AppMonitor.INSTANCE.getCurrentActivity(), this);
        if (!TextUtils.isEmpty(this.LLI)) {
            LIZLLL("is_familiar", this.LLI);
        }
        if (!TextUtils.isEmpty(this.LLII)) {
            LIZLLL("action_type", this.LLII);
        }
        if (!TextUtils.isEmpty(this.LLIIII)) {
            LIZLLL("role_id", this.LLIIII);
        }
        if (!TextUtils.isEmpty(this.LLIIIILZ)) {
            LIZLLL("is_enterprise", this.LLIIIILZ);
        }
        if (!TextUtils.isEmpty(this.LLIIIJ)) {
            LIZLLL("is_employee", this.LLIIIJ);
        }
        if (!TextUtils.isEmpty(this.LLIIIL)) {
            LIZLLL("scene_channel", this.LLIIIL);
        }
        if (!TextUtils.isEmpty(this.LLIIIZ)) {
            LIZLLL("room_id", this.LLIIIZ);
        }
        if (!TextUtils.isEmpty(this.LLIIJI)) {
            LIZLLL("enter_from_merge", this.LLIIJI);
        }
        if (!TextUtils.isEmpty(this.LLIIJLIL)) {
            LIZLLL("anchor_id", this.LLIIJLIL);
        }
        if (!TextUtils.isEmpty(this.LLIIL)) {
            LIZLLL("fans_tag", this.LLIIL);
        }
        FeedLiveShareParams feedLiveShareParams = this.LJJJJJ;
        if (feedLiveShareParams != null && !TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
            LJ("room_id", this.LJJJJJ.getRoomId(), c8398039t2);
        }
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.isSeriesAweme() && (TextUtils.equals(this.LIZJ, "homepage_hot") || TextUtils.equals(this.LIZJ, "homepage_playlet_stream") || TextUtils.equals(this.LIZJ, "playlet_center_page_stream"))) {
            if (this.LJJIIZ.getPlayletSourceExtraMob() != null && !this.LJJIIZ.getPlayletSourceExtraMob().isEmpty()) {
                for (Map.Entry<String, String> entry : this.LJJIIZ.getPlayletSourceExtraMob().entrySet()) {
                    LIZLLL(entry.getKey(), entry.getValue());
                }
            } else {
                LIZLLL("recommend_video_request_id", this.LJJIIZ.getRequestId());
                LIZLLL("playlet_id", this.LJJIIZ.getSeriesId());
                LIZLLL("playlet_auth_ies_user_id", this.LJJIIZ.getAuthorUid());
                LIZLLL("ysz_compass_id", this.LJJIIZ.getCompassId());
                LIZLLL("recommend_playlet_trigger_cid", this.LJJIIZ.getRecommendCreativeId());
                LIZLLL("native_playlet_trigger_cid", String.valueOf(this.LJJIIZ.getNativeCreativeId()));
            }
        }
        Aweme aweme4 = this.LJJJLZIJ;
        if (aweme4 != null && !TextUtils.isEmpty(aweme4.getSeriesId())) {
            LIZLLL("playlet_id", this.LJJJLZIJ.getSeriesId());
        }
        Aweme aweme5 = this.LJJJLZIJ;
        if (aweme5 != null && !TextUtils.isEmpty(aweme5.getMixId())) {
            LIZLLL("compilation_id", this.LJJJLZIJ.getMixId());
        }
        if (!this.LLIIZ) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        LIZLLL("is_ad", str4);
        if (this.LLIIZ) {
            if (!this.LLIL) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            LIZLLL("is_soft_ad", str6);
            if (!this.LLILII) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            LIZLLL("is_double_stock", str7);
        }
        if (!TextUtils.isEmpty(this.LLILLJJLI)) {
            LIZLLL("is_pic_inflow", this.LLILLJJLI);
        }
        if ("enter_personal_detail".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LLIILZL));
        }
        if (this.LLILIL) {
            LIZLLL("is_unwatched_collection_video", String.valueOf(1));
        }
        Boolean bool = this.LLILLL;
        if (bool != null) {
            if (!bool.booleanValue()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            LIZLLL("is_from_phone_num", str5);
        }
        int i6 = this.LLILZ;
        if (i6 != -1) {
            LIZLLL("pic_cnt", String.valueOf(i6));
        }
        if (CommonFeedServiceImpl.LJJJ().LJJIJ(this.LJJIIZ)) {
            LIZLLL("preferences_content", String.valueOf(CommonFeedServiceImpl.LJJJ().LJJIZ(this.LJJIIZ)));
        }
        if (IMProxy.get().getExperimentService().LJJLJLI(this.LJJIIZ, this.LIZJ)) {
            str10 = ProfileManager.VERSION;
        }
        LIZLLL("is_unread_share", str10);
        SchoolService schoolService = SchoolService.INSTANCE;
        Aweme aweme6 = this.LJJJLZIJ;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = this.LIZJ;
        schoolService.LJ(aweme6, new C2025707ps(c2025607pr), new AObjectS753S0100000_44(this, 5));
        LIZ(new C1056340dUD(this.LJJLI, this.LJJIIZ));
    }

    public final void LJJJJZ(Aweme aweme) {
        int followStatus;
        boolean z;
        String str;
        String str2;
        String str3;
        List<ImageUrlStruct> list;
        String str4;
        LJIJJLI(aweme);
        boolean z2 = false;
        if (AwemeUtilKt.LJIIJJI(aweme)) {
            this.LJLLL = AwemeUtilKt.LJIIIZ(aweme);
            if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).liveNoticeStickerCanBeSubscribe()) {
                str4 = "trailer_prop_like";
            } else {
                str4 = "trailer_prop";
            }
            this.LJLLJ = str4;
        }
        if (aweme != null) {
            this.LJJJLZIJ = aweme;
            this.LJJJZ = aweme.getAid();
            this.LJJL = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJLIIIJILLIZJL = C16EO.LJJIJ(aweme);
            this.LJJLI = aweme.getAuthorUid();
            if (aweme.getAuthor() != null) {
                followStatus = aweme.getAuthor().getFollowStatus();
            } else {
                followStatus = -2;
            }
            this.LJLJJLL = followStatus;
            this.LJJLIL = C16EO.LJIIJ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJJLJ = aweme.getMixInfo().mixId;
            }
            this.LJJZZIII = C10W6.LJIIL(aweme);
            this.LJL = C16EO.LJIIL(aweme);
            this.LJLI = C16EO.LJIIJJI(aweme);
            this.LJLJJL = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAwemeType() == 63) {
                z = true;
            } else {
                z = false;
            }
            this.LJLLI = z;
            if (aweme.getAwemeType() == 64) {
                z2 = true;
            }
            this.LJLLILLLL = z2;
            this.LL = aweme.getAwemeType();
            boolean zIsFamiliar = aweme.isFamiliar();
            String str5 = ProfileManager.VERSION;
            if (!zIsFamiliar) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.LLI = str;
            if (!C10W6.LJIIJJI(aweme.getAuthor())) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            this.LLIIIILZ = str2;
            if (!EnterpriseServiceImpl.LJJJJLL().LIZ(aweme.getAuthor(), "Employee")) {
                str5 = "0";
            }
            this.LLIIIJ = str5;
            this.LLIIII = EnterpriseServiceImpl.LJJJJLL().LIZJ(aweme.getAuthor());
            if (aweme.getLiveRoom() != null) {
                this.LLIIIZ = String.valueOf(aweme.getLiveRoom().getId());
            }
            if (this.LLIIIZ != null) {
                str3 = "live";
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
            this.LLIIIL = str3;
            if (aweme.getAnchorInfo() != null) {
                this.LLIIJLIL = String.valueOf(aweme.getAnchorInfo().getId());
            }
            this.LLIIZ = aweme.isAd();
            if (C21629519e6.LJJJIL(aweme) && (list = aweme.images) != null) {
                this.LLILZ = list.size();
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                this.LLIL = !awemeRawAdLIZIZ.isHardAd();
                this.LLILII = awemeRawAdLIZIZ.isDoubleStock();
            }
            if ((aweme.getRelationLabel() != null && aweme.getRelationLabel().getType() == 82) || aweme.collectionCornerMark == 1) {
                this.LLILIL = true;
            }
        }
    }

    public final void LJJJJLL(int i, Aweme aweme) {
        int followStatus;
        boolean z;
        String str;
        String str2;
        String str3;
        List<ImageUrlStruct> list;
        String str4;
        String str5;
        LJIJJLI(aweme);
        boolean z2 = false;
        if (AwemeUtilKt.LJIIJJI(aweme)) {
            this.LJLLL = AwemeUtilKt.LJIIIZ(aweme);
            if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).liveNoticeStickerCanBeSubscribe()) {
                str5 = "trailer_prop_like";
            } else {
                str5 = "trailer_prop";
            }
            this.LJLLJ = str5;
        }
        if (aweme != null) {
            this.LJJJZ = aweme.getAid();
            this.LJJL = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJLIIIJILLIZJL = AbstractC20793016Ib.LJIIZILJ(i, aweme);
            this.LJJLI = aweme.getAuthorUid();
            if (aweme.getAuthor() != null) {
                followStatus = aweme.getAuthor().getFollowStatus();
            } else {
                followStatus = -2;
            }
            this.LJLJJLL = followStatus;
            this.LJJLIL = C16EO.LJIIJ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJJLJ = aweme.getMixInfo().mixId;
            }
            this.LJJZZIII = C10W6.LJIIL(aweme);
            this.LJL = C16EO.LJIIL(aweme);
            this.LJLI = C16EO.LJIIJJI(aweme);
            this.LJLJJL = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAwemeType() == 63) {
                z = true;
            } else {
                z = false;
            }
            this.LJLLI = z;
            if (aweme.getAwemeType() == 64) {
                z2 = true;
            }
            this.LJLLILLLL = z2;
            this.LJJII = aweme.getFolderId();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str4 = "fast_video";
                } else {
                    str4 = "fast_photo";
                }
                this.LJJIII = str4;
            }
            this.LL = aweme.getAwemeType();
            boolean zIsFamiliar = aweme.isFamiliar();
            String str6 = ProfileManager.VERSION;
            if (!zIsFamiliar) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.LLI = str;
            if (!C10W6.LJIIJJI(aweme.getAuthor())) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            this.LLIIIILZ = str2;
            if (!EnterpriseServiceImpl.LJJJJLL().LIZ(aweme.getAuthor(), "Employee")) {
                str6 = "0";
            }
            this.LLIIIJ = str6;
            this.LLIIII = EnterpriseServiceImpl.LJJJJLL().LIZJ(aweme.getAuthor());
            if (aweme.getLiveRoom() != null) {
                this.LLIIIZ = String.valueOf(aweme.getLiveRoom().getId());
            }
            if (this.LLIIIZ != null) {
                str3 = "live";
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
            this.LLIIIL = str3;
            if (aweme.getAuthor() != null) {
                this.LLIIJLIL = String.valueOf(aweme.getAuthor().getUid());
            }
            this.LLIIZ = aweme.isAd();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                this.LLIL = !awemeRawAdLIZIZ.isHardAd();
                this.LLILII = awemeRawAdLIZIZ.isDoubleStock();
            }
            if ((aweme.getRelationLabel() != null && aweme.getRelationLabel().getType() == 82) || aweme.collectionCornerMark == 1) {
                this.LLILIL = true;
            }
            if (C21629519e6.LJJJIL(aweme) && (list = aweme.images) != null) {
                this.LLILZ = list.size();
            }
        }
    }
}
