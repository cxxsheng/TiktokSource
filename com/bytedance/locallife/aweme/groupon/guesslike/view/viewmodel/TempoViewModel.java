package com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel;

import X.C021T;
import X.C1009520cGh;
import X.C424501eC;
import X.C977190bQY;
import X.C987640bhP;
import X.C991430bnW;
import X.C992170boi;
import X.C992180boj;
import X.C995920bul;
import X.C995940bun;
import X.C995950buo;
import X.C995960bup;
import X.C996080bv1;
import X.C996170bvA;
import X.InterfaceC983310baQ;
import X.InterfaceC985750beM;
import X.InterfaceC991360bnP;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread.ExecutorType;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.lifecycle.visibility.State;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.TempoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponC2AdOverTimeSetting;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.RecommendCardDynamicInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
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
public final class TempoViewModel extends C992170boi implements InterfaceC983310baQ, InterfaceC991360bnP {
    public boolean LJIJI;
    public String LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public long LJJ;
    public final String LJJI;
    public final Uri LJJIFFI;
    public String LJJII;
    public final String LJJIII;
    public final String LJJIIJ;
    public long LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public Long LJJIJ;
    public String LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public RecommendCardDynamicInfo LJJIJL;
    public Pair<String, ? extends Map<String, ? extends Object>> LJJIJLIJ;
    public int LJJIL;

    @Override // X.InterfaceC983310baQ
    public final void LIZIZ() {
        this.LJJIJIL = true;
    }

    @Override // X.InterfaceC983310baQ
    public final void LJIIZILJ() {
        this.LJJIJIIJIL = true;
    }

    @Override // X.InterfaceC983310baQ
    public final RecommendCardDynamicInfo LIZ() {
        return this.LJJIJL;
    }

    @Override // X.InterfaceC983310baQ
    public final String LJIIIIZZ() {
        return this.LJJIJIIJI;
    }

    @Override // X.C992170boi
    public final boolean LJJIJIIJI() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC983310baQ
    public final String getCardData() {
        return this.LJJII;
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
        return (GuessLikeBizData) this.LJJIIZI.getValue();
    }

    @Override // X.InterfaceC983310baQ
    public final String LJIIL() {
        NearbyC2DynamicCard c2DynamicCard;
        RecommendCardDynamicInfo recommendCardDynamicInfo = this.LJJIJL;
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
        this.LJJIIJZLJL = 0L;
    }

    @Override // X.C992170boi
    public final void LJJJI() {
        C977190bQY c977190bQY;
        PreloadAbility preloadAbilityLIZJ;
        super.LJJJI();
        if (this.LJJI != null && (c977190bQY = this.LIZ.u) != null && (preloadAbilityLIZJ = c977190bQY.LIZJ()) != null) {
            preloadAbilityLIZJ.LJIIJ(this.LJJI, this.LJJII);
        }
    }

    public final void LJJJJ() {
        synchronized (this) {
            String str = this.LJJII;
            if (str != null) {
                this.LJJIJLIJ = new Pair<>(str, GsonProtectorUtils.fromJson(C021T.LIZIZ(), str, (Type) Object.class));
            }
        }
    }

    @Override // X.C992170boi
    public final int LJJIIJ() {
        if (this.LJJIII != null && this.LJJIIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJIII);
            sb.append('_');
            sb.append(this.LJJIIJ);
            return StringBuilderCache.release(sb).hashCode();
        }
        String str = this.LJJI;
        if (str == null && (str = this.LIZIZ.LJIIIIZZ) == null) {
            return hashCode();
        }
        return str.hashCode();
    }

    public final Map<String, Object> LJJJJIZL() {
        Map<String, ? extends Object> mapEmptyMap;
        NearbyPageType pageType;
        int i;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this) {
            Pair<String, ? extends Map<String, ? extends Object>> pair = this.LJJIJLIJ;
            if (pair != null && Intrinsics.areEqual(pair.getFirst(), this.LJJII)) {
                mapEmptyMap = pair.getSecond();
            } else {
                LJJJJ();
                Pair<String, ? extends Map<String, ? extends Object>> pair2 = this.LJJIJLIJ;
                if (pair2 == null || (mapEmptyMap = pair2.getSecond()) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
            }
        }
        linkedHashMap.putAll(mapEmptyMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(this.LIZ.LIZJ(this));
        InterfaceC985750beM interfaceC985750beM = this.LIZ.h;
        Object obj = null;
        if (interfaceC985750beM != null) {
            pageType = interfaceC985750beM.getPageType();
        } else {
            pageType = null;
        }
        if (pageType != null) {
            linkedHashMap2.put("page_type", Integer.valueOf(pageType.getServerCode()));
        }
        if (this.LJJIJ == null) {
            this.LJJIJ = Long.valueOf(System.currentTimeMillis());
        }
        String str2 = this.LIZ.o;
        if (C1009520cGh.LIZ(str2)) {
            linkedHashMap.put("container_session_id", str2);
        }
        linkedHashMap.put("is_preload", Boolean.FALSE);
        linkedHashMap.put("is_saas", Boolean.TRUE);
        linkedHashMap.put("is_cache", Boolean.valueOf(this.LJIIJJI));
        linkedHashMap.put("isDislike", Boolean.valueOf(this.LJIIIZ));
        linkedHashMap.put("card_width", Integer.valueOf(C987640bhP.LIZIZ(Integer.valueOf(this.LIZ.LIZ()))));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("card_id");
        }
        linkedHashMap3.put("card_id", obj);
        linkedHashMap3.put(Scene.SCENE_SERVICE, this.LIZ.f2771m);
        linkedHashMap3.put("card_index", Integer.valueOf(this.LIZLLL - 1));
        linkedHashMap3.put("track_params", linkedHashMap2);
        linkedHashMap3.put("first_load_time", this.LJJIJ);
        if (pageType == null) {
            i = -1;
        } else {
            i = C995920bul.LIZ[pageType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "a2552.b834745";
            }
        } else {
            str = "a2552.b735718";
        }
        linkedHashMap3.put("btm_ab_code", str);
        linkedHashMap.put("extra_data", linkedHashMap3);
        return linkedHashMap;
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardCompleteShowEvent", LJJJJI(contextState, State.SHOW_ALL)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.InterfaceC983310baQ
    public final void LJIIIZ(String str) {
        Object objCreateFailure;
        this.LJJIJIIJI = str;
        if (str != null && str.length() != 0) {
            try {
                this.LJJIJL = (RecommendCardDynamicInfo) C021T.LIZ(str, RecommendCardDynamicInfo.class);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel", "serec2afcld", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        this.LJJIJL = null;
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIILIIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardStartHideEvent", LJJJJI(contextState, State.HIDE_1PX)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIILJJIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardPartialShowEvent", LJJJJI(contextState, State.SHOW_PART)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
        this.LJJIIJZLJL = System.currentTimeMillis();
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZJ(NearbyC2CardState contextState) {
        C995960bup c995960bup;
        LynxHandlerThread lynxHandlerThread;
        LynxHandlerThread lynxHandlerThread2;
        Handler handlerLIZ;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardHideEvent", LJJJJI(contextState, State.HIDE_ALL)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
        if (contextState == NearbyC2CardState.SCROLL) {
            Runnable runnable = new Runnable() { // from class: X.0buh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeAdData adData;
                    GuessLikeBizData guessLikeBizDataLJJI = this.a.LJJI();
                    if (guessLikeBizDataLJJI != null && (adData = guessLikeBizDataLJJI.getAdData()) != null && adData.isAd()) {
                        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.a.LJJ, 0L);
                        AwemeRawAd awemeRawAdLJJIIZI = this.a.LJJIIZI();
                        if (awemeRawAdLJJIIZI != null) {
                            TempoViewModel tempoViewModel = this.a;
                            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "break", null);
                            c19818112ZcLJ.LIZJ(tempoViewModel.LJJII(), "card_type");
                            c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                            c19818112ZcLJ.LJIIIZ();
                            if (jCoerceAtLeast > ((Number) GrouponC2AdOverTimeSetting.LIZ.getValue()).longValue()) {
                                C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "over", null);
                                c19818112ZcLJ2.LIZJ(tempoViewModel.LJJII(), "card_type");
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
            this.LJIL = true;
        }
    }

    @Override // X.InterfaceC991360bnP
    public final void LJIILL(String str) {
        String str2;
        if (str == null || str.length() == 0 || (str2 = this.LJJII) == null) {
            return;
        }
        this.LJIJJ = str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(this.LJIJJ);
            LJJJJJ(jSONObject, jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            String str3 = this.LJJII;
            if (!Intrinsics.areEqual(str3, str3)) {
                C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, new ALambdaS854S0100000_23(this, 161));
            }
            this.LJJII = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.put("card_rawdata", this.LJJII);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel", "handleDataMerge", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", "handleDataMerge error: " + e);
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJIJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Map<String, Object> mapLJJJJI = LJJJJI(contextState, State.HIDE_PART);
        long j = 0;
        if (this.LJJIIJZLJL > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIIJZLJL;
            if (jCurrentTimeMillis > 0) {
                j = jCurrentTimeMillis;
            }
        }
        mapLJJJJI.put("duration", Long.valueOf(j));
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardPartialHideEvent", mapLJJJJI), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    @Override // X.InterfaceC991360bnP
    public final void LJI(JSONObject jSONObject) throws JSONException {
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null || jSONObject.length() == 0 || (str = this.LJJII) == null) {
            return;
        }
        this.LJIJJ = str;
        try {
            JSONObject jSONObject2 = new JSONObject(this.LJIJJ);
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("ui_data");
            if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("info_area")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sale_info")) == null) {
                return;
            }
            jSONObjectOptJSONObject2.put("price_info", jSONObject.optString("price_info"));
            jSONObjectOptJSONObject2.put("price_info_vo", jSONObject.optJSONObject("price_info_vo"));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            String str2 = this.LJJII;
            if (!Intrinsics.areEqual(str2, str2)) {
                C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, new ALambdaS854S0100000_23(this, 161));
            }
            this.LJJII = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
            if (mapLIZIZ != null) {
                mapLIZIZ.put("card_rawdata", this.LJJII);
            }
            this.LJIJI = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel", "hpri1mer", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyC2PartlyRefresh", e.toString());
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
        this.LJIJJLI = true;
        this.LJJ = System.currentTimeMillis();
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardShowEvent", LJJJJI(contextState, State.SHOW_1PX)), this.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView3 = this.LIZJ;
        if (baseComponentView3 != null) {
            baseComponentView3.LJJIJIIJI(c996170bvA);
        }
        if (this.LJIL) {
            Runnable runnable = new Runnable() { // from class: X.0buj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GuessLikeAdData adData;
                    AwemeRawAd awemeRawAdLJJIIZI;
                    GuessLikeBizData guessLikeBizDataLJJI = this.a.LJJI();
                    if (guessLikeBizDataLJJI != null && (adData = guessLikeBizDataLJJI.getAdData()) != null && adData.isAd() && (awemeRawAdLJJIIZI = this.a.LJJIIZI()) != null) {
                        TempoViewModel tempoViewModel = this.a;
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().LIZ("show", awemeRawAdLJJIIZI.getClickTrackUrlList(), awemeRawAdLJJIIZI.getCreativeId(), awemeRawAdLJJIIZI.getLogExtra());
                        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLJJIIZI, "show", null);
                        c19818112ZcLJ.LIZJ(tempoViewModel.LJJII(), "card_type");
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
            this.LJIL = false;
        }
        LJIJJLI();
    }

    public static void LJJJJJ(JSONObject jSONObject, JSONObject template) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(template, "template");
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.isNull(next)) {
                Object obj = jSONObject.get(next);
                if (!template.has(next)) {
                    template.putOpt(next, obj);
                } else {
                    Object obj2 = template.get(next);
                    if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (jSONObject2.length() > 0) {
                            LJJJJJ(jSONObject2, (JSONObject) obj2);
                        }
                    }
                    template.putOpt(next, obj);
                }
            }
        }
    }

    public final Map<String, Object> LJJJJI(NearbyC2CardState nearbyC2CardState, State state) {
        Reason reason;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = C995920bul.LIZIZ[nearbyC2CardState.ordinal()];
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
        String strLJJIFFI = LJJIFFI();
        if (strLJJIFFI == null) {
            strLJJIFFI = "";
        }
        linkedHashMap.put("cardId", strLJJIFFI);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoViewModel(C991430bnW context, GuessLikeNode node) {
        String str;
        Object objCreateFailure;
        Object obj;
        String str2;
        String queryParameter;
        super(context, node);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJIL = true;
        Map<String, String> mapLJI = node.LJI();
        if (mapLJI != null) {
            str = mapLJI.get("url");
        } else {
            str = null;
        }
        this.LJJI = str;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.vie1.TempoViewModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Uri uri = (Uri) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LJJIFFI = uri;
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
        this.LJJII = str2;
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(node, 162));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, BalanceExecutionNormalLow.ID));
        new C996080bv1("recommend_image_load_monitor");
        if (uri != null) {
            queryParameter = uri.getQueryParameter("channel");
        } else {
            queryParameter = null;
        }
        this.LJJIII = queryParameter;
        this.LJJIIJ = uri != null ? uri.getQueryParameter("bundle") : null;
        C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, new ALambdaS854S0100000_23(this, 159));
        this.LJJIL = -1;
    }
}
