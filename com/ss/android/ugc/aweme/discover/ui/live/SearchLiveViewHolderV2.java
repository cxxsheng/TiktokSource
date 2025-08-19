package com.ss.android.ugc.aweme.discover.ui.live;

import X.AbstractC874830YDm;
import X.C0BEF;
import X.C0Y11;
import X.C0Y5X;
import X.C0Y9M;
import X.C0YBF;
import X.C0YBP;
import X.C0YBQ;
import X.C0YC1;
import X.C0YDB;
import X.C0YEU;
import X.C0YFI;
import X.C0YFS;
import X.C0YGL;
import X.C0YHO;
import X.C0YHP;
import X.C0YJ0;
import X.C14HI;
import X.C19321610bj;
import X.C19442610vF;
import X.C1B0H;
import X.C21629419e5;
import X.C2249061Cth;
import X.C300580BjZ;
import X.C615610NyW;
import X.C860360XiJ;
import X.C861680XkR;
import X.C862750XmA;
import X.C870560Xyl;
import X.C873890Y9w;
import X.C874810YDk;
import X.C875860YHl;
import X.C878160YQh;
import X.C905010ZVo;
import X.C921650Zyy;
import X.C930860aDp;
import X.C938603ev;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import X.InterfaceC19443610vP;
import X.InterfaceC872300Y3t;
import X.InterfaceC909240Zex;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Outline;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.IPullData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUiConfig;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.discover.widget.SearchFollowUserBtn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LiveUserAdapter;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.EnterPersonalDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveCoverInfoMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkEpisodeEndPageShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowCoverClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveWindowShowMobEvent;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchLiveViewHolderV2 extends SearchBaseLiveViewHolder implements C0YHP, C0YJ0 {
    public static final /* synthetic */ int T = 0;
    public String A;
    public boolean B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9547J;
    public final Lazy K;
    public Object L;
    public boolean M;
    public User N;

    /* renamed from: O, reason: collision with root package name */
    public float f9548O;
    public int P;
    public boolean Q;
    public final Lazy R;
    public JSONObject S;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC872300Y3t f9549m;
    public final SearchIntermediateViewModel n;
    public SearchLiveStruct o;
    public Room p;
    public final Lazy q;
    public final DmtTextView r;
    public final SearchFollowUserBtn s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f9550t;
    public final FrameLayout u;
    public final C0YC1 v;
    public final MentionTextView w;
    public float x;
    public float y;
    public C0YBP z;

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public final C930860aDp C2() {
        return (C930860aDp) this.R.getValue();
    }

    @Override // X.C0YAG, X.InterfaceC872110Y3a
    public final void LJJLI() {
        super.LJJLI();
        this.u.setVisibility(8);
        this.u.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder, X.C0YAG
    public final void s2() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = this.n;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            super.s2();
        }
    }

    public final void I2() {
        this.Q = true;
        Room room = this.p;
        if (room != null && room.isVsLive()) {
            C930860aDp c930860aDpC2 = C2();
            c930860aDpC2.getClass();
            VsLiveSdkEpisodeEndPageShowMobEvent vsLiveSdkEpisodeEndPageShowMobEvent = new VsLiveSdkEpisodeEndPageShowMobEvent(0);
            c930860aDpC2.LIZ(vsLiveSdkEpisodeEndPageShowMobEvent);
            vsLiveSdkEpisodeEndPageShowMobEvent.LJZI();
            vsLiveSdkEpisodeEndPageShowMobEvent.LJJJLZIJ("live_cell");
            vsLiveSdkEpisodeEndPageShowMobEvent.LJJI("vs_window_type", "preview_steam");
            Intrinsics.checkNotNull(vsLiveSdkEpisodeEndPageShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            JSONObject jSONObject = this.S;
            if (jSONObject != null) {
                C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(vsLiveSdkEpisodeEndPageShowMobEvent, 35));
            }
            vsLiveSdkEpisodeEndPageShowMobEvent.post();
        }
    }

    public final void K2() {
        String string;
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(LJJJIL());
        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(j2()));
        String str = "0";
        searchResultClickMobEvent.LJLLI("0");
        searchResultClickMobEvent.LJZ("live_ing");
        searchResultClickMobEvent.LJJIJIIJI(LJJJIL().LJII);
        Room room = this.p;
        if (room != null) {
            string = Long.valueOf(room.getId()).toString();
        } else {
            string = null;
        }
        searchResultClickMobEvent.LJJLIIIJJIZ(string);
        searchResultClickMobEvent.LJJI("button_type", "click_into_live");
        if (this.B) {
            str = ProfileManager.VERSION;
        }
        searchResultClickMobEvent.LJLL(str);
        searchResultClickMobEvent.LJLLLL(this.A);
        JSONObject jSONObject = this.S;
        if (jSONObject != null) {
            C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(searchResultClickMobEvent, 41));
        }
        L2(searchResultClickMobEvent);
        searchResultClickMobEvent.post();
    }

    public final void O2() {
        this.y = this.x / this.f9548O;
        FrameLayout frameLayout = this.u;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = (int) this.y;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f9550t.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.width = (int) this.x;
        marginLayoutParams.height = (int) (this.y + this.C);
        this.f9550t.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0YFV
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(GlobalContext.getContext(), 4.0f));
            }
        });
        this.f9550t.setClipToOutline(true);
    }

    public final JSONObject A2() throws JSONException {
        String groupId;
        Aweme liveAweme;
        String creativeIdStr;
        Aweme liveAweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme liveAweme3;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme liveAweme4;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
        jSONObject.put("search_id", LJJJIL().LJIIL);
        SearchLiveStruct searchLiveStruct = this.o;
        String creativeIdStr2 = null;
        if (searchLiveStruct != null && (liveAweme4 = searchLiveStruct.getLiveAweme()) != null) {
            groupId = liveAweme4.getGroupId();
        } else {
            groupId = null;
        }
        jSONObject.put("search_result_id", groupId);
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        jSONObject.put("enter_from", LJJJIL().LJII);
        jSONObject.put("token_type", "live_ing");
        JSONObject jSONObject2 = this.S;
        if (jSONObject2 != null) {
            C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(jSONObject, 34));
        }
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null) {
            liveAweme = searchLiveStruct2.getLiveAweme();
        } else {
            liveAweme = null;
        }
        if (D2(liveAweme)) {
            jSONObject.put("search_enter_from_merge", "search_result_live");
            SearchLiveStruct searchLiveStruct3 = this.o;
            if (searchLiveStruct3 != null && (liveAweme3 = searchLiveStruct3.getLiveAweme()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(liveAweme3)) != null) {
                creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            jSONObject.put("search_result_id", creativeIdStr);
            SearchLiveStruct searchLiveStruct4 = this.o;
            if (searchLiveStruct4 != null && (liveAweme2 = searchLiveStruct4.getLiveAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme2)) != null) {
                creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr();
            }
            jSONObject.put("value", creativeIdStr2);
            jSONObject.put("is_ad", "true");
            jSONObject.put("search_jump", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public void N2() throws JSONException {
        String idString;
        Long lValueOf;
        String requestId;
        String groupId;
        Aweme liveAweme;
        com.bytedance.android.live.base.model.user.User owner;
        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
        livesdkLiveShowMobEvent.LJLJLJ(LJJJIL().LJII);
        livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
        Room room = this.p;
        User author = null;
        if (room != null && (owner = room.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        livesdkLiveShowMobEvent.LJJJJIZL(idString);
        Room room2 = this.p;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
        livesdkLiveShowMobEvent.LJLJL();
        livesdkLiveShowMobEvent.LJJJJI("click");
        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null && (liveAweme = searchLiveStruct.getLiveAweme()) != null) {
            requestId = liveAweme.getRequestId();
        } else {
            requestId = null;
        }
        livesdkLiveShowMobEvent.LJJJI(requestId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        Aweme aweme = this.k;
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            groupId = "";
        }
        jSONObject.put("search_result_id", groupId);
        JSONObject jSONObject2 = this.S;
        if (jSONObject2 != null) {
            C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(jSONObject, 37));
        }
        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        livesdkLiveShowMobEvent.post();
        C0YGL c0ygl = (C0YGL) this.q.getValue();
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        }
        c0ygl.LIZ(author);
        ((C0YGL) this.q.getValue()).LIZLLL(new ACListenerS40S0100000_2(this, 1881));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, new ACListenerS40S0100000_2(this, 1882));
    }

    public final void J2() {
        User author;
        Integer numValueOf;
        String groupId;
        String string;
        User author2;
        Room roomLIZ;
        String requestId;
        Aweme liveAweme;
        String logExtra;
        Aweme liveAweme2;
        String aid;
        Aweme liveAweme3;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.k;
        String uid = null;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        String str = ProfileManager.VERSION;
        if (author != null && !TextUtils.isEmpty(author.getUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            sb.append(author.getUid());
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("enter_from", "live_search");
            c1b0h.LIZIZ("sec_user_id", author.getSecUid());
            String str2 = "";
            if (TextUtils.isEmpty(author.getRequestId())) {
                requestId = "";
            } else {
                requestId = author.getRequestId();
            }
            c1b0h.LIZIZ("enter_from_request_id", requestId);
            c1b0h.LIZIZ("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ("search_result_live")));
            JSONObject jSONObjectA2 = A2();
            try {
                jSONObjectA2.put("pipeline_version", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.sea147", "onicnacl", "java/lang/Exception", ProfileManager.VERSION);
            }
            SearchLiveStruct searchLiveStruct = this.o;
            if (searchLiveStruct != null) {
                liveAweme = searchLiveStruct.getLiveAweme();
            } else {
                liveAweme = null;
            }
            if (D2(liveAweme)) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectA2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                SearchLiveStruct searchLiveStruct2 = this.o;
                if (searchLiveStruct2 != null && (liveAweme3 = searchLiveStruct2.getLiveAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme3)) != null) {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } else {
                    logExtra = null;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    new LinkedHashMap().put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("log_extra", logExtra);
                    jSONObject2.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    jSONObject.put("event_params", jSONObject2);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ut.pro110", "generatePersonalEventJsonMap", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                c1b0h.LIZIZ("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                SearchLiveStruct searchLiveStruct3 = this.o;
                if (searchLiveStruct3 != null && (liveAweme2 = searchLiveStruct3.getLiveAweme()) != null && (aid = liveAweme2.getAid()) != null) {
                    str2 = aid;
                }
                c1b0h.LIZIZ("source_aid", str2);
            } else {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectA2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                c1b0h.LIZIZ("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)));
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(i2(), c1b0h.LIZJ());
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJJIJIIJI(LJJJIL().LJII);
        searchResultClickMobEventLIZIZ.LJZ("live_ing");
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_name");
        SearchLiveStruct searchLiveStruct4 = this.o;
        if (searchLiveStruct4 != null) {
            numValueOf = Integer.valueOf(searchLiveStruct4.rank);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        Aweme aweme2 = this.k;
        if (aweme2 != null) {
            groupId = aweme2.getGroupId();
        } else {
            groupId = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(groupId);
        Aweme aweme3 = this.k;
        if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
            string = Long.valueOf(roomLIZ.getId()).toString();
        } else {
            string = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJJIZ(string);
        if (!this.B) {
            str = "0";
        }
        searchResultClickMobEventLIZIZ.LJLL(str);
        JSONObject jSONObject4 = this.S;
        if (jSONObject4 != null) {
            C0YBQ.LIZ(jSONObject4, new ALambdaS958S0100000_21(searchResultClickMobEventLIZIZ, 36));
        }
        L2(searchResultClickMobEventLIZIZ);
        searchResultClickMobEventLIZIZ.post();
        EnterPersonalDetailMobEvent enterPersonalDetailMobEvent = new EnterPersonalDetailMobEvent(LJJJIL());
        enterPersonalDetailMobEvent.LJJIJIIJI(LJJJIL().LJII);
        Aweme aweme4 = this.k;
        if (aweme4 != null && (author2 = aweme4.getAuthor()) != null) {
            uid = author2.getUid();
        }
        enterPersonalDetailMobEvent.LJJI("to_user_id", uid);
        enterPersonalDetailMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(A2()));
        enterPersonalDetailMobEvent.post();
    }

    @Override // X.C0YJ0
    public final void LLLLIILL(JSONObject jSONObject) {
        this.S = jSONObject;
    }

    @Override // X.C0YJ0
    public final void v(C0YBP c0ybp) {
        this.z = c0ybp;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJJII(param);
        param.LJIL = new ALambdaS905S0100000_21(this, 113);
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C0YHO.d.getClass();
        this.P = C0YHO.e;
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null) {
            M2(searchLiveStruct);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            C878160YQh.LIZ.LIZ(LJJJIL());
        }
    }

    public static boolean D2(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (awemeRawAdLIZIZ == null || aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 10 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    public final void L2(BaseSearchResultMobEvent baseSearchResultMobEvent) {
        Aweme liveAweme;
        String logExtra;
        String creativeIdStr;
        Aweme liveAweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr2;
        Aweme liveAweme3;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme liveAweme4;
        AwemeRawAd awemeRawAdLIZIZ3;
        SearchLiveStruct searchLiveStruct = this.o;
        if (searchLiveStruct != null) {
            liveAweme = searchLiveStruct.getLiveAweme();
        } else {
            liveAweme = null;
        }
        if (D2(liveAweme)) {
            baseSearchResultMobEvent.LJJI("result_source", "ad");
            SearchLiveStruct searchLiveStruct2 = this.o;
            String str = "";
            if (searchLiveStruct2 == null || (liveAweme4 = searchLiveStruct2.getLiveAweme()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(liveAweme4)) == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
                logExtra = "";
            }
            baseSearchResultMobEvent.LJJI("log_extra", logExtra);
            SearchLiveStruct searchLiveStruct3 = this.o;
            if (searchLiveStruct3 == null || (liveAweme3 = searchLiveStruct3.getLiveAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(liveAweme3)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            baseSearchResultMobEvent.LJJI("value", creativeIdStr);
            SearchLiveStruct searchLiveStruct4 = this.o;
            if (searchLiveStruct4 != null && (liveAweme2 = searchLiveStruct4.getLiveAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme2)) != null && (creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                str = creativeIdStr2;
            }
            baseSearchResultMobEvent.LJJI("search_result_id", str);
            baseSearchResultMobEvent.LJJI("token_type", "live_ing_ad");
        }
    }

    public void F2(Aweme aweme) throws JSONException {
        String idString;
        Long lValueOf;
        String requestId;
        Aweme liveAweme;
        com.bytedance.android.live.base.model.user.User owner;
        String idString2;
        Long lValueOf2;
        String requestId2;
        ILinkerDetail linkerDetail;
        Aweme liveAweme2;
        com.bytedance.android.live.base.model.user.User owner2;
        String groupId = null;
        playModes = null;
        List<Long> playModes = null;
        if (C860360XiJ.LIZ && aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = LJJJIL().LJII;
            liveLogParamLJFF.LIZIZ = "live_cell";
            Room room = this.p;
            if (room != null && (owner2 = room.getOwner()) != null) {
                idString2 = owner2.getIdString();
            } else {
                idString2 = null;
            }
            liveLogParamLJFF.LIZJ("anchor_id", idString2);
            Room room2 = this.p;
            if (room2 != null) {
                lValueOf2 = Long.valueOf(room2.getId());
            } else {
                lValueOf2 = null;
            }
            liveLogParamLJFF.LIZJ("room_id", String.valueOf(lValueOf2));
            liveLogParamLJFF.LIZJ("search_keyword", LJJJIL().LJFF);
            liveLogParamLJFF.LIZJ("account_type", "click");
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("search_id", LJJJIL().LJIIL);
            liveLogParamLJFF.LIZJ("search_type", LJJJIL().LIZLLL);
            SearchLiveStruct searchLiveStruct = this.o;
            if (searchLiveStruct != null && (liveAweme2 = searchLiveStruct.getLiveAweme()) != null) {
                requestId2 = liveAweme2.getRequestId();
            } else {
                requestId2 = null;
            }
            liveLogParamLJFF.LIZJ("request_id", requestId2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_id", LJJJIL().LJIIL);
            jSONObject.put("search_result_id", aweme.getGroupId());
            jSONObject.put("search_keyword", LJJJIL().LJFF);
            jSONObject.put("enter_from", LJJJIL().LJII);
            jSONObject.put("token_type", "live_ing");
            JSONObject jSONObject2 = this.S;
            if (jSONObject2 != null) {
                C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(jSONObject, 35));
            }
            liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null && (linkerDetail = liveRoom.getLinkerDetail()) != null) {
                playModes = linkerDetail.getPlayModes();
            }
            if (playModes != null && playModes.contains(20L)) {
                liveLogParamLJFF.LIZJ("is_share_screen", ProfileManager.VERSION);
            } else {
                liveLogParamLJFF.LIZJ("is_share_screen", "0");
            }
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
            return;
        }
        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
        livesdkLiveShowMobEvent.LJLJLJ(LJJJIL().LJII);
        livesdkLiveShowMobEvent.LJJJLZIJ("live_cell");
        Room room3 = this.p;
        if (room3 != null && (owner = room3.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        livesdkLiveShowMobEvent.LJJJJIZL(idString);
        Room room4 = this.p;
        if (room4 != null) {
            lValueOf = Long.valueOf(room4.getId());
        } else {
            lValueOf = null;
        }
        livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
        livesdkLiveShowMobEvent.LJLJL();
        livesdkLiveShowMobEvent.LJJJJI("click");
        livesdkLiveShowMobEvent.LJLL(this.p);
        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
        livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null && (liveAweme = searchLiveStruct2.getLiveAweme()) != null) {
            requestId = liveAweme.getRequestId();
        } else {
            requestId = null;
        }
        livesdkLiveShowMobEvent.LJJJI(requestId);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("search_id", LJJJIL().LJIIL);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        }
        jSONObject3.put("search_result_id", groupId);
        JSONObject jSONObject4 = this.S;
        if (jSONObject4 != null) {
            C0YBQ.LIZ(jSONObject4, new ALambdaS941S0100000_4(jSONObject3, 36));
        }
        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        livesdkLiveShowMobEvent.post();
    }

    public final void M2(SearchLiveStruct searchLiveStruct) throws NumberFormatException {
        ILiveCoreSDKData.IDisplay display;
        String size;
        int iIndexOf$default;
        float scaleWidth;
        String title;
        String title2;
        ViewParent parent;
        LivePlayerView playerView;
        SearchLiveView searchLiveViewW2;
        C0Y9M dataProvider;
        InterfaceC909240Zex interfaceC909240Zex;
        LivePlayerView playerView2;
        IRenderView renderView;
        C0Y9M dataProvider2;
        InterfaceC909240Zex interfaceC909240Zex2;
        C0Y9M dataProvider3;
        InterfaceC909240Zex interfaceC909240Zex3;
        LivePlayerView playerView3;
        IRenderView renderView2;
        View selfView;
        int scaleWidth2;
        int scaleHeight;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        Aweme liveAweme;
        IRoom liveRoom;
        IBaseStreamUrl streamUrl2;
        ILiveCoreSDKData liveCoreSDKData2;
        IPullData pullData;
        int iCoerceAtMost = this.P;
        SearchLiveStruct searchLiveStruct2 = this.o;
        ViewGroup.LayoutParams layoutParams = null;
        if (searchLiveStruct2 != null && (liveAweme = searchLiveStruct2.getLiveAweme()) != null && (liveRoom = liveAweme.getLiveRoom()) != null && (streamUrl2 = liveRoom.getStreamUrl()) != null && (liveCoreSDKData2 = streamUrl2.getLiveCoreSDKData()) != null && (pullData = liveCoreSDKData2.getPullData()) != null) {
            display = pullData.getDisplay();
        } else {
            display = null;
        }
        Room room = this.p;
        if (room != null && (streamUrl = room.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null) {
            size = liveCoreSDKData.getSize();
        } else {
            size = null;
        }
        int length = -1;
        if (size != null) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) size, 'x', 0, false, 6, (Object) null);
            length = size.length();
        } else {
            iIndexOf$default = -1;
        }
        float f = 0.0f;
        float f2 = 0.75f;
        if (display != null && display.getScaleWidth() > 0 && display.getScaleWidth() > 0) {
            scaleWidth = display.getScaleWidth() / display.getScaleHeight();
        } else if (!TextUtils.isEmpty(size) && iIndexOf$default > 0 && iIndexOf$default < length - 1) {
            Intrinsics.checkNotNull(size);
            float f3 = Integer.parseInt(size.subSequence(0, iIndexOf$default).toString());
            int i = Integer.parseInt(size.subSequence(iIndexOf$default + 1, length).toString());
            if (f3 != 0.0f && i != 0) {
                scaleWidth = f3 / i;
            } else {
                scaleWidth = 0.0f;
            }
        } else {
            scaleWidth = 0.75f;
        }
        this.f9548O = scaleWidth;
        if (scaleWidth > 1.78f) {
            f2 = 1.78f;
        } else if (scaleWidth >= 0.75f) {
            f2 = scaleWidth;
        }
        this.f9548O = f2;
        if (f2 > 1.0f && this.B) {
            this.f9548O = 1.0f;
            w2().getLiveCore().setFitType(1);
        } else {
            w2().getLiveCore().setFitType(0);
        }
        if (this.f9548O != 1.78f) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, (int) C938603ev.LIZ(480));
        }
        this.x = iCoerceAtMost - UIUtils.dip2Px(getContext(), 32.0f);
        Room room2 = this.p;
        if (room2 != null && room2.getVRType() != 0) {
            if (display != null) {
                scaleWidth2 = display.getScaleWidth();
                scaleHeight = display.getScaleHeight();
            } else {
                scaleWidth2 = 0;
                scaleHeight = 0;
            }
            float f4 = this.f9548O;
            if (f4 != 0.0f) {
                f = this.x / f4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finalRatio: ");
            sb.append(this.f9548O);
            sb.append(" finalWidth: ");
            sb.append(this.x);
            sb.append(" finalHeight: ");
            sb.append(f);
            sb.append(" scaleWidth: ");
            sb.append(scaleWidth2);
            sb.append(" scaleHeight: ");
            sb.append(scaleHeight);
            CrashlyticsWrapper.log(4, "LiveVRMonitor_general_search_live", StringBuilderCache.release(sb));
        }
        O2();
        Room room3 = this.p;
        if (room3 != null) {
            title = room3.getTitle();
        } else {
            title = null;
        }
        if (TextUtils.isEmpty(title)) {
            this.w.setVisibility(8);
        } else if (C873890Y9w.LIZ(false)) {
            C870560Xyl.LIZJ(this.w, searchLiveStruct.getLiveAweme(), LJJJIL().LJ, LJJJIL().LJFF, j2(), 9, this.x, UIUtils.dip2Px(getContext(), 24.0f), 1);
        } else {
            MentionTextView mentionTextView = this.w;
            Room room4 = this.p;
            if (room4 != null) {
                title2 = room4.getTitle();
            } else {
                title2 = null;
            }
            mentionTextView.setText(title2);
        }
        SearchLiveView searchLiveViewW22 = w2();
        if (searchLiveViewW22 != null && (dataProvider3 = searchLiveViewW22.getDataProvider()) != null && (interfaceC909240Zex3 = dataProvider3.h) != null && (playerView3 = interfaceC909240Zex3.getPlayerView()) != null && (renderView2 = playerView3.getRenderView()) != null && (selfView = renderView2.getSelfView()) != null) {
            parent = selfView.getParent();
        } else {
            parent = null;
        }
        SearchLiveView searchLiveViewW23 = w2();
        if (searchLiveViewW23 != null && (dataProvider2 = searchLiveViewW23.getDataProvider()) != null && (interfaceC909240Zex2 = dataProvider2.h) != null) {
            playerView = interfaceC909240Zex2.getPlayerView();
        } else {
            playerView = null;
        }
        if (Intrinsics.areEqual(parent, playerView) && (searchLiveViewW2 = w2()) != null && (dataProvider = searchLiveViewW2.getDataProvider()) != null && (interfaceC909240Zex = dataProvider.h) != null && (playerView2 = interfaceC909240Zex.getPlayerView()) != null && (renderView = playerView2.getRenderView()) != null) {
            ViewGroup.LayoutParams layoutParams2 = renderView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = (int) this.x;
                layoutParams2.height = (int) this.y;
                layoutParams = layoutParams2;
            }
            renderView.setLayoutParams(layoutParams);
        }
    }

    public void f1(SearchLiveStruct searchLiveStruct, String str) throws JSONException, NumberFormatException {
        Room roomLIZ;
        Integer commodityStyleVersion;
        C874810YDk c874810YDk;
        boolean z;
        User userLiveUserToDouyinUser;
        String str2;
        Integer numValueOf;
        Long lValueOf;
        String groupId;
        String str3;
        String idString;
        Long lValueOf2;
        String requestId;
        ImageModel imageModel;
        ImageModel imageModel2;
        String str4;
        Integer numValueOf2;
        Room room;
        C300580BjZ liveHashTagInfo;
        String str5;
        C300580BjZ liveHashTagInfo2;
        Aweme liveAweme;
        com.bytedance.android.live.base.model.user.User owner;
        String nickName;
        com.bytedance.android.live.base.model.user.User owner2;
        com.bytedance.android.live.base.model.user.User owner3;
        String strLIZIZ;
        SearchCommonCommodityBar searchCommonCommodityBar;
        Aweme liveAweme2;
        Aweme liveAweme3;
        Aweme liveAweme4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        C0YFI c0yfiLIZ;
        if (searchLiveStruct == null) {
            return;
        }
        this.o = searchLiveStruct;
        this.C = 0;
        Aweme liveAweme5 = searchLiveStruct.getLiveAweme();
        Integer numValueOf3 = null;
        if (liveAweme5 != null) {
            roomLIZ = AwemeUtilsKt.LIZ(liveAweme5);
        } else {
            roomLIZ = null;
        }
        this.p = roomLIZ;
        if (roomLIZ == null) {
            return;
        }
        Aweme liveAweme6 = searchLiveStruct.getLiveAweme();
        if (liveAweme6 != null) {
            u2(liveAweme6);
        }
        this.w.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse));
        M2(searchLiveStruct);
        SearchLiveUiConfig uiControlInfo = searchLiveStruct.getUiControlInfo();
        if (uiControlInfo != null) {
            commodityStyleVersion = uiControlInfo.getCommodityStyleVersion();
        } else {
            commodityStyleVersion = null;
        }
        C875860YHl c875860YHl = C875860YHl.LIZ;
        List commodityList = searchLiveStruct.commodityList;
        Intrinsics.checkNotNullExpressionValue(commodityList, "commodityList");
        List<SearchCommodityAwemeExtra> listLIZJ = C875860YHl.LIZJ(commodityList);
        Object obj = searchLiveStruct.searchExtraInAweme;
        if (obj instanceof C874810YDk) {
            c874810YDk = (C874810YDk) obj;
        } else {
            c874810YDk = null;
        }
        if (this.D) {
            ((SearchCommonCommodityBar) this.H.getValue()).LIZ.setVisibility(8);
        }
        if (this.E) {
            ((SearchCommonCommodityBar) this.I.getValue()).LIZ.setVisibility(8);
        }
        if (this.F) {
            ((SearchCommonCommodityBar) this.f9547J.getValue()).LIZ.setVisibility(8);
        }
        if (this.G) {
            ((SearchCommonCommodityBar) this.K.getValue()).LIZ.setVisibility(8);
        }
        if (this.o != null) {
            if (c874810YDk != null && (c0yfiLIZ = c874810YDk.LIZ()) != null) {
                strLIZIZ = c0yfiLIZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            this.A = strLIZIZ;
            if (((ArrayList) listLIZJ).isEmpty()) {
                this.B = false;
            } else {
                this.B = true;
                ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.bottomMargin = (int) C938603ev.LIZ(10);
                }
                if (commodityStyleVersion != null && commodityStyleVersion.intValue() == 1) {
                    this.w.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060096));
                    this.w.setTextSize(14.0f);
                    ViewGroup.LayoutParams layoutParams2 = this.w.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.bottomMargin = (int) C938603ev.LIZ(6);
                    }
                    ArrayList arrayList = new ArrayList();
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(listLIZJ, 0);
                    if (orNull != null) {
                        arrayList.add(orNull);
                    }
                    SearchCommonCommodityBar searchCommonCommodityBar2 = (SearchCommonCommodityBar) this.H.getValue();
                    SearchLiveStruct searchLiveStruct2 = this.o;
                    if (searchLiveStruct2 != null) {
                        liveAweme4 = searchLiveStruct2.getLiveAweme();
                    } else {
                        liveAweme4 = null;
                    }
                    searchCommonCommodityBar2.LIZ(liveAweme4, arrayList, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 30), AFLambdaS482S0000000_21.get$arr$(9));
                    ((SearchCommonCommodityBar) this.H.getValue()).LIZ.setVisibility(0);
                } else if (commodityStyleVersion != null && commodityStyleVersion.intValue() == 2) {
                    this.w.setTextSize(15.0f);
                    SearchCommonCommodityBar searchCommonCommodityBar3 = (SearchCommonCommodityBar) this.I.getValue();
                    SearchLiveStruct searchLiveStruct3 = this.o;
                    if (searchLiveStruct3 != null) {
                        liveAweme3 = searchLiveStruct3.getLiveAweme();
                    } else {
                        liveAweme3 = null;
                    }
                    z = true;
                    searchCommonCommodityBar3.LIZ(liveAweme3, listLIZJ, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 31), AFLambdaS482S0000000_21.get$arr$(9));
                    ((SearchCommonCommodityBar) this.I.getValue()).LIZ.setVisibility(0);
                } else {
                    z = true;
                    if (commodityStyleVersion != null && commodityStyleVersion.intValue() == 3) {
                        this.w.setTextSize(15.0f);
                        if (this.f9548O < 1.0f) {
                            this.C = 0;
                            ((SearchCommonCommodityBar) this.f9547J.getValue()).LIZ.setBackgroundResource(R.color.__res_0x7f060095);
                            searchCommonCommodityBar = (SearchCommonCommodityBar) this.f9547J.getValue();
                        } else {
                            this.C = (int) C938603ev.LIZ(69);
                            ((SearchCommonCommodityBar) this.K.getValue()).LIZ.setBackgroundResource(R.color.__res_0x7f060040);
                            searchCommonCommodityBar = (SearchCommonCommodityBar) this.K.getValue();
                        }
                        O2();
                        SearchLiveStruct searchLiveStruct4 = this.o;
                        if (searchLiveStruct4 != null) {
                            liveAweme2 = searchLiveStruct4.getLiveAweme();
                        } else {
                            liveAweme2 = null;
                        }
                        searchCommonCommodityBar.LIZ(liveAweme2, listLIZJ, c874810YDk, LJJJIL(), new ALambdaS958S0100000_21(this, 32), AFLambdaS482S0000000_21.get$arr$(9));
                        searchCommonCommodityBar.LIZ.setVisibility(0);
                    }
                }
            }
            z = true;
        } else {
            z = true;
        }
        Room room2 = this.p;
        if (room2 != null && (owner3 = room2.getOwner()) != null) {
            userLiveUserToDouyinUser = LiveUserAdapter.LIZ().liveUserToDouyinUser(owner3);
        } else {
            userLiveUserToDouyinUser = null;
        }
        this.N = userLiveUserToDouyinUser;
        this.s.setVisibility(8);
        C2().LIZ = this.p;
        C2().LIZIZ = LJJJIL();
        N2();
        Aweme liveAweme7 = searchLiveStruct.getLiveAweme();
        if (liveAweme7 != null) {
            this.v.LIZ(liveAweme7);
        }
        DmtTextView dmtTextView = this.r;
        if (dmtTextView != null) {
            Room room3 = this.p;
            if (room3 != null && (owner2 = room3.getOwner()) != null) {
                nickName = owner2.getNickName();
            } else {
                nickName = null;
            }
            dmtTextView.setText(nickName);
        }
        Aweme liveAweme8 = searchLiveStruct.getLiveAweme();
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        if (liveAweme8 != null && liveAweme8.isLive() == z) {
            str2 = "live_ing";
        } else {
            str2 = "live_video";
        }
        searchResultShowMobEventLIZJ.LJZ(str2);
        SearchLiveStruct searchLiveStruct5 = this.o;
        if (searchLiveStruct5 != null) {
            numValueOf = Integer.valueOf(searchLiveStruct5.rank);
        } else {
            numValueOf = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIJ(numValueOf);
        String str6 = "0";
        searchResultShowMobEventLIZJ.LJLLI("0");
        Room room4 = this.p;
        if (room4 != null) {
            lValueOf = Long.valueOf(room4.getId());
        } else {
            lValueOf = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJJIZ(String.valueOf(lValueOf));
        if (liveAweme8 != null) {
            groupId = liveAweme8.getGroupId();
        } else {
            groupId = null;
        }
        searchResultShowMobEventLIZJ.LJLI(groupId);
        SearchLiveStruct searchLiveStruct6 = this.o;
        if (searchLiveStruct6 != null) {
            str3 = searchLiveStruct6.resultSource;
        } else {
            str3 = null;
        }
        searchResultShowMobEventLIZJ.LJLZ(str3);
        if (this.B) {
            str6 = ProfileManager.VERSION;
        }
        searchResultShowMobEventLIZJ.LJLL(str6);
        searchResultShowMobEventLIZJ.LJLLLL(this.A);
        JSONObject jSONObject = this.S;
        if (jSONObject != null) {
            C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(searchResultShowMobEventLIZJ, 37));
        }
        L2(searchResultShowMobEventLIZJ);
        searchResultShowMobEventLIZJ.post();
        Room room5 = this.p;
        if (room5 != null && room5.isVsLive() == z) {
            VsLiveSdkLiveShowMobEvent vsLiveSdkLiveShowMobEventLIZIZ = C2().LIZIZ();
            vsLiveSdkLiveShowMobEventLIZIZ.LJZI();
            vsLiveSdkLiveShowMobEventLIZIZ.LJJJLZIJ("others_photo");
            JSONObject jSONObject2 = this.S;
            if (jSONObject2 != null) {
                C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(vsLiveSdkLiveShowMobEventLIZIZ, 38));
            }
            vsLiveSdkLiveShowMobEventLIZIZ.post();
            VsLiveSdkLiveShowMobEvent vsLiveSdkLiveShowMobEventLIZIZ2 = C2().LIZIZ();
            vsLiveSdkLiveShowMobEventLIZIZ2.LJZI();
            vsLiveSdkLiveShowMobEventLIZIZ2.LJJJLZIJ("live_cell");
            JSONObject jSONObject3 = this.S;
            if (jSONObject3 != null) {
                C0YBQ.LIZ(jSONObject3, new ALambdaS958S0100000_21(vsLiveSdkLiveShowMobEventLIZIZ2, 39));
            }
            vsLiveSdkLiveShowMobEventLIZIZ2.post();
            C930860aDp c930860aDpC2 = C2();
            c930860aDpC2.getClass();
            VsLiveSdkLiveWindowShowMobEvent vsLiveSdkLiveWindowShowMobEvent = new VsLiveSdkLiveWindowShowMobEvent(0);
            c930860aDpC2.LIZ(vsLiveSdkLiveWindowShowMobEvent);
            vsLiveSdkLiveWindowShowMobEvent.LJZI();
            vsLiveSdkLiveWindowShowMobEvent.LJJJLZIJ("live_cell");
            vsLiveSdkLiveWindowShowMobEvent.LJJI("vs_window_type", "preview_steam");
            Intrinsics.checkNotNull(vsLiveSdkLiveWindowShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            JSONObject jSONObject4 = this.S;
            if (jSONObject4 != null) {
                C0YBQ.LIZ(jSONObject4, new ALambdaS958S0100000_21(vsLiveSdkLiveWindowShowMobEvent, 40));
            }
            vsLiveSdkLiveWindowShowMobEvent.post();
        } else {
            F2(liveAweme8);
        }
        LivesdkLiveCoverInfoMobEvent livesdkLiveCoverInfoMobEvent = new LivesdkLiveCoverInfoMobEvent();
        livesdkLiveCoverInfoMobEvent.LJLJLJ(LJJJIL().LJII);
        livesdkLiveCoverInfoMobEvent.LJJJLZIJ("live_cover");
        Room room6 = this.p;
        if (room6 != null && (owner = room6.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        livesdkLiveCoverInfoMobEvent.LJJJJIZL(idString);
        Room room7 = this.p;
        if (room7 != null) {
            lValueOf2 = Long.valueOf(room7.getId());
        } else {
            lValueOf2 = null;
        }
        livesdkLiveCoverInfoMobEvent.LJLJLLL(String.valueOf(lValueOf2));
        livesdkLiveCoverInfoMobEvent.LJLJL();
        SearchLiveStruct searchLiveStruct7 = this.o;
        if (searchLiveStruct7 != null && (liveAweme = searchLiveStruct7.getLiveAweme()) != null) {
            requestId = liveAweme.getRequestId();
        } else {
            requestId = null;
        }
        livesdkLiveCoverInfoMobEvent.LJJJI(requestId);
        JSONObject jSONObject5 = new JSONObject();
        try {
            Room room8 = this.p;
            if (room8 != null && room8.getLiveHashTagInfo() != null && (room = this.p) != null && (liveHashTagInfo = room.getLiveHashTagInfo()) != null && (str5 = liveHashTagInfo.LIZIZ) != null && str5.length() != 0) {
                Room room9 = this.p;
                if (room9 != null) {
                    liveHashTagInfo2 = room9.getLiveHashTagInfo();
                } else {
                    liveHashTagInfo2 = null;
                }
                jSONObject5.put("challenge_info", liveHashTagInfo2);
            } else {
                Room room10 = this.p;
                if (room10 != null) {
                    str4 = room10.contentTag;
                } else {
                    str4 = null;
                }
                jSONObject5.put("content_tag", str4);
            }
            Room room11 = this.p;
            if (room11 == null || room11.operationLabel == null) {
                if (room11 != null) {
                    numValueOf2 = Integer.valueOf(room11.getUserCount());
                } else {
                    numValueOf2 = null;
                }
                jSONObject5.put("user_count", numValueOf2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.sea147", "mlivcari", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        livesdkLiveCoverInfoMobEvent.LJJI("basic_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
        Room room12 = this.p;
        if (room12 != null) {
            if (room12.operationLabel != null) {
                if (room12 != null && (imageModel2 = room12.operationLabel) != null) {
                    numValueOf3 = Integer.valueOf(imageModel2.getImageType());
                }
                livesdkLiveCoverInfoMobEvent.LJJI("sub_info", String.valueOf(numValueOf3));
            } else {
                if (room12 != null && (imageModel = room12.contentLabel) != null) {
                    numValueOf3 = Integer.valueOf(imageModel.getImageType());
                }
                livesdkLiveCoverInfoMobEvent.LJJI("main_info", String.valueOf(numValueOf3));
            }
        } else {
            livesdkLiveCoverInfoMobEvent.LJJI("main_info", String.valueOf(numValueOf3));
        }
        livesdkLiveCoverInfoMobEvent.post();
    }

    public final void G2(Aweme aweme, String buttonType, Map commodityClickParams) {
        String str;
        Integer numValueOf;
        Long lValueOf;
        String groupId;
        String str2;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(commodityClickParams, "commodityClickParams");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
        if (aweme != null && aweme.isLive()) {
            str = "live_ing";
        } else {
            str = "live_video";
        }
        searchResultClickMobEventLIZIZ.LJZ(str);
        SearchLiveStruct searchLiveStruct = this.o;
        String str3 = null;
        if (searchLiveStruct != null) {
            numValueOf = Integer.valueOf(searchLiveStruct.rank);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        String str4 = "0";
        searchResultClickMobEventLIZIZ.LJLLI("0");
        Room room = this.p;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJJIZ(String.valueOf(lValueOf));
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        searchResultClickMobEventLIZIZ.LJLI(groupId);
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null) {
            str3 = searchLiveStruct2.resultSource;
        }
        searchResultClickMobEventLIZIZ.LJLZ(str3);
        if (!this.B) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        searchResultClickMobEventLIZIZ.LJLL(str2);
        searchResultClickMobEventLIZIZ.LJLLLL(this.A);
        searchResultClickMobEventLIZIZ.appendExtraParams(commodityClickParams);
        SearchResultClickMobEvent searchResultClickMobEvent = searchResultClickMobEventLIZIZ;
        JSONObject jSONObject = this.S;
        if (jSONObject != null) {
            C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(searchResultClickMobEvent, 33));
        }
        Intrinsics.checkNotNull(searchResultClickMobEvent);
        L2(searchResultClickMobEvent);
        searchResultClickMobEvent.post();
        Room room2 = this.p;
        if (room2 != null && room2.isVsLive()) {
            C930860aDp c930860aDpC2 = C2();
            c930860aDpC2.getClass();
            VsLiveSdkLiveWindowCoverClickMobEvent vsLiveSdkLiveWindowCoverClickMobEvent = new VsLiveSdkLiveWindowCoverClickMobEvent(0);
            c930860aDpC2.LIZ(vsLiveSdkLiveWindowCoverClickMobEvent);
            vsLiveSdkLiveWindowCoverClickMobEvent.LJZI();
            vsLiveSdkLiveWindowCoverClickMobEvent.LJJJLZIJ("live_cell");
            vsLiveSdkLiveWindowCoverClickMobEvent.LJJI("vs_window_type", "preview_steam");
            Intrinsics.checkNotNull(vsLiveSdkLiveWindowCoverClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
            if (this.Q) {
                str4 = ProfileManager.VERSION;
            }
            vsLiveSdkLiveWindowCoverClickMobEvent.LJJI("is_episode_end_page", str4);
            JSONObject jSONObject2 = this.S;
            if (jSONObject2 != null) {
                C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(vsLiveSdkLiveWindowCoverClickMobEvent, 34));
            }
            vsLiveSdkLiveWindowCoverClickMobEvent.post();
        }
    }

    public final void x2(String enterMethod, SearchCommodityAwemeExtra searchCommodityAwemeExtra, boolean z) {
        String aid;
        Aweme liveAweme;
        Aweme liveAweme2;
        Aweme liveAweme3;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme liveAweme4;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C0YBP c0ybp = this.z;
        if (c0ybp != null) {
            c0ybp.LLLIIIIL();
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        C878160YQh.LIZ.LIZ(itemMobParamLJJJIL);
        Bundle bundle = new Bundle();
        JSONObject jSONObjectA2 = A2();
        SearchLiveStruct searchLiveStruct = this.o;
        String logExtra = null;
        if (searchLiveStruct != null && (liveAweme4 = searchLiveStruct.getLiveAweme()) != null) {
            aid = liveAweme4.getAid();
        } else {
            aid = null;
        }
        bundle.putString("id", aid);
        bundle.putString("video_from", "from_search_live");
        bundle.putInt("page_type", 9);
        if (TextUtils.equals(LJJJIL().LJII, "search_order_center_ecom_live_channel")) {
            bundle.putString("enter_from", "search_order_center_ecom_live_channel");
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ecom_scene_id", LJJJIL().LJJJZ);
            bundle.putString("tracker_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } else {
            bundle.putString("enter_from", "search_result_live");
            bundle.putString("refer", "search_result_live");
        }
        bundle.putString("search_id", itemMobParamLJJJIL.LJIIL);
        bundle.putString("search_keyword", itemMobParamLJJJIL.LJFF);
        bundle.putInt("search_result_level", 1);
        C0Y5X.LIZ.getClass();
        bundle.putString("search_type", C0YEU.LIZ(9));
        bundle.putString("live_enter_method", enterMethod);
        bundle.putString("enter_method", enterMethod);
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectA2));
        SearchLiveStruct searchLiveStruct2 = this.o;
        if (searchLiveStruct2 != null) {
            liveAweme = searchLiveStruct2.getLiveAweme();
        } else {
            liveAweme = null;
        }
        C905010ZVo.LIZ(bundle, liveAweme);
        C0YDB.LIZ(bundle, w2().getLiveCore().getPaidLiveStatus());
        if (z || searchCommodityAwemeExtra != null) {
            bundle.putString("pop_goods_detail", "0");
            bundle.putString("should_not_show_panel", "0");
            bundle.putString("from_click_live_commodity", ProfileManager.VERSION);
            if (searchCommodityAwemeExtra != null) {
                bundle.putString("product_id", searchCommodityAwemeExtra.getProductId());
                JSONObject jSONObject2 = this.S;
                if (jSONObject2 != null) {
                    C0YBQ.LIZ(jSONObject2, new ALambdaS941S0100000_4(bundle, 33));
                }
            }
        }
        String identifier = this.f9549m.getIdentifier();
        if (identifier == null) {
            identifier = "";
        }
        bundle.putString("search_share_id", identifier);
        SearchLiveStruct searchLiveStruct3 = this.o;
        if (searchLiveStruct3 != null) {
            liveAweme2 = searchLiveStruct3.getLiveAweme();
        } else {
            liveAweme2 = null;
        }
        if (D2(liveAweme2)) {
            SearchLiveStruct searchLiveStruct4 = this.o;
            if (searchLiveStruct4 != null && (liveAweme3 = searchLiveStruct4.getLiveAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme3)) != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            }
            bundle.putString("log_extra", logExtra);
        }
        String string = bundle.getString("enter_from", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = bundle.getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C615610NyW.LIZIZ(this.itemView, jSONObjectA2, null, null, string, string2, null, null, "c0.d0", "live", null, true);
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        FragmentActivity fragmentActivityI2 = i2();
        View view = this.itemView;
        detailFeedManager.getClass();
        DetailFeedManager.LIZ().launchActivityUseScaleAnimForLive(fragmentActivityI2, bundle, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveViewHolderV2(final View itemView, InterfaceC872300Y3t provider, C0Y11 playVideoObserver, a0 scrollStateManager, SearchIntermediateViewModel searchIntermediateViewModel) {
        super(itemView, provider, playVideoObserver, scrollStateManager);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        this.f9549m = provider;
        this.n = searchIntermediateViewModel;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 737));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o86);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.r = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ch8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SearchFollowUserBtn searchFollowUserBtn = (SearchFollowUserBtn) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.s = searchFollowUserBtn;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f9550t = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.u = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.v = new C0YC1(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.w = (MentionTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 64));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 65));
        this.f9547J = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 67));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, itemView, 66));
        this.f9548O = 1.0f;
        this.P = C14HI.LIZIZ(itemView.getContext(), null, null);
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(336));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 1878));
        C0Y9M dataProvider = w2().getDataProvider();
        dataProvider.n = new C0YBF() { // from class: com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2$2$1
            @Override // X.C0YBF
            public final void LIZ(long j) {
                Room room;
                String imprId;
                LogPbBean logPbBean;
                if (j > 0 && (room = this.LIZ.p) != null && room.isVsLive()) {
                    C930860aDp c930860aDpC2 = this.LIZ.C2();
                    c930860aDpC2.getClass();
                    VsLiveSdkLiveWindowDurationMobEvent vsLiveSdkLiveWindowDurationMobEvent = new VsLiveSdkLiveWindowDurationMobEvent(0);
                    ItemMobParam itemMobParam = c930860aDpC2.LIZIZ;
                    if (itemMobParam != null && (logPbBean = itemMobParam.LJIILL) != null) {
                        imprId = logPbBean.getImprId();
                    } else {
                        imprId = null;
                    }
                    vsLiveSdkLiveWindowDurationMobEvent.LJJJI(imprId);
                    c930860aDpC2.LIZ(vsLiveSdkLiveWindowDurationMobEvent);
                    vsLiveSdkLiveWindowDurationMobEvent.LJZI();
                    vsLiveSdkLiveWindowDurationMobEvent.LJJJLZIJ("live_cell");
                    vsLiveSdkLiveWindowDurationMobEvent.LJJI("vs_window_type", "preview_steam");
                    Intrinsics.checkNotNull(vsLiveSdkLiveWindowDurationMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
                    vsLiveSdkLiveWindowDurationMobEvent.LJJI("duration", String.valueOf(j));
                    JSONObject jSONObject = this.LIZ.S;
                    if (jSONObject != null) {
                        C0YBQ.LIZ(jSONObject, new ALambdaS958S0100000_21(vsLiveSdkLiveWindowDurationMobEvent, 28));
                    }
                    vsLiveSdkLiveWindowDurationMobEvent.post();
                }
            }
        };
        dataProvider.o = new AbstractC874830YDm() { // from class: X.0YDl
            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void LIZJ() {
                this.a.Q = false;
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
            public final void onFinish() {
                this.a.I2();
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                SearchLiveView searchLiveViewW2 = this.a.w2();
                if (searchLiveViewW2 != null) {
                    searchLiveViewW2.refreshStreamUrl(iRoom);
                }
            }

            @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                if (1 == i) {
                    this.a.v.LIZIZ.setVisibility(8);
                    return;
                }
                TextView textView = this.a.v.LIZJ.c;
                if (textView != null) {
                    textView.setText(str);
                }
                this.a.v.LIZIZ.setVisibility(0);
            }
        };
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) searchFollowUserBtn, (InterfaceC19442910vI) new C19321610bj() { // from class: com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2.3
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 14;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "search_result_live";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return "click_follow";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str;
                String string;
                String str2;
                Intrinsics.checkNotNullParameter(user, "user");
                if (user.getFollowStatus() == 0) {
                    str = "follow";
                } else {
                    str = "follow_cancel";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LIZJ = SearchLiveViewHolderV2.this.LJJJIL().LJII;
                followUserEvent.LJJLI = "click_follow";
                followUserEvent.LJJJLIIL = "follow_button";
                followUserEvent.LJJLIIJ = SearchLiveViewHolderV2.this.LJJJIL().LJFF;
                followUserEvent.LJJJJZI = "";
                followUserEvent.LJJIL = SearchLiveViewHolderV2.this.LJJJIL().LJIIL;
                followUserEvent.LJJIIZI = SearchLiveViewHolderV2.this.LJJJIL().LJIL.invoke(SearchLiveViewHolderV2.this.k);
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJJLZIJ = user.getRequestId();
                JSONObject jSONObject = SearchLiveViewHolderV2.this.S;
                if (jSONObject != null) {
                    C0YBQ.LIZ(jSONObject, new ALambdaS941S0100000_4(followUserEvent, 32));
                }
                followUserEvent.post();
                SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(SearchLiveViewHolderV2.this.LJJJIL());
                searchResultClickMobEvent.LJJIJIIJI(SearchLiveViewHolderV2.this.LJJJIL().LJII);
                searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(SearchLiveViewHolderV2.this.j2()));
                searchResultClickMobEvent.LJLLI("0");
                searchResultClickMobEvent.LJZ("live_ing");
                Room room = SearchLiveViewHolderV2.this.p;
                if (room != null) {
                    string = Long.valueOf(room.getId()).toString();
                } else {
                    string = null;
                }
                searchResultClickMobEvent.LJJLIIIJJIZ(string);
                if (user.getFollowStatus() == 0) {
                    str2 = "click_follow_button";
                } else {
                    str2 = "click_cancel_follow";
                }
                searchResultClickMobEvent.LJJI("button_type", str2);
                SearchLiveViewHolderV2 searchLiveViewHolderV2 = SearchLiveViewHolderV2.this;
                JSONObject jSONObject2 = searchLiveViewHolderV2.S;
                if (jSONObject2 != null) {
                    C0YBQ.LIZ(jSONObject2, new ALambdaS958S0100000_21(searchResultClickMobEvent, 29));
                }
                searchLiveViewHolderV2.L2(searchResultClickMobEvent);
                searchResultClickMobEvent.post();
            }
        }, false);
        c19442610vF.h = new C0BEF() { // from class: X.0YFW
            @Override // X.C0BEF
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LIZ.M = true;
            }
        };
        c19442610vF.k = new InterfaceC19443610vP() { // from class: X.0YFX
            @Override // X.InterfaceC19443610vP
            public final boolean LIZ(int i) {
                return false;
            }
        };
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0YGO
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                SearchLiveViewHolderV2 searchLiveViewHolderV2 = this.LIZ;
                if (searchLiveViewHolderV2.M && searchLiveViewHolderV2.N != null) {
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    Context context = itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String str = this.LIZ.LJJJIL().LJII;
                    User user = this.LIZ.N;
                    Intrinsics.checkNotNull(user);
                    c19512111Fk.showRemindUserCompleteProfileDialogAfterFollow(context, str, "follow", user, followStatus.getFollowStatus());
                    this.LIZ.M = false;
                }
            }
        };
        C0YHO.d.LIZ(this);
    }
}
