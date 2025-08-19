package com.ss.android.ugc.aweme.commercialize.feed.mask;

import X.AnonymousClass1911;
import X.AnonymousClass1938;
import X.C0Y1L;
import X.C146D;
import X.C1550160qKh;
import X.C1567830qnC;
import X.C1567840qnD;
import X.C1572540qun;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1690690tzM;
import X.C191I;
import X.C191N;
import X.C192Q;
import X.C192R;
import X.C192T;
import X.C192U;
import X.C192W;
import X.C195J;
import X.C197K;
import X.C19CK;
import X.C21401418iP;
import X.C21401518iQ;
import X.C21403518ik;
import X.C215161192e;
import X.C215169192m;
import X.C215170192n;
import X.C21615119bm;
import X.C951690alQ;
import X.InterfaceC2141308Ki;
import X.InterfaceC215158192b;
import X.InterfaceC215163192g;
import X.InterfaceC944310aZW;
import X.RunnableC21386418fz;
import X.RunnableC21386618g1;
import X.RunnableC21389318gS;
import X.RunnableC21389418gT;
import Y.AObjectS166S0100000_29;
import Y.AObjectS181S0100000_44;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.exp.AdComponentViewLeakFixV1;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.abtest.FeedRemoveFormMaskExp;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mask.FeedMaskComponent;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.views.AdMaskFrameLayout;
import com.ss.android.ugc.aweme.commercialize.views.form.AdFormMaskFragment;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedMaskComponent extends BaseAdFeedComponent {
    public AdMaskFrameLayout A;
    public MannorVideoComponent B;
    public final Lazy C;
    public C192T D;
    public C192R E;
    public C192T F;
    public AnonymousClass1911 G;
    public final ArrayList<String> H;
    public final RunnableC21389318gS H0;
    public C195J I;

    /* renamed from: J, reason: collision with root package name */
    public C1572540qun f9179J;
    public boolean K;
    public final AObjectS181S0100000_44 L;
    public final RunnableC21386418fz L0;
    public final AObjectS181S0100000_44 M;
    public final AObjectS166S0100000_29 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS166S0100000_29 f9180O;
    public final AObjectS166S0100000_29 P;
    public final AObjectS181S0100000_44 Q;
    public final AObjectS181S0100000_44 R;
    public final AObjectS166S0100000_29 S;
    public final AObjectS181S0100000_44 T;
    public final AObjectS166S0100000_29 U;
    public final Handler V;
    public ObjectAnimator W;

    /* renamed from: X, reason: collision with root package name */
    public ObjectAnimator f9181X;

    /* renamed from: Y, reason: collision with root package name */
    public final RunnableC21386618g1 f9182Y;
    public final RunnableC21389418gT Z;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FEED_MASK;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJ() {
        super.LJJJJ();
        if (AdComponentViewLeakFixV1.LIZ()) {
            this.D = null;
            this.F = null;
        }
    }

    public final AdWebMaskDelegate LJJLIIIJL() {
        return (AdWebMaskDelegate) this.C.getValue();
    }

    public final boolean LJJLIIJ() {
        Context context = this.a.getContext();
        if ((context instanceof FragmentActivity) && CommercializeGlueService.LJJIFFI().LJIILJJIL(((FragmentActivity) context).getSupportFragmentManager())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        C192T c192t = this.D;
        if (c192t != null) {
            c192t.f0();
        }
        InterfaceC215163192g interfaceC215163192g = LJJLIIIJL().LJIIIIZZ;
        if (interfaceC215163192g != null) {
            interfaceC215163192g.LIZIZ();
        }
        EventBusWrapper.register(this);
        AdMaskFrameLayout adMaskFrameLayout = this.A;
        if (adMaskFrameLayout != null) {
            adMaskFrameLayout.setOnMaskTouchListener(new InterfaceC2141308Ki() { // from class: X.192f
                @Override // X.InterfaceC2141308Ki
                public void onMaskTouchEvent(MotionEvent motionEvent) {
                    String aid;
                    if (motionEvent != null) {
                        Aweme aweme = this.LIZ.a.getAweme();
                        FragmentActivity activity = null;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        Fragment fragment = this.LIZ.a.getFragment();
                        if (fragment != null) {
                            activity = fragment.getActivity();
                        }
                        String eventType = this.LIZ.a.getEventType();
                        if (aid != null && activity != null && eventType != null) {
                            C215293197g.LIZIZ.LJIILIIL().LIZJ(activity, aid, eventType);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<C191I> c1673830tYA3;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData3;
        QArchLiveData<Boolean> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJJJL();
        EventBusWrapper.unregister(this);
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.q) != null) {
            c1673830tYA4.removeObserver(this.S);
        }
        C1572540qun c1572540qun = this.f9179J;
        if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
            qArchLiveData.removeObserver(this.f9180O);
        }
        AnonymousClass1911 anonymousClass1911 = this.G;
        if (anonymousClass1911 != null && (mutableLiveData3 = anonymousClass1911.g) != null) {
            mutableLiveData3.removeObserver(this.N);
        }
        AnonymousClass1911 anonymousClass19112 = this.G;
        if (anonymousClass19112 != null && (mutableLiveData2 = anonymousClass19112.h) != null) {
            mutableLiveData2.removeObserver(this.P);
        }
        AnonymousClass1911 anonymousClass19113 = this.G;
        if (anonymousClass19113 != null && (mutableLiveData = anonymousClass19113.e) != null) {
            mutableLiveData.removeObserver(this.M);
        }
        AnonymousClass1911 anonymousClass19114 = this.G;
        if (anonymousClass19114 != null && (c1673830tYA3 = anonymousClass19114.a) != null) {
            c1673830tYA3.removeObserver(this.Q);
        }
        AnonymousClass1911 anonymousClass19115 = this.G;
        if (anonymousClass19115 != null && (c1673830tYA2 = anonymousClass19115.d) != null) {
            c1673830tYA2.removeObserver(this.R);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.c) != null) {
            c1673830tYA.removeObserver(this.L);
        }
        this.A = null;
        this.E = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._4q5_res_0x7f0ac759), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.idc), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._3a_res_0x7f0a04e9), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._0u_res_0x7f0a0485)});
    }

    public final boolean LJJLJ() {
        final AdMaskFrameLayout adMaskFrameLayout;
        Object objCreateFailure;
        final Aweme aweme;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        if (FeedRemoveFormMaskExp.LIZ() || (adMaskFrameLayout = this.A) == null) {
            return false;
        }
        Object obj = null;
        try {
            Fragment fragment = this.a.getFragment();
            if (fragment != null) {
                objCreateFailure = fragment.getParentFragmentManager();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.mas.fee282", "sadfor4bro2lay1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        FragmentManager fragmentManager = (FragmentManager) obj;
        if (fragmentManager == null || (aweme = this.a.getAweme()) == null) {
            return false;
        }
        final Context context = this.a.getContext();
        if (LJJLIIJ() || ((c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.q) != null && Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE))) {
            return false;
        }
        adMaskFrameLayout.setAlpha(0.0f);
        CardStruct cardStructLJIL = AdDataUtilsServiceImpl.LJJ().LJIL(aweme);
        if (cardStructLJIL != null) {
            IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
            iAdCardServiceLIZ.setCardInfo(cardStructLJIL);
            iAdCardServiceLIZ.setCardAweme(aweme);
            iAdCardServiceLIZ.setCardType(2);
        }
        C19CK c19ck = new C19CK() { // from class: X.192d
            @Override // X.C19CK
            public final void LIZ() {
            }

            @Override // X.C19CK
            public final void LJ() {
                this.LJJLIIIJLJLI(true);
                this.LJJLIIIJJIZ(false);
            }

            @Override // X.C19CK
            public final void LIZIZ() {
                this.LJJLIIIJLJLI(false);
                this.LJJLJLI();
                FeedRawAdLogServiceImpl.LJLLI().LJJJLIIL(context, aweme);
                adMaskFrameLayout.setAlpha(1.0f);
            }

            @Override // X.C19CK
            public final void LIZLLL() {
                adMaskFrameLayout.animate().alpha(1.0f).setDuration(200L).start();
                this.LJJLIIIJJIZ(true);
                HashMap map = new HashMap();
                map.put("background_type", GeckoXAdapter.INVALID_BUCKET_ID);
                FeedRawAdLogServiceImpl.LJLLI().LJJII(context, aweme, map);
                this.LJJLIL(true);
            }

            @Override // X.C19CK
            public final void LIZJ(boolean z) {
                if (!z) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJLJLI(context, aweme);
                }
            }
        };
        C215169192m c215169192m = AdFormMaskFragment.Companion;
        Bundle args = AdDataUtilsServiceImpl.LJJ().LJI(aweme);
        c215169192m.getClass();
        Intrinsics.checkNotNullParameter(args, "args");
        AdFormMaskFragment adFormMaskFragment = new AdFormMaskFragment();
        adFormMaskFragment.setArguments(args);
        adFormMaskFragment.setMAdFormBrowserInternalListener(c19ck);
        FrameLayout frameLayout = new FrameLayout(adMaskFrameLayout.getContext());
        frameLayout.setId(R.id.zj);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.commercialize.views.form.AdFormMaskFragment$Companion.show()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        adMaskFrameLayout.addView(frameLayout);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        fragmentTransactionBeginTransaction.add(R.id.zj, adFormMaskFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.18iG] */
    public final boolean LJJLJLI() {
        C1673740tY1 c1673740tY1;
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        C1673830tYA<C21401518iQ> c1673830tYA;
        C21401518iQ value;
        AdFeedUIControlVM adFeedUIControlVM;
        Object value2;
        Object value3;
        C1673830tYA<C21401518iQ> c1673830tYA2;
        C1673830tYA<C21401518iQ> c1673830tYA3;
        C1673830tYA<C21401518iQ> c1673830tYA4;
        C21401518iQ value4;
        C1673830tYA<Boolean> c1673830tYA5;
        final Aweme aweme = this.a.getAweme();
        IAdLandPageService.Companion.getClass();
        this.K = C1550160qKh.LIZ().showPopUpWhenMaskShow(this.a.getContext(), aweme);
        boolean z = false;
        if (!LJJLIIJ() && (((c1673740tY1 = this.b) == null || (c1673830tYA5 = c1673740tY1.q) == null || !Intrinsics.areEqual(c1673830tYA5.getValue(), Boolean.TRUE)) && !C1550160qKh.LIZ().playVideoWhenPopupShow(aweme))) {
            if (!AnonymousClass1938.LJIIIIZZ(aweme) && this.a.LIZLLL().isDownloadMode() && AppDownloadServiceDelegate.LJIIL().LJIIJ().isStarted(CommonAdDataBaseUtils.LJIILIIL(aweme))) {
                return false;
            }
            AdFeedUIControlVM adFeedUIControlVM2 = this.c;
            if (adFeedUIControlVM2 == null || (c1673830tYA = adFeedUIControlVM2.f) == null || (value = c1673830tYA.getValue()) == null || !value.LIZ || ((adFeedUIControlVM = this.c) != null && (c1673830tYA4 = adFeedUIControlVM.f) != null && (value4 = c1673830tYA4.getValue()) != null && Intrinsics.areEqual(value4.LIZIZ, "loki_jsb"))) {
                C192T c192t = this.D;
                if (c192t != 0 && c192t.LLLLZLLIL(new InterfaceC215158192b() { // from class: X.18iG
                    @Override // X.InterfaceC215158192b
                    public final void pausePlay() {
                        C1673830tYA<String> c1673830tYA6;
                        String aid;
                        AdFeedPlayerVM adFeedPlayerVM = this.LIZ.d;
                        if (adFeedPlayerVM != null && (c1673830tYA6 = adFeedPlayerVM.n) != null) {
                            Aweme aweme2 = aweme;
                            if (aweme2 != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            c1673830tYA6.setValue(aid);
                        }
                    }
                })) {
                    z = true;
                }
                LJJLIL(true);
                if (z && aweme != null && !AwemeRawAdExtensions.LJIILL(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getMaskButtonExtraType())) != null) {
                    if (numValueOf.intValue() == 1) {
                        this.V.postDelayed(this.L0, 200L);
                        return z;
                    }
                    if (numValueOf.intValue() == 2) {
                        this.V.postDelayed(this.H0, 200L);
                        return z;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showCommonAdLayout return false: cleanMode: ");
                AdFeedUIControlVM adFeedUIControlVM3 = this.c;
                if (adFeedUIControlVM3 == null || (c1673830tYA3 = adFeedUIControlVM3.f) == null || (value2 = c1673830tYA3.getValue()) == null) {
                    value2 = Boolean.FALSE;
                }
                sb.append(value2);
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showCommonAdLayout return false: cleanMode: ");
                AdFeedUIControlVM adFeedUIControlVM4 = this.c;
                if (adFeedUIControlVM4 == null || (c1673830tYA2 = adFeedUIControlVM4.f) == null || (value3 = c1673830tYA2.getValue()) == null) {
                    value3 = Boolean.FALSE;
                }
                sb2.append(value3);
                Logger.d("FeedMaskComponent", StringBuilderCache.release(sb2));
                return false;
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        View rootView;
        Context context;
        Fragment fragment;
        C195J c195j;
        C1572540qun c1572540qun;
        AnonymousClass1911 anonymousClass1911;
        C192T c192t;
        InterfaceC215163192g interfaceC215163192g;
        Map<String, CardStruct> cardInfos;
        CardStruct cardStruct;
        String cardUrl;
        RelativeLayout relativeLayout;
        String eventType;
        final Context context2;
        C191N c191n;
        C1673830tYA<String> c1673830tYA;
        C1567840qnD c1567840qnD;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<String> c1673830tYA3;
        C1673830tYA<C191I> c1673830tYA4;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData3;
        QArchLiveData<Boolean> qArchLiveData;
        C1673830tYA<Boolean> c1673830tYA5;
        C1673830tYA<Boolean> c1673830tYA6;
        super.LJJIJLIJ();
        final Aweme aweme = this.a.getAweme();
        if (aweme == null || (rootView = this.a.getRootView()) == null || (context = this.a.getContext()) == null || (fragment = this.a.getFragment()) == null) {
            return;
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA6 = c1673740tY1.q) != null) {
            c1673830tYA6.observe(fragment, this.S, false);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA5 = c1673740tY12.e) != null) {
            c1673830tYA5.observe(fragment, this.T, false);
        }
        MannorVideoComponent mannorVideoComponent = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c195j = (C195J) viewModelProviderLIZ.get(C195J.class);
        } else {
            c195j = null;
        }
        this.I = c195j;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ2 != null) {
            viewModelProviderLIZ2.get(C1567830qnC.class);
        }
        ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ3 != null) {
            c1572540qun = (C1572540qun) viewModelProviderLIZ3.get(C1572540qun.class);
        } else {
            c1572540qun = null;
        }
        this.f9179J = c1572540qun;
        if (c1572540qun != null && (qArchLiveData = c1572540qun.a) != null) {
            qArchLiveData.observe(fragment, this.f9180O);
        }
        ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ4 != null) {
            anonymousClass1911 = (AnonymousClass1911) viewModelProviderLIZ4.get(AnonymousClass1911.class);
        } else {
            anonymousClass1911 = null;
        }
        this.G = anonymousClass1911;
        if (anonymousClass1911 != null && (mutableLiveData3 = anonymousClass1911.g) != null) {
            mutableLiveData3.observe(fragment, this.N);
        }
        AnonymousClass1911 anonymousClass19112 = this.G;
        if (anonymousClass19112 != null && (mutableLiveData2 = anonymousClass19112.h) != null) {
            mutableLiveData2.observe(fragment, this.P);
        }
        AnonymousClass1911 anonymousClass19113 = this.G;
        if (anonymousClass19113 != null && (mutableLiveData = anonymousClass19113.e) != null) {
            mutableLiveData.observe(fragment, this.M);
        }
        AnonymousClass1911 anonymousClass19114 = this.G;
        if (anonymousClass19114 != null && (c1673830tYA4 = anonymousClass19114.a) != null) {
            c1673830tYA4.observe(fragment, this.Q, false);
        }
        AnonymousClass1911 anonymousClass19115 = this.G;
        if (anonymousClass19115 != null && (c1673830tYA3 = anonymousClass19115.d) != null) {
            c1673830tYA3.observe(fragment, this.R, false);
        }
        ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ5 != null && (c1567840qnD = (C1567840qnD) viewModelProviderLIZ5.get(C1567840qnD.class)) != null && (c1673830tYA2 = c1567840qnD.a) != null) {
            c1673830tYA2.observe(fragment, this.U, false);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.c) != null) {
            c1673830tYA.observe(fragment, this.L, false);
        }
        this.a.LIZLLL().LIZJ(context, aweme);
        this.A = (AdMaskFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zo);
        BaseAdFeedComponent baseAdFeedComponentLJI = this.a.LJI(AdFeedComponentEnum.MannorVideoComponent);
        if (baseAdFeedComponentLJI instanceof MannorVideoComponent) {
            mannorVideoComponent = (MannorVideoComponent) baseAdFeedComponentLJI;
        }
        this.B = mannorVideoComponent;
        View rootView2 = this.a.getRootView();
        if (rootView2 != null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id._4q5_res_0x7f0ac759);
            if (viewStub != null) {
                C215161192e c215161192e = new C215161192e();
                c215161192e.LJII = viewStub;
                this.F = CommercializeFeedServiceImpl.LJJJJZI().LJIILLIIL().LIZ(c215161192e);
            }
            if (AwemeRawAdExtensions.LJIILL(this.a.getAweme())) {
                this.E = new C192R(rootView2, this.B, this.F);
            }
        }
        if (AwemeRawAdExtensions.LJIILL(aweme)) {
            c192t = this.E;
        } else {
            c192t = this.F;
        }
        this.D = c192t;
        View rootView3 = this.a.getRootView();
        if (rootView3 != null && (relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.jm)) != null && (eventType = this.a.getEventType()) != null && this.D != null && (context2 = this.a.getContext()) != null) {
            final C215161192e c215161192e2 = new C215161192e();
            C21615119bm adViewController = this.a.LIZLLL();
            C192U c192u = new C192U() { // from class: X.193q
                @Override // X.C192U
                public final void LIZ(boolean z) {
                    C1673830tYA<C21401418iP> c1673830tYA7;
                    AdFeedUIControlVM adFeedUIControlVM = this.LIZ.c;
                    if (adFeedUIControlVM != null && (c1673830tYA7 = adFeedUIControlVM.e) != null) {
                        c1673830tYA7.setValue(new C21401418iP(z, (String) null, 6));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x0110  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
                @Override // X.C192U
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(int r14) {
                    /*
                        Method dump skipped, instructions count: 292
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C215199193q.LIZIZ(int):void");
                }

                @Override // X.C192U
                public final void LIZJ(boolean z, boolean z2) {
                    this.LIZ.LJJLIIIJLLLLLLLZ(z, z2);
                }
            };
            C197K c197k = new C197K() { // from class: X.19A8
                @Override // X.C197K
                public final int LIZIZ() {
                    return C14HE.LJIJ;
                }

                @Override // X.C197K
                public final int LIZ() {
                    FragmentActivity activity;
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Fragment fragment2 = this.LIZ.a.getFragment();
                    if (fragment2 != null) {
                        activity = fragment2.getActivity();
                    } else {
                        activity = null;
                    }
                    c14he.getClass();
                    return C14HE.LJ(activity);
                }
            };
            Intrinsics.checkNotNullParameter(adViewController, "adViewController");
            c215161192e2.LIZ = context2;
            c215161192e2.LIZIZ = aweme;
            c215161192e2.LIZJ = adViewController;
            c215161192e2.LJ = eventType;
            c215161192e2.LIZLLL = c192u;
            c215161192e2.LJFF = relativeLayout;
            c215161192e2.LJI = c197k;
            MannorVideoComponent mannorVideoComponent2 = this.B;
            if (mannorVideoComponent2 != null && (c191n = mannorVideoComponent2.A) != null) {
                c191n.LIZIZ = new C192Q() { // from class: X.192j
                    @Override // X.C192Q
                    public final C215161192e LIZ() {
                        return c215161192e2;
                    }
                };
            }
            C192T c192t2 = this.D;
            if (c192t2 != null) {
                c192t2.G(c215161192e2);
            }
        }
        AdWebMaskDelegate adWebMaskDelegateLJJLIIIJL = LJJLIIIJL();
        adWebMaskDelegateLJJLIIIJL.getClass();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && (cardStruct = cardInfos.get("5")) != null && cardStruct.getCardType() == 15 && (cardUrl = cardStruct.getCardUrl()) != null && cardUrl.length() > 0) {
            interfaceC215163192g = (InterfaceC215163192g) adWebMaskDelegateLJJLIIIJL.LJFF.getValue();
        } else {
            interfaceC215163192g = (InterfaceC215163192g) adWebMaskDelegateLJJLIIIJL.LJI.getValue();
        }
        adWebMaskDelegateLJJLIIIJL.LJIIIIZZ = interfaceC215163192g;
        if (interfaceC215163192g != null) {
            Object value = adWebMaskDelegateLJJLIIIJL.LJII.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            interfaceC215163192g.LJII((ViewGroup) value, fragment, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        InterfaceC215163192g interfaceC215163192g = LJJLIIIJL().LJIIIIZZ;
        if (interfaceC215163192g != null) {
            interfaceC215163192g.onPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        InterfaceC215163192g interfaceC215163192g = LJJLIIIJL().LJIIIIZZ;
        if (interfaceC215163192g != null) {
            interfaceC215163192g.LJI();
        }
    }

    @Subscribe
    public final void onAdLayoutStateChangeEvent(C215170192n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AdALogHelper.LJIIIIZZ("FeedMaskComponent", "onAdLayoutStateChangeEvent");
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        InterfaceC215163192g interfaceC215163192g = LJJLIIIJL().LJIIIIZZ;
        if (interfaceC215163192g != null) {
            interfaceC215163192g.LJIIIIZZ();
        }
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        if (!this.K) {
            InterfaceC215163192g interfaceC215163192g = LJJLIIIJL().LJIIIIZZ;
            if (interfaceC215163192g != null) {
                interfaceC215163192g.LJI();
            }
            LJJLIIIJLJLI(false);
            LJJLIIIJLLLLLLLZ(false, true);
        }
        this.K = false;
    }

    public final void LJJLIIIJJIZ(boolean z) {
        C1673830tYA<C21401418iP> c1673830tYA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCleanMode:");
        sb.append(z);
        AdALogHelper.LJIIIIZZ("FeedMaskComponent", StringBuilderCache.release(sb));
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.e) != null) {
            c1673830tYA.postValue(new C21401418iP(z, (String) null, 6));
        }
    }

    public final void LJJLIL(boolean z) {
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAdMaskVisibleChange:");
        sb.append(z);
        sb.append(" current:");
        AnonymousClass1911 anonymousClass1911 = this.G;
        if (anonymousClass1911 != null && (mutableLiveData2 = anonymousClass1911.c) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        AdALogHelper.LJIIIIZZ("FeedMaskComponent", StringBuilderCache.release(sb));
        AnonymousClass1911 anonymousClass19112 = this.G;
        if (anonymousClass19112 != null && (mutableLiveData = anonymousClass19112.c) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    public final void LJJLIIIJLJLI(boolean z) {
        AnonymousClass1911 anonymousClass1911;
        MutableLiveData<Boolean> mutableLiveData;
        FragmentManager parentFragmentManager;
        if (!FeedRemoveFormMaskExp.LIZ() && (anonymousClass1911 = this.G) != null && (mutableLiveData = anonymousClass1911.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            Fragment fragment = this.a.getFragment();
            if (fragment != null) {
                parentFragmentManager = fragment.getParentFragmentManager();
            } else {
                parentFragmentManager = null;
            }
            AdMaskFrameLayout adMaskFrameLayout = this.A;
            if (parentFragmentManager != null && adMaskFrameLayout != null) {
                AdFormMaskFragment.Companion.getClass();
                Fragment fragmentFindFragmentById = parentFragmentManager.findFragmentById(R.id.zj);
                if (fragmentFindFragmentById != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = parentFragmentManager.beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    if (fragmentFindFragmentById instanceof AdFormMaskFragment) {
                        AdFormMaskFragment adFormMaskFragment = (AdFormMaskFragment) fragmentFindFragmentById;
                        adFormMaskFragment.setMAdFormBrowserInternalListener(null);
                        adFormMaskFragment.onHide();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(adMaskFrameLayout, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adMaskFrameLayout, R.id.zj));
                if (z) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                }
            }
            LJJLIIIJJIZ(false);
            LJJLIL(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.18g1] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.18gT] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.18gS] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.18fz] */
    public FeedMaskComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(provider, this, 28));
        this.H = new ArrayList<>();
        this.L = new AObjectS181S0100000_44(this, 133);
        this.M = new AObjectS181S0100000_44(this, 134);
        this.N = new AObjectS166S0100000_29(this, 102);
        this.f9180O = new AObjectS166S0100000_29(this, 100);
        this.P = new AObjectS166S0100000_29(this, 101);
        this.Q = new AObjectS181S0100000_44(this, 130);
        this.R = new AObjectS181S0100000_44(this, 131);
        this.S = new AObjectS166S0100000_29(this, 103);
        this.T = new AObjectS181S0100000_44(this, 132);
        this.U = new AObjectS166S0100000_29(this, 104);
        this.V = provider.LJIIIIZZ(0, null);
        this.f9182Y = new Runnable() { // from class: X.18g1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimator = this.a.W;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
            }
        };
        this.Z = new Runnable() { // from class: X.18gT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimator = this.a.f9181X;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
            }
        };
        this.H0 = new Runnable() { // from class: X.18gS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimatorOfFloat;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id.ic__res_0x7f0a3a0e);
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id.way);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id._4mv_res_0x7f0ac6ae);
                FeedMaskComponent feedMaskComponent = this;
                int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    int width2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth();
                    int iLIZIZ = C0X2B.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext(), 40.0f);
                    Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.07lf
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (view != null && view.getVisibility() == 0) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (view != null && view.getVisibility() == 0) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (view != null && view.getVisibility() != 0) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                        }
                    };
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "translationX", iLIZIZ - width2, iLIZIZ + width);
                    objectAnimatorOfFloat.setDuration(800L);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, animatorListener);
                } else {
                    objectAnimatorOfFloat = null;
                }
                feedMaskComponent.f9181X = objectAnimatorOfFloat;
                final FeedMaskComponent feedMaskComponent2 = this;
                ObjectAnimator objectAnimator = feedMaskComponent2.f9181X;
                if (objectAnimator != null) {
                    TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.18gR
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            FeedMaskComponent feedMaskComponent3 = feedMaskComponent2;
                            feedMaskComponent3.V.postDelayed(feedMaskComponent3.Z, 1000L);
                        }
                    });
                }
                ObjectAnimator objectAnimator2 = this.f9181X;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
            }
        };
        this.L0 = new Runnable() { // from class: X.18fz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder;
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id.ic__res_0x7f0a3a0e);
                FeedMaskComponent feedMaskComponent = this;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    objectAnimatorOfPropertyValuesHolder = null;
                } else {
                    objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.05f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.05f, 1.0f));
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener() { // from class: X.07hr
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (view != null) {
                                view.setScaleX(1.0f);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.0f);
                            }
                        }
                    });
                    objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
                }
                feedMaskComponent.W = objectAnimatorOfPropertyValuesHolder;
                final FeedMaskComponent feedMaskComponent2 = this;
                ObjectAnimator objectAnimator = feedMaskComponent2.W;
                if (objectAnimator != null) {
                    TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.18g0
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            FeedMaskComponent feedMaskComponent3 = feedMaskComponent2;
                            feedMaskComponent3.V.postDelayed(feedMaskComponent3.f9182Y, 1000L);
                        }
                    });
                }
                ObjectAnimator objectAnimator2 = this.W;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.18iC] */
    public final void LJJLIIIJLLLLLLLZ(boolean z, final boolean z2) {
        final Aweme aweme = this.a.getAweme();
        this.a.getContext();
        if (((Number) DisableAdLayoutHideInNoneAd.LIZ.getValue()).intValue() == 1 && !AdDataUtilsServiceImpl.LJJ().LIZ(aweme)) {
            return;
        }
        AdALogHelper.LJIIIIZZ("FeedMaskComponent", "hideAdLayout");
        C0Y1L.LIZIZ().LJ = false;
        C192T c192t = this.D;
        if (c192t != 0) {
            c192t.LJLJL(z, new C192W() { // from class: X.18iC
                @Override // X.C192W
                public final void resumePlay() {
                    int i;
                    C1673830tYA<String> c1673830tYA;
                    String aid;
                    AdFeedPlayerVM adFeedPlayerVM = this.LIZ.d;
                    if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
                        Aweme aweme2 = aweme;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        c1673830tYA.postValue(aid);
                    }
                    if (z2) {
                        C21615119bm c21615119bmLIZLLL = this.LIZ.a.LIZLLL();
                        AdFeedPlayerVM adFeedPlayerVM2 = this.LIZ.d;
                        if (adFeedPlayerVM2 != null) {
                            i = adFeedPlayerVM2.B;
                        } else {
                            i = 0;
                        }
                        c21615119bmLIZLLL.LJII(2, i + 1);
                    }
                }
            });
        }
        LJJLIIIJLJLI(z);
        LJJLIL(false);
        ObjectAnimator objectAnimator = this.W;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f9181X;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        QmiHandler.removeCallbacks2(this.V, this.H0);
        QmiHandler.removeCallbacks2(this.V, this.L0);
        QmiHandler.removeCallbacks2(this.V, this.f9182Y);
        QmiHandler.removeCallbacks2(this.V, this.Z);
    }
}
