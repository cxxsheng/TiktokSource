package com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel;

import X.C021S;
import X.C021T;
import X.C1009520cGh;
import X.C424501eC;
import X.C977190bQY;
import X.C991130bn2;
import X.C991430bnW;
import X.C992170boi;
import X.C992180boj;
import X.C995910buk;
import X.C995950buo;
import X.C995960bup;
import X.C996080bv1;
import X.C996170bvA;
import X.InterfaceC983310baQ;
import X.InterfaceC991360bnP;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.lifecycle.visibility.State;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponC2AdOverTimeSetting;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.RecommendCardDynamicInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class LynxViewModel extends C992170boi implements InterfaceC983310baQ, InterfaceC991360bnP {
    public static final /* synthetic */ int LJJIZ = 0;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public long LJIL;
    public final String LJJ;
    public final Uri LJJI;
    public String LJJIFFI;
    public final String LJJII;
    public final String LJJIII;
    public long LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public Long LJJIIZI;
    public String LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public RecommendCardDynamicInfo LJJIJIL;
    public final C996080bv1 LJJIJL;
    public boolean LJJIJLIJ;
    public int LJJIL;

    @Override // X.InterfaceC983310baQ
    public final void LIZIZ() {
        this.LJJIJIIJIL = true;
    }

    @Override // X.InterfaceC983310baQ
    public final void LJIIZILJ() {
        this.LJJIJIIJI = true;
    }

    @Override // X.InterfaceC983310baQ
    public final RecommendCardDynamicInfo LIZ() {
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC983310baQ
    public final String LJIIIIZZ() {
        return this.LJJIJ;
    }

    @Override // X.C992170boi
    public final boolean LJJIJIIJI() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC983310baQ
    public final String getCardData() {
        return this.LJJIFFI;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Reason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason BACKGROUND;
        public static final Reason CARD;
        public static final Reason PAGE;

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }

        static {
            Reason reason = new Reason("CARD", 0);
            CARD = reason;
            Reason reason2 = new Reason("PAGE", 1);
            PAGE = reason2;
            Reason reason3 = new Reason("BACKGROUND", 2);
            BACKGROUND = reason3;
            Reason[] reasonArr = {reason, reason2, reason3};
            $VALUES = reasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(reasonArr);
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public Reason(String str, int i) {
        }
    }

    @Override // X.C992170boi
    public final GuessLikeBizData LJJI() {
        return (GuessLikeBizData) this.LJJIIZ.getValue();
    }

    @Override // X.InterfaceC983310baQ
    public final String LJIIL() {
        NearbyC2DynamicCard c2DynamicCard;
        RecommendCardDynamicInfo recommendCardDynamicInfo = this.LJJIJIL;
        if (recommendCardDynamicInfo != null && (c2DynamicCard = recommendCardDynamicInfo.getC2DynamicCard()) != null) {
            return c2DynamicCard.getCardId();
        }
        return null;
    }

    @Override // X.C992170boi
    public final void LJIL() {
        C995960bup c995960bup;
        MutableLiveData<String> mutableLiveData;
        String strLJIIL = LJIIL();
        if (C1009520cGh.LIZ(strLJIIL) && (c995960bup = this.LIZ.f) != null && (mutableLiveData = c995960bup.d) != null) {
            mutableLiveData.setValue(strLJIIL);
        }
        this.LJJIIJ = 0L;
    }

    @Override // X.C992170boi
    public final void LJJJI() {
        C977190bQY c977190bQY;
        PreloadAbility preloadAbilityLIZJ;
        super.LJJJI();
        if (this.LJJ != null && (c977190bQY = this.LIZ.u) != null && (preloadAbilityLIZJ = c977190bQY.LIZJ()) != null) {
            preloadAbilityLIZJ.LJIIJ(this.LJJ, this.LJJIFFI);
        }
    }

    @Override // X.C992170boi
    public final int LJJIIJ() {
        if (this.LJJII != null && this.LJJIII != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJII);
            sb.append('_');
            sb.append(this.LJJIII);
            return StringBuilderCache.release(sb).hashCode();
        }
        String str = this.LJJ;
        if (str == null && (str = this.LIZIZ.LJIIIIZZ) == null) {
            return hashCode();
        }
        return str.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.lynx.tasm.TemplateData LJJJJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel.LJJJJI():com.lynx.tasm.TemplateData");
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardCompleteShowEvent", LJJJJ(contextState, State.SHOW_ALL)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.InterfaceC983310baQ
    public final void LJIIIZ(String str) {
        Object objCreateFailure;
        this.LJJIJ = str;
        if (str != null && str.length() != 0) {
            try {
                this.LJJIJIL = (RecommendCardDynamicInfo) C021T.LIZ(str, RecommendCardDynamicInfo.class);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.vie1.lyn27", "serec2afcld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        this.LJJIJIL = null;
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIILIIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardStartHideEvent", LJJJJ(contextState, State.HIDE_1PX)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZJ(NearbyC2CardState contextState) {
        C995960bup c995960bup;
        LynxHandlerThread lynxHandlerThread;
        LynxHandlerThread lynxHandlerThread2;
        Handler handlerLIZ;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardHideEvent", LJJJJ(contextState, State.HIDE_ALL)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
        if (contextState == NearbyC2CardState.SCROLL) {
            Runnable runnable = new Runnable() { // from class: X.0bug
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeAdData adData;
                    GuessLikeBizData guessLikeBizDataLJJI = this.a.LJJI();
                    if (guessLikeBizDataLJJI != null && (adData = guessLikeBizDataLJJI.getAdData()) != null && adData.isAd()) {
                        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.a.LJIL, 0L);
                        AwemeRawAd awemeRawAdLJJIIZI = this.a.LJJIIZI();
                        if (awemeRawAdLJJIIZI != null) {
                            LynxViewModel lynxViewModel = this.a;
                            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "break", null);
                            c19818112ZcLJ.LIZJ(lynxViewModel.LJJII(), "card_type");
                            c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                            c19818112ZcLJ.LJIIIZ();
                            if (jCoerceAtLeast > ((Number) GrouponC2AdOverTimeSetting.LIZ.getValue()).longValue()) {
                                C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "over", null);
                                c19818112ZcLJ2.LIZJ(lynxViewModel.LJJII(), "card_type");
                                c19818112ZcLJ2.LJIIIZ();
                            }
                        }
                    }
                }
            };
            if (C424501eC.LIZ(this.LIZ.f2771m) && (c995960bup = this.LIZ.f) != null && (lynxHandlerThread = c995960bup.c) != null && lynxHandlerThread.LIZ() != null) {
                C995960bup c995960bup2 = this.LIZ.f;
                if (c995960bup2 != null && (lynxHandlerThread2 = c995960bup2.c) != null && (handlerLIZ = lynxHandlerThread2.LIZ()) != null) {
                    handlerLIZ.post(runnable);
                }
            } else {
                runnable.run();
            }
            this.LJIJJLI = true;
        }
    }

    @Override // X.InterfaceC991360bnP
    public final void LJI(JSONObject jSONObject) throws JSONException {
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null || jSONObject.length() == 0 || (str = this.LJJIFFI) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("ui_data");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("info_area")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sale_info")) == null) {
                return;
            }
            jSONObjectOptJSONObject2.put("price_info", jSONObject.optString("price_info"));
            jSONObjectOptJSONObject2.put("price_info_vo", jSONObject.optJSONObject("price_info_vo"));
            this.LJJIFFI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.put("card_rawdata", this.LJJIFFI);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.lyn27", "hpri1mer", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", e.toString());
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIILJJIL(NearbyC2CardState contextState) {
        C991130bn2 c991130bn2;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = State.SHOW_PART;
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardPartialShowEvent", LJJJJ(contextState, state)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
        this.LJJIIJ = System.currentTimeMillis();
        if (!((ArrayList) this.LJIILJJIL).contains(state) && (c991130bn2 = this.LIZ.i) != null) {
            c991130bn2.LIZLLL(this);
        }
    }

    @Override // X.InterfaceC991360bnP
    public final void LJIILL(String str) {
        String str2;
        if (str == null || str.length() == 0 || (str2 = this.LJJIFFI) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            C021S.LJ(jSONObject, jSONObject2);
            this.LJJIFFI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.put("card_rawdata", this.LJJIFFI);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.lyn27", "handleDataMerge", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", "handleDataMerge error: " + e);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Map<String, Object> mapLJJJJ = LJJJJ(contextState, State.HIDE_PART);
        long j = 0;
        if (this.LJJIIJ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIIJ;
            if (jCurrentTimeMillis > 0) {
                j = jCurrentTimeMillis;
            }
        }
        mapLJJJJ.put("duration", Long.valueOf(j));
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardPartialHideEvent", mapLJJJJ), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJII(NearbyC2CardState contextState) {
        C995960bup c995960bup;
        LynxHandlerThread lynxHandlerThread;
        LynxHandlerThread lynxHandlerThread2;
        Handler handlerLIZ;
        int holderPosition;
        C995950buo eventChainMonitorEvent$nearby_release;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.LJII <= 0) {
            C992180boj c992180boj = this.LIZ.w.LIZLLL;
            BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
            if (baseComponentView != null) {
                holderPosition = baseComponentView.getHolderPosition();
            } else {
                holderPosition = 0;
            }
            c992180boj.LIZ(holderPosition);
            BaseComponentView<? super C992170boi> baseComponentView2 = this.LIZJ;
            if (baseComponentView2 != null && (eventChainMonitorEvent$nearby_release = baseComponentView2.getEventChainMonitorEvent$nearby_release()) != null) {
                eventChainMonitorEvent$nearby_release.LIZIZ();
            }
            this.LJII = System.currentTimeMillis();
        }
        this.LJIJJ = true;
        this.LJIL = System.currentTimeMillis();
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardShowEvent", LJJJJ(contextState, State.SHOW_1PX)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView3 = this.LIZJ;
        if (baseComponentView3 != null) {
            baseComponentView3.LJJIJIIJI(c996170bvA);
        }
        if (this.LJIJJLI) {
            Runnable runnable = new Runnable() { // from class: X.0bui
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeAdData adData;
                    AwemeRawAd awemeRawAdLJJIIZI;
                    GuessLikeBizData guessLikeBizDataLJJI = this.a.LJJI();
                    if (guessLikeBizDataLJJI != null && (adData = guessLikeBizDataLJJI.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = this.a.LJJIIZI()) != null) {
                        LynxViewModel lynxViewModel = this.a;
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().LIZ("show", awemeRawAdLJJIIZI.getClickTrackUrlList(), awemeRawAdLJJIIZI.getCreativeId(), awemeRawAdLJJIIZI.getLogExtra());
                        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "show", null);
                        c19818112ZcLJ.LIZJ(lynxViewModel.LJJII(), "card_type");
                        c19818112ZcLJ.LJIIIZ();
                    }
                }
            };
            if (C424501eC.LIZ(this.LIZ.f2771m) && (c995960bup = this.LIZ.f) != null && (lynxHandlerThread = c995960bup.c) != null && lynxHandlerThread.LIZ() != null) {
                C995960bup c995960bup2 = this.LIZ.f;
                if (c995960bup2 != null && (lynxHandlerThread2 = c995960bup2.c) != null && (handlerLIZ = lynxHandlerThread2.LIZ()) != null) {
                    handlerLIZ.post(runnable);
                }
            } else {
                runnable.run();
            }
            this.LJIJJLI = false;
        }
        LJIJJLI();
    }

    public final Map<String, Object> LJJJJ(NearbyC2CardState nearbyC2CardState, State state) {
        Reason reason;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = C995910buk.LIZIZ[nearbyC2CardState.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                reason = Reason.CARD;
            } else {
                reason = Reason.PAGE;
            }
        } else {
            reason = Reason.BACKGROUND;
        }
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(reason.ordinal()));
        Iterator<State> it = this.LJIILJJIL.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (it.next() == state) {
                i = 1;
            } else {
                i = 0;
            }
            i3 += i;
        }
        linkedHashMap.put("eventTimes", Integer.valueOf(i3));
        linkedHashMap.put("isRight", Integer.valueOf(LJJIJL() ? 1 : 0));
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewModel(C991430bnW context, GuessLikeNode node) {
        String str;
        Object objCreateFailure;
        Object obj;
        String str2;
        String queryParameter;
        super(context, node);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJIJJLI = true;
        Map<String, String> mapLJI = node.LJI();
        if (mapLJI != null) {
            str = mapLJI.get("url");
        } else {
            str = null;
        }
        this.LJJ = str;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.vie1.lyn27", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Uri uri = (Uri) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LJJI = uri;
        Map<String, Object> mapLIZIZ = node.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("card_rawdata");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        this.LJJIFFI = str2;
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(node, 158));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 157));
        this.LJJIJL = new C996080bv1("recommend_image_load_monitor");
        if (uri != null) {
            queryParameter = uri.getQueryParameter("channel");
        } else {
            queryParameter = null;
        }
        this.LJJII = queryParameter;
        this.LJJIII = uri != null ? uri.getQueryParameter("bundle") : null;
        this.LJJIL = -1;
    }
}
