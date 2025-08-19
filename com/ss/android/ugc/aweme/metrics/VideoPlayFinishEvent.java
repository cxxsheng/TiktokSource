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
import X.C142S;
import X.C14KB;
import X.C1658560t9X;
import X.C1683230tnK;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C19PS;
import X.C1IUN;
import X.C20191713sm;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS333S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class VideoPlayFinishEvent extends CommonMetricsEvent<VideoPlayFinishEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public final String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public boolean LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public long LJJLJLI;
    public int LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public int LJL;
    public String LJLI;
    public String LJLIIIL;
    public boolean LJLIIL;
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
    public int LJLLI;
    public String LJLLILLLL;
    public String LJLLJ;
    public String LJLLL;
    public String LJLLLL;
    public String LJLLLLLL;
    public String LJLZ;
    public long LJZ;
    public String LJZI;
    public String LJZL;
    public String LL;
    public String LLD;
    public C1658560t9X LLF;
    public double LLFF;
    public int LLFFF;
    public boolean LLFII;
    public int LLFZ;
    public int LLI;
    public int LLIFFJFJJ;
    public String LLII;
    public String LLIIII;

    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final String LJJII() {
        return this.LJJJJZI;
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJ() {
        return TextUtils.isEmpty(this.LLII);
    }

    public VideoPlayFinishEvent() {
        super("video_play_finish");
        this.LJJJLZIJ = "";
        this.LJJLIIIJJIZ = 1;
        this.LLFZ = -1;
        this.LLI = -1;
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_play_finish");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        HashMap map;
        String str;
        String str2;
        Aweme aweme;
        if (!LJJ()) {
            this.LJ.LJIJJ = null;
        }
        LJII();
        String str3 = this.LJLL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("anchor_id", str3, c1992407kV);
        LJ("group_id", this.LJJJJZI, c1992407kV);
        LJ("author_id", this.LJJJLIIL, c1992407kV);
        LJ("request_id", this.LJJJLL, c1992407kV);
        int i = this.LLFZ;
        if (i >= 0) {
            LIZLLL("learn_feed_order", String.valueOf(i));
        }
        LIZLLL("is_study_content", String.valueOf(this.LLIFFJFJJ));
        int i2 = this.LLI;
        if (i2 >= 0) {
            LIZLLL("is_interest_suggested", String.valueOf(i2));
        }
        if (TextUtils.isEmpty(this.LJJJLL) && !TextUtils.isEmpty(this.LJLJJLL)) {
            LJ("request_id", this.LJLJJLL, c1992407kV);
        }
        if (!TextUtils.isEmpty(this.LJJJLZIJ)) {
            LJ("is_auto_play", this.LJJJLZIJ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("district_code", null, InterfaceC1992507kW.LIZ);
        }
        if (TextUtils.equals("recommend_page", this.LIZJ) && TextUtils.isEmpty(this.LJJJLL) && (aweme = this.LJJIIZ) != null) {
            this.LJJJLL = aweme.getRequestId();
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(C14KB.LIZ(this.LJJJLL, this.LJLJJLL));
            if (!TextUtils.isEmpty(this.LJLJJLL)) {
                LIZLLL("impr_id", this.LJLJJLL);
            } else {
                LIZLLL("impr_id", this.LJJJLL);
            }
        }
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && aweme2.getRelationLabel() != null && this.LJJIIZ.getRelationLabel().getType() == 102) {
            LIZLLL("account_type", "at");
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LJ("enter_method", this.LJJJZ, InterfaceC1992507kW.LIZ);
        }
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        String str4 = this.LJJL;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("content_source", str4, c8398039t);
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJJZI)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        } else {
            LJ("previous_page", this.LJJLIIIIJ, c8398039t);
        }
        LJ("previous_page_position", this.LJJLIIIJ, c8398039t);
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LIZLLL("pre_compilation_id", this.LJJLIL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LLFF);
        sb.append("");
        LIZLLL("volume_level", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(0);
        sb2.append("");
        LIZLLL("earphone", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, c8398039t);
        }
        if (this.LLFII) {
            LJ("enter_play_method", "auto_play", c8398039t);
        } else {
            LJ("enter_play_method", "manul_play", c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            LJ("video_type", this.LJJLIIIJJI, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJZ)) {
            LJ("playlet_entrance", this.LJJZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJZZI)) {
            LJ("recom_type", this.LJJZZI, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LJ("payment_status", this.LJJZZIII, c8398039t);
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        if (iAdAppendLogServiceLJIIIIZZ != null) {
            iAdAppendLogServiceLJIIIIZZ.LIZJ(this.LJJIIZ, this);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJILLIZJL)) {
            LJ("impr_type", this.LJJLIIIJILLIZJL, c8398039t);
        }
        if (C16EO.LJJIZ(this.LIZJ)) {
            if (!this.LJJLIIIJL && !FreeFlowStrategy.LIZJ().LIZ()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            LJ("is_auto_play", str2, c8398039t);
            LJ("enter_fullscreen", String.valueOf(this.LJJLIIIJJIZ), c8398039t);
            LIZLLL("notice_type", C142S.LIZ);
            LIZLLL("show_cnt", String.valueOf(C142S.LIZJ));
            LIZLLL("yellow_dot_logid", C142S.LJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("is_reposted", ProfileManager.VERSION, c8398039t);
            LJ("repost_from_group_id", this.LJJLIIIJLJLI, c8398039t);
            LJ("repost_from_user_id", this.LJJLIIIJLLLLLLLZ, c8398039t);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            if (this.LJLIIL) {
                str = "follow";
            } else {
                str = "unfollow";
            }
            LIZLLL("relation_type", str);
            LIZLLL("video_type", this.LJLIL);
            LIZLLL("rec_uid", this.LJLILLLLZI);
            LIZLLL("history_or_rec", String.valueOf(C16EO.LJJIJLIJ(this.LJJIIZ)));
        }
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LJ("compilation_id", this.LJJLIIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("playlet_id", this.LJJLJ, c8398039t);
            long j = this.LJJLJLI;
            if (j > 0) {
                LJ("episode", String.valueOf(j), c8398039t);
                LJ("new_episode", String.valueOf(this.LJJLL), c8398039t);
            }
        }
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (this.LJJ.booleanValue()) {
            LIZLLL("is_fullscreen", "0");
        }
        if (!TextUtils.isEmpty(this.LJJLI)) {
            LIZLLL("sort_method", this.LJJLI);
        }
        if (TextUtils.equals("single_song", this.LIZJ)) {
            LIZLLL("process_id", this.LJLJI);
        }
        if (!TextUtils.isEmpty(this.LJLJL)) {
            LJ("search_keyword", this.LJLJL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI) && LJJ()) {
            LJI("search_result_id", this.LJJIIZI);
            if (TextUtils.isEmpty(this.LJJIJIIJIL)) {
                LJ("list_item_id", this.LJJJJZI, c8398039t);
            } else {
                LJ("list_item_id", this.LJJIJIIJIL, c8398039t);
                LJ("search_third_item_id", this.LJJJJZI, c8398039t);
            }
        }
        if (!TextUtils.isEmpty(this.LJJIJ)) {
            LIZLLL("search_list_id", this.LJJIJ);
        }
        if (!TextUtils.isEmpty(this.LLII)) {
            LIZLLL("has_abstract", this.LLII);
        }
        if (!TextUtils.isEmpty(this.LLIIII)) {
            LIZLLL("has_part", this.LLIIII);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            LIZLLL("creation_id", this.LJIIIZ);
        }
        if (!TextUtils.isEmpty(this.LJLI)) {
            LIZLLL("is_fresh", this.LJLI);
        }
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LIZLLL("trending_rank", this.LJLIIIL);
        }
        if (!TextUtils.isEmpty(this.LJLJJL)) {
            LIZLLL("follow_status", this.LJLJJL);
        }
        if (!TextUtils.isEmpty(this.LJLJJLL)) {
            LIZLLL("impr_id", this.LJLJJLL);
        }
        if ((TextUtils.equals(this.LIZJ, "general_search") || TextUtils.equals(this.LIZJ, "search_result") || TextUtils.equals(this.LIZJ, "trending_page") || TextUtils.equals(this.LIZJ, "others_homepage") || TextUtils.equals(this.LIZJ, "personal_homepage")) && !TextUtils.isEmpty(this.LJJIL)) {
            LIZLLL("search_id", this.LJJIL);
        }
        LIZLLL("is_from_ad", Integer.toString(this.LJL));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJLJLJ);
        sb3.append("");
        LIZLLL("relation_tag", StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(this.LJLLLL)) {
            LIZLLL("slide_type", this.LJLLLL);
        }
        if (!TextUtils.isEmpty(this.LJLLLLLL)) {
            LIZLLL("search_video_method", this.LJLLLLLL);
        }
        if (!TextUtils.isEmpty(this.LJLZ)) {
            LIZLLL("play_video_method", this.LJLZ);
        }
        long j2 = this.LJZ;
        if (j2 != -1) {
            LIZLLL("total_episode", String.valueOf(j2));
        }
        if (!TextUtils.isEmpty(this.LL)) {
            LIZLLL("from_group_id", this.LL);
        }
        if (!TextUtils.isEmpty(this.LLD)) {
            LIZLLL("rank_index", this.LLD);
        }
        if (!TextUtils.isEmpty(this.LJLJLLL)) {
            LIZLLL("fast_type", this.LJLJLLL);
        }
        C1658560t9X c1658560t9X = this.LLF;
        if (c1658560t9X != null) {
            int i3 = c1658560t9X.LIZ;
            if (i3 >= 0) {
                LIZLLL("from_index", String.valueOf(i3));
            }
            int i4 = this.LLF.LIZIZ;
            if (i4 >= 0) {
                LIZLLL("current_index", String.valueOf(i4));
            }
            if (!TextUtils.isEmpty(this.LLF.LIZJ)) {
                LIZLLL("folder_id", this.LLF.LIZJ);
            }
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LIZLLL("tag_id", this.LJLJJI);
        }
        if (!TextUtils.isEmpty(this.LJLLILLLL)) {
            LJ("fresh_tag", this.LJLLILLLL, c8398039t);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJLLI));
        if (!TextUtils.isEmpty(this.LJLLJ)) {
            LIZLLL("is_trailer_prop", this.LJLLJ);
        }
        if (!TextUtils.isEmpty(this.LJLLL)) {
            LIZLLL("trailer_prop_status", this.LJLLL);
        }
        if (!TextUtils.isEmpty(this.LJJJJZ) && TextUtils.equals(this.LIZJ, "homepage_fresh")) {
            LIZLLL("is_insert", this.LJJJJZ);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (this.LJJIIZ != null && TextUtils.equals(this.LIZJ, "single_song") && this.LJJIIZ.getMusic() != null && this.LJJIIZ.getMusic().getKtvMusic() != null) {
            LIZLLL("is_pop_music", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(this.LJJIIZ.getMusic().getKtvMusic().getId())) {
                LIZLLL("pop_music_id", this.LJJIIZ.getMusic().getKtvMusic().getId());
            }
        }
        LIZLLL("is_meteormode", String.valueOf(this.LLFFF));
        if (this.LJJIIZ != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIIZ.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIIZ.boostHistoryId);
        }
        LIZ(new C03CW(this.LJJIIZ, this.LIZJ));
        LIZ(new C1083780eCT(this.LJJIIZ, this.LIZJ));
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        if (CoCreatorUtils.LJ(this.LJJIIZ) && TextUtils.equals(this.LIZJ, "others_homepage") && this.LJJIIZ.getAuthor() != null) {
            LIZLLL("from_homepage_co_author_id", this.LJJIIZ.getAuthor().getUid());
        }
        if (ProfileServiceImpl.LIZ().isUnwatchedCollectionVideo(this.LJJIIZ)) {
            LIZLLL("is_unwatched_collection_video", String.valueOf(1));
        }
        if (C20191713sm.LIZJ()) {
            LIZLLL("previous_enter_from", C20191713sm.LIZ);
            LIZLLL("previous_enter_method", MobEventParamsKey.EnterMethod.getValue());
            LIZLLL("from_group_id", C20191713sm.LIZJ);
        }
        if (!TextUtils.isEmpty(this.LJZI)) {
            LIZLLL("previous_enter_from", this.LJZI);
        }
        if (!TextUtils.isEmpty(this.LJZL)) {
            LIZLLL("previous_enter_method", this.LJZL);
        }
        if (C1093450eS4.LIZIZ(this.LIZJ) || C1093440eS3.LIZIZ(this.LIZJ, this.LJIJJLI)) {
            LIZLLL("is_auto_slide_on", ProfileManager.VERSION);
        }
        if (C1683230tnK.LIZIZ.LJIIL()) {
            LIZLLL("is_small_window", ProfileManager.VERSION);
        }
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.getAnchorInfo() != null && this.LJJIIZ.getAnchorType() == 11002 && this.LJJIIZ.getAnchorInfo().getLogExtra() != null) {
            try {
                map = (HashMap) GsonUtil.fromJson(this.LJJIIZ.getAnchorInfo().getLogExtra(), HashMap.class);
            } catch (JsonSyntaxException | ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.vid111", "bup", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = new HashMap();
            }
            for (Map.Entry entry : map.entrySet()) {
                LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        C1683230tnK.LIZIZ.LJIILIIL(new AObjectS333S0100000_44(this, 17));
    }

    public final void LJJJJIZL(FeedParam feedParam) {
        if (feedParam != null) {
            this.LJIIIZ = feedParam.getCreationId();
        }
    }

    public final void LJJJJLI(C1658560t9X c1658560t9X) {
        this.LLF = c1658560t9X;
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

    public final void LJJJJL(boolean z) {
        String str;
        boolean zLIZIZ = C19PS.LIZIZ(this.LJJIIZ);
        if (!z && !zLIZIZ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        this.LJLI = str;
    }

    public final void LJJJJLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        this.LJLIIIL = StringBuilderCache.release(sb);
    }

    public final void LJJJJJ(Aweme aweme) {
        int followStatus;
        SeriesStatsStruct seriesStatsStruct;
        int i;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LLFFF = aweme.isMeteor;
            this.LJJJJZI = aweme.getAid();
            this.LJLLI = aweme.getAwemeType();
            this.LJJJLIIL = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJJLL = C16EO.LJJIJ(aweme);
            this.LJJLIIIJILLIZJL = C16EO.LJIIJ(aweme);
            this.LJJLIIIJL = aweme.isImage();
            this.LJJLIIIJLJLI = aweme.getRepostFromGroupId();
            this.LJJLIIIJLLLLLLLZ = aweme.getRepostFromUserId();
            if (aweme.getMixInfo() != null) {
                this.LJJLIIJ = aweme.getMixInfo().mixId;
            }
            if (aweme.getSeriesId() != null) {
                this.LJJLJ = aweme.getSeriesId();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    this.LJJLJLI = j;
                    if (j == seriesStatsStruct.updatedToEpisode) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    this.LJJLL = i;
                }
            }
            this.LJLIIL = C10W6.LJIIL(aweme);
            this.LJLIL = C16EO.LJIIL(aweme);
            this.LJLILLLLZI = C16EO.LJIIJJI(aweme);
            this.LJLJJL = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAuthor() != null) {
                followStatus = aweme.getAuthor().getFollowStatus();
            } else {
                followStatus = -2;
            }
            this.LJLJLJ = followStatus;
            if (C0W41.LIZ(aweme) && C1IUN.LIZJ.d(this.LIZJ)) {
                this.LLII = ProfileManager.VERSION;
                VideoAbstract videoAbstract = aweme.videoAbstract;
                if (videoAbstract != null) {
                    this.LLIIII = String.valueOf(videoAbstract.getSectionsType());
                }
                this.LJJIIZI = aweme.getAid();
            }
            if (TextUtils.isEmpty(this.LJIL)) {
                this.LJIL = AbstractC20793016Ib.LJIILLIIL(1, aweme);
            }
            this.LJLJLLL = C16EO.LJIILIIL(aweme);
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null && relationLabel.getType() == 30) {
                this.LJLLILLLL = "tongxiang";
            }
            if (C1322560kPb.LIZIZ(aweme)) {
                LIZLLL("preferences_content", String.valueOf(C1322560kPb.LIZ(aweme)));
            }
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, this);
            this.LJL = CommonAdDataBaseUtils.LJIIIZ(aweme);
            aweme.isFamiliar();
        }
    }

    public final void LJJJJJL(int i, Aweme aweme) {
        int followStatus;
        SeriesStatsStruct seriesStatsStruct;
        int i2;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LLFFF = aweme.isMeteor;
            this.LJJJJZI = aweme.getAid();
            this.LJLLI = aweme.getAwemeType();
            this.LJJJLIIL = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJJLL = AbstractC20793016Ib.LJIIZILJ(i, aweme);
            this.LJJLIIIJILLIZJL = C16EO.LJIIJ(aweme);
            this.LJJLIIIJL = aweme.isImage();
            this.LJJLIIIJL = aweme.isImage();
            this.LJJLIIIJLJLI = aweme.getRepostFromGroupId();
            this.LJJLIIIJLLLLLLLZ = aweme.getRepostFromUserId();
            if (aweme.getMixInfo() != null) {
                this.LJJLIIJ = aweme.getMixInfo().mixId;
            }
            if (aweme.getSeriesId() != null) {
                this.LJJLJ = aweme.getSeriesId();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    this.LJJLJLI = j;
                    if (j == seriesStatsStruct.updatedToEpisode) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    this.LJJLL = i2;
                }
            }
            this.LJLIIL = C10W6.LJIIL(aweme);
            this.LJLIL = C16EO.LJIIL(aweme);
            this.LJLILLLLZI = C16EO.LJIIJJI(aweme);
            this.LJLJJL = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAuthor() != null) {
                followStatus = aweme.getAuthor().getFollowStatus();
            } else {
                followStatus = -2;
            }
            this.LJLJLJ = followStatus;
            this.LJJII = aweme.getFolderId();
            this.LJLJLLL = C16EO.LJIILIIL(aweme);
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null && relationLabel.getType() == 30) {
                this.LJLLILLLL = "tongxiang";
            }
            this.LJL = CommonAdDataBaseUtils.LJIIIZ(aweme);
            aweme.isFamiliar();
        }
    }
}
