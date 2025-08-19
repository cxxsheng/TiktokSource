package com.ss.android.ugc.aweme.feed.extendbusiness;

import X.C1025120cfr;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.C13J7;
import X.C144W;
import X.C1EWE;
import X.C21618419cJ;
import X.C224800n5;
import X.C372501Qa;
import X.C786380UmH;
import X.C786510UmU;
import X.C792950Uws;
import X.C815020VrN;
import X.C929000aAp;
import X.InterfaceC1669210tQi;
import X.InterfaceC21603719Zw;
import X.InterfaceC929010aAq;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter;
import com.ss.android.ugc.aweme.feed.extendbusiness.LiveAvatarEnterHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.TreasureBoxView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.metrics.ECSearchResultClickEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedLiveAvatarPresenter extends C1348700l5l {
    public long C;
    public long D;
    public boolean E;
    public boolean F;
    public Disposable v;
    public Disposable w;
    public boolean z;
    public final String u = "FeedLiveAvatarPresenter";
    public boolean x = true;
    public final C144W y = new C144W();
    public boolean A = true;
    public boolean B = true;
    public final C929000aAp G = new InterfaceC21603719Zw() { // from class: X.0aAp
        public static final Map LIZIZ;
        public static final Map LIZJ;

        static {
            HashMap map = new HashMap();
            LIZIZ = map;
            map.put("interceptTurnProfile", 1900);
            LIZJ = new HashMap();
        }

        @Override // X.InterfaceC21603719Zw
        public boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, Aweme aweme) {
            return false;
        }

        @Override // X.InterfaceC21603719Zw
        public void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme) {
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return LIZIZ;
        }

        @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return LIZJ;
        }

        @Override // X.InterfaceC21603719Zw
        public void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        @Override // X.InterfaceC21603719Zw
        public void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        @Override // X.InterfaceC21603719Zw
        public boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i) {
            Boolean boolValueOf;
            HeadBubble bubble;
            C1EWE.LIZIZ(4, "FeedLiveAvatarPresenter_", "interceptTurnProfile");
            final FeedLiveAvatarPresenter feedLiveAvatarPresenter = this.LIZ;
            feedLiveAvatarPresenter.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doEnterRoom  ");
            InterfaceC929010aAq interfaceC929010aAqLJJJJI = feedLiveAvatarPresenter.LJJJJI();
            String nickname = null;
            TreasureBoxView treasureBoxViewLLJJL = null;
            if (interfaceC929010aAqLJJJJI != null) {
                boolValueOf = Boolean.valueOf(interfaceC929010aAqLJJJJI.v(feedLiveAvatarPresenter.LJJJJ()));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            C1EWE.LIZIZ(4, "FeedLiveAvatarPresenter_", StringBuilderCache.release(sb));
            InterfaceC929010aAq interfaceC929010aAqLJJJJI2 = feedLiveAvatarPresenter.LJJJJI();
            boolean z = true;
            if (interfaceC929010aAqLJJJJI2 != null && interfaceC929010aAqLJJJJI2.v(feedLiveAvatarPresenter.LJJJJ())) {
                if (TextUtils.equals(feedLiveAvatarPresenter.i, "general_search")) {
                    ECSearchResultClickEvent eCSearchResultClickEvent = new ECSearchResultClickEvent();
                    ItemMobParam itemMobParamR = C1IUN.LIZJ.r();
                    if (itemMobParamR != null) {
                        String innerReRankSearchId = itemMobParamR.LJIIL;
                        if (feedLiveAvatarPresenter.h.getSearchData() != null) {
                            SearchData searchData = feedLiveAvatarPresenter.h.getSearchData();
                            Intrinsics.checkNotNull(searchData);
                            if (!TextUtils.isEmpty(searchData.getInnerReRankSearchId())) {
                                SearchData searchData2 = feedLiveAvatarPresenter.h.getSearchData();
                                Intrinsics.checkNotNull(searchData2);
                                innerReRankSearchId = searchData2.getInnerReRankSearchId();
                            }
                        }
                        String strInvoke = itemMobParamR.LJIL.invoke(feedLiveAvatarPresenter.h);
                        String str = itemMobParamR.LJFF;
                        String str2 = itemMobParamR.LJII;
                        String searchId = feedLiveAvatarPresenter.g.LJJ().getSearchId();
                        String searchResultId = feedLiveAvatarPresenter.g.LJJ().getSearchResultId();
                        int initIndex = feedLiveAvatarPresenter.g.LJJ().getInitIndex();
                        eCSearchResultClickEvent.LJIJJLI(feedLiveAvatarPresenter.h);
                        eCSearchResultClickEvent.LJJJJZ = "click_user";
                        eCSearchResultClickEvent.LIZJ = feedLiveAvatarPresenter.i;
                        eCSearchResultClickEvent.LJJJJZI = 0;
                        eCSearchResultClickEvent.LJJJLL = innerReRankSearchId;
                        eCSearchResultClickEvent.LJJJLZIJ = feedLiveAvatarPresenter.h.getRequestId();
                        eCSearchResultClickEvent.LJJIIZI = strInvoke;
                        eCSearchResultClickEvent.LJJJZ = str;
                        eCSearchResultClickEvent.LJJJLIIL = "live_ing";
                        eCSearchResultClickEvent.LIZJ = str2;
                        eCSearchResultClickEvent.LJJL = searchId;
                        eCSearchResultClickEvent.LJJLI = searchResultId;
                        eCSearchResultClickEvent.LJJLIIIIJ = Integer.valueOf(initIndex);
                        eCSearchResultClickEvent.post();
                    }
                }
                C1EWE.LIZIZ(4, "FeedLiveAvatarPresenter_", "doEnterRoom inner");
                Aweme aweme2 = feedLiveAvatarPresenter.h;
                if (aweme2 != null && !TextUtils.isEmpty(aweme2.respFrom)) {
                    BcmParams bcmParams = new BcmParams();
                    bcmParams.put("resp_from", feedLiveAvatarPresenter.h.respFrom);
                    BcmSDK bcmSDK = BcmSDK.LIZIZ;
                    PageFinder pageFinderVia = PageFinder.via(feedLiveAvatarPresenter.getQuery().LJJIJL());
                    bcmSDK.getClass();
                    BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
                }
                InterfaceC929010aAq interfaceC929010aAqLJJJJI3 = feedLiveAvatarPresenter.LJJJJI();
                if (interfaceC929010aAqLJJJJI3 != null) {
                    treasureBoxViewLLJJL = interfaceC929010aAqLJJJJI3.LLJJL();
                }
                if ((treasureBoxViewLLJJL instanceof TreasureBoxView) && treasureBoxViewLLJJL != null && (bubble = treasureBoxViewLLJJL.getBubble()) != null) {
                    TreasureBoxView.u.getClass();
                    if (C924930a4G.LIZ(bubble)) {
                        treasureBoxViewLLJJL.LIZLLL();
                    }
                }
                Aweme awemeM838clone = feedLiveAvatarPresenter.h;
                if (C21618419cJ.LJIILJJIL(awemeM838clone, feedLiveAvatarPresenter.g.LJJ())) {
                    awemeM838clone = feedLiveAvatarPresenter.h.m838clone();
                    awemeM838clone.setAuthor(feedLiveAvatarPresenter.LJJJJ());
                }
                LiveAvatarEnterHelper.LJFF(feedLiveAvatarPresenter.getQContext().context(), new InterfaceC927160a7r() { // from class: X.0aAm
                    @Override // X.InterfaceC927160a7r
                    public final C144W LJJIIZI() {
                        return feedLiveAvatarPresenter.y;
                    }

                    @Override // X.InterfaceC927160a7r
                    public final void LJJIIJ() {
                        InterfaceC929010aAq interfaceC929010aAqLJJJJI4 = feedLiveAvatarPresenter.LJJJJI();
                        if (interfaceC929010aAqLJJJJI4 != null) {
                            interfaceC929010aAqLJJJJI4.LJJIIJ();
                        }
                    }

                    @Override // X.InterfaceC927160a7r
                    public final String getTrackerData() {
                        return feedLiveAvatarPresenter.g.LJJIZ();
                    }

                    @Override // X.InterfaceC927160a7r
                    public final void LJJIJ() {
                        C934440aJb router = SplashAdServices.LJI().getRouter();
                        Context context = feedLiveAvatarPresenter.getQContext().context();
                        Aweme aweme3 = feedLiveAvatarPresenter.h;
                        Intrinsics.checkNotNullExpressionValue(aweme3, "access$getMAweme$p$s-401174491(...)");
                        C21615119bm c21615119bmLJ = feedLiveAvatarPresenter.g.LJ();
                        final FeedLiveAvatarPresenter feedLiveAvatarPresenter2 = feedLiveAvatarPresenter;
                        router.LIZ(context, aweme3, c21615119bmLJ, 43, new InterfaceC934420aJZ() { // from class: X.0aAn
                            @Override // X.InterfaceC934420aJZ
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC934420aJZ
                            public final void LIZJ() {
                            }

                            @Override // X.InterfaceC934420aJZ
                            public final void LIZIZ() {
                                InterfaceC929010aAq interfaceC929010aAqLJJJJI4 = feedLiveAvatarPresenter2.LJJJJI();
                                if (interfaceC929010aAqLJJJJI4 != null) {
                                    interfaceC929010aAqLJJJJI4.LLLIZZ();
                                }
                            }
                        });
                    }

                    @Override // X.InterfaceC927160a7r
                    public final JSONObject LJJIIZ() throws JSONException {
                        JSONObject jSONObject;
                        FeedLiveAvatarPresenter feedLiveAvatarPresenter2 = feedLiveAvatarPresenter;
                        feedLiveAvatarPresenter2.getClass();
                        ItemMobParam itemMobParamR2 = C1IUN.LIZJ.r();
                        if (itemMobParamR2 == null) {
                            return null;
                        }
                        try {
                            if (feedLiveAvatarPresenter2.g.fragment.getActivity() != null) {
                                jSONObject = EventTrackingUtils.getSearchParamsFromPipeline(feedLiveAvatarPresenter2.h, feedLiveAvatarPresenter2.g.fragment.getActivity());
                            } else {
                                jSONObject = null;
                            }
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            String innerReRankSearchId2 = itemMobParamR2.LJIIL;
                            if (feedLiveAvatarPresenter2.h.getSearchData() != null) {
                                SearchData searchData3 = feedLiveAvatarPresenter2.h.getSearchData();
                                Intrinsics.checkNotNull(searchData3);
                                if (!TextUtils.isEmpty(searchData3.getInnerReRankSearchId())) {
                                    SearchData searchData4 = feedLiveAvatarPresenter2.h.getSearchData();
                                    Intrinsics.checkNotNull(searchData4);
                                    innerReRankSearchId2 = searchData4.getInnerReRankSearchId();
                                }
                            }
                            String strInvoke2 = itemMobParamR2.LJIL.invoke(feedLiveAvatarPresenter2.h);
                            String str3 = itemMobParamR2.LJFF;
                            String str4 = itemMobParamR2.LJII;
                            Object objInvoke = itemMobParamR2.LJJLIIIJLJLI.invoke(feedLiveAvatarPresenter2.h);
                            if (TextUtils.isEmpty(innerReRankSearchId2)) {
                                Map<String, String> map = itemMobParamR2.LJJIIJZLJL;
                                if (map.containsKey("search_id")) {
                                    innerReRankSearchId2 = map.get("search_id");
                                    strInvoke2 = map.get("search_result_id");
                                    if (strInvoke2 == null) {
                                        strInvoke2 = "";
                                    }
                                    str3 = map.get("search_keyword");
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    str4 = map.get("enter_from");
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                }
                            }
                            jSONObject.put("search_id", innerReRankSearchId2);
                            jSONObject.put("search_result_id", strInvoke2);
                            jSONObject.put("search_keyword", str3);
                            jSONObject.put("enter_from", str4);
                            jSONObject.put("token_type", objInvoke);
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(feedLiveAvatarPresenter2.h);
                            if (feedLiveAvatarPresenter2.h.isAd() && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getCreativeIdStr() != null && awemeRawAdLIZIZ.getLogExtra() != null && C861680XkR.LIZ()) {
                                AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
                                if (adEventData != null && !TextUtils.isEmpty(adEventData.getSearchResultId())) {
                                    jSONObject.put("search_result_id", adEventData.getSearchResultId());
                                } else {
                                    jSONObject.put("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
                                }
                                jSONObject.put("value", awemeRawAdLIZIZ.getCreativeIdStr());
                                jSONObject.put("search_enter_from_merge", str4);
                                jSONObject.put("is_ad", "true");
                                return jSONObject;
                            }
                            return jSONObject;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext6.fee62", "con6seap", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC927160a7r
                    public final void LJJIJIIJI(Bundle bundle) throws JSONException {
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        FeedLiveAvatarPresenter feedLiveAvatarPresenter2 = feedLiveAvatarPresenter;
                        feedLiveAvatarPresenter2.getClass();
                        JSONObject jSONObject = new JSONObject();
                        VideoItemParams videoItemParams = feedLiveAvatarPresenter2.g;
                        if (videoItemParams != null && videoItemParams.LJJ() != null) {
                            try {
                                jSONObject.put("trace_session_id", feedLiveAvatarPresenter2.g.LJJ().getTraceSessionId());
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext6.fee62", "aloclifp", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        bundle.putString("locallife_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }

                    @Override // X.InterfaceC927160a7r
                    public final void LJJIIJZLJL(Bundle bundle) {
                        Long lValueOf;
                        Long lValueOf2;
                        TreasureBoxView treasureBoxViewLLJJL2;
                        long couponMateId;
                        boolean z2;
                        String etType;
                        String etType2;
                        boolean z3;
                        int iLIZ;
                        HeadBubble headBubble;
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        FeedLiveAvatarPresenter feedLiveAvatarPresenter2 = feedLiveAvatarPresenter;
                        feedLiveAvatarPresenter2.getClass();
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia2 = PageFinder.via(feedLiveAvatarPresenter2.getQContext().getUiManager().getFragment());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        BcmParams bcmParams2 = new BcmParams();
                        User userLJJJJ = feedLiveAvatarPresenter2.LJJJJ();
                        String extra = null;
                        if (userLJJJJ != null) {
                            lValueOf = Long.valueOf(userLJJJJ.roomId);
                        } else {
                            lValueOf = null;
                        }
                        bcmParams2.put("room_id", String.valueOf(lValueOf));
                        User userLJJJJ2 = feedLiveAvatarPresenter2.LJJJJ();
                        if (userLJJJJ2 != null) {
                            lValueOf2 = Long.valueOf(userLJJJJ2.roomId);
                        } else {
                            lValueOf2 = null;
                        }
                        bcmParams2.put("group_id", String.valueOf(lValueOf2));
                        bcmParams2.put("request_id", feedLiveAvatarPresenter2.h.getRequestId());
                        bundle.putString("source_btm_token", btmSDK.createJumpSourceBtmToken("c70244.d2075", pageFinderVia2, bcmParams2));
                        InterfaceC929010aAq interfaceC929010aAqLJJJJI4 = feedLiveAvatarPresenter2.LJJJJI();
                        if (interfaceC929010aAqLJJJJI4 != null) {
                            treasureBoxViewLLJJL2 = interfaceC929010aAqLJJJJI4.LLJJL();
                        } else {
                            treasureBoxViewLLJJL2 = null;
                        }
                        if ((treasureBoxViewLLJJL2 instanceof TreasureBoxView) && treasureBoxViewLLJJL2 != null && treasureBoxViewLLJJL2.getBubble() != null && treasureBoxViewLLJJL2.getVisibility() == 0) {
                            HeadBubble bubble2 = treasureBoxViewLLJJL2.getBubble();
                            if (bubble2 != null) {
                                couponMateId = bubble2.getCouponMateId();
                            } else {
                                couponMateId = 0;
                            }
                            if (couponMateId > 0) {
                                bundle.putLong("preview_coupon_id", couponMateId);
                            }
                            HeadBubble bubble3 = treasureBoxViewLLJJL2.getBubble();
                            if (bubble3 != null && bubble3.getType() == 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                bundle.putString("preview_extra_info", "ad");
                            } else {
                                HeadBubble bubble4 = treasureBoxViewLLJJL2.getBubble();
                                if (bubble4 != null) {
                                    etType = bubble4.getEtType();
                                } else {
                                    etType = null;
                                }
                                if (!TextUtils.isEmpty(etType)) {
                                    HeadBubble bubble5 = treasureBoxViewLLJJL2.getBubble();
                                    if (bubble5 != null) {
                                        etType2 = bubble5.getEtType();
                                    } else {
                                        etType2 = null;
                                    }
                                    bundle.putString("preview_extra_info", etType2);
                                }
                            }
                            HeadBubble headBubble2 = treasureBoxViewLLJJL2.h;
                            if (headBubble2 != null && headBubble2.getType() == 5) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3 || ((headBubble = treasureBoxViewLLJJL2.h) != null && headBubble.getType() == 6)) {
                                HeadBubble bubble6 = treasureBoxViewLLJJL2.getBubble();
                                if (bubble6 != null) {
                                    extra = bubble6.getExtra();
                                }
                                if (!TextUtils.isEmpty(extra)) {
                                    try {
                                        C921630Zyw c921630Zyw = (C921630Zyw) GsonUtil.fromJson(extra, C921630Zyw.class);
                                        if (c921630Zyw != null) {
                                            bundle.putString("live_head_coupon_schema", c921630Zyw.LIZJ());
                                            bundle.putString("ecom_live_params", c921630Zyw.LIZLLL());
                                            if (c921630Zyw.LIZ() != null) {
                                                iLIZ = c921630Zyw.LIZ();
                                            } else {
                                                iLIZ = 0;
                                            }
                                            bundle.putString("preview_extra_info_amt", String.valueOf(iLIZ));
                                            bundle.putLong("preview_coupon_id", c921630Zyw.LIZIZ());
                                        }
                                    } catch (JsonSyntaxException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ext6.fee62", "ghea1bubex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        C1EWE.LIZIZ(6, feedLiveAvatarPresenter2.u, "headBubbleExtra gson解析错误");
                                    }
                                }
                            }
                        }
                        if (C21618419cJ.LJIIIIZZ(feedLiveAvatarPresenter.g)) {
                            Bundle bundle2 = new Bundle();
                            FragmentBundleDataDelegateKt.put(bundle2, "co_publish_enter_method", UGCMonitor.TYPE_VIDEO);
                            bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
                        }
                    }
                }, awemeM838clone, feedLiveAvatarPresenter.i);
                feedLiveAvatarPresenter.F = true;
                FeedLiveAvatarPresenter.LJJJJIZL(4);
                return false;
            }
            String str3 = feedLiveAvatarPresenter.u;
            StringBuilder sb2 = StringBuilderCache.get();
            User userLJJJJ = feedLiveAvatarPresenter.LJJJJ();
            if (userLJJJJ != null) {
                nickname = userLJJJJ.getNickname();
            }
            sb2.append(nickname);
            sb2.append("  不在直播   ");
            if (feedLiveAvatarPresenter.LJJJJI() == null) {
                z = false;
            }
            sb2.append(z);
            C1EWE.LIZIZ(4, str3, StringBuilderCache.release(sb2));
            return false;
        }
    };

    public final boolean LJJJIL() {
        Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_session_log", Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        return ((Boolean) liveSettingValue).booleanValue();
    }

    public final User LJJJJ() {
        User userLJ = C21618419cJ.LJ(this.h, this.g.LJJ());
        if (userLJ == null) {
            return this.h.getAuthor();
        }
        return userLJ;
    }

    public final InterfaceC929010aAq LJJJJI() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            return (InterfaceC929010aAq) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC929010aAq.class);
        }
        return null;
    }

    public final void LLJZ() {
        C1025120cfr c1025120cfr;
        InterfaceC929010aAq interfaceC929010aAq;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC929010aAq = (InterfaceC929010aAq) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC929010aAq.class)) != null) {
            interfaceC929010aAq.LLJZ();
        }
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Disposable disposable;
        Disposable disposable2;
        C1025120cfr c1025120cfr;
        this.z = false;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC21603719Zw.class, this.G);
        }
        EventBusWrapper.unregister(this);
        Disposable disposable3 = this.v;
        if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.v) != null) {
            disposable2.dispose();
        }
        Disposable disposable4 = this.w;
        if (disposable4 != null && !disposable4.isDisposed() && (disposable = this.w) != null) {
            disposable.dispose();
        }
        C144W c144w = this.y;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
    }

    @Subscribe
    public final void onBindAvatarEvent(C786510UmU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        User userLJJJJ = LJJJJ();
        if (userLJJJJ != null && TextUtils.equals(userLJJJJ.getUid(), String.valueOf(event.LIZIZ))) {
            LLJZ();
        }
    }

    public static void LJJJJIZL(int i) {
        if (C224800n5.LIZ) {
            C13J7.LIZ().LIZJ(1014, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            C1EWE.LIZIZ(4, "VodLiveBusinessEvent-WormholePreview", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        C1025120cfr c1025120cfr2;
        String str = this.u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mustBind  ");
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null) {
            c1025120cfr = videoItemParams2.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        sb.append(c1025120cfr);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        VideoItemParams videoItemParams3 = this.g;
        if (videoItemParams3 != null && (c1025120cfr2 = videoItemParams3.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr2);
            C1EWE.LIZIZ(4, this.u, "mustBind  addEventListener");
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC21603719Zw.class, this.G);
        }
        EventBusWrapper.register(this);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QContext qContext = getQContext();
        Intrinsics.checkNotNull(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, fragment);
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new AObjectS160S0100000_22(this, 220));
        feedItemFragmentVM.K4.observe(fragment, new AObjectS160S0100000_22(this, 221));
        feedItemFragmentVM.L4.observe(fragment, new AObjectS160S0100000_22(this, 222));
        feedItemFragmentVM.N4.observe(fragment, new AObjectS160S0100000_22(this, 223));
    }

    @Subscribe
    public final void onLiveStatusEvent(RoomStatusEvent event) {
        final long j;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        final User userLJJJJ = LJJJJ();
        if (userLJJJJ == null) {
            return;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ext6.fee62", "olivstae", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(userLJJJJ.getUid()) && (uid = userLJJJJ.getUid()) != null) {
            j = Long.parseLong(uid);
        } else {
            j = 0;
        }
        if (!Intrinsics.areEqual(String.valueOf(event.b), userLJJJJ.getUid())) {
            return;
        }
        boolean zBooleanValue = true;
        if (event.d) {
            if (userLJJJJ.roomId != 0) {
                ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(C786380UmH.LIZ(this.h, this.i), j);
                C815020VrN.LIZ(userLJJJJ, false, 0L);
            }
            userLJJJJ.roomId = 0L;
            C1EWE.LIZIZ(4, this.u, "onLiveStatusEvent:  roomId = " + userLJJJJ.roomId);
        } else if (event.a != 0) {
            if (userLJJJJ.roomId == 0) {
                ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJIIJ(C786380UmH.LIZ(this.h, this.i), j);
                C815020VrN.LIZ(userLJJJJ, true, event.a);
            }
            userLJJJJ.roomId = event.a;
            C1EWE.LIZIZ(4, this.u, "onLiveStatusEvent:  roomId = " + userLJJJJ.roomId);
        }
        if (!C372501Qa.LIZIZ.LIZJ()) {
            Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_check_live_status_change", Boolean.TRUE);
            Intrinsics.checkNotNull(liveSettingValue);
            zBooleanValue = ((Boolean) liveSettingValue).booleanValue();
        }
        if (!SplashAdServices.getSplashAdService().LJJIII(this.h) && zBooleanValue) {
            LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
            builder.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)));
            builder.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAvatarEnterHelper.LIZJ(this.h, this.i))));
            builder.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(this.h))));
            builder.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(this.h))));
            builder.LJIIIZ = new Function1<Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter.onLiveStatusEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map) {
                    Map<Integer, ? extends Map<Long, ? extends UserLiveStatus>> map2 = map;
                    Intrinsics.checkNotNullParameter(map2, "map");
                    FeedLiveAvatarPresenter feedLiveAvatarPresenter = FeedLiveAvatarPresenter.this;
                    Map<Long, ? extends UserLiveStatus> map3 = map2.get(Integer.valueOf(LiveAvatarEnterHelper.LIZJ(feedLiveAvatarPresenter.h, feedLiveAvatarPresenter.i)));
                    if (map3 != null) {
                        UserLiveStatus userLiveStatus = map3.get(Long.valueOf(j));
                        if (userLiveStatus == null) {
                            userLiveStatus = new UserLiveStatus();
                            userLiveStatus.setRoomId(0L);
                            userLiveStatus.setLiveStatus(0);
                        }
                        if (!FeedLiveAvatarPresenter.this.h.isLive()) {
                            userLJJJJ.roomId = userLiveStatus.LIZJ();
                            userLJJJJ.liveStatus = userLiveStatus.getLiveStatus();
                        }
                    }
                    FeedLiveAvatarPresenter.this.LLJZ();
                    return Unit.INSTANCE;
                }
            };
            ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZLLL(new LiveStateRequest(builder));
            return;
        }
        LLJZ();
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        C144W c144w = this.y;
        c144w.getClass();
        EventBusWrapper.register(c144w);
    }
}
