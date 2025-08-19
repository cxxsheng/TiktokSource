package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.AnonymousClass0343;
import X.C03CW;
import X.C098T;
import X.C0W41;
import X.C1020780cYr;
import X.C1027220cjF;
import X.C1031290cpo;
import X.C1066960dlL;
import X.C1093580eSH;
import X.C10W6;
import X.C1219100hij;
import X.C1289670jYY;
import X.C1322560kPb;
import X.C13WZ;
import X.C142S;
import X.C14KB;
import X.C1658560t9X;
import X.C1683230tnK;
import X.C16EO;
import X.C183400gP;
import X.C1992407kV;
import X.C1992607kX;
import X.C1IUN;
import X.C20191713sm;
import X.C207688168t;
import X.C21629519e6;
import X.C8200032d;
import X.C8398039t;
import X.InterfaceC1992507kW;
import X.InterfaceC207680168l;
import Y.AObjectS333S0100000_44;
import Y.AObjectS738S0100000_13;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.PlayletVideoPlayTimeEventAwemeExp;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.event.mob.PoiMobParamsService;
import com.ss.android.ugc.aweme.feed.experiment.AwemeShrinkExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedMusicUnavailableMobOptExperiment;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.AnchorCommonStruct;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.slo.VideoClientShowAndroidAB;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel;
import com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.young.SortInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.ImpressionStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class VideoPlayEvent extends CommonMetricsEvent<VideoPlayEvent> {
    public static int LLLI;
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public Integer LJJLI;
    public String LJJLIIIIJ;
    public final String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public int LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public long LJLJI;
    public String LJLJJI;
    public int LJLJJL;
    public String LJLJJLL;
    public int LJLJL;
    public boolean LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public boolean LJLLI;
    public String LJLLILLLL;
    public String LJLLJ;
    public long LJLLL;
    public int LJLLLL;
    public String LJLLLLLL;
    public String LJLZ;
    public String LJZ;
    public String LJZI;
    public int LJZL;
    public String LL;
    public String LLD;
    public String LLF;
    public String LLFF;
    public String LLFFF;
    public String LLFII;
    public String LLFZ;
    public String LLI;
    public String LLIFFJFJJ;
    public String LLII;
    public String LLIIII;
    public String LLIIIILZ;
    public String LLIIIJ;
    public int LLIIIL;
    public List<AnchorCommonStruct> LLIIIZ;
    public String LLIIJI;
    public String LLIIJLIL;
    public C1658560t9X LLIIL;
    public String LLIILII;
    public int LLIILZL;
    public Long LLIIZ;
    public int LLIL;
    public int LLILII;
    public String LLILIL;
    public String LLILL;
    public String LLILLIZIL;
    public int LLILLJJLI;
    public String LLILLL;
    public String LLILZ;
    public String LLILZIL;
    public String LLILZLL;
    public String LLIZ;
    public String LLIZLLLIL;
    public String LLJ;
    public String LLJI;
    public int LLJIJIL;
    public int LLJILJIL;
    public boolean LLJILJILJ;
    public String LLJILLL;
    public int LLJJ;
    public int LLJJI;
    public int LLJJIII;
    public boolean LLJJIJI;
    public int LLJJIJIIJIL;
    public int LLJJIJIL;
    public int LLJJJ;
    public int LLJJJIL;
    public int LLJJJJ;
    public final String LLJJJJJIL;
    public SortInfo LLJJJJLIIL;
    public String LLJJL;
    public String LLJJLIIIJLLLLLLLZ;
    public int LLJL;
    public int LLJLIL;
    public Map<String, String> LLJLILLLLZIIL;
    public JSONObject LLJLL;
    public String LLJLLIL;
    public Map<String, String> LLJLLL;
    public String LLJZ;
    public String LLJZIJLIL;
    public String LLL;
    public int LLLF;
    public String LLLFF;
    public String LLLFFI;
    public int LLLFZ;

    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJIIZI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final String LJJII() {
        return this.LJJJLL;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        String str2;
        MainArchCommon mainArchCommon;
        AnchorInfo anchorInfo;
        String str3;
        int i;
        Aweme aweme;
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LJ("enter_method", this.LJJLJ, InterfaceC1992507kW.LIZ);
        }
        if (!LJJ()) {
            this.LJ.LJFF();
        }
        LJII();
        String str4 = this.LJJLIIIJJI;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("is_private", str4, c8398039t);
        String str5 = this.LJJJLL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str5, c1992407kV);
        LJ("author_id", this.LJJJLZIJ, c1992407kV);
        LJ("player_type", this.LJJJZ, c8398039t);
        LJ("play_sess", this.LJJJJZI, c8398039t);
        LJ("request_id", this.LJJIJLIJ, c1992407kV);
        StringBuilder sb = StringBuilderCache.get();
        C13WZ.a.getClass();
        sb.append(C13WZ.b.get());
        sb.append("");
        LIZLLL("is_weak_net_status", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.LJJJJZ) && TextUtils.equals(this.LIZJ, "homepage_fresh")) {
            LIZLLL("is_insert", this.LJJJJZ);
        }
        if (!TextUtils.isEmpty(this.LLIIIJ) && TextUtils.equals(this.LIZJ, "homepage_fresh")) {
            LJ("display", this.LLIIIJ, c8398039t);
        }
        if (TextUtils.isEmpty(this.LJJIJLIJ) && !TextUtils.isEmpty(this.LJJIJL)) {
            LJ("request_id", this.LJJIJL, c1992407kV);
        }
        if (!TextUtils.isEmpty(this.LJIL)) {
            LJ("order", this.LJIL, c8398039t);
        }
        int i2 = this.LLJJIJIIJIL;
        if (i2 >= 0) {
            LIZLLL("learn_feed_order", String.valueOf(i2));
        }
        if (!TextUtils.isEmpty(this.LLJJJJJIL)) {
            LIZLLL("content_pool", this.LLJJJJJIL);
        }
        LIZLLL("is_study_content", String.valueOf(this.LLJJJJ));
        int i3 = this.LLJJIJIL;
        if (i3 >= 0) {
            LIZLLL("is_related_video", String.valueOf(i3));
        }
        int i4 = this.LLJJJIL;
        if (i4 >= 0) {
            LIZLLL("is_interest_suggested", String.valueOf(i4));
        }
        LJJJJL();
        LJ("feed_count", this.LJJLIIIJILLIZJL, c8398039t);
        LJ("previous_page", this.LJJLIIIJJIZ, c8398039t);
        LJ("previous_page_position", this.LJJLIIIJL, c8398039t);
        LJ("is_photo", this.LJJL, c8398039t);
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        final String str6 = this.LIZ;
        C207688168t c207688168t = new C207688168t(new InterfaceC207680168l(this, str6) { // from class: X.0hXG
            public final String LIZ;
            public final AbstractC20793016Ib<?> LIZIZ;

            @Override // X.InterfaceC207680168l
            public final String getName() {
                return this.LIZ;
            }

            @Override // X.InterfaceC207680168l
            public final JSONObject toJson() {
                Map<String, String> mapEmptyMap = this.LIZIZ.LJIILIIL;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                return new JSONObject(mapEmptyMap);
            }

            @Override // X.InterfaceC207680168l
            public final void put(Object obj) {
                if (obj == null) {
                    return;
                }
                this.LIZIZ.LJ("suffix", String.valueOf(obj), InterfaceC1992507kW.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str6, "event");
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZ = str6;
                this.LIZIZ = this;
            }

            @Override // X.InterfaceC207680168l
            public final void put(String name, Object obj) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.LIZIZ.LJ(name, String.valueOf(obj), InterfaceC1992507kW.LIZ);
            }
        });
        c207688168t.LJI(this.LJJIIZ, "aweme");
        c207688168t.LIZIZ();
        LIZLLL("is_from_ad", Integer.toString(this.LJZL));
        LJ("share_cnt_user_see", this.LLIZ, c8398039t);
        Integer num = this.LJJLI;
        if (num != null) {
            LJ("detail", String.valueOf(num), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("is_auto_play", this.LJJLIIIJ, c8398039t);
        }
        Map<String, String> map = this.LLJLILLLLZIIL;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : this.LLJLILLLLZIIL.entrySet()) {
                LIZLLL(entry.getKey(), entry.getValue());
            }
        }
        if (!TextUtils.isEmpty(this.LJJLIIIIJ)) {
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            LJ("share_mode", "token", c8398039t2);
            LJ("uid", this.LJJLIIIIJ, c8398039t2);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("enter_from_request", this.LJJLIIIJLJLI, InterfaceC1992507kW.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LJ("search_keyword", this.LJJLIIIJLLLLLLLZ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI) && LJJ()) {
            String str7 = this.LJJIIZI;
            C8398039t c8398039t3 = InterfaceC1992507kW.LIZ;
            LJI("search_result_id", str7);
            if (TextUtils.isEmpty(this.LJJIJIIJIL)) {
                LJ("list_item_id", this.LJJJLL, c8398039t3);
            } else {
                LJ("list_item_id", this.LJJIJIIJIL, c8398039t3);
                LJ("search_third_item_id", this.LJJJLL, c8398039t3);
            }
        }
        if (!TextUtils.isEmpty(this.LJJIJ)) {
            LIZLLL("search_list_id", this.LJJIJ);
        }
        if (!TextUtils.isEmpty(this.LJJIJIIJI)) {
            LJ("list_result_type", this.LJJIJIIJI, InterfaceC1992507kW.LIZ);
        }
        if (TextUtils.equals("recommend_page", this.LIZJ) && TextUtils.isEmpty(this.LJJIJLIJ) && (aweme = this.LJJIIZ) != null) {
            this.LJJIJLIJ = aweme.getRequestId();
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(C14KB.LIZ(this.LJJIJLIJ, this.LJJIJL));
            if (!TextUtils.isEmpty(this.LJJIJL)) {
                LIZJ(C14KB.LIZ(this.LJJIJLIJ, this.LJJIJL));
            } else {
                LIZLLL("impr_id", this.LJJIJLIJ);
            }
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        if (iAdAppendLogServiceLJIIIIZZ != null) {
            iAdAppendLogServiceLJIIIIZZ.LIZJ(this.LJJIIZ, this);
        }
        if (ProfileServiceImpl.LIZ().isUnwatchedCollectionVideo(this.LJJIIZ)) {
            LIZLLL("is_unwatched_collection_video", String.valueOf(1));
        }
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && aweme2.getStatistics() != null) {
            LJ("outter_comment_cnt", String.valueOf(this.LJJIIZ.getStatistics().getCommentCount()), InterfaceC1992507kW.LIZ);
        }
        Aweme aweme3 = this.LJJIIZ;
        if (aweme3 != null && aweme3.getRelationLabel() != null && this.LJJIIZ.getRelationLabel().getType() == 102) {
            LJJJJIZL();
        }
        List<AnchorCommonStruct> list = this.LLIIIZ;
        String str8 = ProfileManager.VERSION;
        if (list != null && list.size() > 0 && this.LIZJ.equalsIgnoreCase("anchor_detail")) {
            AnchorCommonStruct anchorCommonStruct = this.LLIIIZ.get(0);
            if (!TextUtils.isEmpty(anchorCommonStruct.getLogExtra())) {
                try {
                    JSONObject jSONObject = new JSONObject(anchorCommonStruct.getLogExtra());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object obj = jSONObject.get(next);
                        if (obj instanceof String) {
                            LIZLLL(next, (String) obj);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.VideoPlayEvent", "bup", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                LIZLLL("anchor_type", "movie");
                LIZLLL("anchor_entry", anchorCommonStruct.getKeyword());
            }
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LJ("account_type", this.LJJLIL, InterfaceC1992507kW.LIZ);
        }
        String strValueOf = String.valueOf(this.LJLJJL);
        C8398039t c8398039t4 = InterfaceC1992507kW.LIZ;
        LJ("is_h265", strValueOf, c8398039t4);
        if ("like".equals(this.LJJLJLI) || "homepage_fresh".equalsIgnoreCase(this.LIZJ) || "poi_page".equalsIgnoreCase(this.LIZJ) || "poi_map".equalsIgnoreCase(this.LIZJ) || TextUtils.equals("homepage_fresh_topic", this.LIZJ) || "homepage_fresh_search".equalsIgnoreCase(this.LIZJ) || "trending_author_page".equalsIgnoreCase(this.LIZJ) || "trending_board_page".equalsIgnoreCase(this.LIZJ) || "ec_impressed_page".equalsIgnoreCase(this.LIZJ) || "fresh_friend_card".equals(this.LIZJ) || "video_reply".equals(this.LIZJ) || "comment_reply".equals(this.LIZJ) || AnonymousClass0343.LIZ(this.LIZJ) || C1027220cjF.LIZIZ().isCommerceVideo(this.LLJJLIIIJLLLLLLLZ)) {
            if ("poi_page".equalsIgnoreCase(this.LIZJ) && TextUtils.isEmpty(this.LJJLJ)) {
                this.LJJLJ = "auto";
            }
            LJ("enter_method", this.LJJLJ, c8398039t4);
        }
        LJ("content_source", this.LJJLJLI, c8398039t4);
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJLL)) {
            LJ("previous_page", "push", c8398039t4);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t4);
        }
        if (this.LLJJIJI) {
            LJ("enter_play_method", "auto_play", c8398039t4);
        } else {
            LJ("enter_play_method", "manul_play", c8398039t4);
        }
        if ((TextUtils.equals(this.LIZJ, "fanstong_homepage") || TextUtils.equals("fanstong_homepage_favourite", this.LIZJ)) && TextUtils.equals(this.LLII, "fans_like")) {
            LJ("enter_play_method", this.LJJLJ, c8398039t4);
            Aweme aweme4 = this.LJJIIZ;
            if (aweme4 != null && (str = aweme4.extraInfo) != null && !str.isEmpty()) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(this.LJJIIZ.extraInfo).optJSONObject("extra_log_info");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            LIZLLL(next2, jSONObjectOptJSONObject.optString(next2));
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.met2.VideoPlayEvent", "bup", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJLJJLL)) {
            LJ("rule_id", this.LJLJJLL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLL)) {
            LJ("impr_type", this.LJJLL, InterfaceC1992507kW.LIZ);
        }
        String strValueOf2 = String.valueOf(this.LJLJL);
        C8398039t c8398039t5 = InterfaceC1992507kW.LIZ;
        LJ("is_auto_rotate", strValueOf2, c8398039t5);
        if (C16EO.LJJIZ(this.LIZJ)) {
            LJ("is_auto_play", (this.LJLJLJ || FreeFlowStrategy.LIZJ().LIZ()) ? ProfileManager.VERSION : "0", c8398039t5);
            LJ("enter_fullscreen", String.valueOf(this.LJJLIIJ), c8398039t5);
            LIZLLL("notice_type", C142S.LIZJ());
            LIZLLL("show_cnt", String.valueOf(C142S.LIZ()));
            LIZLLL("yellow_dot_logid", C142S.LIZIZ());
        }
        if (!TextUtils.isEmpty(this.LJLJLLL)) {
            LJ("is_reposted", ProfileManager.VERSION, c8398039t5);
            LJ("repost_from_group_id", this.LJLJLLL, c8398039t5);
            LJ("repost_from_user_id", this.LJLL, c8398039t5);
            LJ("is_text_empty", this.LJLLI ? ProfileManager.VERSION : "0", c8398039t5);
        }
        if (TextUtils.equals("challenge", this.LIZJ)) {
            LIZLLL("tag_id", this.LJJZZI);
        }
        if (!TextUtils.isEmpty(this.LLJZ)) {
            LIZLLL("has_abstract", this.LLJZ);
        }
        if (!TextUtils.isEmpty(this.LLJZIJLIL)) {
            LIZLLL("has_part", this.LLJZIJLIL);
        }
        if (TextUtils.equals("single_song", this.LIZJ)) {
            LIZLLL("process_id", this.LJJZ);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        String str9 = this.LIZJ;
        new AObjectS738S0100000_13(this, 3);
        TextUtils.equals(str9, "sticker_profile_detail");
        if (!TextUtils.isEmpty(this.LJLLILLLL)) {
            LJ("compilation_id", this.LJLLILLLL, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LJLLJ)) {
            LJ("playlet_id", this.LJLLJ, c8398039t5);
            long j = this.LJLLL;
            if (j > 0) {
                LJ("episode", String.valueOf(j), c8398039t5);
                LJ("new_episode", String.valueOf(this.LJLLLL), c8398039t5);
            }
        }
        if (!TextUtils.isEmpty(this.LJLLLLLL)) {
            LJ("playlet_entrance", this.LJLLLLLL, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LJLZ)) {
            LJ("recom_type", this.LJLZ, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LJZ)) {
            LJ("payment_status", this.LJZ, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LJZI)) {
            LJ("playlet_video_play_method", this.LJZI, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LL)) {
            LJ("carrier_type", this.LL, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLD)) {
            LJ("refer_seed_id", this.LLD, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLF)) {
            LJ("refer_seed_name", this.LLF, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLFF)) {
            LJ("from_group_id", this.LLFF, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLFFF)) {
            LJ("data_type", this.LLFFF, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLFII)) {
            LIZLLL("refer_commodity_id", this.LLFII);
        }
        if (!TextUtils.isEmpty(this.LLJJL)) {
            LIZLLL("sort_method", this.LLJJL);
        }
        if (C1066960dlL.LIZ()) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (this.LJJ.booleanValue()) {
            LIZLLL("is_fullscreen", "0");
        }
        if (!TextUtils.isEmpty(this.LLIIJI)) {
            LIZLLL("is_fresh", this.LLIIJI);
        }
        if (!TextUtils.isEmpty(this.LLIIJLIL)) {
            LIZLLL("trending_rank", this.LLIIJLIL);
        }
        if (!TextUtils.isEmpty(this.LJIIIZ)) {
            LIZLLL("creation_id", this.LJIIIZ);
        }
        if (!TextUtils.isEmpty(this.LLIFFJFJJ)) {
            LIZLLL("region", this.LLIFFJFJJ);
        }
        LIZLLL("play_order", String.valueOf(this.LLIIIL));
        if (!TextUtils.isEmpty(this.LLFZ)) {
            LIZLLL("relation_tag", this.LLFZ);
        }
        appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJI(this.LJJIIZ));
        if (!TextUtils.isEmpty(this.LLILIL)) {
            LIZLLL("collection_type", this.LLILIL);
        }
        if ("collection_poi".equals(this.LIZJ) && (i = this.LLILLJJLI) != -1) {
            LIZLLL("rank", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(this.LLILLIZIL)) {
            LIZLLL("sort_option", this.LLILLIZIL);
        }
        if (!TextUtils.isEmpty(this.LLILL)) {
            LIZLLL("filter_option", this.LLILL);
        }
        if (!TextUtils.isEmpty(this.LLILLL)) {
            LIZLLL("previous_enter_from", this.LLILLL);
        } else if (C20191713sm.LIZJ()) {
            LIZLLL("previous_enter_from", C20191713sm.LIZ());
            LIZLLL("previous_enter_method", MobEventParamsKey.EnterMethod.getValue());
            LIZLLL("from_group_id", C20191713sm.LIZIZ());
        }
        if (!TextUtils.isEmpty(this.LLILZ)) {
            LIZLLL("previous_enter_method", this.LLILZ);
        }
        if (!TextUtils.isEmpty(this.LLILZLL)) {
            LIZLLL("challenge_tab_name", this.LLILZLL);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("eid", null, c8398039t5);
        }
        if (!TextUtils.isEmpty(this.LLIIII)) {
            LIZLLL("follow_status", this.LLIIII);
        }
        if ("compilation_play".equals(this.LIZJ) || "playlist_detail".equals(this.LIZJ)) {
            if (!TextUtils.isEmpty(this.LJL)) {
                LIZLLL("compilation_play_method", this.LJL);
            }
            if (!TextUtils.isEmpty(this.LJLIIL)) {
                LIZLLL("slide_type", this.LJLIIL);
            }
            if (!TextUtils.isEmpty(this.LJLI)) {
                LIZLLL("pre_compilation_id", this.LJLI);
            }
            if (!TextUtils.isEmpty(this.LJLIIIL)) {
                LIZLLL("feed_author_id", this.LJLIIIL);
            }
            if (!TextUtils.isEmpty(null)) {
                LIZLLL("feed_group_id", null);
            }
        }
        if (!TextUtils.isEmpty(this.LJLIL)) {
            LIZLLL("search_video_method", this.LJLIL);
        }
        if (!TextUtils.isEmpty(this.LJLILLLLZI)) {
            LIZLLL("play_video_method", this.LJLILLLLZI);
        }
        long j2 = this.LJLJI;
        if (j2 != -1) {
            LIZLLL("total_episode", String.valueOf(j2));
        }
        if (!TextUtils.isEmpty(this.LJLJJI)) {
            LIZLLL("feed_group_id", this.LJLJJI);
        }
        if (!TextUtils.isEmpty(this.LJJIJL)) {
            LIZLLL("impr_id", this.LJJIJL);
        } else {
            LIZLLL("impr_id", this.LJJIJLIJ);
        }
        if ((TextUtils.equals(this.LIZJ, "general_search") || TextUtils.equals(this.LIZJ, "search_result") || TextUtils.equals(this.LIZJ, "trending_page") || TextUtils.equals(this.LIZJ, "others_homepage") || TextUtils.equals(this.LIZJ, "personal_homepage")) && !TextUtils.isEmpty(this.LJJIL)) {
            LIZLLL("search_id", this.LJJIL);
        }
        if (!TextUtils.isEmpty(this.LLIIIILZ)) {
            LIZLLL("to_user_id", this.LLIIIILZ);
        }
        SmartHARService.Companion.getClass();
        if (C1219100hij.LIZ().enable()) {
            LIZLLL("har_record", String.valueOf(C1219100hij.LIZ().getLastStatus()));
        }
        if (!TextUtils.isEmpty(this.LJJJLIIL)) {
            LIZLLL("content_type", this.LJJJLIIL);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("music_id", null);
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LIZLLL("fast_type", this.LJJZZIII);
        }
        Aweme aweme5 = this.LJJIIZ;
        if (aweme5 != null && aweme5.getAwemeType() == 106) {
            LIZLLL("is_comment_card", ProfileManager.VERSION);
        }
        if (this.LJJIIZ != null && TextUtils.equals(this.LIZJ, "single_song") && this.LJJIIZ.getMusic() != null && this.LJJIIZ.getMusic().getKtvMusic() != null) {
            LIZLLL("is_pop_music", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(this.LJJIIZ.getMusic().getKtvMusic().getId())) {
                LIZLLL("pop_music_id", this.LJJIIZ.getMusic().getKtvMusic().getId());
            }
        }
        if (!TextUtils.isEmpty(this.LLI)) {
            LIZLLL("chat_type", this.LLI);
        }
        SortInfo sortInfo = this.LLJJJJLIIL;
        if (sortInfo != null) {
            LIZLLL("author_tag_1", sortInfo.getAuthorTagV1());
            LIZLLL("author_tag_2", this.LLJJJJLIIL.getAuthorTagV2());
            LIZLLL("item_tag_1", this.LLJJJJLIIL.getItemTagV1());
            LIZLLL("item_tag_2", this.LLJJJJLIIL.getItemTagV2());
        }
        LIZLLL("ugc_to_pgc_meta", "0");
        if ("poi_coi_page".equalsIgnoreCase(this.LIZJ)) {
            LIZLLL("enter_method", "full_screen");
        }
        if (!TextUtils.isEmpty(this.LLIILII)) {
            LJ("fresh_tag", this.LLIILII, c8398039t5);
        }
        LIZLLL("is_fresh_favorite", String.valueOf(this.LLIILZL));
        Long l = this.LLIIZ;
        if (l != null) {
            LIZLLL("favorite_num", String.valueOf(l));
        }
        LIZLLL("aweme_type", String.valueOf(this.LLILII));
        if (!TextUtils.isEmpty(this.LLIZLLLIL)) {
            LIZLLL("is_trailer_prop", this.LLIZLLLIL);
        }
        if (!TextUtils.isEmpty(this.LLJ)) {
            LIZLLL("trailer_prop_status", this.LLJ);
        }
        if (!TextUtils.isEmpty(this.LLJI)) {
            LIZLLL("rank_index", this.LLJI);
        }
        if (!TextUtils.isEmpty(this.LLILZIL)) {
            LIZLLL("content_rank_index", this.LLILZIL);
        }
        LIZLLL("is_from_familiar_cache", String.valueOf(this.LLJIJIL));
        String str10 = this.LLJILLL;
        if (str10 != null) {
            LIZLLL("is_publish_at_video", str10);
        }
        if (TextUtils.equals(this.LIZJ, "homepage_hot")) {
            LIZLLL("video_play_action", String.valueOf(this.LLJJ));
        }
        int i5 = this.LLJJI;
        if (i5 > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i5));
        }
        LIZLLL("is_meteormode", String.valueOf(this.LLJJIII));
        LIZLLL("meet_video_client_show", C183400gP.LIZ() ? ProfileManager.VERSION : "0");
        LIZLLL("meet_video_client_show_android", ((Boolean) VideoClientShowAndroidAB.LIZ.getValue()).booleanValue() ? ProfileManager.VERSION : "0");
        LIZLLL("draw_order", String.valueOf(this.LLJJJ));
        Aweme aweme6 = this.LJJIIZ;
        if (aweme6 != null && (str3 = aweme6.recommendInfo) != null) {
            LIZLLL("recommend_info", str3);
        }
        if (TextUtils.equals(this.LIZJ, "homepage_fresh") && this.LLJILJILJ) {
            LIZLLL("is_nearby_first_video", ProfileManager.VERSION);
            int i6 = this.LLJILJIL;
            if (i6 == 1) {
                LIZLLL("is_nearby_preload", ProfileManager.VERSION);
            } else if (i6 == 2) {
                LIZLLL("is_nearby_cache", ProfileManager.VERSION);
            } else {
                LIZLLL("is_nearby_preload", "0");
                LIZLLL("is_nearby_cache", "0");
            }
        }
        LIZLLL("dy_q", String.valueOf(this.LLLFZ));
        if (this.LJJIIZ != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIIZ.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIIZ.boostHistoryId);
        }
        LIZ(new C03CW(this.LJJIIZ, this.LIZJ));
        if (((Boolean) PlayletVideoPlayTimeEventAwemeExp.LIZ.getValue()).booleanValue()) {
            LIZ(new C8200032d(this.LJJIIZ));
        }
        int i7 = this.LLJL;
        if (i7 >= 0) {
            LIZLLL("is_from_sort", String.valueOf(i7));
        }
        int i8 = this.LLJLIL;
        if (i8 >= 0) {
            LIZLLL("shown_on_other_pages", String.valueOf(i8));
        }
        JSONObject jSONObject2 = this.LLJLL;
        if (jSONObject2 != null) {
            Iterator<String> itKeys3 = jSONObject2.keys();
            while (itKeys3.hasNext()) {
                String next3 = itKeys3.next();
                LJ(next3, this.LLJLL.optString(next3), InterfaceC1992507kW.LIZ);
            }
        }
        Map<String, String> map2 = this.LLJLLL;
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, String> entry2 : this.LLJLLL.entrySet()) {
                LIZLLL(entry2.getKey(), entry2.getValue());
            }
        }
        if (!TextUtils.isEmpty(this.LLJLLIL)) {
            LJ("is_original", this.LLJLLIL, InterfaceC1992507kW.LIZ);
        }
        Map<String, String> map3 = this.LLJLLL;
        if (map3 != null && !map3.isEmpty()) {
            for (Map.Entry<String, String> entry3 : this.LLJLLL.entrySet()) {
                LIZLLL(entry3.getKey(), entry3.getValue());
            }
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        if (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_follow") || TextUtils.equals(this.LIZJ, "homepage_hot") || TextUtils.equals(this.LIZJ, "homepage_familiar")) {
            Aweme aweme7 = this.LJJIIZ;
            C1289670jYY.LJFF(aweme7 == null ? "" : aweme7.getAid());
        }
        Aweme aweme8 = this.LJJIIZ;
        if (aweme8 != null && (anchorInfo = aweme8.getAnchorInfo()) != null && (anchorInfo.getType().intValue() == AnchorBusinessType.MICRO_APP.getTYPE() || anchorInfo.getType().intValue() == AnchorBusinessType.ARTICLE.getTYPE())) {
            LIZLLL("miniapp_anchor_type", anchorInfo.getType().toString());
        }
        if (MuteModeService.LIZIZ.LIZIZ()) {
            this.LLLF = 1;
        }
        LIZLLL("is_silence_mode", String.valueOf(this.LLLF));
        if (TextUtils.equals(this.LIZJ, "push") && !TextUtils.isEmpty(this.LLL)) {
            LIZLLL("is_l_push", this.LLL);
        }
        if (AutoPlayViewModel.al1(this.LIZJ) || RevisitAutoPlayViewModel.Zk1(this.LIZJ, this.LJIJJLI)) {
            LIZLLL("is_auto_slide_on", ProfileManager.VERSION);
        }
        C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
        if (c1683230tnK.LJIIL()) {
            LIZLLL("is_small_window", ProfileManager.VERSION);
        }
        Aweme aweme9 = this.LJJIIZ;
        if (aweme9 != null && (mainArchCommon = aweme9.mainArchCommon) != null && mainArchCommon.hasTranscribe) {
            LIZLLL("if_ai_text", ProfileManager.VERSION);
        }
        Aweme aweme10 = this.LJJIIZ;
        if (aweme10 != null) {
            if (aweme10.fakeHorizontalInfo == null) {
                str8 = "0";
            }
            LIZLLL("is_fake_horizontal", str8);
        }
        if (FeedMusicUnavailableMobOptExperiment.LIZ() && (str2 = this.LLLFF) != null) {
            LIZLLL("if_available", str2);
            String str11 = this.LLLFFI;
            if (str11 != null && !str11.isEmpty()) {
                LIZLLL("not_available_reason", this.LLLFFI);
            }
        }
        Aweme aweme11 = this.LJJIIZ;
        if (aweme11 != null && aweme11.getMobParams() != null && TextUtils.equals(this.LJJIIZ.getMobParams().get("share_feed_extra"), "token_link")) {
            LIZLLL("enter_from", this.LJJIIZ.getMobParams().get("share_feed_extra"));
        }
        c1683230tnK.LJIILIIL(new AObjectS333S0100000_44(this, 14));
        LJIIIIZZ();
        C1658560t9X c1658560t9X = this.LLIIL;
        if (c1658560t9X != null) {
            if (c1658560t9X.LIZJ() >= 0) {
                LIZLLL("from_index", String.valueOf(this.LLIIL.LIZJ()));
            }
            if (this.LLIIL.LIZ() >= 0) {
                LIZLLL("current_index", String.valueOf(this.LLIIL.LIZ()));
            }
            if (!TextUtils.isEmpty(this.LLIIL.LIZIZ())) {
                LIZLLL("folder_id", this.LLIIL.LIZIZ());
            }
        }
        Aweme aweme12 = this.LJJIIZ;
        if (aweme12 != null && !TextUtils.isEmpty(aweme12.diggBtnType)) {
            LIZLLL("digg_btn_type", this.LJJIIZ.diggBtnType);
        }
        IInfoService iInfoServiceInfoService = IExternalService.Companion.getOrDefault().infoService();
        Aweme aweme13 = this.LJJIIZ;
        iInfoServiceInfoService.setLastPlayVideoInfo(aweme13, this.LIZJ, aweme13 != null ? aweme13.getUploadMiscInfoStructStr() : "");
    }

    @Override // com.ss.android.ugc.aweme.metrics.CommonMetricsEvent
    public final boolean LJJ() {
        return TextUtils.isEmpty(this.LLJZ);
    }

    public final void LJJJJIZL() {
        this.LJJLIL = "at";
    }

    public VideoPlayEvent() {
        super("video_play");
        this.LJJL = "0";
        this.LJJLIIIJ = "";
        this.LJJLIIIJJI = "";
        this.LJJLIIJ = 1;
        this.LLIL = -1;
        this.LLILLJJLI = -1;
        this.LLJJI = -1;
        this.LLJJIJIIJIL = -1;
        this.LLJJIJIL = -1;
        this.LLJJJIL = -1;
        this.LLJJJJJIL = "";
        this.LLJL = -1;
        this.LLJLIL = -1;
        this.LLJLLIL = "";
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_play");
        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 16));
    }

    public final void LJJJJLL() {
        try {
            if (Settings.System.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "accelerometer_rotation") == 0) {
                this.LJLJL = 0;
            } else {
                this.LJLJL = 1;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met2.VideoPlayEvent", "updateIsAutoRotate", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJJJJL() {
        if (TextUtils.equals(this.LIZJ, "homepage_hot") && this.LLIL >= 0) {
            if (AwemeShrinkExperiment.LIZIZ()) {
                C1031290cpo c1031290cpo = C1031290cpo.LIZ;
                int i = this.LLIL + C1020780cYr.LIZ;
                c1031290cpo.getClass();
                C1031290cpo.LIZJ = Math.max(C1031290cpo.LIZJ, i);
                int i2 = this.LLIL + C1031290cpo.LIZIZ + C1020780cYr.LIZ;
                String strValueOf = String.valueOf(i2);
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                LJ("impr_order", strValueOf, c8398039t);
                LJ("last_impr_order", String.valueOf(LLLI), c8398039t);
                LLLI = i2;
                return;
            }
            C1031290cpo c1031290cpo2 = C1031290cpo.LIZ;
            int i3 = this.LLIL;
            c1031290cpo2.getClass();
            C1031290cpo.LIZJ = Math.max(C1031290cpo.LIZJ, i3);
            int i4 = this.LLIL + C1031290cpo.LIZIZ;
            String strValueOf2 = String.valueOf(i4);
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            LJ("impr_order", strValueOf2, c8398039t2);
            LJ("last_impr_order", String.valueOf(LLLI), c8398039t2);
            LLLI = i4;
        }
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIILIIL(Aweme aweme) {
        super.LJIILIIL(aweme);
        if (TextUtils.isEmpty(this.LJIIJJI)) {
            this.LJIIJJI = AbstractC20793016Ib.LJIILLIIL(1, aweme);
        }
    }

    public final void LJJJJLI(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_ec_shopping") && JSONObjectProtectorUtils.getString(jSONObject, "is_ec_shopping").equals(ProfileManager.VERSION)) {
                this.LLJLL = jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.VideoPlayEvent", "setEcParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public VideoPlayEvent(int i) {
        super("video_play_from_push");
        this.LJJL = "0";
        this.LJJLIIIJ = "";
        this.LJJLIIIJJI = "";
        this.LJJLIIJ = 1;
        this.LLIL = -1;
        this.LLILLJJLI = -1;
        this.LLJJI = -1;
        this.LLJJIJIIJIL = -1;
        this.LLJJIJIL = -1;
        this.LLJJJIL = -1;
        this.LLJJJJJIL = "";
        this.LLJL = -1;
        this.LLJLIL = -1;
        this.LLJLLIL = "";
        this.LJ = PoiMobParamsService.LIZJ().LIZIZ("video_play");
        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 13));
    }

    public final void LJJJJJ(Aweme aweme) {
        String str;
        String str2;
        String str3;
        SeriesStatsStruct seriesStatsStruct;
        int i;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LLJJIII = aweme.isMeteor;
            this.LJJJLIIL = aweme.getLiveType();
            this.LJJJLL = aweme.getAid();
            this.LLILII = aweme.getAwemeType();
            this.LJJJLZIJ = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJIJLIJ = C16EO.LJJIJ(aweme);
            String str4 = "0";
            if (!C21629519e6.LJJJIL(aweme)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.LJJL = str;
            this.LJJLL = C16EO.LJIIJ(aweme);
            this.LJLJLJ = aweme.isImage();
            this.LJLJLLL = aweme.getRepostFromGroupId();
            this.LJLL = aweme.getRepostFromUserId();
            this.LJLLI = C098T.LIZ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJLLILLLL = aweme.getMixInfo().mixId;
            }
            if (aweme.getSeriesId() != null) {
                this.LJLLJ = aweme.getSeriesId();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    this.LJLLL = j;
                    if (j == seriesStatsStruct.updatedToEpisode) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    this.LJLLLL = i;
                }
            }
            C10W6.LJIIL(aweme);
            C16EO.LJIIL(aweme);
            aweme.getSource();
            C16EO.LJIIJJI(aweme);
            this.LLFZ = C16EO.LJJIIJ(aweme);
            this.LLIIII = "";
            if (aweme.getStatistics() != null) {
                this.LLIZ = String.valueOf(aweme.getStatistics().getShareCount());
            }
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            this.LJJZZIII = C16EO.LJIILIIL(aweme);
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null && relationLabel.getType() == 30) {
                this.LLIILII = "tongxiang";
            }
            if (!PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            this.LJJLIIIJJI = str2;
            if (!aweme.isAd()) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            LIZLLL("is_ad", str3);
            if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                LIZLLL("cid", AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId().toString());
            }
            if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                LIZLLL("ad_type", String.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getAdType()));
            } else {
                LIZLLL("ad_type", "0");
            }
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, this);
            this.LJZL = CommonAdDataBaseUtils.LJIIIZ(aweme);
            SafetyControlManager.LIZ.getClass();
            this.LLLFZ = SafetyControlManager.LIZIZ(aweme);
            this.LLJIJIL = aweme.isFromFamiliarCache();
            aweme.isFamiliar();
            this.LLJILJIL = aweme.nearbyVideoType;
            this.LLJILJILJ = aweme.isNearbyFirstVideo;
            if (C1IUN.LIZJ.d(this.LIZJ)) {
                if (C0W41.LIZ(aweme)) {
                    this.LLJZ = ProfileManager.VERSION;
                    VideoAbstract videoAbstract = aweme.videoAbstract;
                    if (videoAbstract != null) {
                        this.LLJZIJLIL = String.valueOf(videoAbstract.getSectionsType());
                    }
                }
                this.LJJIIZI = aweme.getAid();
            }
            if (!C21629519e6.LJJJJZ(aweme)) {
                str4 = ProfileManager.VERSION;
            }
            this.LLJLLIL = str4;
            FamiliarTabService.INSTANCE.getCurrentAwemeUnreadType(aweme);
            ImpressionStruct impressionStruct = aweme.impressionData;
            if (impressionStruct != null) {
                try {
                    LIZLLL("impression_data", GsonUtil.toJson(impressionStruct));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met2.VideoPlayEvent", "aw", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        if (C1322560kPb.LIZIZ(aweme)) {
            LIZLLL("preferences_content", String.valueOf(C1322560kPb.LIZ(aweme)));
        }
        LJJJJLL();
    }

    public final void LJJJJJL(int i, Aweme aweme) {
        String str;
        String str2;
        SeriesStatsStruct seriesStatsStruct;
        int i2;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LLJJIII = aweme.isMeteor;
            this.LJJJLIIL = aweme.getLiveType();
            this.LLILII = aweme.getAwemeType();
            this.LJJJLL = aweme.getAid();
            this.LJJJLZIJ = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJIJLIJ = AbstractC20793016Ib.LJIIZILJ(i, aweme);
            String strLJIILLIIL = AbstractC20793016Ib.LJIILLIIL(i, aweme);
            this.LJIL = strLJIILLIIL;
            if (TextUtils.isEmpty(strLJIILLIIL)) {
                this.LJIL = AbstractC20793016Ib.LJIILLIIL(1, aweme);
            }
            this.LJJLIIIJILLIZJL = String.valueOf(aweme.getFeedCount());
            String str3 = "0";
            if (!C21629519e6.LJJJIL(aweme)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            this.LJJL = str;
            this.LJLJLJ = C21629519e6.LJJJIL(aweme);
            this.LJJLL = C16EO.LJIIJ(aweme);
            this.LJLJLJ = aweme.isImage();
            this.LJLJLLL = aweme.getRepostFromGroupId();
            this.LJLL = aweme.getRepostFromUserId();
            this.LJLLI = C098T.LIZ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJLLILLLL = aweme.getMixInfo().mixId;
            }
            if (aweme.getSeriesId() != null) {
                this.LJLLJ = aweme.getSeriesId();
                SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
                if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                    long j = seriesStatsStruct.currentEpisode;
                    this.LJLLL = j;
                    if (j == seriesStatsStruct.updatedToEpisode) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    this.LJLLLL = i2;
                }
            }
            C10W6.LJIIL(aweme);
            C16EO.LJIIL(aweme);
            aweme.getSource();
            C16EO.LJIIJJI(aweme);
            this.LLFZ = C16EO.LJJIIJ(aweme);
            this.LLIIII = "";
            this.LJJI = C16EO.LJJIII(aweme);
            this.LJJIFFI = C16EO.LJJIIJZLJL(aweme);
            if (aweme.getAnchors() != null) {
                this.LLIIIZ = aweme.getAnchors();
            }
            this.LJJZZIII = C16EO.LJIILIIL(aweme);
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                this.LLIZ = String.valueOf(statistics.getShareCount());
            }
            if (aweme.getCoverLabels() != null && aweme.getCoverLabels().size() > 0 && aweme.getCoverLabels().get(0).getLabelType() == 1 && aweme.getMusicStarter() == null && !aweme.isEffectDesigner()) {
                LIZLLL("friend_label", ProfileManager.VERSION);
            }
            aweme.getRelationLabel();
            if (!PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            this.LJJLIIIJJI = str2;
            if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                LIZLLL("cid", AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId().toString());
            }
            if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                LIZLLL("ad_type", String.valueOf(AwemeRawAdExtensions.LIZIZ(aweme).getAdType()));
            } else {
                LIZLLL("ad_type", "0");
            }
            AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, this);
            this.LJZL = CommonAdDataBaseUtils.LJIIIZ(aweme);
            SafetyControlManager.LIZ.getClass();
            this.LLLFZ = SafetyControlManager.LIZIZ(aweme);
            this.LLJIJIL = aweme.isFromFamiliarCache();
            aweme.isFamiliar();
            this.LLJILJIL = aweme.nearbyVideoType;
            this.LLJILJILJ = aweme.isNearbyFirstVideo;
            if (!C21629519e6.LJJJJZ(aweme)) {
                str3 = ProfileManager.VERSION;
            }
            this.LLJLLIL = str3;
            FamiliarTabService.INSTANCE.getCurrentAwemeUnreadType(aweme);
            ImpressionStruct impressionStruct = aweme.impressionData;
            if (impressionStruct != null) {
                try {
                    LIZLLL("impression_data", GsonUtil.toJson(impressionStruct));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met2.VideoPlayEvent", "aw", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        LJJJJLL();
    }
}
