package com.ss.android.ugc.aweme.commercialize.feed.mask;

import X.AbstractC1573420qwD;
import X.AbstractC1573430qwE;
import X.AnonymousClass1911;
import X.C1572500quj;
import X.C1572650quy;
import X.C21615119bm;
import X.C951690alQ;
import X.InterfaceC215163192g;
import Y.AObjectS86S0200000_31;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskDelegate;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdWebMaskDelegate {
    public final View LIZ;
    public final Context LIZIZ;
    public final C21615119bm LIZJ;
    public final AdFeedPlayerVM LIZLLL;
    public final AdFeedUIControlVM LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public InterfaceC215163192g LJIIIIZZ;

    /* loaded from: classes26.dex */
    public static final class NewWebMaskDelegateProxy implements InterfaceC215163192g {
        public final AdFeedPlayerVM LIZ;
        public final AdFeedUIControlVM LIZIZ;
        public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(286));
        public AnonymousClass1911 LIZLLL;

        @Override // X.InterfaceC215163192g
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC215163192g
        public final void LJ() {
        }

        @Override // X.InterfaceC215163192g
        public final void LJI() {
        }

        @Override // X.InterfaceC215163192g
        public final void LJIIIIZZ() {
        }

        @Override // X.InterfaceC215163192g
        public final void onPlay() {
        }

        @Override // X.InterfaceC215163192g
        public final boolean LJFF() {
            MutableLiveData<C1572500quj> mutableLiveData;
            C1572500quj value;
            MutableLiveData<C1572500quj> mutableLiveData2;
            AnonymousClass1911 anonymousClass1911 = this.LIZLLL;
            if (anonymousClass1911 != null && (mutableLiveData2 = anonymousClass1911.b) != null) {
                mutableLiveData2.setValue(new C1572500quj(1, null));
            }
            AnonymousClass1911 anonymousClass19112 = this.LIZLLL;
            if (anonymousClass19112 != null && (mutableLiveData = anonymousClass19112.b) != null && (value = mutableLiveData.getValue()) != null && value.LIZ == 2) {
                return true;
            }
            return false;
        }

        public NewWebMaskDelegateProxy(AdFeedPlayerVM adFeedPlayerVM, AdFeedUIControlVM adFeedUIControlVM) {
            this.LIZ = adFeedPlayerVM;
            this.LIZIZ = adFeedUIControlVM;
        }

        @Override // X.InterfaceC215163192g
        public final void LJII(ViewGroup container, Fragment fragment, Aweme aweme) {
            AnonymousClass1911 anonymousClass1911;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.LIZLLL == null) {
                AnonymousClass1911 anonymousClass19112 = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null && (anonymousClass1911 = (AnonymousClass1911) viewModelProviderLIZ.get(AnonymousClass1911.class)) != null) {
                    anonymousClass1911.b.observe(fragment, new AObjectS86S0200000_31(aweme, this, 3));
                    anonymousClass19112 = anonymousClass1911;
                }
                this.LIZLLL = anonymousClass19112;
            }
            AbstractC1573420qwD abstractC1573420qwD = (AbstractC1573420qwD) this.LIZJ.getValue();
            if (abstractC1573420qwD != null) {
                AbstractC1573430qwE.LIZ(abstractC1573420qwD, fragment, new ALambdaS556S0200000_31(container, aweme, 60));
            }
        }
    }

    public AdWebMaskDelegate(Context context, View rootView, C21615119bm adViewController, AdFeedUIControlVM adFeedUIControlVM, AdFeedPlayerVM adFeedPlayerVM) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        this.LIZ = rootView;
        this.LIZIZ = context;
        this.LIZJ = adViewController;
        this.LIZLLL = adFeedPlayerVM;
        this.LJ = adFeedUIControlVM;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<NewWebMaskDelegateProxy>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskDelegate$newDelegateProxy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AdWebMaskDelegate.NewWebMaskDelegateProxy invoke() {
                AdWebMaskDelegate adWebMaskDelegate = this.this$0;
                return new AdWebMaskDelegate.NewWebMaskDelegateProxy(adWebMaskDelegate.LIZLLL, adWebMaskDelegate.LJ);
            }
        });
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<C1572650quy>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskDelegate$oldDelegateProxy$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0quy] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1572650quy invoke() {
                AdWebMaskDelegate adWebMaskDelegate = this.this$0;
                View view = adWebMaskDelegate.LIZ;
                return new InterfaceC215163192g(adWebMaskDelegate.LIZIZ, view, adWebMaskDelegate.LIZJ, adWebMaskDelegate.LJ, adWebMaskDelegate.LIZLLL) { // from class: X.0quy
                    public final View LIZ;
                    public final C1572660quz LIZIZ;

                    @Override // X.InterfaceC215163192g
                    public final void LJI() {
                        this.LIZIZ.LIZLLL();
                    }

                    @Override // X.InterfaceC215163192g
                    public final void onPlay() {
                        C1572660quz c1572660quz = this.LIZIZ;
                        if (AnonymousClass1938.LJIILIIL(c1572660quz.LJFF)) {
                            ((Handler) c1572660quz.LJIILLIIL.getValue()).postDelayed((RunnableC1572680qv1) c1572660quz.LJIJI.getValue(), 200L);
                        }
                    }

                    @Override // X.InterfaceC215163192g
                    public final void LIZIZ() {
                        C1572660quz c1572660quz = this.LIZIZ;
                        c1572660quz.LJ();
                        BulletContainerView view2 = null;
                        if (!AnonymousClass1938.LJIILIIL(c1572660quz.LJFF)) {
                            c1572660quz.LJI = null;
                            return;
                        }
                        if (c1572660quz.LIZIZ instanceof FragmentActivity) {
                            IAdLandPageService.Companion.getClass();
                            c1572660quz.LJI = C1550160qKh.LIZ().createCommonBizWebView(c1572660quz.LIZIZ);
                            FrameLayout frameLayoutLIZ = c1572660quz.LIZ();
                            int paddingLeft = frameLayoutLIZ.getPaddingLeft();
                            int paddingTop = frameLayoutLIZ.getPaddingTop();
                            int paddingRight = frameLayoutLIZ.getPaddingRight();
                            int i = C14HE.LJIIL;
                            C14HE c14he = C920003bv.LIZ;
                            Context context2 = frameLayoutLIZ.getContext();
                            c14he.getClass();
                            frameLayoutLIZ.setPadding(paddingLeft, paddingTop, paddingRight, C14HE.LJFF(context2) - C14HE.LJIJ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZ);
                            InterfaceC1556820qVR interfaceC1556820qVR = c1572660quz.LJI;
                            if (interfaceC1556820qVR != null) {
                                view2 = interfaceC1556820qVR.getView();
                            }
                            frameLayoutLIZ.addView(view2);
                            InterfaceC1556820qVR interfaceC1556820qVR2 = c1572660quz.LJI;
                            if (interfaceC1556820qVR2 != null) {
                                interfaceC1556820qVR2.LJIJI(BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid(), new C1541590q6s((Activity) c1572660quz.LIZIZ));
                            }
                        }
                        EventBusWrapper.register(c1572660quz);
                    }

                    @Override // X.InterfaceC215163192g
                    public final void LJ() {
                        SSWebView sSWebView;
                        BulletContainerView view2;
                        C1572660quz c1572660quz = this.LIZIZ;
                        if (AnonymousClass1938.LJIILIIL(c1572660quz.LJFF)) {
                            InterfaceC1556820qVR interfaceC1556820qVR = c1572660quz.LJI;
                            if (interfaceC1556820qVR != null && (view2 = interfaceC1556820qVR.getView()) != null) {
                                view2.release();
                            }
                            InterfaceC1556820qVR interfaceC1556820qVR2 = c1572660quz.LJI;
                            if (interfaceC1556820qVR2 != null) {
                                sSWebView = interfaceC1556820qVR2.getSSWebView();
                            } else {
                                sSWebView = null;
                            }
                            C1545000qCN.LIZ(sSWebView);
                            c1572660quz.LJ();
                            QmiHandler.removeCallbacks2((Handler) c1572660quz.LJIILLIIL.getValue(), (RunnableC1572680qv1) c1572660quz.LJIJI.getValue());
                            c1572660quz.LJIILL = null;
                            EventBusWrapper.unregister(c1572660quz);
                        }
                    }

                    @Override // X.InterfaceC215163192g
                    public final void LJIIIIZZ() {
                        C1673830tYA<C21401418iP> c1673830tYA;
                        C1572660quz c1572660quz = this.LIZIZ;
                        if (AnonymousClass1938.LJIIIIZZ(c1572660quz.LJFF) && c1572660quz.LJI != null && c1572660quz.LIZ().getVisibility() == 0 && !c1572660quz.LJIJJ) {
                            C04EX c04ex = c1572660quz.LJII;
                            if (c04ex != null && c1572660quz.LIZ().indexOfChild(c04ex) != -1) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1572660quz.LIZ(), c1572660quz.LJII);
                            }
                            AdFeedUIControlVM adFeedUIControlVM2 = c1572660quz.LIZLLL;
                            String aid = null;
                            if (adFeedUIControlVM2 != null && (c1673830tYA = adFeedUIControlVM2.e) != null) {
                                c1673830tYA.setValue(new C21401418iP(false, (String) null, 6));
                            }
                            IWebJsBridge iWebJsBridge = c1572660quz.LJIILL;
                            if (iWebJsBridge != null) {
                                iWebJsBridge.sendJsEvent("webViewDidHide", null);
                            }
                            c1572660quz.LIZ().setVisibility(4);
                            Aweme aweme = c1572660quz.LJFF;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            }
                            EventBusWrapper.post(new C545990LMs(false, aid));
                        }
                    }

                    @Override // X.InterfaceC215163192g
                    public final boolean LJFF() {
                        boolean zLJIIIIZZ;
                        long j;
                        C1673830tYA<String> c1673830tYA;
                        C1673830tYA<C21401418iP> c1673830tYA2;
                        final C1572660quz c1572660quz = this.LIZIZ;
                        if (!AnonymousClass1938.LJIILIIL(c1572660quz.LJFF) || (!(zLJIIIIZZ = AnonymousClass1938.LJIIIIZZ(c1572660quz.LJFF)) && c1572660quz.LIZJ.isDownloadMode() && AppDownloadServiceDelegate.LJIIL().LJIIJ().isStarted(CommonAdDataBaseUtils.LJIILIIL(c1572660quz.LJFF)))) {
                            return false;
                        }
                        if ((zLJIIIIZZ && c1572660quz.LJIILIIL == -1) || c1572660quz.LJI == null || c1572660quz.LJIIJJI != 2 || c1572660quz.LJIIL != 1) {
                            if (c1572660quz.LJIIJJI == -1) {
                                FeedRawAdLogServiceImpl.LJLLI().LJJJJJ(c1572660quz.LIZIZ, c1572660quz.LJFF, c1572660quz.LIZIZ("data_load_fail"));
                                return false;
                            }
                            if (c1572660quz.LJIIL != 1) {
                                FeedRawAdLogServiceImpl.LJLLI().LJJJJJ(c1572660quz.LIZIZ, c1572660quz.LJFF, c1572660quz.LIZIZ("load_timeout"));
                                return false;
                            }
                            FeedRawAdLogServiceImpl.LJLLI().LJJJJJ(c1572660quz.LIZIZ, c1572660quz.LJFF, c1572660quz.LIZIZ("app_tech_problem"));
                            return false;
                        }
                        AdFeedUIControlVM adFeedUIControlVM2 = c1572660quz.LIZLLL;
                        String aid = null;
                        if (adFeedUIControlVM2 != null && (c1673830tYA2 = adFeedUIControlVM2.e) != null) {
                            c1673830tYA2.setValue(new C21401418iP(true, (String) null, 6));
                        }
                        c1572660quz.LIZ().setVisibility(0);
                        c1572660quz.LIZ().setAlpha(0.0f);
                        if (zLJIIIIZZ) {
                            c1572660quz.LIZ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
                            j = 300;
                        } else {
                            c1572660quz.LIZ().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FC000000"));
                            j = 200;
                        }
                        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = c1572660quz.LIZ().animate().alpha(1.0f).setDuration(j).withEndAction(new Runnable() { // from class: X.0qv2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String aid2;
                                AwemeRawAd awemeRawAdLIZIZ;
                                List<AdQpons> adQpons;
                                Aweme aweme = c1572660quz.LJFF;
                                AwemeRawAd awemeRawAdLIZIZ2 = null;
                                if (aweme != null) {
                                    aid2 = aweme.getAid();
                                } else {
                                    aid2 = null;
                                }
                                EventBusWrapper.post(new C545990LMs(true, aid2));
                                IWebJsBridge iWebJsBridge = c1572660quz.LJIILL;
                                if (iWebJsBridge != null) {
                                    iWebJsBridge.sendJsEvent("webViewDidShow", null);
                                }
                                IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                                C1572660quz c1572660quz2 = c1572660quz;
                                iFeedRawAdLogServiceLJLLI.LJJJLZIJ(c1572660quz2.LIZIZ, c1572660quz2.LJFF, c1572660quz2.LIZIZ(null));
                                Aweme aweme2 = c1572660quz.LJFF;
                                if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adQpons = awemeRawAdLIZIZ.getAdQpons()) != null && CollectionsKt___CollectionsKt.firstOrNull((List) adQpons) != null) {
                                    C215293197g c215293197g = C215293197g.LIZIZ;
                                    Aweme aweme3 = c1572660quz.LJFF;
                                    if (aweme3 != null) {
                                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3);
                                    }
                                    c215293197g.LJ(awemeRawAdLIZIZ2);
                                }
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
                        viewPropertyAnimatorWithEndAction.start();
                        AdFeedPlayerVM adFeedPlayerVM2 = c1572660quz.LJ;
                        if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.n) != null) {
                            Aweme aweme = c1572660quz.LJFF;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            }
                            c1673830tYA.setValue(aid);
                        }
                        C21403518ik.LIZ.getClass();
                        C21403518ik.LIZLLL = true;
                        return true;
                    }

                    @Override // X.InterfaceC215163192g
                    public final void LJII(ViewGroup container, Fragment fragment, Aweme aweme) {
                        CardStruct cardStructLJIL;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        Intrinsics.checkNotNullParameter(container, "container");
                        C1572660quz c1572660quz = this.LIZIZ;
                        c1572660quz.getClass();
                        c1572660quz.LJ();
                        c1572660quz.LJFF = aweme;
                        if (aweme.isAd()) {
                            AwemeRawAdExtensions.LIZIZ(aweme);
                        }
                        if (AnonymousClass1938.LJIILIIL(aweme) && (cardStructLJIL = AdDataUtilsServiceImpl.LJJ().LJIL(c1572660quz.LJFF)) != null) {
                            AdCardServiceImpl.LIZ().setCardMaskInfo(cardStructLJIL);
                            AdCardServiceImpl.LIZ().setCardAweme(c1572660quz.LJFF);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(view, "rootView");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
                        this.LIZ = view;
                        this.LIZIZ = new C1572660quz(context, view, adViewController, adFeedUIControlVM, adFeedPlayerVM);
                    }
                };
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 252));
    }
}
