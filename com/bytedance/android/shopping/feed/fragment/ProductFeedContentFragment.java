package com.bytedance.android.shopping.feed.fragment;

import X.AbstractC334310Cws;
import X.AbstractC339970DEi;
import X.C0D8U;
import X.C0DBH;
import X.C0DBN;
import X.C0DBV;
import X.C0DC7;
import X.C0DC9;
import X.C0DCA;
import X.C0DCO;
import X.C0DCY;
import X.C0DE1;
import X.C0DE4;
import X.C0DE8;
import X.C0DEK;
import X.C0DEN;
import X.C0DF2;
import X.C0DF4;
import X.C0DF7;
import X.C0DFA;
import X.C0DFD;
import X.C0DFG;
import X.C0DFI;
import X.C0DFL;
import X.C0DG0;
import X.C0DG2;
import X.C0DG4;
import X.C0DGZ;
import X.C0DHV;
import X.C0DJI;
import X.C0DJK;
import X.C0DOI;
import X.C0E5M;
import X.C1886380z4z;
import X.C281040At9;
import X.C330200CqF;
import X.C330210CqG;
import X.C331890Csy;
import X.C334640CxP;
import X.C337190D3q;
import X.C338390D8g;
import X.C338620D9d;
import X.C338660D9h;
import X.C339210DBk;
import X.C339980DEj;
import X.C340230DFi;
import X.C340250DFk;
import X.C340390DFy;
import X.C340510DGk;
import X.C342540DOf;
import X.C350570Di0;
import X.C415720GBr;
import X.InterfaceC2149008Nh;
import X.InterfaceC330220CqH;
import X.InterfaceC338530D8u;
import X.InterfaceC339130DBc;
import Y.ACListenerS44S0100000_7;
import Y.AObjectS147S0100000_7;
import Y.ASListenerS3S0100000_7;
import Y.ATListenerS617S0100000_7;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchService;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.innerflow.di.CloseInnerFeedPageEvent;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEventFromSku;
import com.bytedance.android.ec.model.event.ReserveCommodityEvent;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.PageInternalFlowStyle;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IInflowFeedCouponUrgeView;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.event.RouteToHomepageMallEvent;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.model.CartNumData;
import com.bytedance.android.shopping.feed.model.CartNumResponse;
import com.bytedance.android.shopping.feed.model.SaveMoneyCardMarketingInfoResponse;
import com.bytedance.android.shopping.feed.photofindsimilar.fragment.InflowSearchPage;
import com.bytedance.android.shopping.feed.repository.api.InnerAdditionalApi;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge;
import com.bytedance.android.shopping.feed.resourcecard.viewholder.ResourceCardVH;
import com.bytedance.android.shopping.feed.view.InnerFeedPageHeadWidget;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.view.bottombar.InflowFeedBottomBarView;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.feed.widget.InflowBottomCartView;
import com.bytedance.android.shopping.inflow.view.TopRoundRelativeLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ProductFeedContentFragment extends AbstractC334310Cws {
    public static final /* synthetic */ int W = 0;
    public C0DBH A;
    public final ACListenerS44S0100000_7 B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public IPageStateListenerHelper G;
    public InflowSearchPage H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7114J;
    public boolean K;
    public final TransmitHandler L;
    public FrameLayout M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public C0DG2 f7115O;
    public RecyclerView P;
    public String Q;
    public String R;
    public boolean S;
    public C0DF4 T;
    public final Lazy U;
    public final Lazy V;
    public final lifecycleAwareLazy d;
    public InnerFeedPageHeadWidget e;
    public InnerFeedPageRightWidget f;
    public TopRoundRelativeLayout g;
    public RecyclerView h;
    public View j;
    public ViewGroup k;
    public BaseCardDetailView l;

    /* renamed from: m, reason: collision with root package name */
    public ProductFeedAdapter f7116m;
    public int n;
    public String o;
    public boolean p;
    public boolean q;
    public C0DF7 r;
    public C0D8U s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7117t;
    public boolean u;
    public boolean v;
    public Function0<Unit> w;
    public Function1<? super Integer, Unit> x;
    public C0DJI y;
    public final C0DFI z;

    @Override // X.AbstractC334310Cws, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/feed/fragment/ProductFeedContentFragment";
    }

    @Override // X.AbstractC334310Cws, com.bytedance.android.ec.core.legacy.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProductFeedContentFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.S = false;
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(ProductFeedContentFragment.class, "a1.b7365", true);
    }

    public final void notifyListChanged() {
        JediView.DefaultImpls.withState(this, xV(), new ALambdaS891S0100000_7(this, 340));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        IPageStateListenerHelper iPageStateListenerHelper = this.G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStart();
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        IPageStateListenerHelper iPageStateListenerHelper = this.G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStop();
        }
    }

    public final ProductFeedViewModel xV() {
        return (ProductFeedViewModel) this.d.getValue();
    }

    public final boolean AV() {
        PromotionProductStruct currentPromotion;
        AnchorV3Param anchorV3ParamAl1 = xV().al1();
        if (anchorV3ParamAl1 != null && (currentPromotion = anchorV3ParamAl1.getCurrentPromotion()) != null) {
            return currentPromotion.isOnlyHeadImg();
        }
        return false;
    }

    public final boolean BV() {
        if (xV().ll1() && C0DCA.LIZ()) {
            return true;
        }
        return false;
    }

    public final void CV() {
        String strLLLLL;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        ProductFeedViewModel productFeedViewModelXV = xV();
        ProductFeedAdapter productFeedAdapter = this.f7116m;
        if (productFeedAdapter != null) {
            strLLLLL = productFeedAdapter.LLLLL();
        } else {
            strLLLLL = null;
        }
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJJJJ(context, productFeedViewModelXV, "slide_product_internal_flow", strLLLLL);
        IECPhotoSearchService iECPhotoSearchService = (IECPhotoSearchService) ECSdk.INSTANCE.getService(IECPhotoSearchService.class);
        if (iECPhotoSearchService != null) {
            iECPhotoSearchService.LIZ((IPhotoSearchPanel) this.V.getValue());
        }
    }

    public final void FV() {
        TopRoundRelativeLayout topRoundRelativeLayout = this.g;
        if (topRoundRelativeLayout != null) {
            topRoundRelativeLayout.setBorderRadius(0);
        }
        InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
        if (innerFeedPageHeadWidget != null) {
            innerFeedPageHeadWidget.setVisibility(0);
        }
        this.z.LJI = true;
        EV(true, false);
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void GV() {
        InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
        if (innerFeedPageHeadWidget != null) {
            innerFeedPageHeadWidget.LJ();
        }
        int iWV = wV(getContext());
        TopRoundRelativeLayout topRoundRelativeLayout = this.g;
        if (topRoundRelativeLayout != null) {
            topRoundRelativeLayout.setBorderRadius(iWV);
        }
        View view = this.j;
        if (view != null) {
            view.setVisibility(0);
        }
        this.f7117t = true;
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        AbstractC339970DEi cardHeaderView;
        super.onPause();
        xV().w = false;
        BaseCardDetailView baseCardDetailView = this.l;
        if (baseCardDetailView != null && (cardHeaderView = baseCardDetailView.getCardHeaderView()) != null) {
            C0DFA c0dfa = cardHeaderView.b.z;
            if (c0dfa.e) {
                c0dfa.f = true;
                c0dfa.LIZ();
            }
        }
        C0DOI.LJIIL("ec_product_feed_page");
        C0DOI.LJIIJJI();
        IPageStateListenerHelper iPageStateListenerHelper = this.G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPause();
        }
    }

    public final void HV() {
        AbstractC339970DEi cardHeaderView;
        BaseCardDetailView baseCardDetailView = this.l;
        if (baseCardDetailView != null && (cardHeaderView = baseCardDetailView.getCardHeaderView()) != null) {
            C339980DEj c339980DEj = cardHeaderView.b;
            if (!c339980DEj.n) {
                C0DFA c0dfa = c339980DEj.z;
                if (c0dfa.e) {
                    if (c0dfa.f) {
                        c0dfa.f = false;
                        c0dfa.LIZ();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        messageObtain.obj = Float.valueOf(c0dfa.g);
                        c0dfa.a.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                C0DG4 c0dg4 = c0dfa.d;
                if (c0dg4 != null) {
                    c0dg4.LIZ();
                    return;
                }
                if (c0dfa.e && !c0dfa.f) {
                    return;
                }
                c0dfa.e = true;
                c0dfa.LIZ();
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 1;
                messageObtain2.obj = Float.valueOf(0.0f);
                c0dfa.a.sendMessage(messageObtain2);
            }
        }
    }

    public final void uV() {
        FragmentManager childFragmentManager;
        C281040At9 c281040At9;
        ViewGroup viewGroup;
        Unit unit = null;
        if (isAdded() && (childFragmentManager = getChildFragmentManager()) != null && (c281040At9 = (C281040At9) this.N.getValue()) != null) {
            if (BV()) {
                ViewParent parent = c281040At9.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c281040At9);
                }
            }
            FrameLayout frameLayout = this.M;
            if (frameLayout != null) {
                frameLayout.addView(c281040At9);
            }
            c281040At9.setPhotoSearchPanel((IPhotoSearchPanel) this.V.getValue());
            try {
                IPhotoSearchPanel iPhotoSearchPanel = c281040At9.a;
                if (iPhotoSearchPanel != null) {
                    iPhotoSearchPanel.preLoadData();
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.o2i, iPhotoSearchPanel.getSearchPanelFragment(), "PhotoSearchPanel");
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    c281040At9.b = true;
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pho7.fra.pho73", "pre1lod", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            FrameLayout frameLayout2 = this.M;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, c281040At9);
            }
        }
    }

    public final void initBackground() {
        PageStyle pageStyle;
        boolean z;
        Drawable background;
        Drawable background2;
        Integer bgHighLight;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = xV().z;
        if (innerFlowPageStyleDTO != null) {
            pageStyle = innerFlowPageStyleDTO.getPageStyle();
        } else {
            pageStyle = null;
        }
        Context context = getContext();
        if (context != null) {
            if (this.C) {
                if (this.D) {
                    ViewGroup viewGroup = this.k;
                    if (viewGroup != null) {
                        viewGroup.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06113d));
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup2 = this.k;
                if (viewGroup2 == null) {
                    return;
                }
                viewGroup2.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f06113e));
                return;
            }
            if (pageStyle != null && (bgHighLight = pageStyle.getBgHighLight()) != null && bgHighLight.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                AnchorV3Param anchorV3ParamAl1 = xV().al1();
                if (anchorV3ParamAl1 != null && anchorV3ParamAl1.isFullScreen()) {
                    ViewGroup viewGroup3 = this.k;
                    if (viewGroup3 == null || (background2 = viewGroup3.getBackground()) == null) {
                        return;
                    }
                    background2.setAlpha(255);
                    return;
                }
                ViewGroup viewGroup4 = this.k;
                if (viewGroup4 != null) {
                    viewGroup4.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f061992));
                }
                ViewGroup viewGroup5 = this.k;
                if (viewGroup5 == null || (background = viewGroup5.getBackground()) == null) {
                    return;
                }
                background.setAlpha(0);
                return;
            }
            ViewGroup viewGroup6 = this.k;
            if (viewGroup6 == null) {
                return;
            }
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            viewGroup6.setBackground(new C0DF2(companion.getDrawable(context, R.drawable.__res_0x7f08124f), new ColorDrawable(companion.getColor(context, R.color.__res_0x7f061992))));
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        Observable<CartNumResponse> cartNum;
        Observable<CartNumResponse> observableSubscribeOn;
        Observable<CartNumResponse> observableObserveOn;
        int i;
        super.onResume();
        xV().w = true;
        this.o = "others";
        C0DF7 c0df7 = this.r;
        if (c0df7 != null) {
            if (c0df7.LIZJ && (i = c0df7.LIZLLL + 1) < c0df7.LJFF.size()) {
                c0df7.LIZIZ.ml1(C0DBN.LIZ(c0df7.LJI, c0df7.LJFF.subList(0, i)), true);
                c0df7.LJ = c0df7.LIZLLL;
            }
            c0df7.LIZJ = false;
        }
        HV();
        C0DOI.LJIIJ("ec_product_feed_page");
        C0DOI.LJIIIZ("ec_product_feed_page");
        if (this.u) {
            xV().A = System.currentTimeMillis();
            this.u = false;
        } else {
            xV().getClass();
            InnerGuessULikeApi.LIZ.getClass();
            InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZIZ;
            if (innerGuessULikeApi != null && (cartNum = innerGuessULikeApi.getCartNum()) != null && (observableSubscribeOn = cartNum.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new Observer<CartNumResponse>() { // from class: X.0DFj
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(CartNumResponse cartNumResponse) {
                        int iIntValue;
                        Integer count;
                        CartNumResponse resp = cartNumResponse;
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        if (resp.getStatusCode() == 0) {
                            EventBus eventBus = EventBus.getDefault();
                            CartNumData data = resp.getData();
                            if (data != null && (count = data.getCount()) != null) {
                                iIntValue = count.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            eventBus.post(new FeedAddShopCartSuccessEvent(iIntValue, false));
                        }
                    }
                });
            }
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onResume();
        }
    }

    public final void zV() {
        PromotionProductExtraStruct extraInfo;
        Map<String, String> imageSearchParams;
        C0DG2 c0dg2;
        PromotionProductStruct promotionProductStruct = xV().j;
        if (promotionProductStruct == null || (extraInfo = promotionProductStruct.getExtraInfo()) == null || (imageSearchParams = extraInfo.getImageSearchParams()) == null || imageSearchParams.isEmpty() || !xV().ll1() || xV().h != null) {
            return;
        }
        xV().h = (IPhotoSearchPanel) this.V.getValue();
        xV().i = (C281040At9) this.N.getValue();
        Object shopSetting = 2;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ecom_goods_feed_image_search_delay_init", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_goods_feed_image_search_delay_init", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ecom_goods_feed_image_search_delay_init", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.set3", "getinf8sea1pre22loa4", "java/lang/Throwable", ProfileManager.VERSION);
        }
        int iIntValue = ((Number) shopSetting).intValue();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductFeedContentFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSearchPanel delayTime = ");
        sb.append(iIntValue);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (iIntValue > 0 && (c0dg2 = this.f7115O) != null) {
            this.L.postDelayed(c0dg2, iIntValue * 1000);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d8 A[PHI: r0
      0x00d8: PHI (r0v27 java.lang.Object) = (r0v20 java.lang.Object), (r0v29 java.lang.Object) binds: [B:43:0x0108, B:30:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0DG2] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0DF4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ProductFeedContentFragment() {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment.<init>():void");
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IEShoppingService iEShoppingService;
        IInflowFeedCouponUrgeView iInflowFeedCouponUrgeView;
        IEShoppingService iEShoppingService2;
        IECAnchorV3Service anchorV3Service;
        super.onDestroy();
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        ProductFeedViewModel mViewModel = xV();
        String str = this.o;
        Context context = getContext();
        feedProductEventTracker.getClass();
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        FeedProductEventTracker.LJIILLIIL(context, mViewModel, "inflow_commodity_duration", str);
        FeedProductEventTracker.LJIILLIIL(context, mViewModel, "commodity_duration", str);
        C342540DOf.LIZLLL = null;
        C342540DOf.LIZJ = null;
        C342540DOf.LIZIZ = false;
        EventBus.getDefault().post(new Object() { // from class: X.0DJJ
        });
        EventBusWrapper.unregister(this);
        xV().C.LIZIZ.clear();
        ProductFeedAdapter productFeedAdapter = this.f7116m;
        if (productFeedAdapter != null && C337190D3q.LIZIZ()) {
            C0DE1<ResourceCardVH> c0de1 = productFeedAdapter.D;
            c0de1.LJ = false;
            c0de1.LIZJ.clear();
            C0DE1<C0DEK> c0de12 = productFeedAdapter.C;
            c0de12.LJ = false;
            c0de12.LIZJ.clear();
        }
        HashMap<String, Queue<View>> map = C338660D9h.LIZ;
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            C338660D9h.LIZ.clear();
            if (!C339210DBk.LIZ() && C339210DBk.LJI() && (iEShoppingService2 = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (anchorV3Service = iEShoppingService2.getAnchorV3Service()) != null) {
                anchorV3Service.unRegisterAllCallbacks();
            }
            C0DCY.LIZ = false;
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecGetTagProductInfo", C0DC7.LIZIZ);
            ECLiveHybridUtil.unregisterJsEventSubscriber("closeInnerHalfPanel", C340510DGk.LIZ);
            C0DC7.LIZ.clear();
            xV().c.removeObservers(this);
            Context context2 = getContext();
            if (context2 != null) {
                ImageCallerContextRegistry.LIZJ(context2);
            }
            InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
            if (innerFeedPageHeadWidget != null && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && iEShoppingService.shouldShowSaasCouponUrge() && (iInflowFeedCouponUrgeView = innerFeedPageHeadWidget.r) != null) {
                iInflowFeedCouponUrgeView.stopCountDown();
            }
            ECLogService.INSTANCE.tag("InnerFlowAdRequestHelper").i("resetSession");
            C0DFD.LIZ = 0;
            C0DFD.LIZIZ = 0;
            C0DG2 c0dg2 = this.f7115O;
            if (c0dg2 != null) {
                QmiHandler.removeCallbacks2(this.L, c0dg2);
            }
            this.f7115O = null;
            this.T = null;
            IPageStateListenerHelper iPageStateListenerHelper = this.G;
            if (iPageStateListenerHelper != null) {
                iPageStateListenerHelper.onDestroy();
                return;
            }
            return;
        }
        throw new IllegalStateException("only main thread can touch");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void closePageEvent(C340250DFk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.o = event.LIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecommendUpdated(C331890Csy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0DF7 c0df7 = this.r;
        if (c0df7 != null) {
            c0df7.LIZJ = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        xV().f7124Y = this.Q;
        xV().Z = this.R;
        this.S = true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGetSameProductId(C0DBV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        xV().C.LIZJ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGetTopicProductInfo(C0DC9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        xV().C.LIZJ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReserveCommodityInfo(ReserveCommodityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JediView.DefaultImpls.withState(this, xV(), new ALambdaS133S1100000_7(this, event.getCommodityId(), 9));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCartSuccess(FeedAddShopCartSuccessEvent event) {
        PromotionProductExtraStruct extraInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        PromotionProductStruct promotionProductStruct = xV().j;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
            extraInfo.setCartNum(event.getCount());
        }
        InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
        if (innerFeedPageHeadWidget != null) {
            innerFeedPageHeadWidget.LIZJ(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseProductFeedPageEvent(final CloseInnerFeedPageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ProductFeedContentFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCloseProductFeedPageEvent: ");
        sb.append(event);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0D8i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0D8U c0d8u;
                    ProductFeedContentFragment productFeedContentFragment = this.a;
                    boolean feedTabPause = event.getFeedTabPause();
                    if (!productFeedContentFragment.isDetached() && !productFeedContentFragment.isDestroyed() && productFeedContentFragment.getActivity() != null && (c0d8u = productFeedContentFragment.s) != null) {
                        c0d8u.close(feedTabPause);
                    }
                }
            }, 500L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMarketingMemberSuccess(C0DJK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.INSTANCE.tag("marketing_card").i("receive onMarketingMemberSuccess");
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0DGP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Observable<SaveMoneyCardMarketingInfoResponse> observableFetchMarketingMember;
                    Observable<SaveMoneyCardMarketingInfoResponse> observableSubscribeOn;
                    Observable<SaveMoneyCardMarketingInfoResponse> observableObserveOn;
                    final ProductFeedViewModel productFeedViewModelXV = this.a.xV();
                    productFeedViewModelXV.getClass();
                    ECLogService.INSTANCE.tag("marketing_card").i("loadMemberMarketingInfo");
                    InnerAdditionalApi.LIZ.getClass();
                    InnerAdditionalApi innerAdditionalApi = C0DGQ.LIZIZ;
                    if (innerAdditionalApi != null && (observableFetchMarketingMember = innerAdditionalApi.fetchMarketingMember()) != null && (observableSubscribeOn = observableFetchMarketingMember.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn.subscribe(new Observer<SaveMoneyCardMarketingInfoResponse>() { // from class: X.0DGO
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                                DisposableScopeKt.addTo(d, productFeedViewModelXV);
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse) {
                                SaveMoneyCardMarketingInfoResponse t2 = saveMoneyCardMarketingInfoResponse;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                ECLogService.INSTANCE.tag("marketing_card").i("load on next");
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                ProductFeedViewModel productFeedViewModel = productFeedViewModelXV;
                                productFeedViewModel.withState(new ALambdaS230S0300000_7(productFeedViewModel, (ProductFeedViewModel) t2, (SaveMoneyCardMarketingInfoResponse) linkedHashSet, (Set<Long>) 20));
                            }
                        });
                    }
                }
            }, 2000L);
        }
    }

    public final int wV(Context context) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            return (int) resources.getDimension(R.dimen.__res_0x7f070327);
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseProductFeedPageByMallEvent(RouteToHomepageMallEvent event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.INSTANCE.tag("ProductFeedContentFragment").i("onCloseProductFeedPageByMallEvent: " + event + ", fragment isActive: " + isActive());
        try {
            if (!isActive() && (view = getView()) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0D8V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0D8U c0d8u;
                        ProductFeedContentFragment productFeedContentFragment = this.a;
                        int i = ProductFeedContentFragment.W;
                        if (!productFeedContentFragment.isDetached() && !productFeedContentFragment.isDestroyed() && productFeedContentFragment.getActivity() != null && (c0d8u = productFeedContentFragment.s) != null) {
                            c0d8u.close(false);
                        }
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.fra.pro196", "oclopro5fepagbmale", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Pair<Object, RecyclerView.ViewHolder> vV(String str) {
        Object next;
        List<? extends Object> list;
        List<? extends Object> list2;
        String promotionId;
        String promotionId2;
        C0DE8 c0de8;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionProductStruct;
        PromotionProductBaseStruct baseInfo2;
        ProductFeedAdapter productFeedAdapter = this.f7116m;
        int iIndexOf = 0;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
        if (productFeedAdapter != null && (list2 = productFeedAdapter.z) != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                next = it.next();
                if ((next instanceof PromotionProductStruct) && (promotionProductStruct = (PromotionProductStruct) next) != null && (baseInfo2 = promotionProductStruct.getBaseInfo()) != null) {
                    promotionId = baseInfo2.getPromotionId();
                } else {
                    promotionId = null;
                }
                if (Intrinsics.areEqual(promotionId, str)) {
                    break;
                }
                if ((next instanceof C0DE8) && (c0de8 = (C0DE8) next) != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    promotionId2 = baseInfo.getPromotionId();
                } else {
                    promotionId2 = null;
                }
                if (Intrinsics.areEqual(promotionId2, str)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        ProductFeedAdapter productFeedAdapter2 = this.f7116m;
        if (productFeedAdapter2 != null && (list = productFeedAdapter2.z) != null) {
            iIndexOf = CollectionsKt___CollectionsKt.indexOf(list, next);
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIndexOf);
        }
        return new Pair<>(next, viewHolderFindViewHolderForAdapterPosition);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCartSuccessFromSku(AddShopCartSuccessEvent event) {
        String promotionId;
        C0DEN c0den;
        BaseCardDetailView baseCardDetailView;
        InflowFeedBottomBarView bottomBarView;
        InflowBottomCartView inflowBottomCartView;
        PromotionProductExtraStruct extraInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C339210DBk.LIZ() || !C339210DBk.LJI()) {
            return;
        }
        PromotionProductStruct promotionProductStruct = xV().j;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
            extraInfo.setCartNum(event.getCount());
        }
        InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
        if (innerFeedPageHeadWidget != null) {
            innerFeedPageHeadWidget.LIZJ(new FeedAddShopCartSuccessEvent(event.getCount(), true));
        }
        if (C0DCA.LIZLLL() != 0 && (promotionId = event.getPromotionId()) != null) {
            Pair<Object, RecyclerView.ViewHolder> pairVV = vV(promotionId);
            Object first = pairVV.getFirst();
            RecyclerView.ViewHolder second = pairVV.getSecond();
            C0DE8 c0de8 = null;
            if ((second instanceof C0DEN) && (c0den = (C0DEN) second) != null && (baseCardDetailView = c0den.c) != null && (bottomBarView = baseCardDetailView.getBottomBarView()) != null) {
                String skuImage = event.getSkuImage();
                View childAt = bottomBarView.f.getChildAt(0);
                if ((childAt instanceof InflowBottomCartView) && (inflowBottomCartView = (InflowBottomCartView) childAt) != null) {
                    inflowBottomCartView.LIZIZ(skuImage);
                }
            }
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = getContext();
            if (first instanceof C0DE8) {
                c0de8 = (C0DE8) first;
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIIIZZ(context, c0de8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCartSuccessFromSku(FeedAddShopCartSuccessEventFromSku event) {
        C0DEN c0den;
        BaseCardDetailView baseCardDetailView;
        InflowFeedBottomBarView bottomBarView;
        InflowBottomCartView inflowBottomCartView;
        PromotionProductExtraStruct extraInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C0DCA.LIZLLL() != 0) {
            PromotionProductStruct promotionProductStruct = xV().j;
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null) {
                extraInfo.setCartNum(event.getCount());
            }
            InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
            if (innerFeedPageHeadWidget != null) {
                innerFeedPageHeadWidget.LIZJ(new FeedAddShopCartSuccessEvent(event.getCount(), event.isDelayChange()));
            }
            Pair<Object, RecyclerView.ViewHolder> pairVV = vV(event.getPromotionId());
            Object first = pairVV.getFirst();
            RecyclerView.ViewHolder second = pairVV.getSecond();
            C0DE8 c0de8 = null;
            if ((second instanceof C0DEN) && (c0den = (C0DEN) second) != null && (baseCardDetailView = c0den.c) != null && (bottomBarView = baseCardDetailView.getBottomBarView()) != null) {
                String skuImage = event.getSkuImage();
                View childAt = bottomBarView.f.getChildAt(0);
                if ((childAt instanceof InflowBottomCartView) && (inflowBottomCartView = (InflowBottomCartView) childAt) != null) {
                    inflowBottomCartView.LIZIZ(skuImage);
                }
            }
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = getContext();
            if (first instanceof C0DE8) {
                c0de8 = (C0DE8) first;
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIIIIZZ(context, c0de8);
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        String sourceBtmToken;
        Object obj2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        Object obj3;
        String authorId;
        String videoId;
        AnchorV3Param anchorV3Param;
        IPageStateListenerHelper iPageStateListenerHelperCreatePageStateListenerHelper;
        AnchorV3Param anchorV3Param2;
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Bundle arguments = getArguments();
        if (arguments != null) {
            obj = arguments.get("param_key");
        } else {
            obj = null;
        }
        if ((obj instanceof AnchorV3Param) && (anchorV3Param2 = (AnchorV3Param) obj) != null) {
            sourceBtmToken = anchorV3Param2.getSourceBtmToken();
        } else {
            sourceBtmToken = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b7365", sourceBtmToken);
        ProductFeedViewModel productFeedViewModelXV = xV();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            obj2 = arguments2.get("page_style");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof InnerFlowPageStyleDTO) {
            innerFlowPageStyleDTO = (InnerFlowPageStyleDTO) obj2;
        } else {
            innerFlowPageStyleDTO = null;
        }
        productFeedViewModelXV.z = innerFlowPageStyleDTO;
        Context context = getContext();
        if (context != null) {
            this.r = new C0DF7(context, xV());
        }
        xV().p.observe(this, new AObjectS147S0100000_7(this, 97));
        xV().n = this.A;
        xV().G.observe(this, new AObjectS147S0100000_7(this, 98));
        xV().g = this;
        xV().H.observe(this, new AObjectS147S0100000_7(this, 99));
        xV().q.observe(this, new AObjectS147S0100000_7(this, 100));
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            obj3 = arguments3.get("param_key");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof AnchorV3Param) && (anchorV3Param = (AnchorV3Param) obj3) != null) {
            ECUIParam uiParam = anchorV3Param.getUiParam();
            if (uiParam != null) {
                IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                if (iECCommonService != null) {
                    iPageStateListenerHelperCreatePageStateListenerHelper = iECCommonService.createPageStateListenerHelper(uiParam.getPageStateListenerId(), uiParam.getPageStateListenerExtra());
                } else {
                    iPageStateListenerHelperCreatePageStateListenerHelper = null;
                }
                this.G = iPageStateListenerHelperCreatePageStateListenerHelper;
            }
            xV().ol1(anchorV3Param);
            Context context2 = getContext();
            if (context2 != null) {
                C0DFG.LIZ(context2, C338620D9d.LIZ(anchorV3Param, BtmSDK.INSTANCE.getPageId(PageFinder.via((Fragment) this))));
            }
        }
        EventBusWrapper.register(this);
        Context context3 = getContext();
        if (context3 != null) {
            ImageCallerContextRegistry.LIZIZ(context3, (C1886380z4z) xV().M.getValue());
        }
        IECWeakNetService iECWeakNetServiceLIZ = C334640CxP.LIZ();
        if (iECWeakNetServiceLIZ != null) {
            iECWeakNetServiceLIZ.tryOpenECWeakNetOpt();
        }
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415720GBr.LIZ, null);
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.G;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onCreate();
        }
        Object shopSetting = Boolean.TRUE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj4 = ExperimentEntityUtiilKt.setting("ecom_shop_video_inner_flow_btm_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj4 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ecom_shop_video_inner_flow_btm_opt", obj4, shopSetting);
            } else {
                Object obj5 = ExperimentEntityUtiilKt.setting("ecom_shop_video_inner_flow_btm_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj5 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj5;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.set3", "getsho3vidinn1flo4btm1opt1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (((Boolean) shopSetting).booleanValue()) {
            BcmParams bcmParams = new BcmParams();
            AnchorV3Param anchorV3ParamAl1 = xV().al1();
            if (anchorV3ParamAl1 != null && (videoId = anchorV3ParamAl1.getVideoId()) != null && AnchorV3ParamKt.isNotNullOrEmpty(videoId)) {
                bcmParams.put("video_id", videoId);
            }
            AnchorV3Param anchorV3ParamAl12 = xV().al1();
            if (anchorV3ParamAl12 != null && (authorId = anchorV3ParamAl12.getAuthorId()) != null && AnchorV3ParamKt.isNotNullOrEmpty(authorId)) {
                bcmParams.put("author_id", authorId);
            }
            BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via((Fragment) this), bcmParams, false);
        }
    }

    public final void EV(boolean z, boolean z2) {
        IPageStateListenerHelper iPageStateListenerHelper;
        ProductFeedViewModel productFeedViewModel;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO;
        PageStyle pageStyle;
        Integer headerCartDisplay;
        boolean z3;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO2;
        PageStyle pageStyle2;
        Integer headerCartDisplay2;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO3;
        PageStyle pageStyle3;
        Integer headerMallDisplay;
        String enterFrom;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        String strLLLLL;
        if (!isDetached() && !isDestroyed() && getActivity() != null) {
            if (z && this.v) {
                this.v = false;
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                Context context = getContext();
                ProductFeedViewModel productFeedViewModelXV = xV();
                ProductFeedAdapter productFeedAdapter = this.f7116m;
                if (productFeedAdapter != null) {
                    strLLLLL = productFeedAdapter.LLLLL();
                } else {
                    strLLLLL = null;
                }
                feedProductEventTracker.getClass();
                FeedProductEventTracker.LJJJJJ(context, productFeedViewModelXV, "slide_product_internal_flow_v2", strLLLLL);
                if (this.F) {
                    CV();
                }
            }
            xV().o.setValue(Boolean.valueOf(z));
            InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
            if (innerFeedPageHeadWidget != null) {
                innerFeedPageHeadWidget.f7118m = z;
                if (z) {
                    if (innerFeedPageHeadWidget.a.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 && !innerFeedPageHeadWidget.l) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b7365.c0472.d0205", Boolean.FALSE);
                        btmItemBuilder.withView(innerFeedPageHeadWidget.a);
                        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                        C0DG0 c0dg0 = new C0DG0();
                        InterfaceC330220CqH.LIZ.getClass();
                        C330210CqG c330210CqG = C330200CqF.LIZIZ;
                        c0dg0.appendParam("btm_id", strCreateBtmId, c330210CqG);
                        c0dg0.appendParam("enter_from", "ecom_video_product_inner", c330210CqG);
                        c0dg0.post(null, null);
                        innerFeedPageHeadWidget.l = true;
                    }
                    ProductFeedViewModel productFeedViewModel2 = innerFeedPageHeadWidget.o;
                    if (productFeedViewModel2 != null && (innerFlowPageStyleDTO3 = productFeedViewModel2.z) != null && (pageStyle3 = innerFlowPageStyleDTO3.getPageStyle()) != null && (headerMallDisplay = pageStyle3.getHeaderMallDisplay()) != null && headerMallDisplay.intValue() == 1 && !innerFeedPageHeadWidget.k) {
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("a1.b7365.c0472.d7908", Boolean.FALSE);
                        btmItemBuilder2.withView(innerFeedPageHeadWidget.d);
                        String strCreateBtmId2 = btmSDK2.createBtmId(btmItemBuilder2.build());
                        C0DFL c0dfl = new C0DFL();
                        c0dfl.a = "product_flow_page_top";
                        ProductFeedViewModel productFeedViewModel3 = innerFeedPageHeadWidget.o;
                        if (productFeedViewModel3 != null && (anchorV3ParamAl1 = productFeedViewModel3.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
                            enterFrom = logExtraData.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        c0dfl.b = enterFrom;
                        InterfaceC330220CqH.LIZ.getClass();
                        c0dfl.appendParam("btm_id", strCreateBtmId2, C330200CqF.LIZIZ);
                        c0dfl.post(null, null);
                        innerFeedPageHeadWidget.k = true;
                    }
                    ProductFeedViewModel productFeedViewModel4 = innerFeedPageHeadWidget.o;
                    if (productFeedViewModel4 != null && (innerFlowPageStyleDTO2 = productFeedViewModel4.z) != null && (pageStyle2 = innerFlowPageStyleDTO2.getPageStyle()) != null && (headerCartDisplay2 = pageStyle2.getHeaderCartDisplay()) != null && headerCartDisplay2.intValue() == 1 && !innerFeedPageHeadWidget.i) {
                        innerFeedPageHeadWidget.i = true;
                        BtmSDK btmSDK3 = BtmSDK.INSTANCE;
                        BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder("a1.b7365.c0472.d8100", Boolean.FALSE);
                        btmItemBuilder3.withView(innerFeedPageHeadWidget.f);
                        String strCreateBtmId3 = btmSDK3.createBtmId(btmItemBuilder3.build());
                        Context context2 = innerFeedPageHeadWidget.getContext();
                        if (context2 != null) {
                            FeedProductEventTracker.LJJJJ(FeedProductEventTracker.LIZ, context2, strCreateBtmId3, null, 10);
                        }
                    }
                } else if (C0DCA.LJIIIIZZ() != 0 && (productFeedViewModel = innerFeedPageHeadWidget.o) != null && (innerFlowPageStyleDTO = productFeedViewModel.z) != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (headerCartDisplay = pageStyle.getHeaderCartDisplay()) != null && headerCartDisplay.intValue() == 1 && !innerFeedPageHeadWidget.j) {
                    innerFeedPageHeadWidget.j = true;
                    BtmSDK btmSDK4 = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder4 = new BtmItemBuilder("a1.b7365.c0472.d8100", Boolean.FALSE);
                    btmItemBuilder4.withView(innerFeedPageHeadWidget.f);
                    String strCreateBtmId4 = btmSDK4.createBtmId(btmItemBuilder4.build());
                    Context context3 = innerFeedPageHeadWidget.getContext();
                    if (context3 != null) {
                        FeedProductEventTracker.LJJJJ(FeedProductEventTracker.LIZ, context3, strCreateBtmId4, "half_screen", 2);
                    }
                }
            }
            C0DFI c0dfi = this.z;
            c0dfi.LJI = z;
            if (!z) {
                boolean z4 = c0dfi.LJ;
                if (z4) {
                    c0dfi.LJFF = z4;
                }
                c0dfi.LIZLLL.attachToRecyclerView(null);
                c0dfi.LJ = false;
                RecyclerView recyclerView = c0dfi.LIZ;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(0);
                }
            }
            if (z2 && (iPageStateListenerHelper = this.G) != null) {
                iPageStateListenerHelper.onPageExpandedStateChange(z);
            }
        }
    }

    @Override // com.bytedance.android.ec.core.legacy.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String fullPageMonitorName;
        InterfaceC338530D8u interfaceC338530D8u;
        RecyclerView recyclerView;
        ProductFeedAdapter productFeedAdapter;
        RecyclerView recyclerView2;
        AnchorV3Param anchorV3ParamAl1;
        AnchorV3Param anchorV3ParamAl12;
        AnchorV3Param anchorV3ParamAl13;
        List<PromotionProductStruct> promotions;
        PromotionProductStruct promotionProductStruct;
        List<PromotionProductStruct> promotions2;
        PromotionProductStruct promotionProductStruct2;
        PromotionProductStruct currentPromotion;
        String videoId;
        PromotionProductStruct currentPromotion2;
        AnchorV3Param anchorV3ParamAl14;
        PromotionProductStruct currentPromotion3;
        String newMonitorName;
        String monitorName;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AnchorV3Param anchorV3ParamAl15 = xV().al1();
        if (anchorV3ParamAl15 == null || anchorV3ParamAl15.getPageInternalFlowStyle() != PageInternalFlowStyle.PageInternalFlowStyleFirstCartTile.ordinal()) {
            C0DF7 c0df7 = this.r;
            if (c0df7 != null) {
                c0df7.LIZIZ.ml1(C0DBN.LIZ(c0df7.LJI, c0df7.LJFF), false);
            }
            AnchorV3Param anchorV3ParamAl16 = xV().al1();
            if (anchorV3ParamAl16 != null && (fullPageMonitorName = anchorV3ParamAl16.getFullPageMonitorName()) != null && (interfaceC338530D8u = C0E5M.LIZ.get(fullPageMonitorName)) != null) {
                interfaceC338530D8u.LIZ("guess_u_like_api_start");
            }
        }
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uth);
        this.e = (InnerFeedPageHeadWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.us9);
        this.f = (InnerFeedPageRightWidget) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uti);
        this.g = (TopRoundRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.us3);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uto);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ute);
        this.M = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xdl);
        if ((C337190D3q.LIZIZ() || C337190D3q.LIZ()) && (recyclerView = this.h) != null) {
            recyclerView.setItemViewCacheSize(0);
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 != null) {
            productFeedAdapter = new ProductFeedAdapter(xV(), recyclerView3, this);
            productFeedAdapter.p = new ALambdaS532S0200000_7(productFeedAdapter, this, 100);
        } else {
            productFeedAdapter = null;
        }
        this.f7116m = productFeedAdapter;
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = xV().z;
        if (innerFlowPageStyleDTO != null) {
            innerFlowPageStyleDTO.getPageStyle();
        }
        RecyclerView recyclerView4 = this.h;
        if (recyclerView4 != null) {
            recyclerView4.setItemAnimator(null);
            recyclerView4.setAdapter(this.f7116m);
            ProductFeedAdapter productFeedAdapter2 = this.f7116m;
            if (productFeedAdapter2 != null) {
                AnchorV3Param anchorV3ParamAl17 = xV().al1();
                if (anchorV3ParamAl17 != null) {
                    monitorName = anchorV3ParamAl17.getMonitorName();
                } else {
                    monitorName = null;
                }
                productFeedAdapter2.E = monitorName;
            }
            ProductFeedAdapter productFeedAdapter3 = this.f7116m;
            if (productFeedAdapter3 != null) {
                AnchorV3Param anchorV3ParamAl18 = xV().al1();
                if (anchorV3ParamAl18 != null) {
                    newMonitorName = anchorV3ParamAl18.getNewMonitorName();
                } else {
                    newMonitorName = null;
                }
                productFeedAdapter3.F = newMonitorName;
            }
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView4.getContext(), 2);
            final ProductFeedAdapter productFeedAdapter4 = this.f7116m;
            if (productFeedAdapter4 != null) {
                final AnchorV3Param anchorV3ParamAl19 = xV().al1();
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(productFeedAdapter4, anchorV3ParamAl19) { // from class: X.0DFg
                    public final ProductFeedAdapter LIZ;
                    public final AnchorV3Param LIZIZ;

                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i) {
                        int size;
                        List<PromotionProductStruct> promotions3;
                        if (this.LIZ.A == 2) {
                            AnchorV3Param anchorV3Param = this.LIZIZ;
                            if (anchorV3Param != null && (promotions3 = anchorV3Param.getPromotions()) != null) {
                                size = promotions3.size();
                            } else {
                                size = 1;
                            }
                            if (i <= size || i == this.LIZ.getItemCount() - 1) {
                                return 2;
                            }
                            return 1;
                        }
                        return 2;
                    }

                    {
                        Intrinsics.checkNotNullParameter(productFeedAdapter4, "adapter");
                        this.LIZ = productFeedAdapter4;
                        this.LIZIZ = anchorV3ParamAl19;
                    }
                });
                final ProductFeedViewModel productFeedViewModelXV = xV();
                recyclerView4.addItemDecoration(new C0DE4(productFeedAdapter4, new InterfaceC339130DBc(productFeedAdapter4, productFeedViewModelXV) { // from class: X.0DE2
                    public final ProductFeedAdapter LIZ;
                    public final ProductFeedViewModel LIZIZ;
                    public final int LIZJ;
                    public final int LIZLLL;
                    public final int LJ;
                    public final boolean LJFF;

                    {
                        Intrinsics.checkNotNullParameter(productFeedAdapter4, "adapter");
                        Intrinsics.checkNotNullParameter(productFeedViewModelXV, "productViewModel");
                        this.LIZ = productFeedAdapter4;
                        this.LIZIZ = productFeedViewModelXV;
                        this.LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        this.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        this.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        this.LJFF = C337520D4x.LJ(C337520D4x.LIZIZ());
                    }

                    @Override // X.InterfaceC339130DBc
                    public final void LIZ(Rect outRect, C0DE3 c0de3) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        if (c0de3 == null) {
                            return;
                        }
                        int size = this.LIZIZ.b.size();
                        int size2 = this.LIZIZ.f.size();
                        int i = size + size2;
                        if (c0de3.LIZJ == size && (this.LIZIZ.ll1() || this.LIZIZ.Zk1())) {
                            outRect.set(0, this.LIZLLL, 0, 0);
                            return;
                        }
                        if (c0de3.LIZJ > size && this.LIZIZ.Zk1()) {
                            outRect.set(0, 0, 0, 0);
                            return;
                        }
                        int i2 = c0de3.LIZJ;
                        if (i2 == i) {
                            int i3 = this.LIZJ;
                            outRect.set(i3, 0, i3, 0);
                            return;
                        }
                        if (i2 == size - 1) {
                            if (this.LJFF) {
                                outRect.set(0, 0, 0, 0);
                                return;
                            } else {
                                int i4 = this.LIZJ;
                                outRect.set(i4, 0, i4, 0);
                                return;
                            }
                        }
                        if (size2 > 0 && i2 >= size && i2 < i) {
                            if (this.LJFF) {
                                outRect.set(0, this.LIZJ, 0, 0);
                                return;
                            } else {
                                int i5 = this.LIZJ;
                                outRect.set(i5, i5, i5, 0);
                                return;
                            }
                        }
                        int i6 = this.LIZIZ.K;
                        if (i6 > 0 && i2 == i6 + 1) {
                            int i7 = this.LIZJ;
                            outRect.set(i7, 0, 0, i7);
                            return;
                        }
                        if (this.LIZ.A == 2) {
                            if (i2 % 2 == 0) {
                                int i8 = this.LIZJ;
                                outRect.set(i8, 0, this.LJ, i8);
                                return;
                            } else {
                                int i9 = this.LJ;
                                int i10 = this.LIZJ;
                                outRect.set(i9, 0, i10, i10);
                                return;
                            }
                        }
                        if (this.LJFF) {
                            outRect.set(0, 0, 0, this.LIZJ);
                        } else {
                            int i11 = this.LIZJ;
                            outRect.set(i11, 0, i11, i11);
                        }
                    }
                }));
            }
            recyclerView4.setLayoutManager(gridLayoutManager);
        }
        if ((AV() || ((anchorV3ParamAl14 = xV().al1()) != null && (currentPromotion3 = anchorV3ParamAl14.getCurrentPromotion()) != null && currentPromotion3.isUseAnchorInfo())) && (recyclerView2 = this.h) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView2, new ATListenerS617S0100000_7(this, 7));
        }
        RecyclerView recyclerView5 = this.h;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0DFm
                public boolean a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView rv, int i) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    if (i != 1 && i != 2) {
                        C0D25.LIZ.getClass();
                        this.a = false;
                    } else {
                        if (this.a) {
                            return;
                        }
                        C0D25.LIZ.getClass();
                        this.a = true;
                    }
                }
            });
        }
        RecyclerView recyclerView6 = this.h;
        if (recyclerView6 != null) {
            recyclerView6.addOnScrollListener(new RecyclerViewPerformanceMonitor(MonitorScenes.EC_PRODUCT_FEED_PAGE));
        }
        RecyclerView recyclerView7 = this.h;
        if (recyclerView7 != null) {
            recyclerView7.addOnScrollListener(new ASListenerS3S0100000_7(this, 23));
        }
        RecyclerView recyclerView8 = this.h;
        if (recyclerView8 != null) {
            recyclerView8.addOnScrollListener(new ASListenerS3S0100000_7(this, 24));
        }
        RecyclerView recyclerView9 = this.h;
        if (recyclerView9 != null) {
            C0DFI c0dfi = this.z;
            ProductFeedViewModel productFeedViewModel = xV();
            c0dfi.getClass();
            Intrinsics.checkNotNullParameter(productFeedViewModel, "productFeedViewModel");
            c0dfi.LIZ = recyclerView9;
            c0dfi.LIZIZ = productFeedViewModel;
            recyclerView9.addOnScrollListener(new ASListenerS3S0100000_7(c0dfi, 21));
        }
        if (this.E) {
            MonitorSceneWrapper monitorSceneWrapper = new MonitorSceneWrapper("ec_video_product_feed", null);
            RecyclerView recyclerView10 = this.h;
            if (recyclerView10 != null) {
                FpsMonitorFactory.Companion.getClass();
                FpsMonitorFactory.Companion.LIZJ(monitorSceneWrapper).startRecyclerView(recyclerView10);
            }
        }
        if (!AV()) {
            InnerFeedPageHeadWidget innerFeedPageHeadWidget = this.e;
            if (innerFeedPageHeadWidget != null) {
                innerFeedPageHeadWidget.LIZ(xV(), this.B);
            }
            InnerFeedPageRightWidget innerFeedPageRightWidget = this.f;
            if (innerFeedPageRightWidget != null) {
                innerFeedPageRightWidget.LIZ(xV(), new InterfaceC2149008Nh() { // from class: X.0DDt
                    @Override // X.InterfaceC2149008Nh
                    public final void LIZ() {
                        C0DAQ.LIZIZ(this.LIZ.getContext());
                        RecyclerView recyclerView11 = this.LIZ.h;
                        if (recyclerView11 != null) {
                            recyclerView11.smoothScrollToPosition(0);
                        }
                    }
                });
            }
        }
        AnchorV3Param anchorV3ParamAl110 = xV().al1();
        if (anchorV3ParamAl110 != null && anchorV3ParamAl110.isFullScreen()) {
            FV();
        } else {
            GV();
        }
        initBackground();
        xV().c.observe(this, new AObjectS147S0100000_7(this, 101));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).isResourceCardLoaded());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ProductFeedState) obj).getTopicCardPosition());
            }
        }, null, new ALambdaS995S0100000_7(this, 12), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getHeaderList();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getGuessULikeList();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getFirstLoadGuessULikeResourceCardList();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).isRecommendUpdateRequest());
            }
        }, null, new Function5<IdentitySubscriber, List<? extends Object>, List<C0DE8>, List<C0DE8>, Boolean, Unit>() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$8
            {
                super(5);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<? extends Object> list, List<C0DE8> list2, List<C0DE8> list3, Boolean bool) {
                List arrayList;
                int i;
                String productId;
                String productId2;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                PromotionProductStruct promotionInfo2;
                PromotionProductBaseStruct baseInfo2;
                String id;
                C0DCO c0dcoLJIIJJI;
                List<Promotion> listLJII;
                IdentitySubscriber selectSubscribe = identitySubscriber;
                List<? extends Object> headerList = list;
                List<C0DE8> guessLikeListAppended = list2;
                List<C0DE8> firstLoadGuessULikeResourceCardList = list3;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                Intrinsics.checkNotNullParameter(headerList, "headerList");
                Intrinsics.checkNotNullParameter(guessLikeListAppended, "guessLikeListAppended");
                Intrinsics.checkNotNullParameter(firstLoadGuessULikeResourceCardList, "firstLoadGuessULikeResourceCardList");
                C0DF7 c0df72 = this.this$0.r;
                if (c0df72 != null) {
                    List<C0DE8> list4 = c0df72.LIZIZ.f7121J;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = list4.iterator();
                    while (it.hasNext()) {
                        C0DHV c0dhvLJIIIIZZ = ((C0DE8) it.next()).LJIIIIZZ();
                        if (c0dhvLJIIIIZZ != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (listLJII = c0dcoLJIIJJI.LJII()) != null) {
                            arrayList2.add(listLJII);
                        }
                    }
                    List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList2);
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
                    Iterator it2 = listFlatten.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Promotion) it2.next()).getId());
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : guessLikeListAppended) {
                        Promotion promotionLJFF = ((C0DE8) obj).LJFF();
                        if (promotionLJFF != null) {
                            id = promotionLJFF.getId();
                        } else {
                            id = null;
                        }
                        if (!arrayList3.contains(id)) {
                            arrayList4.add(obj);
                        }
                    }
                    arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                    if (zBooleanValue && (i = c0df72.LIZLLL + 1) < c0df72.LJFF.size()) {
                        c0df72.LJFF = c0df72.LJFF.subList(0, i);
                        int i2 = c0df72.LJ + 1;
                        int i3 = c0df72.LIZLLL;
                        if (i2 <= i3) {
                            while (true) {
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Promotion promotionLJFF2 = ((C0DE8) it3.next()).LJFF();
                                    if (promotionLJFF2 != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                                        productId = baseInfo2.getProductId();
                                    } else {
                                        productId = null;
                                    }
                                    Promotion promotionLJFF3 = c0df72.LJFF.get(i2).LJFF();
                                    if (promotionLJFF3 != null && (promotionInfo = promotionLJFF3.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                                        productId2 = baseInfo.getProductId();
                                    } else {
                                        productId2 = null;
                                    }
                                    if (Intrinsics.areEqual(productId, productId2)) {
                                        it3.remove();
                                    }
                                }
                                if (i2 == i3) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    for (Object obj2 : arrayList) {
                        int size = c0df72.LJFF.size();
                        for (C0DE8 c0de8 : c0df72.LIZIZ.f7121J) {
                            C0DHV c0dhvLJIIIIZZ2 = c0de8.LJIIIIZZ();
                            if (c0dhvLJIIIIZZ2 != null && c0dhvLJIIIIZZ2.LJIIL() == size) {
                                c0df72.LJFF.add(c0de8);
                            }
                        }
                        c0df72.LJFF.add(obj2);
                    }
                } else {
                    arrayList = new ArrayList();
                }
                C0DF7 c0df73 = this.this$0.r;
                if (c0df73 != null && !firstLoadGuessULikeResourceCardList.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    for (C0DE8 c0de82 : firstLoadGuessULikeResourceCardList) {
                        C0DHV c0dhvLJIIIIZZ3 = c0de82.LJIIIIZZ();
                        if (c0dhvLJIIIIZZ3 != null && c0dhvLJIIIIZZ3.LIZ() >= 0) {
                            arrayList5.add(c0de82);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        c0df73.LJI.addAll(arrayList5);
                        List<C0DE8> listLIZ = C0DF7.LIZ(c0df73.LJI);
                        c0df73.LJI = listLIZ;
                        ProductFeedViewModel productFeedViewModel2 = c0df73.LIZIZ;
                        productFeedViewModel2.getClass();
                        Intrinsics.checkNotNullParameter(listLIZ, "<set-?>");
                        productFeedViewModel2.f = listLIZ;
                    }
                }
                if (arrayList.size() > 0) {
                    ProductFeedContentFragment productFeedContentFragment = this.this$0;
                    if (!productFeedContentFragment.p) {
                        productFeedContentFragment.p = true;
                        ProductFeedAdapter productFeedAdapter5 = productFeedContentFragment.f7116m;
                        if (productFeedAdapter5 != null) {
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            productFeedAdapter5.h = 0;
                            productFeedAdapter5.j = iRoundToInt;
                            productFeedAdapter5.i = 0;
                            productFeedAdapter5.g = iRoundToInt2;
                        }
                    }
                }
                ProductFeedContentFragment productFeedContentFragment2 = this.this$0;
                productFeedContentFragment2.z.LIZ(productFeedContentFragment2.xV().b.size() + this.this$0.xV().f.size());
                this.this$0.notifyListChanged();
                this.this$0.zV();
                return Unit.INSTANCE;
            }
        }, 16, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).isLoadingMore());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).getHasMore());
            }
        }, null, new ALambdaS995S0100000_7(this, 11), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getMallDivertResourceCard();
            }
        }, null, new ALambdaS944S0100000_7(this, 102), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ProductFeedState) obj).isFloatMallIconVisible());
            }
        }, null, new ALambdaS944S0100000_7(this, 103), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getSearchCard();
            }
        }, null, new ALambdaS944S0100000_7(this, 104), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getGoodPriceCards();
            }
        }, null, new ALambdaS944S0100000_7(this, 105), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getGoodPriceStrips();
            }
        }, null, new ALambdaS944S0100000_7(this, 106), 2, null);
        String strLLLLL = null;
        ISubscriber.DefaultImpls.selectSubscribe$default(this, xV(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment$initScribe$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ProductFeedState) obj).getRemoveGoodPriceCardByProdId();
            }
        }, null, new ALambdaS944S0100000_7(this, 107), 2, null);
        ECLiveHybridUtil.registerJsEventSubscriber("ecGetTagProductInfo", C0DC7.LIZIZ);
        ECLiveHybridUtil.registerJsEventSubscriber("closeInnerHalfPanel", C340510DGk.LIZ);
        ECLiveHybridUtil.registerJsEventSubscriber("submit_orders_pay_result", C0DGZ.LIZIZ);
        AnchorV3Param anchorV3ParamAl111 = xV().al1();
        if ((anchorV3ParamAl111 == null || (currentPromotion2 = anchorV3ParamAl111.getCurrentPromotion()) == null || currentPromotion2.isApiBack()) && (((anchorV3ParamAl1 = xV().al1()) == null || (currentPromotion = anchorV3ParamAl1.getCurrentPromotion()) == null || !currentPromotion.isPreload()) && (((anchorV3ParamAl12 = xV().al1()) == null || (promotions2 = anchorV3ParamAl12.getPromotions()) == null || (promotionProductStruct2 = (PromotionProductStruct) CollectionsKt___CollectionsKt.getOrNull(promotions2, 0)) == null || promotionProductStruct2.isApiBack()) && ((anchorV3ParamAl13 = xV().al1()) == null || (promotions = anchorV3ParamAl13.getPromotions()) == null || (promotionProductStruct = (PromotionProductStruct) CollectionsKt___CollectionsKt.getOrNull(promotions, 0)) == null || !promotionProductStruct.isPreload())))) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            Context context = getContext();
            AnchorV3Param anchorV3ParamAl112 = xV().al1();
            ProductFeedAdapter productFeedAdapter5 = this.f7116m;
            if (productFeedAdapter5 != null) {
                strLLLLL = productFeedAdapter5.LLLLL();
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJIJ(context, anchorV3ParamAl112, strLLLLL);
        }
        AnchorV3Param anchorV3ParamAl113 = xV().al1();
        if (anchorV3ParamAl113 == null || (videoId = anchorV3ParamAl113.getVideoId()) == null) {
            videoId = "";
        }
        Lazy<MallDivertShowJudge> lazy = MallDivertShowJudge.LJI;
        MallDivertShowJudge mallDivertShowJudgeLIZ = C340390DFy.LIZ();
        mallDivertShowJudgeLIZ.getClass();
        mallDivertShowJudgeLIZ.LJ = videoId;
        C338390D8g c338390D8g = C338390D8g.LIZ;
        Iterator it = ((ArrayList) C338390D8g.LJFF).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Reference) it.next()).get(), this)) {
                return;
            }
        }
        ((ArrayList) C338390D8g.LJFF).add(new WeakReference(this));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0DOI.LJIIJ("ec_product_feed_page");
        C0DOI.LJIIIZ("ec_product_feed_page");
        if (this.C) {
            i = R.layout.__res_0x7f0d0d64;
        } else {
            i = R.layout.__res_0x7f0d0d63;
        }
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return companion.get(contextRequireContext).getView(i, viewGroup, false);
    }
}
