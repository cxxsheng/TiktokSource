package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card;

import X.AbstractC1673700tXx;
import X.AbstractC21404118iq;
import X.AnonymousClass1938;
import X.AnonymousClass1939;
import X.C08OV;
import X.C1069280dp5;
import X.C10835045m;
import X.C1362180lRV;
import X.C1567880qnH;
import X.C1573440qwF;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C192F;
import X.C193B;
import X.C195J;
import X.C2128408Fj;
import X.C21401518iQ;
import X.C215228194t;
import X.C215236195b;
import X.C951690alQ;
import X.InterfaceC1673630tXq;
import X.InterfaceC21422818lr;
import X.InterfaceC21423018lt;
import X.InterfaceC21510018zv;
import X.InterfaceC951730alU;
import X.ViewOnLayoutChangeListenerC215225194q;
import Y.ACListenerS41S0100000_3;
import Y.AObserverS272S0100000_44;
import Y.AObserverS401S0200000_44;
import android.content.Context;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.ab.EnableCleanModelFallback;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.AbsV1CardAction;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LokiV1CardController extends AbstractC1673700tXx implements InterfaceC21423018lt {
    public static final LokiLayoutParams L = new LokiLayoutParams("default", 270, 138, Boolean.FALSE, null, null, null, "left_container", null, null, null, null, 11, null, null, 0, 0, 0, "", null, null);
    public final ComponentShowManager A;
    public C193B B;
    public boolean C;
    public C1567880qnH D;
    public C195J E;
    public ViewOnLayoutChangeListenerC215225194q F;
    public final Lazy G;
    public final AbsV1CardAction H;
    public final AObserverS401S0200000_44 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObserverS272S0100000_44 f9169J;
    public C215228194t K;
    public View y;
    public InterfaceC21510018zv z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    @Override // X.InterfaceC21423018lt
    public final void LIZIZ() {
        InterfaceC1673630tXq interfaceC1673630tXqLIZ = this.x.LIZ();
        if (interfaceC1673630tXqLIZ != null) {
            interfaceC1673630tXqLIZ.LIZIZ();
        }
    }

    @Override // X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        Set<InterfaceC21422818lr> setCreateShowStrategy;
        HashSet hashSet = new HashSet();
        IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
        if (iAdCardServiceLIZ != null && (setCreateShowStrategy = iAdCardServiceLIZ.createShowStrategy(this.a)) != null) {
            hashSet.addAll(setCreateShowStrategy);
        }
        hashSet.add(new AbstractC21404118iq() { // from class: X.18io
            public C195J LJ;
            public final AObserverS272S0100000_44 LJFF = new AObserverS272S0100000_44(this, 7);

            @Override // X.AbstractC21404118iq, X.InterfaceC21422818lr
            public final void release() {
                C1673830tYA<C1355280lGN> c1673830tYA;
                super.release();
                C195J c195j = this.LJ;
                if (c195j != null && (c1673830tYA = c195j.b) != null) {
                    c1673830tYA.removeObserver(this.LJFF);
                }
                this.LJ = null;
            }

            @Override // X.AbstractC21404118iq
            public final void LIZIZ(C146D provider) {
                C1673830tYA<C1355280lGN> c1673830tYA;
                Intrinsics.checkNotNullParameter(provider, "provider");
                Fragment fragment = provider.getFragment();
                if (fragment != null) {
                    C195J c195j = null;
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                    if (viewModelProviderLIZ != null) {
                        c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
                    }
                    this.LJ = c195j;
                    if (c195j != null && (c1673830tYA = c195j.b) != null) {
                        c1673830tYA.observe(fragment, this.LJFF, false);
                    }
                }
            }
        });
        return hashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        this.C = false;
        this.A.LIZIZ();
        this.E = null;
        this.B = null;
        EventBusWrapper.unregister(this);
        this.H.LJI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        AdCardDependManager adCardDependManager2 = AdCardDependManager.LIZIZ;
        if (adCardDependManager2.LIZ() == null) {
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (CommonAdDataBaseUtils.LJJLIIIJJIZ(aweme)) {
            AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager2.LIZ();
            Intrinsics.checkNotNull(anonymousClass1939LIZ);
            anonymousClass1939LIZ.LJJIJIIJIL(aweme, "3");
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C215228194t c215228194t = this.K;
        if (c215228194t != null) {
            QmiHandler.removeCallbacks2(c215228194t.LJ.a.LJIIIIZZ(0, null), c215228194t.LIZ);
        }
        this.K = null;
        C1573440qwF c1573440qwF = (C1573440qwF) this.G.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
        ViewOnLayoutChangeListenerC215225194q viewOnLayoutChangeListenerC215225194q = this.F;
        if (viewOnLayoutChangeListenerC215225194q != null) {
            viewOnLayoutChangeListenerC215225194q.a.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC215225194q);
        }
        this.F = null;
        this.H.LJII();
        this.C = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        EventBusWrapper.register(this);
        this.C = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4);
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.H.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.A.LIZ();
        C195J c195j = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null) {
            c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
        }
        this.E = c195j;
        AbsV1CardAction absV1CardAction = this.H;
        absV1CardAction.LJII = c195j;
        absV1CardAction.LJ();
        C195J c195j2 = this.E;
        if (c195j2 != null) {
            c195j2.c.observe(fragment, this.I, false);
            c195j2.s.observe(fragment, this.f9169J, false);
        }
        this.B = new C193B(AdCardDependManager.LIZIZ.LIZ(), this.a.getAweme(), this.a.getContext());
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        C1573440qwF c1573440qwF = (C1573440qwF) this.G.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        C215228194t c215228194t = this.K;
        if (c215228194t != null) {
            c215228194t.LIZLLL = c215228194t.LIZIZ - (SystemClock.uptimeMillis() - c215228194t.LIZJ);
            QmiHandler.removeCallbacks2(c215228194t.LJ.a.LJIIIIZZ(0, null), c215228194t.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        C215228194t c215228194t = this.K;
        if (c215228194t != null) {
            c215228194t.LJ.a.LJIIIIZZ(0, null).postDelayed(c215228194t.LIZ, c215228194t.LIZLLL);
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJL(HashMap<String, Object> map) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        JSONObject cardData;
        Intrinsics.checkNotNullParameter(map, "map");
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get("3")) != null && (cardData = cardStruct.getCardData()) != null) {
            map.put("page_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(cardData));
            map.put("type", "3");
        }
    }

    @Subscribe
    public final void onCardStatus(C1567880qnH adCardStatus) {
        IComponentView iComponentViewLJIIJ;
        Intrinsics.checkNotNullParameter(adCardStatus, "adCardStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardStatus(");
        sb.append(adCardStatus.LJ);
        sb.append(')');
        AdALogHelper.LJIIIIZZ("V1CardMig", StringBuilderCache.release(sb));
        InterfaceC21510018zv interfaceC21510018zv = this.z;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null && adCardStatus.LJ == iComponentViewLJIIJ.hashCode()) {
            this.D = adCardStatus;
            this.H.LJFF = adCardStatus;
        }
    }

    @Override // X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        Object objLJIIJ;
        View view;
        Boolean value;
        boolean zIsInstalledApp;
        boolean zLJJIIJZLJL;
        C1567880qnH c1567880qnH;
        final IComponentView iComponentViewLJIIJ;
        QArchLiveData<String> qArchLiveData;
        View view2;
        MutableLiveData mutableLiveData;
        C1673830tYA<C192F> c1673830tYA;
        int iLIZ;
        String strLJIILJJIL;
        AdFeedUIControlVM adFeedUIControlVMLIZ;
        C1673830tYA<C21401518iQ> c1673830tYA2;
        C21401518iQ value2;
        C1673830tYA<Boolean> c1673830tYA3;
        AwemeRawAd awemeRawAdLIZIZ;
        AnonymousClass1939 anonymousClass1939LIZ;
        this.a.getEventType();
        InterfaceC21510018zv interfaceC21510018zv = this.z;
        String aid = null;
        if (interfaceC21510018zv != null) {
            objLJIIJ = interfaceC21510018zv.LJIIJ();
        } else {
            objLJIIJ = null;
        }
        if (objLJIIJ instanceof View) {
            view = (View) objLJIIJ;
        } else {
            view = null;
        }
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null && !CommonAdDataBaseUtils.LJJLIIIJL(this.a.getAweme())) {
            return;
        }
        if (adCardDependManager.LIZ() != null && (anonymousClass1939LIZ = adCardDependManager.LIZ()) != null && anonymousClass1939LIZ.LJIJ()) {
            return;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.canShowLynxBtn2CardAnim()) {
            return;
        }
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.a.getFragment(), 6);
        if (c1673740tY1LIZ != null && (c1673830tYA3 = c1673740tY1LIZ.l) != null) {
            value = c1673830tYA3.getValue();
        } else {
            value = null;
        }
        if (((Boolean) EnableCleanModelFallback.LIZ.getValue()).booleanValue() && (adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(this.a.getFragment())) != null && (c1673830tYA2 = adFeedUIControlVMLIZ.f) != null && (value2 = c1673830tYA2.getValue()) != null && value2.LIZ && (value == null || !value.booleanValue())) {
            return;
        }
        if (adCardDependManager.LIZ() != null) {
            AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
            if (anonymousClass1939LIZ2 != null) {
                zLJJIIJZLJL = anonymousClass1939LIZ2.LJJIIJZLJL(this.a.getAweme());
            } else {
                zLJJIIJZLJL = false;
            }
            Context context = this.a.getContext();
            AnonymousClass1939 anonymousClass1939LIZ3 = adCardDependManager.LIZ();
            if (anonymousClass1939LIZ3 != null) {
                strLJIILJJIL = anonymousClass1939LIZ3.LJIILJJIL(this.a.getAweme());
            } else {
                strLJIILJJIL = null;
            }
            zIsInstalledApp = ToolUtils.isInstalledApp(context, strLJIILJJIL);
        } else {
            zIsInstalledApp = false;
            zLJJIIJZLJL = false;
        }
        if ((CommonAdDataBaseUtils.LJJLIIIJJIZ(this.a.getAweme()) && (zLJJIIJZLJL || zIsInstalledApp)) || ViewUtils.LJII(view) || this.C || (c1567880qnH = this.D) == null || c1567880qnH.LIZ != 1) {
            return;
        }
        AdALogHelper.LJIIIIZZ("V1CardMig", "show");
        InterfaceC21510018zv interfaceC21510018zv2 = this.z;
        if (interfaceC21510018zv2 != null) {
            iComponentViewLJIIJ = interfaceC21510018zv2.LJIIJ();
            if (iComponentViewLJIIJ != null) {
                iComponentViewLJIIJ.setVisible(true);
            }
        } else {
            iComponentViewLJIIJ = null;
        }
        View view3 = this.y;
        if (view3 != null) {
            if (C1069280dp5.LIZ(view3.getContext())) {
                iLIZ = -C1362180lRV.LIZ(view3);
            } else {
                iLIZ = C1362180lRV.LIZ(view3);
            }
            C2128408Fj.LIZIZ(view3, 200L, view3.getAlpha(), 0.0f);
            C1362180lRV.LIZIZ(view3, view3.getTranslationX(), iLIZ);
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null) {
            C195J c195j = this.E;
            if (c195j != null && (c1673830tYA = c195j.a) != null) {
                c1673830tYA.postValue(new C192F(true, AnonymousClass1938.LJIIZILJ(aweme2)));
            }
            C195J c195j2 = this.E;
            if (c195j2 != null && (mutableLiveData = c195j2.i) != null) {
                C215236195b c215236195b = new C215236195b();
                c215236195b.LIZ(new ALambdaS267S0300000_44(iComponentViewLJIIJ, this, aweme2, 12));
                mutableLiveData.postValue(c215236195b.LIZ);
            }
        }
        if ((iComponentViewLJIIJ instanceof View) && (view2 = (View) iComponentViewLJIIJ) != null) {
            view2.setTranslationX(-(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 270, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            view2.setTranslationY(0.0f);
        }
        this.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.194l
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r2v8, types: [X.194x] */
            @Override // java.lang.Runnable
            public final void run() {
                int showDuration;
                AnonymousClass1939 anonymousClass1939;
                Aweme aweme3;
                AwemeRawAd awemeRawAdLIZIZ2;
                CardStruct cardStructLJIJJ;
                String gameCardData;
                String str;
                AwemeRawAd awemeRawAdLIZIZ3;
                ILokiBus iLokiBusLIZ;
                View view4;
                Object obj = iComponentViewLJIIJ;
                String cardUrl = null;
                if ((obj instanceof View) && (view4 = (View) obj) != null) {
                    view4.animate().setDuration(200L).alpha(1.0f).translationX(0.0f).start();
                }
                CardStruct cardStructLIZIZ = AnonymousClass1938.LIZIZ(this.a.getAweme());
                if (cardStructLIZIZ != null) {
                    showDuration = cardStructLIZIZ.getShowDuration();
                } else {
                    showDuration = -1;
                }
                if (showDuration > 0) {
                    final LokiV1CardController lokiV1CardController = this;
                    lokiV1CardController.K = new C215228194t(lokiV1CardController, new Runnable() { // from class: X.194x
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            lokiV1CardController.H.LIZJ();
                        }
                    }, showDuration * 1000);
                    C215228194t c215228194t = this.K;
                    if (c215228194t != null) {
                        c215228194t.LIZJ = SystemClock.uptimeMillis();
                        c215228194t.LJ.a.LJIIIIZZ(0, null).postDelayed(c215228194t.LIZ, c215228194t.LIZLLL);
                    }
                }
                C191Z c191zLIZIZ = this.x.LIZIZ();
                if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                    iLokiBusLIZ.LJ("feedCardStartUnfold", null);
                    JSONObject jSONObject = C929230aBC.LIZ;
                    if (jSONObject != null) {
                        iLokiBusLIZ.LJ("changePaidLiveStatusAndSeconds", jSONObject);
                    }
                }
                Aweme aweme4 = this.a.getAweme();
                CardStruct cardStructLJIJJ2 = CommonAdDataBaseUtils.LJIJJ(this.a.getAweme());
                if (cardStructLJIJJ2 != null) {
                    cardUrl = cardStructLJIJJ2.getCardUrl();
                }
                C192H.LIZIZ(aweme4, "card_web", cardUrl);
                LokiV1CardController lokiV1CardController2 = this;
                int i = 1;
                lokiV1CardController2.C = true;
                AnonymousClass1938.LJIIIZ(lokiV1CardController2.a.getAweme());
                if (this.a.getAweme() != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.a.getAweme())) != null) {
                    awemeRawAdLIZIZ3.setAdConvertCompomentShowTimestamp(System.currentTimeMillis());
                }
                C193B c193b = this.B;
                if (c193b != null && (anonymousClass1939 = c193b.LIZ) != null && (aweme3 = c193b.LIZIZ) != null) {
                    boolean zLJIILL = anonymousClass1939.LJIILL(aweme3);
                    String strLIZJ = c193b.LIZ.LIZJ(c193b.LIZIZ);
                    long jLJIILIIL = c193b.LIZ.LJIILIIL(c193b.LIZIZ);
                    AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
                    anonymousClass1922.LIZIZ = "othershow";
                    anonymousClass1922.LIZJ = "card";
                    anonymousClass1922.LIZJ(c193b.LIZIZ);
                    anonymousClass1922.LJI = zLJIILL;
                    anonymousClass1922.LIZIZ(strLIZJ);
                    anonymousClass1922.LJIIIIZZ = jLJIILIIL;
                    anonymousClass1922.LJIIIZ = "";
                    Map<String, ? extends Object> adExtraData = C193B.LIZ(c193b.LIZIZ);
                    Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
                    anonymousClass1922.LJIIJ = adExtraData;
                    c193b.LIZIZ(anonymousClass1922.LIZLLL());
                    Aweme aweme5 = c193b.LIZIZ;
                    if (aweme5 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(aweme5)) != null && (gameCardData = cardStructLJIJJ.getGameCardData()) != null) {
                        try {
                            if (C193I.LJI(awemeRawAdLIZIZ2)) {
                                str = "dou_plus";
                            } else if (C193I.LJFF(aweme5)) {
                                str = "effective_ad";
                            } else {
                                str = "natural";
                            }
                            JSONObject jSONObject2 = new JSONObject(gameCardData);
                            HashMap map = new HashMap();
                            map.put("game_id", jSONObject2.optString("game_id"));
                            map.put("promote_id", String.valueOf(aweme5.authorUserId));
                            map.put("btn_type", "livecell_card");
                            map.put("room_id", aweme5.getAid());
                            map.put("enter_from_merge", "homepage_hot");
                            map.put("is_other_channel", str);
                            map.put("log_extra", awemeRawAdLIZIZ2.getLogExtra());
                            map.put("value", awemeRawAdLIZIZ2.getCreativeIdStr());
                            map.put("ad_plan_id", String.valueOf(awemeRawAdLIZIZ2.getAdId()));
                            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme5);
                            if (awemeRawAdLIZIZ4 == null) {
                                i = 0;
                            } else if (awemeRawAdLIZIZ4.getDouPlusType() != 2) {
                                i = 2;
                            }
                            map.put("is_from_ad", String.valueOf(i));
                            map.put("is_ads", ProfileManager.VERSION);
                            LiveOuterService.LLLLLLIL().getLive().gamePromoteMonitorLink(0, "livesdk_game_promote_user_btn_show", map);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.v1c.v1c1", "lgapro6cars", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }, 200L);
        AdFeedUIControlVM adFeedUIControlVMLIZ2 = AdFeedUIControlVM.Companion.LIZ(this.a.getFragment());
        if (adFeedUIControlVMLIZ2 != null && (qArchLiveData = adFeedUIControlVMLIZ2.k) != null) {
            Aweme aweme3 = this.a.getAweme();
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            qArchLiveData.postValue(aid);
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.G.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
    }

    @Override // X.AbstractC1673700tXx
    public final void LJJLIIIJ(InterfaceC21510018zv lokiComponent) {
        ViewGroup viewGroup;
        int i;
        boolean z;
        FrameLayout.LayoutParams layoutParams;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeAdData awemeAdData2;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLokiComponentRenderSuccess(");
        sb.append(lokiComponent.LJIIIZ().getComponentId());
        sb.append(')');
        AdALogHelper.LJIIIIZZ("V1CardMig", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(lokiComponent.LJIIIZ().getComponentId(), "card_3")) {
            this.z = lokiComponent;
            AbsV1CardAction absV1CardAction = this.H;
            C193B c193b = this.B;
            absV1CardAction.LJ = lokiComponent;
            absV1CardAction.LIZ(c193b);
            InterfaceC21510018zv interfaceC21510018zv = this.z;
            Object objLJIIJ = null;
            if (interfaceC21510018zv != null) {
                objLJIIJ = interfaceC21510018zv.LJIIJ();
            }
            if ((objLJIIJ instanceof FrameLayout) && (viewGroup = (ViewGroup) objLJIIJ) != null) {
                AppCompatImageView appCompatImageView = new AppCompatImageView(viewGroup.getContext());
                Aweme aweme = this.a.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData2 = awemeRawAdLIZIZ2.adData) != null && awemeAdData2.getUseNewStyleGuide()) {
                    i = R.drawable.__res_0x7f0825a0;
                } else {
                    i = this.H.LIZJ;
                }
                appCompatImageView.setImageResource(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS41S0100000_3(this, 298));
                Aweme aweme2 = this.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && awemeAdData.getUseNewStyleGuide()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    float f = 24;
                    layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.gravity = 8388661;
                    float f2 = 8;
                    layoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                } else {
                    float f3 = 44;
                    layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.gravity = 8388661;
                }
                viewGroup.addView(appCompatImageView, layoutParams);
                ViewOnLayoutChangeListenerC215225194q viewOnLayoutChangeListenerC215225194q = new ViewOnLayoutChangeListenerC215225194q(viewGroup, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                this.F = viewOnLayoutChangeListenerC215225194q;
                viewOnLayoutChangeListenerC215225194q.a.addOnLayoutChangeListener(viewOnLayoutChangeListenerC215225194q);
                int measuredWidth = viewOnLayoutChangeListenerC215225194q.a.getMeasuredWidth();
                int measuredHeight = viewOnLayoutChangeListenerC215225194q.a.getMeasuredHeight();
                viewOnLayoutChangeListenerC215225194q.a.setClipToOutline(true);
                viewOnLayoutChangeListenerC215225194q.a.setOutlineProvider(new C10835045m(viewOnLayoutChangeListenerC215225194q.b, measuredWidth, measuredHeight));
                return;
            }
            EnsureManager.ensureNotReachHere("Loki ComponentView is not FrameLayout");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LokiV1CardController(final X.C146D r5, final X.InterfaceC1673490tXc r6) {
        /*
            r4 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "lokiProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>(r5, r6)
            com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager r1 = new com.ss.android.ugc.aweme.ad.base.component.show.ComponentShowManager
            com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum r0 = com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum.LokiComponent
            r1.<init>(r5, r4, r0)
            r4.A = r1
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 242(0xf2, float:3.39E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r4.G = r0
            X.193B r3 = r4.B
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            com.ss.android.ugc.aweme.feed.model.CardStruct r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIJJ(r0)
            if (r0 == 0) goto Lb9
            int r0 = r0.getCardType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto Lb9
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L5b
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.FormV1CardAction r2 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.FormV1CardAction
            r2.<init>(r6, r5, r3)
        L45:
            r4.H = r2
            Y.AObserverS401S0200000_44 r1 = new Y.AObserverS401S0200000_44
            r0 = 0
            r1.<init>(r5, r4, r0)
            r4.I = r1
            Y.AObserverS272S0100000_44 r1 = new Y.AObserverS272S0100000_44
            r0 = 5
            r1.<init>(r4, r0)
            r4.f9169J = r1
            r2.LIZLLL()
            return
        L5b:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L68
            X.194z r2 = new X.194z
            r2.<init>(r6, r5)
            goto L45
        L68:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L75
            X.0qwl r2 = new X.0qwl
            r2.<init>(r6, r5, r3)
            goto L45
        L75:
            int r1 = r2.intValue()
            r0 = 12
            if (r1 != r0) goto L83
            X.0qwk r2 = new X.0qwk
            r2.<init>(r6, r5)
            goto L45
        L83:
            int r1 = r2.intValue()
            r0 = 18
            if (r1 != r0) goto L91
            X.1950 r2 = new X.1950
            r2.<init>(r6, r5)
            goto L45
        L91:
            int r1 = r2.intValue()
            r0 = 6
            if (r1 != r0) goto L9e
            X.194v r2 = new X.194v
            r2.<init>(r6, r5)
            goto L45
        L9e:
            int r1 = r2.intValue()
            r0 = 11
            if (r1 != r0) goto Lac
            X.194w r2 = new X.194w
            r2.<init>(r6, r5)
            goto L45
        Lac:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto Lb9
            X.194o r2 = new X.194o
            r2.<init>(r6, r5)
            goto L45
        Lb9:
            X.194y r2 = new X.194y
            r2.<init>(r6, r5)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController.<init>(X.146D, X.0tXc):void");
    }
}
