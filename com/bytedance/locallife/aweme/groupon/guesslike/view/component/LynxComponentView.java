package com.bytedance.locallife.aweme.groupon.guesslike.view.component;

import X.C021T;
import X.C085A;
import X.C0UPP;
import X.C0XNL;
import X.C1001680c43;
import X.C1910490zhs;
import X.C404360FmZ;
import X.C422801dv;
import X.C423701e4;
import X.C424501eC;
import X.C977190bQY;
import X.C977220bQb;
import X.C977360bQp;
import X.C977380bQr;
import X.C978530bSi;
import X.C991130bn2;
import X.C991430bnW;
import X.C992110boc;
import X.C992170boi;
import X.C995950buo;
import X.C995960bup;
import X.C996110bv4;
import X.C996170bvA;
import X.C996240bvH;
import X.C996250bvI;
import X.InterfaceC1001280c3P;
import X.InterfaceC973870bLC;
import X.InterfaceC991150bn4;
import X.InterfaceC996420bvZ;
import X.InterfaceC996430bva;
import X.RunnableC995980bur;
import X.RunnableC996160bv9;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.ContainerAbilityType;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2RecyclerViewPoolReleaseOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class LynxComponentView extends BaseComponentView<LynxViewModel> implements InterfaceC996420bvZ, InterfaceC1001280c3P, InterfaceC991150bn4 {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public LynxViewModel B;
    public GuessLikeLynxCard C;
    public boolean D;
    public boolean E;
    public boolean F;
    public C996240bvH G;
    public boolean H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7962J;
    public final C996250bvI K;
    public long L;

    @Override // X.InterfaceC991150bn4
    public final boolean LJIL() {
        return true;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIJIL() {
        return true;
    }

    @Override // X.InterfaceC991150bn4
    public final int priority() {
        return 1000;
    }

    public final LynxViewClient getLynxViewClient() {
        return this.K;
    }

    public final long getStartUpdateTime() {
        return this.L;
    }

    @Override // X.InterfaceC991150bn4
    public final boolean isPlaying() {
        return this.f7962J;
    }

    @Override // X.InterfaceC991150bn4
    public final int LJ() {
        return getHolderPosition();
    }

    @Override // X.InterfaceC991150bn4
    public final void stop() {
        LJJIL(0);
    }

    @Override // X.InterfaceC996420bvZ
    public final Map<String, String> LIZ() {
        LynxViewModel tempModel = getTempModel();
        return tempModel.LIZ.LIZJ(tempModel);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJIIJJI() {
        if (!this.I) {
            return true;
        }
        return this.H;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJIILIIL() {
        if (this.C == null) {
            return false;
        }
        return !r0.f7959m.LIZIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIIJZLJL() {
        super.LJJIIJZLJL();
        getGuessLikeContext().d.LJFF(this);
    }

    public final String getContainerID() {
        GuessLikeLynxCard guessLikeLynxCard = this.C;
        if (guessLikeLynxCard != null) {
            return guessLikeLynxCard.c;
        }
        return "";
    }

    @Override // X.InterfaceC991150bn4
    public String getUniqueId() {
        String strLJJIFFI = getTempModel().LJJIFFI();
        if (strLJJIFFI == null) {
            return "";
        }
        return strLJJIFFI;
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJII() {
        super.LJJII();
        GuessLikeLynxCard guessLikeLynxCard = this.C;
        if (guessLikeLynxCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            guessLikeLynxCard = null;
        }
        guessLikeLynxCard.LIZIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIII() {
        if (NearbyC2RecyclerViewPoolReleaseOptExp.LIZ()) {
            GuessLikeLynxCard guessLikeLynxCard = this.C;
            if (guessLikeLynxCard == null) {
                Intrinsics.throwUninitializedPropertyAccessException("card");
                guessLikeLynxCard = null;
            }
            guessLikeLynxCard.LIZIZ();
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIJL() {
        super.LJJIJL();
        this.D = false;
        if (!this.I) {
            getTempModel().LJJIL = getHeight();
        }
        GuessLikeLynxCard guessLikeLynxCard = this.C;
        if (guessLikeLynxCard != null) {
            guessLikeLynxCard.n = null;
        }
    }

    @Override // X.InterfaceC1001280c3P
    public final void LJJJZ() {
        this.L = System.currentTimeMillis();
        if (this.D && !this.I) {
            LJJJ(3);
        }
    }

    @Override // X.InterfaceC1001280c3P
    public final void onFirstScreen() {
        if (this.D && this.I) {
            TimonTransmit.android_view_View_post(this, new RunnableC995980bur(getTempModel(), this, false));
        }
    }

    @Override // X.InterfaceC1001280c3P
    public final void onStartLoad() {
        this.L = System.currentTimeMillis();
        if (this.D && !this.I) {
            LJJJ(1);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final C404360FmZ LJIILLIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTempModel().LJJII);
        sb.append('_');
        sb.append(getTempModel().LJJIII);
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", String.valueOf(getHolderPosition()));
        return new C404360FmZ(strRelease, linkedHashMap, 0L, 4);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final Map<String, String> LJIIZILJ() {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("tech_type", "lynx");
        String str = getTempModel().LJJIII;
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("bundle", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJJIJLIJ() {
        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            aLambdaS854S0100000_23.invoke();
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS854S0100000_23 aLambdaS854S0100000_232 = new ALambdaS854S0100000_23((Function0) aLambdaS854S0100000_23, 146);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS854S0100000_232);
    }

    public final void LJJJI() {
        Runnable runnable = new Runnable() { // from class: X.0buq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final GuessLikeRecyclerView guessLikeRecyclerView = this.a.getGuessLikeContext().a.getGuessLikeRecyclerView();
                    if (guessLikeRecyclerView != null) {
                        final LynxComponentView lynxComponentView = this.a;
                        if (!guessLikeRecyclerView.isComputingLayout() && guessLikeRecyclerView.getScrollState() == 0) {
                            RecyclerView.Adapter adapter = guessLikeRecyclerView.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(lynxComponentView.getHolderPosition(), "payload_lynx_card_size_change");
                            }
                            guessLikeRecyclerView.invalidateItemDecorations();
                            return;
                        }
                        TimonTransmit.android_view_View_post(guessLikeRecyclerView, new Runnable() { // from class: X.0bv6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.Adapter adapter2 = guessLikeRecyclerView.getAdapter();
                                if (adapter2 != null) {
                                    adapter2.notifyItemChanged(lynxComponentView.getHolderPosition(), "payload_lynx_card_size_change");
                                }
                                guessLikeRecyclerView.invalidateItemDecorations();
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.LynxComponentView$refreshRecyclerViewSpan$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(runnable, 148);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS854S0100000_23);
    }

    @Override // X.InterfaceC1001280c3P
    public final void LJJL() {
        if (this.D) {
            if (this.I) {
                TimonTransmit.android_view_View_post(this, new RunnableC995980bur(getTempModel(), this, true));
            } else {
                if (this.s == null) {
                    return;
                }
                this.s = null;
                if (getContentHeight() == getMeasuredHeight()) {
                    return;
                }
                TimonTransmit.android_view_View_post(this, new RunnableC996160bv9(this));
            }
        }
    }

    @Override // X.InterfaceC991150bn4
    public final boolean LJIIL() {
        Boolean boolValueOf;
        GuessLikeControlInfo controlInfo;
        GuessLikeControlInfo controlInfo2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" cardId: ");
        sb.append(getTempModel().LJJIFFI());
        sb.append(" canPlay: ");
        GuessLikeCardData guessLikeCardData = (GuessLikeCardData) getTempModel().LJJIIJZLJL.getValue();
        if (guessLikeCardData != null && (controlInfo2 = guessLikeCardData.getControlInfo()) != null) {
            boolValueOf = Boolean.valueOf(controlInfo2.getAutoPlay());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        CrashlyticsWrapper.log("GuessLikeLynx", StringBuilderCache.release(sb));
        GuessLikeCardData guessLikeCardData2 = (GuessLikeCardData) getTempModel().LJJIIJZLJL.getValue();
        if (guessLikeCardData2 != null && (controlInfo = guessLikeCardData2.getControlInfo()) != null && controlInfo.getAutoPlay()) {
            return true;
        }
        return false;
    }

    public final void setStartUpdateTime(long j) {
        this.L = j;
    }

    @Override // X.InterfaceC991150bn4
    public final void play(boolean z) {
        LJJIL(1);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final boolean LJJIIZ(final C992170boi vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (!(vm instanceof LynxViewModel)) {
            return false;
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView$prerender$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C977220bQb c977220bQb;
                InterfaceC973870bLC interfaceC973870bLCLIZ;
                GuessLikeLynxCard guessLikeLynxCard;
                C977190bQY c977190bQY;
                LynxComponentView lynxComponentView = this.a;
                if (lynxComponentView.C == null) {
                    C992170boi c992170boi = vm;
                    String str = ((LynxViewModel) c992170boi).LJJ;
                    if (str != null && (c977190bQY = lynxComponentView.getGuessLikeContext().u) != null) {
                        interfaceC973870bLCLIZ = c977190bQY.LIZ(lynxComponentView.getHolderPosition(), str, c992170boi.LIZIZ, lynxComponentView.getGuessLikeContext());
                    } else {
                        interfaceC973870bLCLIZ = null;
                    }
                    if (!(interfaceC973870bLCLIZ instanceof GuessLikeLynxCard) || (guessLikeLynxCard = (GuessLikeLynxCard) interfaceC973870bLCLIZ) == null) {
                        guessLikeLynxCard = new GuessLikeLynxCard(this.a.getGuessLikeContext().f2771m);
                    }
                    lynxComponentView.C = guessLikeLynxCard;
                    GuessLikeLynxCard guessLikeLynxCard2 = this.a.C;
                    if (guessLikeLynxCard2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("card");
                        guessLikeLynxCard2 = null;
                    }
                    ALambdaS960S0100000_23 aLambdaS960S0100000_23 = new ALambdaS960S0100000_23(this.a, 7);
                    guessLikeLynxCard2.getClass();
                    guessLikeLynxCard2.l = aLambdaS960S0100000_23;
                }
                GuessLikeLynxCard guessLikeLynxCard3 = this.a.C;
                if (guessLikeLynxCard3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("card");
                    guessLikeLynxCard3 = null;
                }
                this.a.getHolderPosition();
                guessLikeLynxCard3.getClass();
                C977190bQY c977190bQY2 = this.a.getGuessLikeContext().u;
                if (c977190bQY2 != null && (c977220bQb = c977190bQY2.LIZLLL) != null) {
                    GuessLikeLynxCard guessLikeLynxCard4 = this.a.C;
                    if (guessLikeLynxCard4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("card");
                        guessLikeLynxCard4 = null;
                    }
                    guessLikeLynxCard4.getClass();
                    guessLikeLynxCard4.q = c977220bQb;
                }
                C992170boi c992170boi2 = vm;
                Uri uri = ((LynxViewModel) c992170boi2).LJJI;
                if (uri != null) {
                    LynxComponentView lynxComponentView2 = this.a;
                    GuessLikeLynxCard guessLikeLynxCard5 = lynxComponentView2.C;
                    if (guessLikeLynxCard5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("card");
                        guessLikeLynxCard5 = null;
                    }
                    Context context = lynxComponentView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    TemplateData templateDataLJJJJI = ((LynxViewModel) c992170boi2).LJJJJI();
                    templateDataLJJJJI.put("is_prerender", Boolean.TRUE);
                    guessLikeLynxCard5.LJ(context, uri, templateDataLJJJJI, null);
                }
                this.a.setPrerender(true);
                LynxComponentView lynxComponentView3 = this.a;
                lynxComponentView3.B = (LynxViewModel) vm;
                lynxComponentView3.LJJIJLIJ();
            }
        });
        return true;
    }

    @Override // X.InterfaceC991150bn4
    public final Range<Float> LJIJJLI(Range<Float> curRange) {
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        Float f = C992110boc.LIZ;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (curRange.contains((Range<Float>) fValueOf2)) {
                return new Range<>(Float.valueOf((1.0f * (1 - fFloatValue)) + 0.0f), fValueOf2);
            }
            return new Range<>(fValueOf, Float.valueOf((fFloatValue * 1.0f) + 0.0f));
        }
        return new Range<>(fValueOf, fValueOf2);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView, X.C835220Wir, com.bytedance.locallife.aweme.groupon.basic.ui.NearbyLongClickFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.LynxComponentView", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_LynxComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView, X.InterfaceC991310bnK
    public void setFirstScreenShowCardsCount(int i) {
        LynxViewModel tempModel = getTempModel();
        tempModel.getClass();
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onFirstScreenShowCardsEvent", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("on_firstscreen_show_cards_count", Integer.valueOf(i)))), tempModel.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = tempModel.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    public final void LJJIL(int i) {
        String string;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.f7962J = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePlayerStatus cardId");
        String strLJJIFFI = getTempModel().LJJIFFI();
        String str = "";
        if (strLJJIFFI == null) {
            strLJJIFFI = "";
        }
        sb.append(strLJJIFFI);
        sb.append(" action:");
        sb.append(i);
        CrashlyticsWrapper.log("GuessLikeLynx", StringBuilderCache.release(sb));
        LynxViewModel tempModel = getTempModel();
        tempModel.getClass();
        HashMap map = new HashMap();
        map.put("action", Integer.valueOf(i));
        String strLJJIFFI2 = tempModel.LJJIFFI();
        if (strLJJIFFI2 == null) {
            strLJJIFFI2 = "";
        }
        map.put("card_id", strLJJIFFI2);
        Integer numLJJII = tempModel.LJJII();
        if (numLJJII != null && (string = numLJJII.toString()) != null) {
            str = string;
        }
        map.put("card_type", str);
        C996170bvA c996170bvA = new C996170bvA(new ActionModel("onCardPlayerControlEvent", map), tempModel.LIZIZ.LJIIIIZZ, MapsKt__MapsKt.emptyMap(), null);
        BaseComponentView<? super C992170boi> baseComponentView = tempModel.LIZJ;
        if (baseComponentView != null) {
            baseComponentView.LJJIJIIJI(c996170bvA);
        }
    }

    public final void LJJJ(int i) {
        float fLIZIZ;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        if (getTempModel().LJJIL != -1) {
            this.s = new C0UPP(getHolderPosition(), BaseComponentView.Type.CACHE, getTempModel().LJJIL, i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position:");
        sb.append(getHolderPosition());
        sb.append(" mockHeight,使用服务端预设高度:");
        C1910490zhs style = getStyle();
        int iIntValue = 295;
        if (style != null && (numLIZLLL2 = style.LIZLLL()) != null) {
            fLIZIZ = C085A.LIZIZ(numLIZLLL2.intValue());
        } else {
            fLIZIZ = C085A.LIZIZ(295);
        }
        sb.append((int) fLIZIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        int holderPosition = getHolderPosition();
        BaseComponentView.Type type = BaseComponentView.Type.PRESET;
        C1910490zhs style2 = getStyle();
        if (style2 != null && (numLIZLLL = style2.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        }
        this.s = new C0UPP(holderPosition, type, (int) C085A.LIZIZ(iIntValue), 1);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJ(List<Object> list) {
        Object obj;
        Object obj2;
        C977380bQr c977380bQr;
        C977220bQb c977220bQb;
        InterfaceC973870bLC interfaceC973870bLCLIZ;
        GuessLikeLynxCard guessLikeLynxCard;
        LynxHandlerThread lynxHandlerThread;
        C995960bup c995960bup;
        C977190bQY c977190bQY;
        C995950buo eventChainMonitorEvent$nearby_release;
        this.H = true;
        if (!this.w && (eventChainMonitorEvent$nearby_release = getEventChainMonitorEvent$nearby_release()) != null) {
            eventChainMonitorEvent$nearby_release.LIZJ();
        }
        this.D = true;
        C996240bvH c996240bvH = new C996240bvH();
        this.G = c996240bvH;
        if (c996240bvH.LIZ <= 0) {
            c996240bvH.LIZ = System.currentTimeMillis();
        }
        C996240bvH c996240bvH2 = this.G;
        if (c996240bvH2 != null) {
            Pair[] pairArr = new Pair[3];
            String str = getTempModel().LJJIII;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("bundle", str);
            pairArr[1] = TuplesKt.to("position", String.valueOf(getHolderPosition()));
            pairArr[2] = TuplesKt.to("is_cache", String.valueOf(getTempModel().LJIIJJI));
            C1001680c43.LIZIZ(c996240bvH2, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        GuessLikeLynxCard guessLikeLynxCard2 = null;
        if (this.C == null) {
            String str2 = getTempModel().LJJ;
            if (str2 != null && (c977190bQY = getGuessLikeContext().u) != null) {
                interfaceC973870bLCLIZ = c977190bQY.LIZ(getHolderPosition(), str2, getTempModel().LIZIZ, getGuessLikeContext());
            } else {
                interfaceC973870bLCLIZ = null;
            }
            if (!(interfaceC973870bLCLIZ instanceof GuessLikeLynxCard) || (guessLikeLynxCard = (GuessLikeLynxCard) interfaceC973870bLCLIZ) == null) {
                guessLikeLynxCard = new GuessLikeLynxCard(getGuessLikeContext().f2771m);
            }
            if (C424501eC.LIZ(getGuessLikeContext().f2771m) && (c995960bup = getGuessLikeContext().f) != null) {
                lynxHandlerThread = c995960bup.c;
            } else {
                lynxHandlerThread = null;
            }
            guessLikeLynxCard.j = lynxHandlerThread;
            this.C = guessLikeLynxCard;
            guessLikeLynxCard.l = new ALambdaS960S0100000_23(this, 6);
        }
        C977190bQY c977190bQY2 = getGuessLikeContext().u;
        if (c977190bQY2 != null && (c977220bQb = c977190bQY2.LIZLLL) != null) {
            GuessLikeLynxCard guessLikeLynxCard3 = this.C;
            if (guessLikeLynxCard3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("card");
                guessLikeLynxCard3 = null;
            }
            guessLikeLynxCard3.getClass();
            guessLikeLynxCard3.q = c977220bQb;
        }
        GuessLikeLynxCard guessLikeLynxCard4 = this.C;
        if (guessLikeLynxCard4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            guessLikeLynxCard4 = null;
        }
        getHolderPosition();
        guessLikeLynxCard4.getClass();
        if (list != null) {
            obj = list.get(0);
        } else {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, "payload_update_recommend_after_click_data");
        if (zAreEqual && getTempModel().LJJIJIIJIL) {
            this.E = true;
        }
        if (list != null) {
            obj2 = list.get(0);
        } else {
            obj2 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(obj2, "PAYLOAD_FEED_PARTLY_REFRESH");
        if (!zAreEqual && !zAreEqual2) {
            LynxViewModel tempModel = getTempModel();
            LynxViewModel lynxViewModel = this.B;
            if (lynxViewModel == null) {
                tempModel.getClass();
            } else if (Intrinsics.areEqual(tempModel.LJJIFFI, lynxViewModel.LJJIFFI) && Intrinsics.areEqual(tempModel.LJJIJ, lynxViewModel.LJJIJ)) {
                if (this.z) {
                    GuessLikeLynxCard guessLikeLynxCard5 = this.C;
                    if (guessLikeLynxCard5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("card");
                    } else {
                        guessLikeLynxCard2 = guessLikeLynxCard5;
                    }
                    Map<String, ? extends Object> msg = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_prerender", Boolean.FALSE));
                    guessLikeLynxCard2.getClass();
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    guessLikeLynxCard2.f7959m.LIZIZ("onComponentDidupdateEvent", msg);
                    return;
                }
                return;
            }
        }
        if (this.I) {
            LJJJ(1);
        }
        this.H = false;
        this.F = false;
        setPrerender(false);
        this.B = getTempModel();
        GuessLikeLynxCard guessLikeLynxCard6 = this.C;
        if (guessLikeLynxCard6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            guessLikeLynxCard6 = null;
        }
        guessLikeLynxCard6.n = this;
        GuessLikeLynxCard guessLikeLynxCard7 = this.C;
        if (guessLikeLynxCard7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            guessLikeLynxCard7 = null;
        }
        getTempModel();
        guessLikeLynxCard7.getClass();
        GuessLikeLynxCard guessLikeLynxCard8 = this.C;
        if (guessLikeLynxCard8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
            guessLikeLynxCard8 = null;
        }
        guessLikeLynxCard8.k = this;
        C977360bQp c977360bQp = getGuessLikeContext().v;
        if (c977360bQp != null) {
            Object obj3 = ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).get(ContainerAbilityType.LYNX_ASYNC_LOAD);
            if ((obj3 instanceof C977380bQr) && (c977380bQr = (C977380bQr) obj3) != null && (!c977380bQr.LIZIZ)) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bus
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Uri uri = this.a.getTempModel().LJJI;
                        if (uri != null) {
                            LynxComponentView lynxComponentView = this.a;
                            GuessLikeLynxCard guessLikeLynxCard9 = lynxComponentView.C;
                            if (guessLikeLynxCard9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("card");
                                guessLikeLynxCard9 = null;
                            }
                            Context context = lynxComponentView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            guessLikeLynxCard9.LJ(context, uri, lynxComponentView.getTempModel().LJJJJI(), lynxComponentView.getLynxViewClient());
                        }
                        this.a.LJJIJLIJ();
                    }
                });
                return;
            }
        }
        Uri uri = getTempModel().LJJI;
        if (uri != null) {
            GuessLikeLynxCard guessLikeLynxCard9 = this.C;
            if (guessLikeLynxCard9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("card");
            } else {
                guessLikeLynxCard2 = guessLikeLynxCard9;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            guessLikeLynxCard2.LJ(context, uri, getTempModel().LJJJJI(), this.K);
        }
        LJJIJLIJ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView
    public final void LJJIFFI(CardContextState contextState, Range<Float> range) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(range, "range");
        super.LJJIFFI(contextState, range);
        getGuessLikeContext().d.LJI(this, range);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0bvI] */
    public LynxComponentView(Context context, final C991430bnW guessLikeContext) {
        C996110bv4 c996110bv4;
        C996110bv4 c996110bv42;
        C996110bv4 c996110bv43;
        Integer num;
        super(context, guessLikeContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        boolean z = true;
        this.A = true;
        this.G = new C996240bvH();
        this.H = true;
        C422801dv c422801dv = C422801dv.LIZ;
        String str = guessLikeContext.f2771m;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "life_mall_card_height_opt"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_card_height_opt"));
                num = (Integer) (obj instanceof Integer ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_card_height_opt");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.0bvX
                    }.getType());
                    num2 = (Integer) (objFromJson instanceof Integer ? objFromJson : null);
                }
                map.put(new C423701e4(str, "life_mall_card_height_opt"), num2);
                num = num2;
            }
            if (num != null && num.intValue() != 1) {
                z = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.com3.LynxComponentView", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        this.I = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        C995960bup c995960bup = getGuessLikeContext().f;
        if (c995960bup != null && (c996110bv43 = c995960bup.b) != null) {
            c996110bv43.LIZ("lifemall_lynx_dispatch_action", new JsEventSubscriber() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView$registerLynxEvents$1
                /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r10) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "jsEvent"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        com.bytedance.ies.xbridge.XReadableMap r3 = r10.getParams()
                        r6 = 0
                        if (r3 == 0) goto L16
                        java.lang.String r1 = "containerID"
                        java.lang.String r0 = ""
                        java.lang.String r1 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r3, r1, r0)
                        if (r1 != 0) goto L18
                    L16:
                        java.lang.String r1 = ""
                    L18:
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView r0 = r9.a
                        java.lang.String r0 = r0.getContainerID()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L25
                        return
                    L25:
                        com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel r8 = new com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel
                        if (r3 == 0) goto L86
                        java.lang.String r1 = "action_type"
                        java.lang.String r0 = ""
                        java.lang.String r2 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r3, r1, r0)
                        java.lang.String r0 = "action_params"
                        com.bytedance.ies.xbridge.XReadableMap r0 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r3, r0, r6)
                        if (r0 == 0) goto L87
                        java.util.Map r1 = r0.toMap()
                    L3d:
                        boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
                        if (r0 != 0) goto L44
                        r1 = r6
                    L44:
                        r8.<init>(r2, r1)
                        if (r3 == 0) goto L84
                        java.lang.String r1 = "action_callback_event_name"
                        java.lang.String r0 = ""
                        java.lang.String r7 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r3, r1, r0)
                    L51:
                        X.0bvA r5 = new X.0bvA
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView r0 = r9.a
                        X.0boi r0 = r0.getTempModel()
                        com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r0.LIZIZ
                        java.lang.String r4 = r0.LJIIIIZZ
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView r0 = r9.a
                        r0.getTempModel()
                        java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                        r3.<init>()
                        kotlin.jvm.internal.ALambdaS148S1100000_23 r2 = new kotlin.jvm.internal.ALambdaS148S1100000_23
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView r1 = r9.a
                        r0 = 2
                        r2.<init>(r7, r1, r0)
                        r5.<init>(r8, r4, r3, r2)
                        com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView r0 = r9.a
                        X.0bnW r0 = r0.getGuessLikeContext()
                        X.0bup r0 = r0.f
                        if (r0 == 0) goto L83
                        com.bytedance.locallife.aweme.groupon.guesslike.event.ActionManager r0 = r0.a
                        if (r0 == 0) goto L83
                        r0.LIZ(r5, r6)
                    L83:
                        return
                    L84:
                        r7 = r6
                        goto L51
                    L86:
                        r2 = r6
                    L87:
                        r1 = r6
                        goto L3d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView$registerLynxEvents$1.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
                }
            });
        }
        C995960bup c995960bup2 = getGuessLikeContext().f;
        if (c995960bup2 != null && (c996110bv42 = c995960bup2.b) != null) {
            c996110bv42.LIZ("lifemall_lynx_subscribe_action", new JsEventSubscriber() { // from class: X.0but
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strOptString;
                    XReadableArray xReadableArrayOptArray;
                    String strOptString2;
                    Map<String, ? extends Object> map2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    try {
                        XReadableMap params = jsEvent.getParams();
                        GuessLikeLynxCard guessLikeLynxCard = null;
                        if (params == null || (strOptString = XCollectionsKt.optString(params, "containerID", "")) == null) {
                            strOptString = "";
                        }
                        if (!Intrinsics.areEqual(strOptString, this.a.getContainerID())) {
                            return;
                        }
                        C995950buo eventChainMonitorEvent$nearby_release = this.a.getEventChainMonitorEvent$nearby_release();
                        if (eventChainMonitorEvent$nearby_release != null) {
                            if (params == null) {
                                map2 = null;
                            } else {
                                map2 = params.toMap();
                            }
                            eventChainMonitorEvent$nearby_release.LJ(map2);
                        }
                        if (params != null && (xReadableArrayOptArray = XCollectionsKt.optArray(params, "itemDataList", null)) != null) {
                            IntRange intRangeUntil = RangesKt___RangesKt.until(0, xReadableArrayOptArray.size());
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                            Iterator<Integer> it = intRangeUntil.iterator();
                            while (it.hasNext()) {
                                XReadableMap xReadableMapAsMap = xReadableArrayOptArray.get(((IntIterator) it).nextInt()).asMap();
                                if (xReadableMapAsMap == null || (strOptString2 = XCollectionsKt.optString(xReadableMapAsMap, "action_type", "")) == null) {
                                    strOptString2 = "";
                                }
                                arrayList.add(strOptString2);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                if (C1009520cGh.LIZ((String) next)) {
                                    arrayList2.add(next);
                                }
                            }
                            final LynxComponentView lynxComponentView = this.a;
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                final String str2 = (String) it3.next();
                                lynxComponentView.LJJIIZI(str2, new InterfaceC996430bva() { // from class: X.0bv2
                                    @Override // X.InterfaceC996430bva
                                    public final boolean LIZ(C995960bup viewModel, C996170bvA ditoAction) {
                                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                                        LynxComponentView lynxComponentView2 = lynxComponentView;
                                        String eventName = str2;
                                        Map<String, ? extends Object> msg = C409310FuY.LIZ(new C409310FuY(1, null, ditoAction.LIZ.getParams()));
                                        lynxComponentView2.getClass();
                                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        GuessLikeLynxCard guessLikeLynxCard2 = lynxComponentView2.C;
                                        if (guessLikeLynxCard2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("card");
                                            guessLikeLynxCard2 = null;
                                        }
                                        guessLikeLynxCard2.getClass();
                                        guessLikeLynxCard2.f7959m.LIZIZ(eventName, msg);
                                        return true;
                                    }
                                });
                            }
                            GuessLikeLynxCard guessLikeLynxCard2 = this.a.C;
                            if (guessLikeLynxCard2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("card");
                            } else {
                                guessLikeLynxCard = guessLikeLynxCard2;
                            }
                            guessLikeLynxCard.f7959m.LIZ();
                            this.a.LJIILL();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.LynxComponentView$registerLynxEvents$2", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
        }
        LJJIIZI("onCoverLoadEvent", new InterfaceC996430bva() { // from class: X.0buw
            @Override // X.InterfaceC996430bva
            public final boolean LIZ(C995960bup viewModel, C996170bvA ditoAction) throws NumberFormatException {
                LynxViewModel lynxViewModel;
                long j;
                String str2;
                String str3;
                String str4;
                String strValueOf;
                Integer num3;
                String str5;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
                LynxComponentView lynxComponentView = this.LIZ;
                int iIntValue = 0;
                if (lynxComponentView.p == 0 || !Intrinsics.areEqual(ditoAction.LIZIZ, lynxComponentView.getTempModel().LIZIZ.LJIIIIZZ)) {
                    return false;
                }
                C992170boi viewModel2 = this.LIZ.getViewModel();
                Boolean bool = null;
                if ((viewModel2 instanceof LynxViewModel) && (lynxViewModel = (LynxViewModel) viewModel2) != null) {
                    Map<String, Object> params = ditoAction.LIZ.getParams();
                    if (!lynxViewModel.LJJIJLIJ && params != null && lynxViewModel.LJII > 0) {
                        lynxViewModel.LJJIJLIJ = true;
                        Object obj2 = params.get("timestamp");
                        if ((obj2 instanceof String) && (str5 = (String) obj2) != null) {
                            j = Long.parseLong(str5);
                        } else {
                            j = 0;
                        }
                        Object obj3 = params.get("geckoId");
                        if (obj3 instanceof String) {
                            str2 = (String) obj3;
                        } else {
                            str2 = null;
                        }
                        boolean z2 = params.get("templateUrl") instanceof String;
                        Object obj4 = params.get("success");
                        if (!(obj4 instanceof Boolean)) {
                            obj4 = null;
                        }
                        Object obj5 = params.get("loadCost");
                        if ((obj5 instanceof Integer) && (num3 = (Integer) obj5) != null) {
                            iIntValue = num3.intValue();
                        }
                        Object obj6 = params.get("imageUrl");
                        if (obj6 instanceof String) {
                            str3 = (String) obj6;
                        } else {
                            str3 = null;
                        }
                        Object obj7 = params.get("fromMemoryCache");
                        if (obj7 instanceof Boolean) {
                            bool = (Boolean) obj7;
                        }
                        C996080bv1 c996080bv1 = lynxViewModel.LJJIJL;
                        boolean zAreEqual = Intrinsics.areEqual(obj4, Boolean.TRUE);
                        String str6 = ProfileManager.VERSION;
                        String strValueOf2 = "0";
                        if (!zAreEqual) {
                            str4 = "0";
                        } else {
                            str4 = ProfileManager.VERSION;
                        }
                        c996080bv1.LJFF("load_result", str4);
                        long j2 = j - lynxViewModel.LJII;
                        if (str2 != null) {
                            lynxViewModel.LJJIJL.LJFF("gecko_id", str2);
                        }
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            C996080bv1 c996080bv12 = lynxViewModel.LJJIJL;
                            if (!zBooleanValue) {
                                str6 = "0";
                            }
                            c996080bv12.LJFF("from_memory", str6);
                        }
                        if (str3 != null) {
                            lynxViewModel.LJJIJL.LJFF("url", str3);
                        }
                        lynxViewModel.LJJIJL.LJFF(Scene.SCENE_SERVICE, lynxViewModel.LIZ.f2771m);
                        lynxViewModel.LJJIJL.LJFF("type", "saas");
                        C996080bv1 c996080bv13 = lynxViewModel.LJJIJL;
                        if (j2 <= 0) {
                            strValueOf = "0";
                        } else {
                            strValueOf = String.valueOf(j2);
                        }
                        c996080bv13.LJFF("actual_duration", strValueOf);
                        C996080bv1 c996080bv14 = lynxViewModel.LJJIJL;
                        if (iIntValue > 0) {
                            strValueOf2 = String.valueOf(iIntValue);
                        }
                        c996080bv14.LJFF("load_duration", strValueOf2);
                        lynxViewModel.LJJIJL.LJII = lynxViewModel.LJJIJ();
                        lynxViewModel.LJJIJL.LJIIIIZZ = lynxViewModel.LJJIIZ();
                        lynxViewModel.LJJIJL.LJ();
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        C995960bup c995960bup3 = getGuessLikeContext().f;
        if (c995960bup3 != null && (c996110bv4 = c995960bup3.b) != null) {
            c996110bv4.LIZ("onCardPlayEvent", new JsEventSubscriber() { // from class: X.0boE
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strOptString;
                    int iOptInt;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params == null || (strOptString = XCollectionsKt.optString(params, "card_id", "")) == null) {
                        strOptString = "";
                    }
                    if (params != null) {
                        iOptInt = XCollectionsKt.optInt(params, "type", 0);
                    } else {
                        iOptInt = -1;
                    }
                    if (!TextUtils.equals(strOptString, this.a.getTempModel().LJJIFFI())) {
                        return;
                    }
                    if (iOptInt != 1) {
                        if (iOptInt == 2) {
                            LynxComponentView lynxComponentView = this.a;
                            if (lynxComponentView.f7962J) {
                                lynxComponentView.f7962J = false;
                                GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy = lynxComponentView.getGuessLikeContext().d;
                                if (guessLikeFeedPlayStrategy != null) {
                                    guessLikeFeedPlayStrategy.LJ(lynxComponentView, IGuessLikePlayStateListener.FailedReason.PLAYER_ERROR);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LynxComponentView lynxComponentView2 = this.a;
                    if (!lynxComponentView2.f7962J) {
                        return;
                    }
                    lynxComponentView2.f7962J = false;
                    GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy2 = lynxComponentView2.getGuessLikeContext().d;
                    if (guessLikeFeedPlayStrategy2 == null) {
                        return;
                    }
                    guessLikeFeedPlayStrategy2.LIZJ(lynxComponentView2);
                }
            });
        }
        setOnClickListener(new ALambdaS854S0100000_23(this, 145));
        if (guessLikeContext.LIZLLL()) {
            setOnLongClickListener(new Function4<Float, Float, Float, Float, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3, Float f4) {
                    LynxBaseUI lynxBaseUIFindUIByIdSelector;
                    int height;
                    int height2;
                    f.floatValue();
                    float fFloatValue = f2.floatValue();
                    f3.floatValue();
                    f4.floatValue();
                    GuessLikeLynxCard guessLikeLynxCard = LynxComponentView.this.C;
                    if (guessLikeLynxCard != null) {
                        LynxBaseUI lynxBaseUIFindUIByIdSelector2 = null;
                        AnnieXLynxView annieXLynxView = guessLikeLynxCard.e;
                        if (annieXLynxView != null) {
                            lynxBaseUIFindUIByIdSelector = annieXLynxView.findUIByIdSelector("main_card");
                        } else {
                            lynxBaseUIFindUIByIdSelector = null;
                        }
                        GuessLikeLynxCard guessLikeLynxCard2 = LynxComponentView.this.C;
                        if (guessLikeLynxCard2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("card");
                            guessLikeLynxCard2 = null;
                        }
                        AnnieXLynxView annieXLynxView2 = guessLikeLynxCard2.e;
                        if (annieXLynxView2 != null) {
                            lynxBaseUIFindUIByIdSelector2 = annieXLynxView2.findUIByIdSelector("after_recommend_card");
                        }
                        if (lynxBaseUIFindUIByIdSelector2 != null && lynxBaseUIFindUIByIdSelector2.getHeight() > 0) {
                            height = lynxBaseUIFindUIByIdSelector2.getHeight() + DimensUtilKt.LIZIZ(5);
                        } else {
                            height = 0;
                        }
                        if (lynxBaseUIFindUIByIdSelector != null) {
                            height2 = lynxBaseUIFindUIByIdSelector.getHeight();
                        } else {
                            height2 = LynxComponentView.this.getHeight() - height;
                        }
                        if (fFloatValue > height2 && lynxBaseUIFindUIByIdSelector2 != null) {
                            C991130bn2 c991130bn2 = guessLikeContext.i;
                            if (c991130bn2 != null) {
                                c991130bn2.LIZJ(LynxComponentView.this.getTempModel(), LynxComponentView.this, true, lynxBaseUIFindUIByIdSelector2.getHeight());
                            }
                        } else {
                            C991130bn2 c991130bn22 = guessLikeContext.i;
                            if (c991130bn22 != null) {
                                c991130bn22.LIZJ(LynxComponentView.this.getTempModel(), LynxComponentView.this, false, height2);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0bvB
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i8 - i6;
                int i10 = i4 - i2;
                LynxComponentView lynxComponentView = this.a;
                if (!lynxComponentView.I) {
                    if (i9 != 0 && i10 != i9 && lynxComponentView.E) {
                        lynxComponentView.E = false;
                        lynxComponentView.LJJJI();
                        return;
                    }
                    return;
                }
                if (lynxComponentView.getTempModel().LJJIL != i10) {
                    this.a.getTempModel().LJJIL = i10;
                }
                if (i9 == 0 || i10 == i9) {
                    return;
                }
                LynxComponentView lynxComponentView2 = this.a;
                if (!lynxComponentView2.F) {
                    return;
                }
                lynxComponentView2.F = false;
                lynxComponentView2.LJJJI();
            }
        });
        this.K = new LynxViewClient() { // from class: X.0bvI
            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingSetup(Map<String, Object> map2) {
                C991430bnW c991430bnW;
                InterfaceC985750beM interfaceC985750beM;
                Unit unit;
                Map map3;
                Long l;
                long jLongValue;
                Long l2;
                Long l3;
                Long l4;
                Long l5;
                Long l6;
                Long l7;
                Long l8;
                super.onTimingSetup(map2);
                LynxComponentView lynxComponentView = this.a;
                boolean z2 = lynxComponentView.A;
                lynxComponentView.A = false;
                C977190bQY c977190bQY = guessLikeContext.u;
                if (c977190bQY != null && (c991430bnW = c977190bQY.LIZJ) != null && (interfaceC985750beM = c991430bnW.h) != null && !interfaceC985750beM.no() && map2 != null) {
                    C996240bvH c996240bvH = this.a.G;
                    if (c996240bvH != null) {
                        try {
                            Object obj2 = map2.get("setup_timing");
                            if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                                Object obj3 = map3.get("ui_operation_flush_end");
                                if (obj3 instanceof Long) {
                                    l = (Long) obj3;
                                } else {
                                    l = null;
                                }
                                long jLongValue2 = 0;
                                if (l == null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = l.longValue();
                                }
                                c996240bvH.LIZIZ = jLongValue;
                                Object obj4 = map3.get("draw_end");
                                if ((obj4 instanceof Long) && (l8 = (Long) obj4) != null) {
                                    jLongValue2 = l8.longValue();
                                }
                                c996240bvH.LIZJ = jLongValue2;
                                Object obj5 = map3.get("decode_start");
                                if (obj5 instanceof Long) {
                                    l2 = (Long) obj5;
                                } else {
                                    l2 = null;
                                }
                                Object obj6 = map3.get("lepus_excute_end");
                                if (obj6 instanceof Long) {
                                    l3 = (Long) obj6;
                                } else {
                                    l3 = null;
                                }
                                if (l2 != null && l3 != null) {
                                    c996240bvH.LIZLLL = l3.longValue() - l2.longValue();
                                }
                                Object obj7 = map3.get("data_processor_start");
                                if (obj7 instanceof Long) {
                                    l4 = (Long) obj7;
                                } else {
                                    l4 = null;
                                }
                                Object obj8 = map3.get("dispatch_end");
                                if (obj8 instanceof Long) {
                                    l5 = (Long) obj8;
                                } else {
                                    l5 = null;
                                }
                                if (l4 != null && l5 != null) {
                                    c996240bvH.LJ = l5.longValue() - l4.longValue();
                                }
                                Object obj9 = map3.get("dispatch_end");
                                if (obj9 instanceof Long) {
                                    l6 = (Long) obj9;
                                } else {
                                    l6 = null;
                                }
                                Object obj10 = map3.get("ui_operation_flush_end");
                                if (obj10 instanceof Long) {
                                    l7 = (Long) obj10;
                                } else {
                                    l7 = null;
                                }
                                if (l6 != null && l7 != null) {
                                    c996240bvH.LJFF = l7.longValue() - l6.longValue();
                                }
                                C1001680c43.LIZIZ(c996240bvH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_first_load", String.valueOf(z2))));
                                C1001680c43.LIZIZ(c996240bvH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_update_data", "false")));
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.ly.LynxPerfInfo", "fillMetrics", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    C996240bvH c996240bvH2 = this.a.G;
                    if (c996240bvH2 != null) {
                        C1001680c43.LIZ(c996240bvH2);
                    }
                    this.a.G = null;
                }
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str2) {
                C991430bnW c991430bnW;
                InterfaceC985750beM interfaceC985750beM;
                Long l;
                long jLongValue;
                Long l2;
                Long l3;
                Long l4;
                Long l5;
                Long l6;
                super.onTimingUpdate(map2, map3, str2);
                LynxComponentView lynxComponentView = this.a;
                boolean z2 = lynxComponentView.A;
                lynxComponentView.A = false;
                C977190bQY c977190bQY = guessLikeContext.u;
                if (c977190bQY != null && (c991430bnW = c977190bQY.LIZJ) != null && (interfaceC985750beM = c991430bnW.h) != null && !interfaceC985750beM.no() && map3 != null) {
                    C996240bvH c996240bvH = this.a.G;
                    if (c996240bvH != null) {
                        try {
                            Long l7 = map3.get("ui_operation_flush_end");
                            if (l7 instanceof Long) {
                                l = l7;
                            } else {
                                l = null;
                            }
                            long jLongValue2 = 0;
                            if (l == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = l.longValue();
                            }
                            c996240bvH.LIZIZ = jLongValue;
                            Long l8 = map3.get("draw_end");
                            if ((l8 instanceof Long) && (l6 = l8) != null) {
                                jLongValue2 = l6.longValue();
                            }
                            c996240bvH.LIZJ = jLongValue2;
                            Long l9 = map3.get("diff_vdom_start");
                            if (l9 instanceof Long) {
                                l2 = l9;
                            } else {
                                l2 = null;
                            }
                            Long l10 = map3.get("dispatch_end");
                            if (l10 instanceof Long) {
                                l3 = l10;
                            } else {
                                l3 = null;
                            }
                            if (l2 != null && l3 != null) {
                                c996240bvH.LJ = l3.longValue() - l2.longValue();
                            }
                            Long l11 = map3.get("dispatch_end");
                            if (l11 instanceof Long) {
                                l4 = l11;
                            } else {
                                l4 = null;
                            }
                            Long l12 = map3.get("ui_operation_flush_end");
                            if (l12 instanceof Long) {
                                l5 = l12;
                            } else {
                                l5 = null;
                            }
                            if (l4 != null && l5 != null) {
                                c996240bvH.LJFF = l5.longValue() - l4.longValue();
                            }
                            C1001680c43.LIZIZ(c996240bvH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_first_load", String.valueOf(z2))));
                            C1001680c43.LIZIZ(c996240bvH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_update_data", "true")));
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.ly.LynxPerfInfo", "fillUpdateMetrics", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    C996240bvH c996240bvH2 = this.a.G;
                    if (c996240bvH2 != null) {
                        C1001680c43.LIZ(c996240bvH2);
                    }
                    this.a.G = null;
                }
            }
        };
    }

    public final void LJJIZ(final Uri uri, final boolean z, final Throwable th) {
        final LynxViewModel tempModel = getTempModel();
        if (!tempModel.LJIJI) {
            tempModel.LJIJI = true;
            Runnable runnable = new Runnable() { // from class: X.0bUt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String message;
                    String string;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    linkedHashMap.put("result", str);
                    Uri uri2 = uri;
                    if (uri2 != null && (string = uri2.toString()) != null) {
                        linkedHashMap.put("url", string);
                    }
                    Throwable th2 = th;
                    if (th2 != null && (message = th2.getMessage()) != null) {
                        linkedHashMap.put("err_msg", message);
                    }
                    LynxViewModel lynxViewModel = tempModel;
                    lynxViewModel.LIZ.LJ("life_feed_dynamic_card_show_monitor", linkedHashMap, lynxViewModel);
                }
            };
            if (C424501eC.LIZ(tempModel.LIZ.f2771m) && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ThreadPoolHelper.getIOExecutor().execute(runnable);
            } else {
                runnable.run();
            }
        }
    }
}
