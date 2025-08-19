package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C03CW;
import X.C0W41;
import X.C1066960dlL;
import X.C1083780eCT;
import X.C1093440eS3;
import X.C1093450eS4;
import X.C10W6;
import X.C1322560kPb;
import X.C14KB;
import X.C1658560t9X;
import X.C167K;
import X.C1683230tnK;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C19PS;
import X.C1AI0;
import X.C1IUN;
import X.C20191713sm;
import X.C2025607pr;
import X.C2025707ps;
import X.C8200032d;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS333S0100000_44;
import Y.AObjectS733S0100000_4;
import Y.AObjectS753S0100000_44;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.PlayletVideoPlayTimeEventAwemeExp;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.young.SortInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class VideoPlayTimeEvent extends CommonMetricsEvent<VideoPlayTimeEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public long LJJJLIIL;
    public Long LJJJLL;
    public Long LJJJLZIJ;
    public final String LJJJZ;
    public int LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public double LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public int LJJLJLI;
    public boolean LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public long LJLI;
    public int LJLIIIL;
    public String LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public boolean LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public String LJLJJLL;
    public String LJLJL;
    public String LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public int LJLLI;
    public String LJLLILLLL;
    public String LJLLJ;
    public String LJLLL;
    public boolean LJLLLL;
    public String LJLLLLLL;
    public String LJLZ;
    public String LJZ;
    public String LJZI;
    public String LJZL;
    public int LL;
    public String LLD;
    public String LLF;
    public String LLFF;
    public String LLFFF;
    public int LLFII;
    public String LLFZ;
    public String LLI;
    public long LLIFFJFJJ;
    public long LLII;
    public int LLIIII;
    public int LLIIIILZ;
    public float LLIIIJ;
    public String LLIIIL;
    public final int LLIIIZ;
    public int LLIIJI;
    public String LLIIJLIL;
    public String LLIIL;
    public String LLIILII;
    public String LLIILZL;
    public String LLIIZ;
    public String LLIL;
    public String LLILII;
    public int LLILIL;
    public String LLILL;
    public String LLILLIZIL;
    public String LLILLJJLI;
    public int LLILLL;
    public C1658560t9X LLILZ;
    public boolean LLILZIL;
    public boolean LLILZLL;
    public int LLIZ;
    public final String LLIZLLLIL;
    public int LLJ;
    public int LLJI;
    public SortInfo LLJIJIL;
    public int LLJILJIL;
    public String LLJILJILJ;
    public String LLJILLL;
    public int LLJJ;
    public String LLJJI;

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        this.LLFII = 0;
    }

    public final void LJJZZIII() {
        this.LL = 1;
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final String LJJII() {
        return this.LJJIIJZLJL;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        AnchorInfo anchorInfo;
        Uri uri;
        String openUrl;
        Uri uri2;
        Aweme awemeById;
        Aweme aweme;
        if (!LJJ()) {
            this.LJ.LJIJJ = null;
        }
        LJII();
        String str = this.LJJJJZ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("author_id", str, c1992407kV);
        String strValueOf = String.valueOf(this.LJJJLIIL);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("duration", strValueOf, c8398039t);
        LJ("play_sess", this.LJJJJZI, c8398039t);
        LJ("player_type", this.LJJLI, c8398039t);
        LJ("fps", this.LJJLIIIIJ, c8398039t);
        LJ("previous_page", this.LJJLIIJ, c8398039t);
        LJ("previous_page_position", this.LJJLIL, c8398039t);
        if (this.LJJJLL.longValue() > 0) {
            LIZLLL("duration_moving", String.valueOf(this.LJJJLL));
        }
        if (this.LJJJLZIJ.longValue() > 0) {
            LIZLLL("duration_block", String.valueOf(this.LJJJLZIJ));
        }
        if (!TextUtils.isEmpty(this.LLILII)) {
            LIZLLL("anchor_id", this.LLILII);
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LJ("is_auto_play", this.LJJJZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LLFFF)) {
            LIZLLL("slide_type", this.LLFFF);
        }
        if (this.LLFII != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.LLFII);
            LIZLLL("in_detail", StringBuilderCache.release(sb));
        }
        int i = this.LJJLJLI;
        if (i > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LLFZ)) {
            LIZLLL("search_video_method", this.LLFZ);
        }
        if (TextUtils.equals("poi_page", this.LIZJ)) {
            C167K c167k = this.LJ;
            String str2 = c167k.LJJI;
            String str3 = c167k.LJJ;
            if (TextUtils.equals(c167k.LJIL, "general_video")) {
                if (TextUtils.equals(this.LLFZ, "up_slide") || TextUtils.equals(this.LLFZ, "down_slide")) {
                    if (TextUtils.isEmpty(str2)) {
                        LIZLLL("enter_method", "slide_sign_module_inner");
                    } else {
                        LIZLLL("enter_method", str2);
                    }
                } else if (TextUtils.isEmpty(str3)) {
                    LIZLLL("enter_method", this.LJ.LJIJJLI);
                } else {
                    LIZLLL("enter_method", str3);
                }
            }
        }
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && aweme2.getRelationLabel() != null && this.LJJIIZ.getRelationLabel().getType() == 102) {
            LIZLLL("account_type", "at");
        }
        if (!TextUtils.isEmpty(this.LLI)) {
            LIZLLL("play_video_method", this.LLI);
        }
        long j = this.LLIFFJFJJ;
        if (j > 0) {
            LIZLLL("total_episode", String.valueOf(j));
        }
        long j2 = this.LLII;
        if (j2 > 0) {
            LIZLLL("current_episode", String.valueOf(j2));
        }
        int i2 = this.LLIIII;
        if (i2 >= 0) {
            LIZLLL("favourite_playlet_show_fail_reason_categories", String.valueOf(i2));
        }
        int i3 = this.LLIIIILZ;
        if (i3 >= 0) {
            LIZLLL("favourite_playlet_show_fail_reason_detail", String.valueOf(i3));
        }
        if (TextUtils.equals("recommend_page", this.LIZJ) && TextUtils.isEmpty(this.LJJLIIIJ) && (aweme = this.LJJIIZ) != null) {
            this.LJJLIIIJ = aweme.getRequestId();
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            if (!TextUtils.isEmpty(this.LLIIL)) {
                LIZLLL("impr_id", this.LLIIL);
            } else {
                LIZLLL("impr_id", this.LJJLIIIJ);
            }
            LIZJ(C14KB.LIZ(this.LJJLIIIJ, this.LLIIL));
        }
        int i4 = this.LLJI;
        if (i4 >= 0) {
            LIZLLL("is_interest_suggested", String.valueOf(i4));
        }
        int i5 = this.LLIZ;
        if (i5 >= 0) {
            LIZLLL("learn_feed_order", String.valueOf(i5));
        }
        if (!TextUtils.isEmpty(this.LLIZLLLIL)) {
            LIZLLL("content_pool", this.LLIZLLLIL);
        }
        if (!TextUtils.isEmpty(this.LLILLJJLI)) {
            LIZLLL("rank_index", this.LLILLJJLI);
        }
        LIZLLL("list_index", String.valueOf(this.LLILLL));
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        if (iAdAppendLogServiceLJIIIIZZ != null) {
            iAdAppendLogServiceLJIIIIZZ.LIZJ(this.LJJIIZ, this);
        }
        if ("like".equals(this.LJJLIIIJJI) || "trending_author_page".equalsIgnoreCase(this.LIZJ) || "trending_board_page".equalsIgnoreCase(this.LIZJ) || TextUtils.equals("recommend_page", this.LIZJ) || "homepage_follow_ecom".equals(this.LIZJ) || "homepage_ecom".equals(this.LIZJ) || TextUtils.equals(this.LIZJ, "watch_later_play") || "homepage_follow".equals(this.LIZJ)) {
            LJ("enter_method", this.LJJLIIIJILLIZJL, c8398039t);
        }
        LJ("content_source", this.LJJLIIIJJI, c8398039t);
        if (C1992607kX.LIZIZ().LIZJ(this.LJJIIJZLJL)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (this.LLIIIJ != 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LLIIIJ);
            sb2.append("");
            LIZLLL("speed_mode", StringBuilderCache.release(sb2));
        }
        if (!TextUtils.isEmpty(this.LJLLILLLL)) {
            LIZLLL("is_fresh", this.LJLLILLLL);
        }
        if (!TextUtils.isEmpty(this.LJLLJ)) {
            LIZLLL("trending_rank", this.LJLLJ);
        }
        if (!TextUtils.isEmpty(this.LJLLL)) {
            LIZLLL("challenge_tab_name", this.LJLLL);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LJ(this.LJJLIIIJL, this.LJJLIIIJLJLI, c8398039t);
        }
        if (this.LLILZIL) {
            LJ("enter_play_method", "auto_play", c8398039t);
        } else {
            LJ("enter_play_method", "manul_play", c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LJ("playlist_type", this.LJJLIIIJJIZ, c8398039t);
        }
        LJ("volume_value", String.valueOf(this.LJJLIIIJLLLLLLLZ), c8398039t);
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("impr_type", this.LJJLJ, c8398039t);
        }
        if (ComplianceServiceProvider.teenModeService().isInTeenagerModeNewVersion()) {
            LJ("is_teen_mode", ProfileManager.VERSION, c8398039t);
        }
        if (C16EO.LJJIZ(this.LIZJ)) {
            LJ("is_auto_play", (this.LJJLL || FreeFlowStrategy.LIZJ().LIZ()) ? ProfileManager.VERSION : "0", c8398039t);
            LJ("enter_fullscreen", String.valueOf(this.LJJL), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJZ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LLIIJI);
            sb3.append("");
            LJ("is_reposted", StringBuilderCache.release(sb3), c8398039t);
            LJ("repost_from_group_id", this.LJJZ, c8398039t);
            LJ("repost_from_user_id", this.LJJZZI, c8398039t);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            LIZLLL("relation_type", this.LJLLLL ? "follow" : "unfollow");
            LIZLLL("video_type", this.LJLLLLLL);
            LIZLLL("rec_uid", this.LJLZ);
            LIZLLL("history_or_rec", String.valueOf(C16EO.LJJIJLIJ(this.LJJIIZ)));
        }
        String str4 = this.LIZJ;
        new AObjectS733S0100000_4(this, 7);
        TextUtils.equals(str4, "sticker_profile_detail");
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LJ("compilation_id", this.LJJZZIII, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJL)) {
            LJ("playlet_id", this.LJL, c8398039t);
            long j3 = this.LJLI;
            if (j3 > 0) {
                LJ("episode", String.valueOf(j3), c8398039t);
                LJ("new_episode", String.valueOf(this.LJLIIIL), c8398039t);
            }
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LJ("carrier_type", this.LJLJJI, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLIIL)) {
            LJ("playlet_entrance", this.LJLIIL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLIL)) {
            LJ("recom_type", this.LJLIL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLILLLLZI)) {
            LJ("payment_status", this.LJLILLLLZI, c8398039t);
        }
        if (TextUtils.equals(this.LIZJ, "playlet")) {
            LJ("barrage_show", String.valueOf(this.LJLJI ? 1 : 0), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLJJL)) {
            LJ("refer_seed_id", this.LJLJJL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLJJLL)) {
            LJ("refer_seed_name", this.LJLJJLL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLJL)) {
            LJ("from_group_id", this.LJLJL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLJLJ)) {
            LJ("data_type", this.LJLJLJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJLJLLL)) {
            LIZLLL("refer_commodity_id", this.LJLJLLL);
        }
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        LJ("request_id", this.LJJLIIIJ, c1992407kV);
        if (TextUtils.isEmpty(this.LJJLIIIJ) && !TextUtils.isEmpty(this.LLIIL)) {
            LJ("request_id", this.LLIIL, c1992407kV);
        }
        if (!TextUtils.isEmpty(this.LLIIZ)) {
            LIZLLL("process_id", this.LLIIZ);
        }
        if (!TextUtils.isEmpty(this.LJLL)) {
            LJ("search_keyword", this.LJLL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI) && LJJ()) {
            LJI("search_result_id", this.LJJIIZI);
            if (TextUtils.isEmpty(this.LJJIJIIJIL)) {
                LJ("list_item_id", this.LJJIIJZLJL, c8398039t);
            } else {
                LJ("list_item_id", this.LJJIJIIJIL, c8398039t);
                LJ("search_third_item_id", this.LJJIIJZLJL, c8398039t);
            }
            if (!TextUtils.isEmpty(this.LLIIL)) {
                LIZLLL("impr_id", this.LLIIL);
            }
        }
        if (!TextUtils.isEmpty(this.LJJIJ)) {
            LIZLLL("search_list_id", this.LJJIJ);
        }
        if (!TextUtils.isEmpty(this.LJJIJIIJI)) {
            LJ("list_result_type", this.LJJIJIIJI, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            LIZLLL("creation_id", this.LJIIIZ);
        }
        int i6 = this.LJLLI;
        if (i6 > 0) {
            float f = (this.LJJJLIIL * 1.0f) / i6;
            LJ("percentage", String.valueOf(f <= 1.0f ? f : 1.0f), c8398039t);
        }
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(this.LLIIIL)) {
            LIZLLL("region", this.LLIIIL);
        }
        if (!TextUtils.isEmpty(this.LJZ)) {
            LIZLLL("relation_tag", this.LJZ);
        }
        if (this.LLIIIZ != -1) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.LLIIIZ);
            sb4.append("");
            LJ("is_fullscreen", StringBuilderCache.release(sb4), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LLIIJLIL)) {
            LIZLLL("sort_method", this.LLIIJLIL);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("eid", null, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJZL)) {
            LIZLLL("follow_status", this.LJZL);
        }
        String str5 = this.LLIIL;
        if (str5 != null) {
            LIZLLL("impr_id", str5);
        }
        if (!TextUtils.isEmpty(this.LLIILZL)) {
            LIZLLL("fast_type", this.LLIILZL);
        }
        if ((TextUtils.equals(this.LIZJ, "general_search") || TextUtils.equals(this.LIZJ, "search_result") || TextUtils.equals(this.LIZJ, "trending_page") || TextUtils.equals(this.LIZJ, "others_homepage") || TextUtils.equals(this.LIZJ, "personal_homepage") || TextUtils.equals(this.LIZJ, "playlist_detail")) && !TextUtils.isEmpty(this.LJJIL)) {
            LIZLLL("search_id", this.LJJIL);
        }
        if (!TextUtils.isEmpty(this.LLD)) {
            LIZLLL("pre_compilation_id", this.LLD);
        }
        int i7 = this.LL;
        if (i7 != 0) {
            LIZLLL("pinch_zoom", String.valueOf(i7));
        }
        if (!TextUtils.isEmpty(this.LLIILII) && (awemeById = AwemeService.LJIJI().getAwemeById(this.LLIILII)) != null) {
            LIZLLL("feed_group_id", awemeById.getAid());
            LIZLLL("feed_author_id", awemeById.getAuthorUid());
        }
        if (!TextUtils.isEmpty(this.LLJILJILJ)) {
            LIZLLL("has_abstract", this.LLJILJILJ);
        }
        if (!TextUtils.isEmpty(this.LLJILLL)) {
            LIZLLL("has_part", this.LLJILLL);
        }
        C1658560t9X c1658560t9X = this.LLILZ;
        if (c1658560t9X != null) {
            int i8 = c1658560t9X.LIZ;
            if (i8 >= 0) {
                LIZLLL("from_index", String.valueOf(i8));
            }
            int i9 = this.LLILZ.LIZIZ;
            if (i9 >= 0) {
                LIZLLL("current_index", String.valueOf(i9));
            }
            if (!TextUtils.isEmpty(this.LLILZ.LIZJ)) {
                LIZLLL("folder_id", this.LLILZ.LIZJ);
            }
        }
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.getAwemeType() == 106) {
            LIZLLL("is_comment_card", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("tag_id", null);
        }
        if (!TextUtils.isEmpty(this.LLIL)) {
            LIZLLL("query_type", this.LLIL);
        }
        if (!TextUtils.isEmpty(this.LLILL)) {
            LIZLLL("is_trailer_prop", this.LLILL);
        }
        if (!TextUtils.isEmpty(this.LLILLIZIL)) {
            LIZLLL("trailer_prop_status", this.LLILLIZIL);
        }
        if (!TextUtils.isEmpty(this.LLIL)) {
            LIZLLL("query_type", this.LLIL);
        }
        LIZLLL("aweme_type", String.valueOf(this.LLILIL));
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (this.LJJIIZ != null && TextUtils.equals(this.LIZJ, "single_song") && this.LJJIIZ.getMusic() != null && this.LJJIIZ.getMusic().getKtvMusic() != null) {
            LIZLLL("is_pop_music", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(this.LJJIIZ.getMusic().getKtvMusic().getId())) {
                LIZLLL("pop_music_id", this.LJJIIZ.getMusic().getKtvMusic().getId());
            }
        }
        if (!TextUtils.isEmpty(this.LJZI)) {
            LIZLLL("chat_type", this.LJZI);
        }
        SortInfo sortInfo = this.LLJIJIL;
        if (sortInfo != null) {
            LIZLLL("author_tag_1", sortInfo.getAuthorTagV1());
            LIZLLL("author_tag_2", this.LLJIJIL.getAuthorTagV2());
            LIZLLL("item_tag_1", this.LLJIJIL.getItemTagV1());
            LIZLLL("item_tag_2", this.LLJIJIL.getItemTagV2());
        }
        if (this.LLILZLL) {
            LIZLLL("is_auto_slide_on", ProfileManager.VERSION);
        }
        if (ProfileServiceImpl.LIZ().isUnwatchedCollectionVideo(this.LJJIIZ)) {
            LIZLLL("is_unwatched_collection_video", String.valueOf(1));
        }
        Aweme aweme4 = this.LJJIIZ;
        if (aweme4 != null && aweme4.recommendInfo != null) {
            LIZLLL("draw_order", String.valueOf(this.LLJ));
            LIZLLL("recommend_info", this.LJJIIZ.recommendInfo);
        }
        if (this.LJJIIZ != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIIZ.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIIZ.boostHistoryId);
        }
        LIZ(new C03CW(this.LJJIIZ, this.LIZJ));
        LIZ(new C1083780eCT(this.LJJIIZ, this.LIZJ));
        if (((Boolean) PlayletVideoPlayTimeEventAwemeExp.LIZ.getValue()).booleanValue()) {
            LIZ(new C8200032d(this.LJJIIZ));
        }
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            LIZLLL("landscape_mode_entrance_group_id", PadMobServiceImpl.LJIIIIZZ().LJI());
        }
        LIZLLL("is_silence_mode", MuteModeService.LIZIZ.LIZIZ() ? ProfileManager.VERSION : "0");
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        LIZLLL("is_from_ad", Integer.toString(this.LLJJ));
        int i10 = this.LLJILJIL;
        if (i10 != -1) {
            LIZLLL("video_actual_show", String.valueOf(i10));
        }
        if (C1093450eS4.LIZIZ(this.LIZJ) || C1093440eS3.LIZIZ(this.LIZJ, this.LJIJJLI)) {
            LIZLLL("is_auto_slide_on", ProfileManager.VERSION);
        }
        if (C20191713sm.LIZJ()) {
            LIZLLL("previous_enter_from", C20191713sm.LIZ);
            LIZLLL("previous_enter_method", MobEventParamsKey.EnterMethod.getValue());
            LIZLLL("from_group_id", C20191713sm.LIZJ);
        }
        if (!TextUtils.isEmpty(this.LLF)) {
            LIZLLL("previous_enter_from", this.LLF);
        }
        if (!TextUtils.isEmpty(this.LLFF)) {
            LIZLLL("previous_enter_method", this.LLFF);
        }
        Aweme aweme5 = this.LJJIIZ;
        if (aweme5 != null && !TextUtils.isEmpty(aweme5.getTagStr())) {
            LIZLLL("tag_str", this.LJJIIZ.getTagStr());
        }
        Aweme aweme6 = this.LJJIIZ;
        if (aweme6 != null && !TextUtils.isEmpty((CharSequence) aweme6.getOtherParam("latest_group_id"))) {
            LIZLLL("latest_group_id", (String) this.LJJIIZ.getOtherParam("latest_group_id"));
        }
        Aweme aweme7 = this.LJJIIZ;
        if (aweme7 != null && (anchorInfo = aweme7.getAnchorInfo()) != null && this.LJJIIZ.getAnchorType() == 10) {
            String webUrl = anchorInfo.getWebUrl();
            if (TextUtils.isEmpty(webUrl) && (openUrl = anchorInfo.getOpenUrl()) != null && (uri2 = Uri.parse(openUrl)) != null) {
                webUrl = uri2.getQueryParameter("url");
            }
            if (webUrl != null && (uri = Uri.parse(webUrl)) != null) {
                LIZLLL("pick_app_id", uri.getQueryParameter("pick_app_id"));
                LIZLLL("group_type", uri.getQueryParameter("group_type"));
                LIZLLL("is_pick_new", uri.getQueryParameter("is_pick_new"));
            }
        }
        LIZLLL("detail", this.LLJJI);
        C1683230tnK.LIZIZ.LJIILIIL(new AObjectS333S0100000_44(this, 18));
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJ() {
        return TextUtils.isEmpty(this.LLJILJILJ);
    }

    public final void LJJLJLI() {
        this.LLILL = "trailer_prop_like";
    }

    public final void LLII() {
        this.LLFFF = "artificial_to_natural";
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
        if (TextUtils.equals(this.LIZJ, "homepage_learn")) {
            C1AI0.LIZIZ.playVideoAndTriggerActivity(this.LJJIIZ.getAid(), this.LJJJLIIL);
        }
    }

    public VideoPlayTimeEvent() {
        super("play_time");
        this.LJJJLL = 0L;
        this.LJJJLZIJ = 0L;
        this.LJJJZ = "";
        this.LJJL = 1;
        this.LJJLJLI = -1;
        this.LLFII = -1;
        this.LLIIIZ = -1;
        this.LLILLL = 0;
        this.LLILZIL = false;
        this.LLILZLL = false;
        this.LLIZ = -1;
        this.LLIZLLLIL = "";
        this.LLJ = 0;
        this.LLJI = -1;
        this.LLJILJIL = -1;
        this.LLJJI = "0";
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_play_time");
        this.LJII = true;
    }

    public final void LJJJJIZL(String str) {
        this.LIZLLL = str;
    }

    public final void LJJJJJ(String str) {
        this.LLILII = str;
    }

    public final void LJJJJJL(boolean z) {
        this.LLILZLL = z;
    }

    public final void LJJJJLI(String str) {
        this.LJLJJI = str;
    }

    public final void LJJJJLL(String str) {
        this.LJLLL = str;
    }

    public final void LJJJJZ(String str) {
        this.LJJLIIIJJI = str;
    }

    public final void LJJJJZI(String str) {
        this.LJIIIZ = str;
    }

    public final void LJJJLIIL(String str) {
        this.LJLJLJ = str;
    }

    public final void LJJJLL(long j) {
        this.LJJJLIIL = j;
    }

    public final void LJJL(String str) {
        this.LIZJ = str;
    }

    public final void LJJLI(String str) {
        this.LJJLIIIJILLIZJL = str;
    }

    public final void LJJLIIIIJ(String str) {
        this.LLIILII = str;
    }

    public final void LJJLIIIJILLIZJL(int i) {
        this.LJJLJLI = i;
    }

    public final void LJJLIIIJJI(String str) {
        this.LJLJL = str;
    }

    public final void LJJLIIIJJIZ(String str) {
        this.LLJILJILJ = str;
    }

    public final void LJJLIIIJL(String str) {
        this.LLJILLL = str;
    }

    public final void LJJLIIIJLJLI(String str) {
        this.LLIIL = str;
    }

    public final void LJJLJ(int i) {
        this.LLJI = i;
    }

    public final void LJJLL(int i) {
        this.LLIZ = i;
    }

    public final void LJJZ(int i) {
        this.LLILLL = i;
    }

    public final void LJJZZI(String str) {
        this.LJLILLLLZI = str;
    }

    public final void LJL(String str) {
        this.LJJLIIIJLJLI = str;
    }

    public final void LJLI(String str) {
        this.LJJLIIIJL = str;
    }

    public final void LJLIIIL(String str) {
        this.LJJLIIIJJIZ = str;
    }

    public final void LJLIIL(String str) {
        this.LJJJJZI = str;
    }

    public final void LJLIL(String str) {
        this.LLI = str;
    }

    public final void LJLILLLLZI(String str) {
        this.LJJLI = str;
    }

    public final void LJLJI(boolean z) {
        this.LJLJI = z;
    }

    public final void LJLJJI(String str) {
        this.LJLIIL = str;
    }

    public final void LJLJJL(long j) {
        this.LLIFFJFJJ = j;
    }

    public final void LJLJJLL(String str) {
        this.LLD = str;
    }

    public final void LJLJL(String str) {
        this.LJJLIIJ = str;
    }

    public final void LJLJLJ(String str) {
        this.LJJLIL = str;
    }

    public final void LJLJLLL(String str) {
        this.LLIIZ = str;
    }

    public final void LJLL(String str) {
        this.LLIL = str;
    }

    public final void LJLLI(String str) {
        this.LLILLJJLI = str;
    }

    public final void LJLLILLLL(String str) {
        this.LJLIL = str;
    }

    public final void LJLLJ(String str) {
        this.LJLJLLL = str;
    }

    public final void LJLLL(String str) {
        this.LJLJJL = str;
    }

    public final void LJLLLL(String str) {
        this.LJLJJLL = str;
    }

    public final void LJLLLLLL(String str) {
        this.LJJLIIIJ = str;
    }

    public final void LJLZ(String str) {
        this.LJLL = str;
    }

    public final void LJZ(long j) {
        this.LLII = j;
    }

    public final void LJZI(int i) {
        this.LLIIII = i;
    }

    public final void LJZL(int i) {
        this.LLIIIILZ = i;
    }

    public final void LL(boolean z) {
        this.LLILZIL = z;
    }

    public final void LLD(int i) {
        this.LLJ = i;
    }

    public final void LLF(String str) {
        this.LJZI = str;
    }

    public final void LLFF(String str) {
        this.LLF = str;
    }

    public final void LLFFF(String str) {
        this.LLFF = str;
    }

    public final void LLFII(SortInfo sortInfo) {
        this.LLJIJIL = sortInfo;
    }

    public final void LLFZ(String str) {
        this.LLIIJLIL = str;
    }

    public final void LLI(String str) {
        this.LLIIIL = str;
    }

    public final void LLIFFJFJJ(String str) {
        this.LLFZ = str;
    }

    public final void LLIIII(float f) {
        this.LLIIIJ = f;
    }

    public final void LLIIIJ(String str) {
        this.LLILLIZIL = str;
    }

    public final void LLIIIZ(double d) {
        this.LJJLIIIJLLLLLLLZ = d;
    }

    public final void LJJJLZIJ(long j) {
        this.LJJJLZIJ = Long.valueOf(j);
    }

    public final void LJJJZ(long j) {
        this.LJJJLL = Long.valueOf(j);
    }

    public final void LJJLIIJ(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LLJJI = str;
    }

    public final void LLIIIILZ(C1658560t9X c1658560t9X) {
        this.LLILZ = c1658560t9X;
        if (c1658560t9X != null) {
            this.LJJII = c1658560t9X.LIZJ;
        }
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIILIIL(Aweme aweme) {
        super.LJIILIIL(aweme);
        if (TextUtils.isEmpty(this.LJIIJJI)) {
            this.LJIIJJI = AbstractC20793016Ib.LJIILLIIL(1, aweme);
        }
    }

    public final void LJJLIIIJ(float f) {
        try {
            this.LJJLIIIIJ = String.valueOf(f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.vid139", "fp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJLIL(boolean z) {
        String str;
        boolean zLIZIZ = C19PS.LIZIZ(this.LJJIIZ);
        if (!z && !zLIZIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        this.LJLLILLLL = str;
    }

    public final void LLIIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        this.LJLLJ = StringBuilderCache.release(sb);
    }

    public final void LJJJJL(Aweme aweme) {
        SeriesStatsStruct seriesStatsStruct;
        int i;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJIIJZLJL = aweme.getAid();
            this.LLILIL = aweme.getAwemeType();
            this.LJJJJZ = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJLJ = C16EO.LJIIJ(aweme);
            this.LJJLL = aweme.isImage();
            this.LLIIJI = aweme.isForwardAweme() ? 1 : 0;
            this.LJJZ = aweme.getRepostFromGroupId();
            this.LJJZZI = aweme.getRepostFromUserId();
            if (aweme.getMixInfo() != null) {
                this.LJJZZIII = aweme.getMixInfo().mixId;
            }
            int duration = 0;
            if (aweme.getSeriesId() != null) {
                this.LJL = aweme.getSeriesId();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    this.LJLI = j;
                    if (j == seriesStatsStruct.updatedToEpisode) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    this.LJLIIIL = i;
                }
            }
            this.LJLLLL = C10W6.LJIIL(aweme);
            this.LJLLLLLL = C16EO.LJIIL(aweme);
            this.LJLZ = C16EO.LJIIJJI(aweme);
            this.LJZ = C16EO.LJJIIJ(aweme);
            if (aweme.getVideo() != null) {
                duration = aweme.getVideo().getDuration();
            }
            this.LJLLI = duration;
            this.LJZL = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (TextUtils.isEmpty(this.LJIL)) {
                this.LJIL = AbstractC20793016Ib.LJIILLIIL(1, aweme);
            }
            this.LLIILZL = C16EO.LJIILIIL(aweme);
            if (C0W41.LIZ(aweme) && C1IUN.LIZJ.d(this.LIZJ)) {
                this.LLJILJILJ = ProfileManager.VERSION;
                VideoAbstract videoAbstract = aweme.videoAbstract;
                if (videoAbstract != null) {
                    this.LLJILLL = String.valueOf(videoAbstract.getSectionsType());
                }
                this.LJJIIZI = aweme.getAid();
            }
            if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                LIZLLL("cid", AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId().toString());
            }
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, this);
            if (C1322560kPb.LIZIZ(aweme)) {
                LIZLLL("preferences_content", String.valueOf(C1322560kPb.LIZ(aweme)));
            }
            aweme.isFamiliar();
            this.LLJJ = CommonAdDataBaseUtils.LJIIIZ(aweme);
            if (aweme.getVideo() != null && aweme.getVideo().maxCropInfo != null) {
                this.LLJILJIL = aweme.getVideo().maxCropInfo.getVideoScaleStrategy();
            }
            SchoolService schoolService = SchoolService.INSTANCE;
            C2025607pr c2025607pr = new C2025607pr();
            c2025607pr.LIZ = this.LIZJ;
            schoolService.LJ(aweme, new C2025707ps(c2025607pr), new AObjectS753S0100000_44(this, 7));
        }
    }
}
