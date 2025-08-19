package com.bytedance.android.shopping.feed.viewmodel;

import X.C08EJ;
import X.C0D3Q;
import X.C0DA2;
import X.C0DAA;
import X.C0DAC;
import X.C0DAJ;
import X.C0DAK;
import X.C0DBH;
import X.C0DBM;
import X.C0DC7;
import X.C0DCZ;
import X.C0DE5;
import X.C0DE8;
import X.C0DF7;
import X.C0DFC;
import X.C0DFD;
import X.C0DFF;
import X.C0DFH;
import X.C0DFK;
import X.C0DFS;
import X.C0DFT;
import X.C0DHV;
import X.C0DI4;
import X.C0DIB;
import X.C0DK2;
import X.C0DOI;
import X.C281040At9;
import X.C338300D7x;
import X.C339730DDk;
import X.C340100DEv;
import X.C340230DFi;
import X.C340390DFy;
import X.C5804027z;
import X.RunnableC340220DFh;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.net.Uri;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.CartCountChangeEvent;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductTopicInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.TopicItemInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.android.shopping.anchorv3.repository.dto.InflowRespExtra;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import com.bytedance.android.shopping.feed.enums.AutoExpandType;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.model.Extra;
import com.bytedance.android.shopping.feed.model.GuessULikeAdData;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.model.SaveMoneyCardMarketingInfoResponse;
import com.bytedance.android.shopping.feed.pitaya.ECProdInnerPitayaMachine;
import com.bytedance.android.shopping.feed.pitaya.data.GoodPriceActionType;
import com.bytedance.android.shopping.feed.pitaya.data.JumpFromType;
import com.bytedance.android.shopping.feed.pitaya.data.TriggerModeType;
import com.bytedance.android.shopping.feed.repository.AnchorV3Repository;
import com.bytedance.android.shopping.feed.repository.api.GoodPriceApi;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge;
import com.bytedance.android.shopping.feed.resourcecard.frequency.ResourceCardFreqController;
import com.bytedance.android.shopping.feed.resourcecard.model.SearchItem;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS18S0010000_7;
import kotlin.jvm.internal.ALambdaS18S0310000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS89S1200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductFeedViewModel extends JediViewModel<ProductFeedState> implements IDisposableScope {
    public static final /* synthetic */ int L0 = 0;
    public SkuRestoreState B;
    public String D;
    public int E;
    public boolean F;
    public final Lazy H0;
    public boolean I;
    public C0DE8 N;
    public String V;
    public RunnableC340220DFh W;

    /* renamed from: Y, reason: collision with root package name */
    public String f7124Y;
    public String Z;
    public C0DE8 d;
    public int e;
    public Fragment g;
    public IPhotoSearchPanel h;
    public C281040At9 i;
    public PromotionProductStruct j;
    public boolean k;
    public C0DBH n;
    public int u;
    public boolean v;
    public boolean x;
    public boolean y;
    public InnerFlowPageStyleDTO z;
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public List<? extends Object> b = CollectionsKt__CollectionsKt.emptyList();
    public final MutableLiveData<AnchorV3Param> c = new MutableLiveData<>();
    public List<? extends Object> f = CollectionsKt__CollectionsKt.emptyList();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public int f7125m = 1;
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<C0DFS> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C0DCZ> f7126t = new MutableLiveData<>();
    public boolean w = true;
    public long A = SystemClock.uptimeMillis();
    public final C0DBM C = new C0DBM();
    public final MutableLiveData<Boolean> G = new MutableLiveData<>();
    public final MutableLiveData<String> H = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public List<C0DE8> f7121J = new ArrayList();
    public int K = -1;
    public final HashSet<String> L = new HashSet<>();
    public final Lazy M = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(394));

    /* renamed from: O, reason: collision with root package name */
    public final List<C0DE8> f7122O = new ArrayList();
    public final List<String> P = new ArrayList();
    public final List<String> Q = new ArrayList();
    public List<C0DE8> R = new ArrayList();
    public final List<C0DE8> S = new ArrayList();
    public List<C0DE8> T = new ArrayList();
    public final Set<String> U = new LinkedHashSet();

    /* renamed from: X, reason: collision with root package name */
    public final List<String> f7123X = new ArrayList();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    public final boolean Zk1() {
        return C0DAC.LIZ(this.c.getValue());
    }

    public final AnchorV3Param al1() {
        return this.c.getValue();
    }

    public final String cl1() {
        if (kl1()) {
            return "full_screen";
        }
        return "half_screen";
    }

    public final boolean kl1() {
        return Intrinsics.areEqual(this.o.getValue(), Boolean.TRUE);
    }

    public final boolean ll1() {
        return C0DAA.LIZ(this.c.getValue());
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProductFeedState(null, null, false, true, CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), new ArrayList(), false, false, new ArrayList(), -1, null, false, null, null, null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (ECAppInfoService.INSTANCE.isDyLite()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("ecom_coupon_exchange_success", (C0DE5) this.H0.getValue());
        }
        clearDisposable();
        EventBusWrapper.unregister(this);
        this.W = null;
    }

    public ProductFeedViewModel() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 576));
        this.H0 = lazy;
        if (ECAppInfoService.INSTANCE.isDyLite()) {
            ECLiveHybridUtil.registerJsEventSubscriber("ecom_coupon_exchange_success", (C0DE5) lazy.getValue());
        }
        Object value = ECProdInnerPitayaMachine.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ExecutorService) value).submit(new Runnable() { // from class: X.0DVv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String appId;
                String appId2;
                String appId3;
                Lazy lazy2 = ECProdInnerPitayaMachine.LIZ;
                if (!ECProdInnerPitayaMachine.LIZIZ && (appId3 = ECAppInfoService.INSTANCE.getAppId()) != null) {
                    PitayaCoreFactory.getCore(appId3).registerMessageHandler("ecom_video_display_low_price_module", new PTYMessageHandler() { // from class: com.bytedance.android.shopping.feed.pitaya.ECProdInnerPitayaMachine$registerGoodPriceMessageHandler$1$1
                        @Override // com.bytedance.pitaya.api.PTYMessageHandler
                        public JSONObject onMessage(JSONObject message) {
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(message, "message");
                            try {
                                C0DFK c0dfk = (C0DFK) ((Gson) ECProdInnerPitayaMachine.LJ.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), C0DFK.class);
                                if (c0dfk != null) {
                                    ECLogService.INSTANCE.tag("lgz_log_debug").d("post priceModule");
                                    EventBusWrapper.post(c0dfk);
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pit.ECProdInnerPitayaMachine$registerGoodPriceMessageHandler$1$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECProdInnerPitayaMachine"), "PitayaGoodPriceModule fromJson err", null, 2, null);
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                            return null;
                        }
                    });
                    ECProdInnerPitayaMachine.LIZIZ = true;
                }
                if (!ECProdInnerPitayaMachine.LIZJ && (appId2 = ECAppInfoService.INSTANCE.getAppId()) != null) {
                    PitayaCoreFactory.getCore(appId2).registerMessageHandler("ecom_video_product_detail_back", new PTYMessageHandler() { // from class: com.bytedance.android.shopping.feed.pitaya.ECProdInnerPitayaMachine$registerProductDetailBackMessageHandler$1$1
                        @Override // com.bytedance.pitaya.api.PTYMessageHandler
                        public JSONObject onMessage(JSONObject message) {
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(message, "message");
                            try {
                                C0DFF c0dff = (C0DFF) ((Gson) ECProdInnerPitayaMachine.LJ.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), C0DFF.class);
                                if (c0dff != null) {
                                    ECLogService.INSTANCE.tag("lgz_log_debug").d("post prodDetailBackModule");
                                    EventBusWrapper.post(c0dff);
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pit.ECProdInnerPitayaMachine$registerProductDetailBackMessageHandler$1$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECProdInnerPitayaMachine"), "PitayaProductDetailBackModule fromJson err", null, 2, null);
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                            return null;
                        }
                    });
                    ECProdInnerPitayaMachine.LIZJ = true;
                }
                if (!ECProdInnerPitayaMachine.LIZLLL && (appId = ECAppInfoService.INSTANCE.getAppId()) != null) {
                    PitayaCoreFactory.getCore(appId).registerMessageHandler("ecom_expand_video_inflow_page", new PTYMessageHandler() { // from class: com.bytedance.android.shopping.feed.pitaya.ECProdInnerPitayaMachine$registerInflowAutoExpand$1$1
                        @Override // com.bytedance.pitaya.api.PTYMessageHandler
                        public JSONObject onMessage(JSONObject message) {
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(message, "message");
                            try {
                                C0DFH c0dfh = (C0DFH) ((Gson) ECProdInnerPitayaMachine.LJ.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(message), C0DFH.class);
                                if (c0dfh != null) {
                                    ECLogService.INSTANCE.tag("lgz_log_debug").d("post prodDetailBackModule");
                                    EventBusWrapper.post(c0dfh);
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.pit.ECProdInnerPitayaMachine$registerInflowAutoExpand$1$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECProdInnerPitayaMachine"), "PitayaInflowAutoExpandModel fromJson err", null, 2, null);
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                            return null;
                        }
                    });
                    ECProdInnerPitayaMachine.LIZLLL = true;
                }
            }
        });
        EventBusWrapper.register(this);
    }

    public final void ul1(boolean z) {
        setState(new ALambdaS18S0010000_7(z, 4));
    }

    public final int el1(int i) {
        Iterator<C0DE8> it = this.f7122O.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().LJIL < i) {
                i2++;
            }
        }
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public final void hl1(String str) {
        FeedProductEventTracker.LIZ.getClass();
        FeedProductEventTracker.LJJIIZ("load_product_feed_guessulike_api_fail", this, null, null, str);
        setState(AFLambdaS359S0000000_7.get$arr$(212));
        this.F = false;
    }

    public final void pl1(final boolean z) {
        AnchorV3PromotionRequestParam requestParam;
        String currentPromotionId;
        AnchorV3Param value = this.c.getValue();
        if (value != null && (requestParam = value.getRequestParam()) != null) {
            AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
            AnchorV3Param value2 = this.c.getValue();
            if (value2 != null) {
                currentPromotionId = value2.getCurrentPromotionId();
            } else {
                currentPromotionId = null;
            }
            AnchorV3Repository.LJJI(anchorV3Repository, requestParam, currentPromotionId).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionPackResponse>() { // from class: X.0D8p
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ECExceptionMonitor.ensureNotReachHere(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(PromotionPackResponse promotionPackResponse) {
                    String adExtra;
                    PromotionPackResponse resp = promotionPackResponse;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    List<PromotionProductStruct> promotions = resp.getPromotions();
                    if (promotions != null) {
                        AnchorV3Param value3 = this.a.c.getValue();
                        if (value3 != null) {
                            value3.setPromotions(promotions);
                        }
                        AnchorV3Param value4 = this.a.c.getValue();
                        if (value4 != null) {
                            InflowRespExtra extra = resp.getExtra();
                            if (extra != null) {
                                adExtra = extra.getAdExtra();
                            } else {
                                adExtra = null;
                            }
                            value4.setAdInnerFlowLogExtra(C0DA2.LIZ(adExtra));
                        }
                        boolean z2 = z;
                        Iterator<T> it = promotions.iterator();
                        while (it.hasNext()) {
                            ((PromotionProductStruct) it.next()).setForceRefreshHeadCard(z2);
                        }
                        this.a.wl1(promotions);
                        EventBus.getDefault().post(new CartCountChangeEvent(promotions.get(0).getCartProductCount()));
                    }
                }
            });
        }
    }

    public final int bl1(String str) {
        ProductFeedContentFragment productFeedContentFragment;
        C0DF7 c0df7;
        List<C0DE8> list;
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Fragment fragment = this.g;
        if ((fragment instanceof ProductFeedContentFragment) && (productFeedContentFragment = (ProductFeedContentFragment) fragment) != null && (c0df7 = productFeedContentFragment.r) != null && (list = c0df7.LJFF) != null) {
            for (C0DE8 c0de8 : list) {
                Promotion promotionLJFF = c0de8.LJFF();
                if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    productId = baseInfo.getProductId();
                } else {
                    productId = null;
                }
                if (Intrinsics.areEqual(productId, str)) {
                    return c0de8.LJIL;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return -1;
    }

    public final List<C0DFC> dl1(List<C0DE8> list) {
        PromotionProductPriceStruct productPrice;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String firstUrl;
        ECUrlModel eCUrlModel;
        PromotionProductStruct promotionInfo2;
        ArrayList arrayList = new ArrayList();
        for (C0DE8 c0de8 : list) {
            Promotion promotionLJFF = c0de8.LJFF();
            String authorId = null;
            if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null) {
                productPrice = promotionInfo2.getProductPrice();
            } else {
                productPrice = null;
            }
            Long lLIZLLL = C0DAJ.LIZLLL(productPrice);
            if (lLIZLLL != null) {
                long jLongValue = lLIZLLL.longValue();
                Promotion promotionLJFF2 = c0de8.LJFF();
                if (promotionLJFF2 != null && (promotionInfo = promotionLJFF2.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                    String productId = baseInfo.getProductId();
                    String shopId = baseInfo.getShopId();
                    String skuId = baseInfo.getSkuId();
                    List<ECUrlModel> images = baseInfo.getImages();
                    if (images != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
                        firstUrl = eCUrlModel.getFirstUrl();
                    } else {
                        firstUrl = null;
                    }
                    Long lValueOf = Long.valueOf(jLongValue);
                    AnchorV3Param value = this.c.getValue();
                    if (value != null) {
                        authorId = value.getAuthorId();
                    }
                    arrayList.add(new C0DFC(productId, shopId, skuId, firstUrl, lValueOf, authorId));
                }
            }
        }
        return arrayList;
    }

    public final int fl1(String str) {
        List<C0DE8> list;
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        ProductFeedContentFragment productFeedContentFragment;
        C0DF7 c0df7;
        Fragment fragment = this.g;
        if ((fragment instanceof ProductFeedContentFragment) && (productFeedContentFragment = (ProductFeedContentFragment) fragment) != null && (c0df7 = productFeedContentFragment.r) != null) {
            list = c0df7.LJFF;
        } else {
            list = null;
        }
        if (list == null) {
            return -1;
        }
        Iterator<C0DE8> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Promotion promotionLJFF = it.next().LJFF();
            if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            if (Intrinsics.areEqual(productId, str)) {
                if (i < 0) {
                    return -1;
                }
                return i + 1;
            }
            i++;
        }
        return -1;
    }

    public final void il1(InflowGuessFeedResponse resp) {
        Object obj;
        int iLJIIL;
        C0DHV c0dhvLJIIIIZZ;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Iterator<T> it = resp.getFeedItemAnchors().iterator();
        while (true) {
            obj = null;
            String requestId = null;
            if (!it.hasNext()) {
                break;
            }
            C0DE8 c0de8 = (C0DE8) it.next();
            Extra extra = resp.getExtra();
            if (extra != null) {
                requestId = extra.getRequestId();
            }
            c0de8.LJIJJ = requestId;
            c0de8.LJIJ = this;
        }
        this.f7121J = resp.getFeedItemAnchors();
        Iterator<T> it2 = resp.getFeedItemAnchors().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            C0DHV c0dhvLJIIIIZZ2 = ((C0DE8) next).LJIIIIZZ();
            if (c0dhvLJIIIIZZ2 != null && c0dhvLJIIIIZZ2.LJIIZILJ() == 5) {
                obj = next;
                break;
            }
        }
        C0DE8 c0de82 = (C0DE8) obj;
        if (c0de82 != null && (c0dhvLJIIIIZZ = c0de82.LJIIIIZZ()) != null) {
            iLJIIL = c0dhvLJIIIIZZ.LJIIL();
            if (iLJIIL > 0) {
                iLJIIL++;
            }
        } else {
            iLJIIL = -1;
        }
        this.K = iLJIIL;
        setState(new ALambdaS891S0100000_7(this, 363));
    }

    public final void ol1(AnchorV3Param anchorV3Param) {
        String entranceInfo;
        this.c.setValue(anchorV3Param);
        if (anchorV3Param != null) {
            entranceInfo = anchorV3Param.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo);
        if (jSONObjectOrNull != null) {
            this.D = jSONObjectOrNull.optString("ecom_scene_id");
        }
        AnchorV3Param value = this.c.getValue();
        if (value != null) {
            List<PromotionProductStruct> promotions = value.getPromotions();
            if (promotions != null && promotions.isEmpty()) {
                value.setPromotions(CollectionsKt__CollectionsJVMKt.listOf(value.getCurrentPromotion()));
            }
            List<PromotionProductStruct> promotions2 = value.getPromotions();
            if (promotions2 != null) {
                wl1(promotions2);
            }
            PromotionProductAuthorEntriesStruct entryInfo = value.getCurrentPromotion().getEntryInfo();
            if (entryInfo != null) {
                entryInfo.getLiveEntry();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wl1(java.util.List<? extends com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct> r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.Object r0 = r4.get(r0)
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct) r0
            r3.j = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.addAll(r4)
            r3.b = r0
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r3.j
            r1 = 1
            if (r0 == 0) goto L4d
            boolean r0 = r0.isApiBack()
            if (r0 != r1) goto L4d
            boolean r0 = r3.I
            if (r0 != 0) goto L4d
            r3.I = r1
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.IEShoppingService> r0 = com.bytedance.android.shopping.api.IEShoppingService.class
            java.lang.Object r2 = r1.getService(r0)
            com.bytedance.android.shopping.api.IEShoppingService r2 = (com.bytedance.android.shopping.api.IEShoppingService) r2
            if (r2 == 0) goto L40
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r1 = r3.j
            androidx.fragment.app.Fragment r0 = r3.g
            if (r0 == 0) goto L6c
            android.content.Context r0 = r0.getContext()
        L3a:
            java.lang.String r1 = r2.toastIfAutoApplyCoupon(r1, r0)
            if (r1 != 0) goto L42
        L40:
            java.lang.String r1 = ""
        L42:
            int r0 = r1.length()
            if (r0 <= 0) goto L58
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r3.H
            r0.setValue(r1)
        L4d:
            kotlin.jvm.internal.ALambdaS480S0200000_7 r1 = new kotlin.jvm.internal.ALambdaS480S0200000_7
            r0 = 104(0x68, float:1.46E-43)
            r1.<init>(r4, r3, r0)
            r3.setState(r1)
            return
        L58:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.G
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L4d
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.G
            r0.setValue(r1)
            goto L4d
        L6c:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel.wl1(java.util.List):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void pitayaGoodPriceEvent(C0DFK priceModel) {
        String strLIZIZ;
        String strLIZJ;
        String str;
        String videoId;
        String videoId2;
        Intrinsics.checkNotNullParameter(priceModel, "priceModel");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("lgz_log_debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitayaGoodPriceEvent priceModel:");
        sb.append(priceModel);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(priceModel.LIZ(), GoodPriceActionType.DELETE.getType()) && (strLIZIZ = priceModel.LIZIZ()) != null && strLIZIZ.length() != 0 && (strLIZJ = priceModel.LIZJ()) != null && strLIZJ.length() != 0 && (str = this.V) != null && str.length() != 0) {
            AnchorV3Param value = this.c.getValue();
            if (value != null) {
                videoId = value.getVideoId();
            } else {
                videoId = null;
            }
            if (Intrinsics.areEqual(videoId, priceModel.LIZJ()) && Intrinsics.areEqual(this.V, priceModel.LIZIZ())) {
                Set<String> set = this.U;
                String str2 = this.V;
                if (str2 == null) {
                    str2 = "";
                }
                if (!set.contains(str2)) {
                    String str3 = this.V;
                    if (str3 != null && str3.length() > 0) {
                        this.U.add(str3);
                        setState(new ALambdaS58S1000000_7(str3, 11));
                    }
                    AnchorV3Param value2 = this.c.getValue();
                    if (value2 != null) {
                        videoId2 = value2.getVideoId();
                    } else {
                        videoId2 = null;
                    }
                    if (Intrinsics.areEqual(videoId2, priceModel.LIZJ()) && Intrinsics.areEqual(this.V, priceModel.LIZIZ())) {
                        RunnableC340220DFh runnableC340220DFh = this.W;
                        if (runnableC340220DFh != null) {
                            runnableC340220DFh.run();
                        }
                        this.W = null;
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void pitayaInflowAutoExpandEvent(C0DFH inflowAutoExpandModel) {
        String videoId;
        String authorId;
        String strLIZ;
        String videoId2;
        Intrinsics.checkNotNullParameter(inflowAutoExpandModel, "inflowAutoExpandModel");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("lgz_log_debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitayaInflowAutoExpandEvent inflowAutoExpandModel:");
        sb.append(inflowAutoExpandModel);
        sb.append(" realVideoId:");
        AnchorV3Param value = this.c.getValue();
        String authorId2 = null;
        if (value != null) {
            videoId = value.getVideoId();
        } else {
            videoId = null;
        }
        sb.append(videoId);
        sb.append(" realAuthorId:");
        AnchorV3Param value2 = this.c.getValue();
        if (value2 != null) {
            authorId = value2.getAuthorId();
        } else {
            authorId = null;
        }
        sb.append(authorId);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        String strLIZIZ = inflowAutoExpandModel.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0 && (strLIZ = inflowAutoExpandModel.LIZ()) != null && strLIZ.length() != 0) {
            AnchorV3Param value3 = this.c.getValue();
            if (value3 != null) {
                videoId2 = value3.getVideoId();
            } else {
                videoId2 = null;
            }
            if (Intrinsics.areEqual(videoId2, inflowAutoExpandModel.LIZIZ())) {
                AnchorV3Param value4 = this.c.getValue();
                if (value4 != null) {
                    authorId2 = value4.getAuthorId();
                }
                if (Intrinsics.areEqual(authorId2, inflowAutoExpandModel.LIZ()) && this.w && !this.v && !this.x && !this.y && !ll1() && !Zk1()) {
                    Integer numLIZJ = inflowAutoExpandModel.LIZJ();
                    int type = TriggerModeType.NEW_USER.getType();
                    if (numLIZJ != null && numLIZJ.intValue() == type) {
                        this.u = AutoExpandType.NEW_USER_AUTO_EXPAND.getType();
                    } else {
                        int type2 = TriggerModeType.OTHER_USER.getType();
                        if (numLIZJ != null && numLIZJ.intValue() == type2) {
                            this.u = AutoExpandType.OTHER_USER_AUTO_EXPAND.getType();
                        } else {
                            AutoExpandType.DEFAULT.getType();
                        }
                    }
                    MutableLiveData<Boolean> mutableLiveData = this.o;
                    Boolean bool = Boolean.TRUE;
                    mutableLiveData.setValue(bool);
                    this.p.setValue(bool);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void pitayaProdDetailBackEvent(C0DFF prodDetailBackModel) {
        String strLIZLLL;
        String strLIZ;
        String str;
        String videoId;
        Intrinsics.checkNotNullParameter(prodDetailBackModel, "prodDetailBackModel");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("lgz_log_debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pitayaProdDetailBackEvent prodDetailBackModule:");
        sb.append(prodDetailBackModel);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Boolean boolLIZIZ = prodDetailBackModel.LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZIZ, bool) && (strLIZLLL = prodDetailBackModel.LIZLLL()) != null && strLIZLLL.length() != 0 && (strLIZ = prodDetailBackModel.LIZ()) != null && strLIZ.length() != 0 && !Intrinsics.areEqual(prodDetailBackModel.LIZJ(), JumpFromType.GUESS_U_LIKE.getType()) && (str = this.V) != null && str.length() != 0) {
            C0DI4.LIZ.getClass();
            ECSPService eCSPService = ECSPService.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ec_inflow_long_press_gesture_times_");
            sb2.append(ECUserService.INSTANCE.getCurrentUserId());
            if (eCSPService.getInt(StringBuilderCache.release(sb2), 0) == 0) {
                AnchorV3Param value = this.c.getValue();
                if (value != null) {
                    videoId = value.getVideoId();
                } else {
                    videoId = null;
                }
                if (Intrinsics.areEqual(videoId, prodDetailBackModel.LIZ()) && Intrinsics.areEqual(this.V, prodDetailBackModel.LIZLLL())) {
                    this.s.setValue(new C0DFS(bool, this.V));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse> rl1(java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel.rl1(java.lang.String):io.reactivex.Observable");
    }

    public final void ml1(final String str, final boolean z) {
        if (ll1() || Zk1() || this.F) {
            return;
        }
        this.F = true;
        withState(new ALambdaS891S0100000_7(this, 365));
        if (this.n != null && this.f7125m == 1) {
            this.q.postValue(Boolean.TRUE);
        } else {
            withState(new Function1<ProductFeedState, Unit>() { // from class: com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel$loadGuessULikeInternal$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ProductFeedState productFeedState) throws JSONException, UnsupportedEncodingException {
                    JSONObject aggParams;
                    String productId;
                    String metaParam;
                    String authorId;
                    String authorOpenId;
                    String shopId;
                    String videoId;
                    String enterFrom;
                    Integer showInternalListStyle;
                    Long firstCategoryId;
                    String firstCategoryName;
                    Long frontCategoryId;
                    String frontCategoryName;
                    boolean zIsAds;
                    Observable<InflowGuessFeedResponse> observableSubscribeOn;
                    Observable<InflowGuessFeedResponse> observableObserveOn;
                    AnchorV3PromotionRequestParam requestParam;
                    List<String> goodPriceParam;
                    String strJoinToString$default;
                    AnchorV3PromotionRequestParam requestParam2;
                    AnchorV3PromotionRequestParam requestParam3;
                    ECUIParam uiParam;
                    ECLogExtraData logExtraData;
                    ECAnchorV3ExtraData anchorV3ExtraData;
                    AnchorV3PromotionRequestParam requestParam4;
                    AnchorV3PromotionRequestParam requestParam5;
                    ProductFeedState it = productFeedState;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (z || it.getHasMore()) {
                        ProductFeedViewModel productFeedViewModel = this;
                        if (!productFeedViewModel.k) {
                            String strLIZJ = C0DOI.LIZJ("ec_product_feed_guessulike_duration");
                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "create(...)");
                            productFeedViewModel.l = strLIZJ;
                            C0DOI.LJFF(this.l).LIZ("duration");
                            C0DOI.LJFF(this.l).LIZ("api_duration");
                        }
                        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                        ProductFeedViewModel productFeedViewModel2 = this;
                        feedProductEventTracker.getClass();
                        String strEncode = null;
                        FeedProductEventTracker.LJJIIZ("load_product_feed_guessulike_api", productFeedViewModel2, null, null, null);
                        AnchorV3Param value = this.c.getValue();
                        if (value != null && (requestParam5 = value.getRequestParam()) != null) {
                            aggParams = requestParam5.getAggParams();
                        } else {
                            aggParams = null;
                        }
                        boolean zIsStar = false;
                        String strLIZ = C0DFD.LIZ(aggParams, true, false);
                        InnerGuessULikeApi.LIZ.getClass();
                        InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZIZ;
                        if (innerGuessULikeApi != null) {
                            AnchorV3Param value2 = this.c.getValue();
                            String str2 = "";
                            if (value2 == null || (productId = value2.getProductId()) == null) {
                                productId = "";
                            }
                            ProductFeedViewModel productFeedViewModel3 = this;
                            int i = productFeedViewModel3.f7125m;
                            int i2 = productFeedViewModel3.E;
                            String strLIZ2 = C08EJ.LIZ();
                            String strLIZ3 = str;
                            if (strLIZ3 == null) {
                                strLIZ3 = this.C.LIZ();
                            }
                            AnchorV3Param value3 = this.c.getValue();
                            if (value3 != null && (requestParam4 = value3.getRequestParam()) != null) {
                                metaParam = requestParam4.getMetaParam();
                            } else {
                                metaParam = null;
                            }
                            String strLJ = C0DAK.LJ(metaParam);
                            if (strLJ == null) {
                                strLJ = "";
                            }
                            AnchorV3Param value4 = this.c.getValue();
                            if (value4 != null) {
                                authorId = value4.getAuthorId();
                            } else {
                                authorId = null;
                            }
                            AnchorV3Param value5 = this.c.getValue();
                            if (value5 != null) {
                                authorOpenId = value5.getAuthorOpenId();
                            } else {
                                authorOpenId = null;
                            }
                            AnchorV3Param value6 = this.c.getValue();
                            if (value6 != null && (anchorV3ExtraData = value6.getAnchorV3ExtraData()) != null) {
                                shopId = anchorV3ExtraData.getShopId();
                            } else {
                                shopId = null;
                            }
                            AnchorV3Param value7 = this.c.getValue();
                            if (value7 != null) {
                                videoId = value7.getVideoId();
                            } else {
                                videoId = null;
                            }
                            String strLIZ4 = C0DC7.LIZ();
                            AnchorV3Param value8 = this.c.getValue();
                            if (value8 != null && (logExtraData = value8.getLogExtraData()) != null) {
                                enterFrom = logExtraData.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            AnchorV3Param value9 = this.c.getValue();
                            if (value9 != null && (uiParam = value9.getUiParam()) != null) {
                                showInternalListStyle = uiParam.getShowInternalListStyle();
                            } else {
                                showInternalListStyle = null;
                            }
                            AnchorV3Param value10 = this.c.getValue();
                            if (value10 != null) {
                                firstCategoryId = value10.getFirstCategoryId();
                            } else {
                                firstCategoryId = null;
                            }
                            AnchorV3Param value11 = this.c.getValue();
                            if (value11 != null) {
                                firstCategoryName = value11.getFirstCategoryName();
                            } else {
                                firstCategoryName = null;
                            }
                            AnchorV3Param value12 = this.c.getValue();
                            if (value12 != null) {
                                frontCategoryId = value12.getFrontCategoryId();
                            } else {
                                frontCategoryId = null;
                            }
                            AnchorV3Param value13 = this.c.getValue();
                            if (value13 != null) {
                                frontCategoryName = value13.getFrontCategoryName();
                            } else {
                                frontCategoryName = null;
                            }
                            if (strLIZ != null) {
                                strEncode = URLEncoder.encode(strLIZ, Charsets.UTF_8.name());
                            }
                            AnchorV3Param value14 = this.c.getValue();
                            if (value14 != null && (requestParam3 = value14.getRequestParam()) != null) {
                                zIsAds = requestParam3.isAds();
                            } else {
                                zIsAds = false;
                            }
                            AnchorV3Param value15 = this.c.getValue();
                            if (value15 != null && (requestParam2 = value15.getRequestParam()) != null) {
                                zIsStar = requestParam2.isStar();
                            }
                            AnchorV3Param value16 = this.c.getValue();
                            if (value16 != null && (requestParam = value16.getRequestParam()) != null && (goodPriceParam = requestParam.getGoodPriceParam()) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(goodPriceParam, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                                str2 = strJoinToString$default;
                            }
                            Observable<InflowGuessFeedResponse> observableFetchRecommendData = innerGuessULikeApi.fetchRecommendData(productId, 6, i, "product_flow_page", i2, strLIZ2, strLIZ3, "from_internal_feed", 7, strLJ, authorId, authorOpenId, shopId, videoId, strLIZ4, enterFrom, showInternalListStyle, 0, frontCategoryId, frontCategoryName, firstCategoryId, firstCategoryName, strEncode, zIsStar, zIsAds, str2);
                            if (observableFetchRecommendData != null && (observableSubscribeOn = observableFetchRecommendData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                final ProductFeedViewModel productFeedViewModel4 = this;
                                final boolean z2 = z;
                                observableObserveOn.subscribe(new Observer<InflowGuessFeedResponse>() { // from class: X.0DBK
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        DisposableScopeKt.addTo(d, productFeedViewModel4);
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        ProductFeedViewModel productFeedViewModel5 = productFeedViewModel4;
                                        if (!productFeedViewModel5.k) {
                                            C0DOI.LJFF(productFeedViewModel5.l).LIZLLL("api_duration");
                                        }
                                        productFeedViewModel4.hl1(e.getMessage());
                                        ECExceptionMonitor.ensureNotReachHere(e);
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(InflowGuessFeedResponse inflowGuessFeedResponse) {
                                        AnchorV3PromotionRequestParam requestParam6;
                                        AnchorV3Param value17;
                                        String productId2;
                                        String metaParam2;
                                        String authorId2;
                                        String authorOpenId2;
                                        String shopId2;
                                        String videoId2;
                                        String enterFrom2;
                                        Observable<InflowGuessFeedResponse> observableSubscribeOn2;
                                        Observable<InflowGuessFeedResponse> observableObserveOn2;
                                        ECLogExtraData logExtraData2;
                                        ECAnchorV3ExtraData anchorV3ExtraData2;
                                        AnchorV3PromotionRequestParam requestParam7;
                                        String id;
                                        AnchorV3PromotionRequestParam requestParam8;
                                        String fullPageMonitorName;
                                        InflowGuessFeedResponse resp = inflowGuessFeedResponse;
                                        Intrinsics.checkNotNullParameter(resp, "resp");
                                        ProductFeedViewModel productFeedViewModel5 = productFeedViewModel4;
                                        if (!productFeedViewModel5.k) {
                                            C0DOI.LJFF(productFeedViewModel5.l).LIZLLL("api_duration");
                                            AnchorV3Param anchorV3ParamAl1 = productFeedViewModel4.al1();
                                            if (anchorV3ParamAl1 != null && (fullPageMonitorName = anchorV3ParamAl1.getFullPageMonitorName()) != null) {
                                                C0E5M c0e5m = C0E5M.LIZ;
                                                InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(fullPageMonitorName);
                                                if (interfaceC338530D8u != null) {
                                                    interfaceC338530D8u.LIZ("guess_u_like_api_end");
                                                }
                                                InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(fullPageMonitorName);
                                                if (interfaceC338530D8u2 != null) {
                                                    interfaceC338530D8u2.LIZ("guess_u_like_render_start");
                                                }
                                            }
                                        }
                                        ProductFeedViewModel productFeedViewModel6 = productFeedViewModel4;
                                        boolean z3 = true;
                                        if (productFeedViewModel6.f7125m != 1) {
                                            z3 = false;
                                        }
                                        if (z3 && ((value17 = productFeedViewModel6.c.getValue()) == null || (requestParam8 = value17.getRequestParam()) == null || !AnchorV3PromotionRequestParamKt.isAdRequest(requestParam8))) {
                                            List<C0DE8> feedItemAnchors = resp.getFeedItemAnchors();
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(feedItemAnchors, 10));
                                            for (C0DE8 c0de8 : feedItemAnchors) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(c0de8.LJIIIZ());
                                                sb.append('_');
                                                Promotion promotionLJFF = c0de8.LJFF();
                                                if (promotionLJFF != null) {
                                                    id = promotionLJFF.getId();
                                                } else {
                                                    id = null;
                                                }
                                                sb.append(id);
                                                arrayList.add(StringBuilderCache.release(sb));
                                            }
                                            String strLIZIZ = C492101p6.LIZIZ(arrayList);
                                            final ProductFeedViewModel productFeedViewModel7 = productFeedViewModel4;
                                            productFeedViewModel7.getClass();
                                            InnerGuessULikeApi.LIZ.getClass();
                                            InnerGuessULikeApi innerGuessULikeApi2 = C340230DFi.LIZIZ;
                                            if (innerGuessULikeApi2 != null) {
                                                AnchorV3Param value18 = productFeedViewModel7.c.getValue();
                                                String str3 = "";
                                                if (value18 == null || (productId2 = value18.getProductId()) == null) {
                                                    productId2 = "";
                                                }
                                                String strLIZ5 = C08EJ.LIZ();
                                                AnchorV3Param value19 = productFeedViewModel7.c.getValue();
                                                if (value19 != null && (requestParam7 = value19.getRequestParam()) != null) {
                                                    metaParam2 = requestParam7.getMetaParam();
                                                } else {
                                                    metaParam2 = null;
                                                }
                                                String strLJ2 = C0DAK.LJ(metaParam2);
                                                if (strLJ2 != null) {
                                                    str3 = strLJ2;
                                                }
                                                AnchorV3Param value20 = productFeedViewModel7.c.getValue();
                                                if (value20 != null) {
                                                    authorId2 = value20.getAuthorId();
                                                } else {
                                                    authorId2 = null;
                                                }
                                                AnchorV3Param value21 = productFeedViewModel7.c.getValue();
                                                if (value21 != null) {
                                                    authorOpenId2 = value21.getAuthorOpenId();
                                                } else {
                                                    authorOpenId2 = null;
                                                }
                                                AnchorV3Param value22 = productFeedViewModel7.c.getValue();
                                                if (value22 != null && (anchorV3ExtraData2 = value22.getAnchorV3ExtraData()) != null) {
                                                    shopId2 = anchorV3ExtraData2.getShopId();
                                                } else {
                                                    shopId2 = null;
                                                }
                                                AnchorV3Param value23 = productFeedViewModel7.c.getValue();
                                                if (value23 != null) {
                                                    videoId2 = value23.getVideoId();
                                                } else {
                                                    videoId2 = null;
                                                }
                                                AnchorV3Param value24 = productFeedViewModel7.c.getValue();
                                                if (value24 != null && (logExtraData2 = value24.getLogExtraData()) != null) {
                                                    enterFrom2 = logExtraData2.getEnterFrom();
                                                } else {
                                                    enterFrom2 = null;
                                                }
                                                Observable<InflowGuessFeedResponse> observableFetchResourceCard = innerGuessULikeApi2.fetchResourceCard(productId2, 6, 1, "product_flow_page", 0, strLIZ5, "", "from_internal_feed", 7, str3, authorId2, authorOpenId2, shopId2, videoId2, 1, strLIZIZ, enterFrom2, 0, null, null);
                                                if (observableFetchResourceCard != null && (observableSubscribeOn2 = observableFetchResourceCard.subscribeOn(Schedulers.io())) != null && (observableObserveOn2 = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null) {
                                                    observableObserveOn2.subscribe(new Observer<InflowGuessFeedResponse>() { // from class: X.0DBL
                                                        @Override // io.reactivex.Observer
                                                        public final void onComplete() {
                                                        }

                                                        @Override // io.reactivex.Observer
                                                        public final void onError(Throwable error) {
                                                            Intrinsics.checkNotNullParameter(error, "error");
                                                        }

                                                        @Override // io.reactivex.Observer
                                                        public final void onSubscribe(Disposable disposable) {
                                                            Intrinsics.checkNotNullParameter(disposable, "disposable");
                                                        }

                                                        @Override // io.reactivex.Observer
                                                        public final void onNext(InflowGuessFeedResponse inflowGuessFeedResponse2) {
                                                            InflowGuessFeedResponse resp2 = inflowGuessFeedResponse2;
                                                            Intrinsics.checkNotNullParameter(resp2, "resp");
                                                            productFeedViewModel7.il1(resp2);
                                                        }
                                                    });
                                                }
                                            }
                                        }
                                        AnchorV3Param value25 = productFeedViewModel4.c.getValue();
                                        if (value25 != null && (requestParam6 = value25.getRequestParam()) != null && AnchorV3PromotionRequestParamKt.isAdRequest(requestParam6)) {
                                            C0DFD.LIZIZ(resp.getFeedItemAnchors().size());
                                        }
                                        productFeedViewModel4.gl1(resp, z2);
                                    }
                                });
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static PromotionProductStruct vl1(PromotionProductStruct promotionProductStruct, SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse) {
        PromotionProductCouponsStruct coupons;
        C340100DEv marketingInfo;
        PromotionProductCouponsStruct coupons2;
        PromotionProductCouponsStruct coupons3;
        C340100DEv marketingInfo2;
        PromotionProductCouponsStruct coupons4;
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo != null && (coupons3 = privilegeInfo.getCoupons()) != null && coupons3.getMarketingBanner() != null && (marketingInfo2 = saveMoneyCardMarketingInfoResponse.getMarketingInfo()) != null && marketingInfo2.LIZ() != null) {
            PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo2 != null && (coupons4 = privilegeInfo2.getCoupons()) != null) {
                coupons4.setMarketingBanner(saveMoneyCardMarketingInfoResponse.getMarketingInfo().LIZ());
            }
            return promotionProductStruct;
        }
        PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo3 == null || (coupons = privilegeInfo3.getCoupons()) == null || coupons.getMarketingTip() == null || (marketingInfo = saveMoneyCardMarketingInfoResponse.getMarketingInfo()) == null || marketingInfo.LIZIZ() == null) {
            return null;
        }
        PromotionProductPrivilegesStruct privilegeInfo4 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo4 != null && (coupons2 = privilegeInfo4.getCoupons()) != null) {
            coupons2.setMarketingTip(saveMoneyCardMarketingInfoResponse.getMarketingInfo().LIZIZ());
        }
        return promotionProductStruct;
    }

    public final void sl1(String scene, List baseProducts) {
        Observable observableQl1;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(baseProducts, "baseProducts");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!ll1() && !Zk1() && (observableQl1 = ql1(scene, baseProducts)) != null && (observableObserveOn = observableQl1.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS133S1100000_7(this, scene, 14), 66), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(214), 66));
        }
    }

    public final void nl1(InflowGuessFeedResponse inflowGuessFeedResponse, String scene) {
        String productId;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        String requestId;
        C0DHV c0dhvLJIIIIZZ;
        List<C0DE8> feedItemAnchors = inflowGuessFeedResponse.getFeedItemAnchors();
        if (!feedItemAnchors.isEmpty()) {
            for (C0DE8 c0de8 : feedItemAnchors) {
                c0de8.LJIIZILJ = scene;
                c0de8.LJIJ = this;
                GoodPriceCardOrStripType.Companion.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                c0de8.LJIJJLI = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType(), GoodPriceCardOrStripType.FAVOURITE_BAR.getType()}).contains(scene);
                Extra extra = inflowGuessFeedResponse.getExtra();
                if (extra != null) {
                    requestId = extra.getRequestId();
                } else {
                    requestId = null;
                }
                c0de8.LJIJJ = requestId;
                if (C0DFT.LIZ(scene) && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null) {
                    c0dhvLJIIIIZZ.LIZIZ = 1001;
                }
            }
            GoodPriceCardOrStripType.Companion.getClass();
            if (C0DFT.LIZ(scene)) {
                ArrayList arrayList = new ArrayList();
                for (C0DE8 c0de82 : feedItemAnchors) {
                    Promotion promotionLJFF = c0de82.LJFF();
                    if (promotionLJFF == null || (promotionInfo = promotionLJFF.getPromotionInfo()) == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (productId = baseInfo.getProductId()) == null) {
                        productId = "";
                    }
                    if (!((ArrayList) this.f7123X).contains(productId)) {
                        arrayList.add(c0de82);
                        ((ArrayList) this.S).add(c0de82);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.R = arrayList;
                    setState(new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 366));
                    return;
                }
                return;
            }
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{GoodPriceCardOrStripType.MAIN_PRODUCT_BAR.getType(), GoodPriceCardOrStripType.FAVOURITE_BAR.getType()}).contains(scene)) {
                this.T = feedItemAnchors;
                setState(new ALambdaS891S0100000_7(feedItemAnchors, (List<C0D3Q>) 367));
            }
        }
    }

    public final Observable ql1(String str, List list) {
        boolean zContains;
        String enterFrom;
        String strJoinToString$default;
        String videoId;
        boolean zIsAds;
        AnchorV3PromotionRequestParam requestParam;
        AnchorV3PromotionRequestParam requestParam2;
        String authorId;
        AnchorV3PromotionRequestParam requestParam3;
        List<String> goodPriceParam;
        ECLogExtraData logExtraData;
        AnchorV3PromotionRequestParam requestParam4;
        List<String> goodPriceParam2;
        AnchorV3Param value = this.c.getValue();
        boolean zIsStar = false;
        if (value != null && (requestParam4 = value.getRequestParam()) != null && (goodPriceParam2 = requestParam4.getGoodPriceParam()) != null) {
            zContains = goodPriceParam2.contains(str);
        } else {
            zContains = false;
        }
        if (zContains && !list.isEmpty()) {
            AnchorV3Param value2 = this.c.getValue();
            String str2 = "";
            if (value2 == null || (logExtraData = value2.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
                enterFrom = "";
            }
            AnchorV3Param value3 = this.c.getValue();
            if (value3 == null || (requestParam3 = value3.getRequestParam()) == null || (goodPriceParam = requestParam3.getGoodPriceParam()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(goodPriceParam, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                strJoinToString$default = "";
            }
            AnchorV3Param value4 = this.c.getValue();
            if (value4 == null || (videoId = value4.getVideoId()) == null) {
                videoId = "";
            }
            AnchorV3Param value5 = this.c.getValue();
            if (value5 != null && (authorId = value5.getAuthorId()) != null) {
                str2 = authorId;
            }
            if (enterFrom.length() != 0 && strJoinToString$default.length() != 0 && videoId.length() != 0 && str2.length() != 0) {
                GoodPriceApi.LIZ.getClass();
                GoodPriceApi goodPriceApi = C339730DDk.LIZIZ;
                if (goodPriceApi == null) {
                    return null;
                }
                String jSONString = ECHybridGsonUtilKt.toJSONString(list);
                AnchorV3Param value6 = this.c.getValue();
                if (value6 != null && (requestParam2 = value6.getRequestParam()) != null) {
                    zIsAds = requestParam2.isAds();
                } else {
                    zIsAds = false;
                }
                AnchorV3Param value7 = this.c.getValue();
                if (value7 != null && (requestParam = value7.getRequestParam()) != null) {
                    zIsStar = requestParam.isStar();
                }
                Observable<InflowGuessFeedResponse> goodPriceProducts = goodPriceApi.getGoodPriceProducts(jSONString, zIsStar, zIsAds, enterFrom, strJoinToString$default, videoId, str, str2);
                if (goodPriceProducts == null) {
                    return null;
                }
                return goodPriceProducts.subscribeOn(Schedulers.io());
            }
            ECLogService.INSTANCE.tag("req_good_price").i("params is empty");
        }
        return null;
    }

    public final void tl1(C0DE8 c0de8, String scene) {
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        Observable observableQl1;
        Observable<InflowGuessFeedResponse> observableObserveOn;
        Observable<InflowGuessFeedResponse> observableOnErrorReturn;
        Observable observableObserveOn2;
        AnchorV3PromotionRequestParam requestParam;
        Integer goodPriceCardGuessLikeOpt;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Observable observableOnErrorReturn2 = null;
        this.W = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
            List<C0DFC> listDl1 = dl1(CollectionsKt__CollectionsJVMKt.listOf(c0de8));
            AnchorV3Param value = this.c.getValue();
            if ((value == null || (requestParam = value.getRequestParam()) == null || (goodPriceCardGuessLikeOpt = requestParam.getGoodPriceCardGuessLikeOpt()) == null || goodPriceCardGuessLikeOpt.intValue() == 0) && (observableQl1 = ql1(scene, listDl1)) != null) {
                observableOnErrorReturn2 = observableQl1.onErrorReturn(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(215), 18));
            }
            Set<String> set = this.U;
            String productId = baseInfo.getProductId();
            String str = "";
            if (productId == null) {
                productId = "";
            }
            if (!set.contains(productId) && observableOnErrorReturn2 != null) {
                Observable<InflowGuessFeedResponse> observableRl1 = rl1(baseInfo.getProductId());
                if (observableRl1 != null && (observableOnErrorReturn = observableRl1.onErrorReturn(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(218), 18))) != null) {
                    Observable observableZip = Observable.zip(observableOnErrorReturn, observableOnErrorReturn2, new BiFunction() { // from class: X.06t4
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.functions.BiFunction
                        public final Object apply(Object t1, Object t2) {
                            Intrinsics.checkNotNullParameter(t1, "t1");
                            Intrinsics.checkNotNullParameter(t2, "t2");
                            return CollectionsKt__CollectionsKt.mutableListOf(t1, t2);
                        }
                    });
                    if (observableZip != null && (observableObserveOn2 = observableZip.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn2.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS89S1200000_7(baseInfo, this, scene, 4), 66), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(217), 66));
                        return;
                    }
                    return;
                }
                Observable observableObserveOn3 = observableOnErrorReturn2.observeOn(AndroidSchedulers.mainThread());
                if (observableObserveOn3 == null) {
                    return;
                }
                observableObserveOn3.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS133S1100000_7(this, scene, 15), 66), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(216), 66));
                return;
            }
            if (c0de8.LJJIJIIJI) {
                return;
            }
            String productId2 = baseInfo.getProductId();
            if (productId2 != null) {
                str = productId2;
            }
            Observable<InflowGuessFeedResponse> observableRl12 = rl1(str);
            if (observableRl12 == null || (observableObserveOn = observableRl12.observeOn(AndroidSchedulers.mainThread())) == null) {
                return;
            }
            observableObserveOn.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS133S1100000_7(this, str, 16), 66), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(219), 66));
        }
    }

    public final void gl1(InflowGuessFeedResponse resp, boolean z) {
        String imprId;
        boolean z2;
        int iIntValue;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        ProductTopicInfo topicInfo;
        List<TopicItemInfo> topicItemList;
        TopicItemInfo topicItemInfo;
        String id;
        Integer numLIZ;
        AnchorV3PromotionRequestParam requestParam;
        List<String> goodPriceParam;
        int iIntValue2;
        AnchorV3PromotionRequestParam requestParam2;
        Integer goodPriceCardGuessLikeOpt;
        AnchorV3PromotionRequestParam requestParam3;
        List<String> goodPriceParam2;
        String requestId;
        String rawData;
        Integer numLJIIIZ;
        String strLIZIZ;
        C0DIB c0dibLJI;
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.getStatusCode() != 0 || resp.getFeedItemAnchors().isEmpty()) {
            FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
            PromotionLogPbData logPb = resp.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            Integer numValueOf = Integer.valueOf(resp.getStatusCode());
            String statusMsg = resp.getStatusMsg();
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJIIZ("load_product_feed_guessulike_api_fail", this, imprId, numValueOf, statusMsg);
        }
        if (this.f7125m == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C0DE8 c0de8 : resp.getFeedItemAnchors()) {
            Extra extra = resp.getExtra();
            if (extra != null) {
                requestId = extra.getRequestId();
            } else {
                requestId = null;
            }
            c0de8.LJIJJ = requestId;
            c0de8.LJIJ = this;
            GuessULikeAdData guessULikeAdDataLIZ = c0de8.LIZ();
            if (guessULikeAdDataLIZ != null) {
                rawData = guessULikeAdDataLIZ.getRawData();
            } else {
                rawData = null;
            }
            c0de8.LJIILLIIL = C0DA2.LIZ(rawData);
            if (z2 && (numLJIIIZ = c0de8.LJIIIZ()) != null && numLJIIIZ.intValue() == 23) {
                C0DHV c0dhvLJIIIIZZ = c0de8.LJIIIIZZ();
                if (c0dhvLJIIIIZZ != null && c0dhvLJIIIIZZ.LJIIZILJ() == 7) {
                    Lazy<MallDivertShowJudge> lazy = MallDivertShowJudge.LJI;
                    MallDivertShowJudge mallDivertShowJudgeLIZ = C340390DFy.LIZ();
                    C0DHV c0dhvLJIIIIZZ2 = c0de8.LJIIIIZZ();
                    if (c0dhvLJIIIIZZ2 != null && (c0dibLJI = c0dhvLJIIIIZZ2.LJI()) != null) {
                        strLIZIZ = c0dibLJI.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    mallDivertShowJudgeLIZ.LJFF = Intrinsics.areEqual(strLIZIZ, ProfileManager.VERSION);
                    MallDivertShowJudge mallDivertShowJudgeLIZ2 = C340390DFy.LIZ();
                    if (mallDivertShowJudgeLIZ2.LJFF || Intrinsics.areEqual(mallDivertShowJudgeLIZ2.LJ, mallDivertShowJudgeLIZ2.LIZLLL) || System.currentTimeMillis() - mallDivertShowJudgeLIZ2.LIZJ > mallDivertShowJudgeLIZ2.LIZIZ) {
                        arrayList2.add(c0de8);
                    }
                } else {
                    Lazy lazy2 = ResourceCardFreqController.LIZ;
                    if (ResourceCardFreqController.LIZ(c0de8.LJIIIIZZ())) {
                        arrayList2.add(c0de8);
                        C0DHV c0dhvLJIIIIZZ3 = c0de8.LJIIIIZZ();
                        if (c0dhvLJIIIIZZ3 != null && c0dhvLJIIIIZZ3.LJIIZILJ() == 9) {
                            setState(new ALambdaS891S0100000_7(c0de8, 362));
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.f);
                arrayList3.addAll(arrayList2);
                this.f = arrayList3;
            } else {
                Integer numLJIIIZ2 = c0de8.LJIIIZ();
                if (numLJIIIZ2 == null || numLJIIIZ2.intValue() != 5) {
                    Integer numLJIIIZ3 = c0de8.LJIIIZ();
                    if (numLJIIIZ3 != null && numLJIIIZ3.intValue() == 23) {
                        Lazy lazy3 = ResourceCardFreqController.LIZ;
                        if (ResourceCardFreqController.LIZ(c0de8.LJIIIIZZ())) {
                        }
                    }
                    arrayList.add(c0de8);
                }
            }
        }
        AnchorV3Param value = this.c.getValue();
        if (value != null && (requestParam3 = value.getRequestParam()) != null && (goodPriceParam2 = requestParam3.getGoodPriceParam()) != null && goodPriceParam2.contains(GoodPriceCardOrStripType.FAVOURITE_BAR.getType())) {
            String type = GoodPriceCardOrStripType.FAVOURITE_BAR.getType();
            if (!arrayList.isEmpty()) {
                List<C0DFC> listDl1 = dl1(arrayList);
                if (!((ArrayList) listDl1).isEmpty()) {
                    sl1(type, listDl1);
                }
            }
        }
        AnchorV3Param value2 = this.c.getValue();
        if (value2 != null && (requestParam = value2.getRequestParam()) != null && (goodPriceParam = requestParam.getGoodPriceParam()) != null) {
            AnchorV3Param value3 = this.c.getValue();
            if (value3 != null && (requestParam2 = value3.getRequestParam()) != null && (goodPriceCardGuessLikeOpt = requestParam2.getGoodPriceCardGuessLikeOpt()) != null) {
                iIntValue2 = goodPriceCardGuessLikeOpt.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (goodPriceParam.contains(GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType()) && iIntValue2 != 0) {
                String type2 = GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType();
                if (!arrayList.isEmpty()) {
                    List<C0DFC> listDl12 = dl1(arrayList);
                    if (!((ArrayList) listDl12).isEmpty()) {
                        sl1(type2, listDl12);
                    }
                }
            }
        }
        setState(new ALambdaS18S0310000_7(resp, (InflowGuessFeedResponse) arrayList, (List<C0DE8>) arrayList2, (List<C0DE8>) z, true));
        C338300D7x page = resp.getPage();
        if (page != null && (numLIZ = page.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        this.E = iIntValue;
        this.C.LIZIZ(resp.getFeedItemAnchors());
        List<C0DE8> productList = resp.getFeedItemAnchors();
        Intrinsics.checkNotNullParameter(productList, "productList");
        Iterator<T> it = productList.iterator();
        while (it.hasNext()) {
            Promotion promotionLJFF = ((C0DE8) it.next()).LJFF();
            if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (topicInfo = extraInfo.getTopicInfo()) != null && (topicItemList = topicInfo.getTopicItemList()) != null && (topicItemInfo = (TopicItemInfo) CollectionsKt___CollectionsKt.firstOrNull((List) topicItemList)) != null && (id = topicItemInfo.getId()) != null) {
                ArrayList<String> arrayList4 = C0DC7.LIZ;
                if ((!arrayList4.isEmpty()) && arrayList4.size() >= 100) {
                    arrayList4.remove(0);
                }
                arrayList4.add(id);
            }
        }
        this.f7125m++;
        C08EJ.LIZ.clear();
        this.F = false;
    }

    public final String Yk1(C0DE8 c0de8, String filePath, String imageUrl) {
        String videoId;
        String authorId;
        String productId;
        String enterFrom;
        String videoId2;
        String productId2;
        String str;
        String enterFrom2;
        ECLogExtraData logExtraData;
        String enterFrom3;
        ECLogExtraData logExtraData2;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        AnchorV3PromotionRequestParam requestParam;
        Promotion promotionLJFF2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Uri uri = Uri.parse("aweme://search/photo");
        Intrinsics.checkNotNull(uri);
        Uri uriLIZJ = C5804027z.LIZJ(uri, "enter_method", "inflow_find_similar");
        AnchorV3Param value = this.c.getValue();
        String str2 = null;
        if (value != null) {
            videoId = value.getVideoId();
        } else {
            videoId = null;
        }
        Uri uriLIZJ2 = C5804027z.LIZJ(uriLIZJ, "group_id", videoId);
        AnchorV3Param value2 = this.c.getValue();
        if (value2 != null) {
            authorId = value2.getAuthorId();
        } else {
            authorId = null;
        }
        Uri uriLIZJ3 = C5804027z.LIZJ(uriLIZJ2, "author_id", authorId);
        if (c0de8 != null && (promotionLJFF2 = c0de8.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
            productId = baseInfo2.getProductId();
        } else {
            productId = null;
        }
        Uri uriLIZJ4 = C5804027z.LIZJ(uriLIZJ3, "product_id", productId);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("photo_search_previous_page", "product_flow_page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_flow_page_");
        AnchorV3Param value3 = this.c.getValue();
        String str3 = "";
        if (value3 == null || (requestParam = value3.getRequestParam()) == null || (enterFrom = requestParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        sb.append(enterFrom);
        jsonObject.addProperty("enter_from_second", StringBuilderCache.release(sb));
        Uri uriLIZJ5 = C5804027z.LIZJ(C5804027z.LIZJ(C5804027z.LIZJ(C5804027z.LIZJ(C5804027z.LIZJ(C5804027z.LIZJ(uriLIZJ4, "search_scan_params", jsonObject.toString()), "enter_from", "search_order_center_product_flow_page"), "search_channel", "ecom_search_similar_product"), "file_path", filePath), "search_image_url", imageUrl), "search_type", "search_order_center_product_flow_page");
        JsonObject jsonObject2 = new JsonObject();
        AnchorV3Param value4 = this.c.getValue();
        if (value4 == null || (videoId2 = value4.getVideoId()) == null) {
            videoId2 = "";
        }
        jsonObject2.addProperty("group_id", videoId2);
        if (c0de8 == null || (promotionLJFF = c0de8.LJFF()) == null || (promotionInfo = promotionLJFF.getPromotionInfo()) == null || (baseInfo = promotionInfo.getBaseInfo()) == null || (productId2 = baseInfo.getProductId()) == null) {
            productId2 = "";
        }
        jsonObject2.addProperty("product_id", productId2);
        if (c0de8 == null || (str = c0de8.LJIJJ) == null) {
            str = "";
        }
        jsonObject2.addProperty("request_id", str);
        AnchorV3Param anchorV3ParamAl1 = al1();
        if (anchorV3ParamAl1 == null || (logExtraData2 = anchorV3ParamAl1.getLogExtraData()) == null || (enterFrom2 = logExtraData2.getEnterFrom()) == null) {
            enterFrom2 = "";
        }
        jsonObject2.addProperty("chnid", enterFrom2);
        Uri uriLIZJ6 = C5804027z.LIZJ(uriLIZJ5, "search_passthrough_params", jsonObject2.toString());
        if (c0de8 != null) {
            str2 = c0de8.LJIJJ;
        }
        Uri uriLIZJ7 = C5804027z.LIZJ(uriLIZJ6, "request_id", str2);
        AnchorV3Param anchorV3ParamAl12 = al1();
        if (anchorV3ParamAl12 != null && (logExtraData = anchorV3ParamAl12.getLogExtraData()) != null && (enterFrom3 = logExtraData.getEnterFrom()) != null) {
            str3 = enterFrom3;
        }
        String string = C5804027z.LIZJ(uriLIZJ7, "chnid", str3).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void jl1(InflowGuessFeedResponse resp, int i, String productId, int i2) {
        C0DHV c0dhvLJIIIIZZ;
        C0DK2 c0dk2LJIILJJIL;
        ArrayList<SearchItem> arrayListLIZJ;
        C0DHV c0dhvLJIIIIZZ2;
        C0DK2 c0dk2LJIILJJIL2;
        ArrayList<SearchItem> arrayListLIZJ2;
        String requestId;
        String imprId;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(productId, "productId");
        C0DE8 c0de8 = (C0DE8) CollectionsKt___CollectionsKt.firstOrNull((List) resp.getFeedItemAnchors());
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dk2LJIILJJIL = c0dhvLJIIIIZZ.LJIILJJIL()) != null && (arrayListLIZJ = c0dk2LJIILJJIL.LIZJ()) != null && arrayListLIZJ.size() >= 3) {
            for (C0DE8 c0de82 : resp.getFeedItemAnchors()) {
                Extra extra = resp.getExtra();
                if (extra != null) {
                    requestId = extra.getRequestId();
                } else {
                    requestId = null;
                }
                c0de82.LJIJJ = requestId;
                c0de82.LJIJ = this;
                C0DHV c0dhvLJIIIIZZ3 = c0de82.LJIIIIZZ();
                if (c0dhvLJIIIIZZ3 != null) {
                    c0dhvLJIIIIZZ3.LJIJJ(i);
                }
                c0de82.LJJI = productId;
                PromotionLogPbData logPb = resp.getLogPb();
                if (logPb == null || (imprId = logPb.getImprId()) == null) {
                    imprId = "";
                }
                c0de82.LJJII = imprId;
                String strValueOf = String.valueOf(i2);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c0de82.LJJIFFI = strValueOf;
            }
            C0DE8 c0de83 = (C0DE8) CollectionsKt___CollectionsKt.firstOrNull((List) resp.getFeedItemAnchors());
            this.N = c0de83;
            if (c0de83 != null && (c0dhvLJIIIIZZ2 = c0de83.LJIIIIZZ()) != null && (c0dk2LJIILJJIL2 = c0dhvLJIIIIZZ2.LJIILJJIL()) != null && (arrayListLIZJ2 = c0dk2LJIILJJIL2.LIZJ()) != null) {
                Iterator<SearchItem> it = arrayListLIZJ2.iterator();
                while (it.hasNext()) {
                    SearchItem next = it.next();
                    ((ArrayList) this.Q).add(String.valueOf(next.getProductId()));
                    ((ArrayList) this.P).add(String.valueOf(next.getQueryId()));
                }
            }
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) resp.getFeedItemAnchors());
            if (objFirstOrNull != null) {
                ((ArrayList) this.f7122O).add(objFirstOrNull);
            }
            setState(new ALambdaS891S0100000_7(resp, 364));
        }
    }
}
