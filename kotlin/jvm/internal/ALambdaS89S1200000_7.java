package kotlin.jvm.internal;

import X.C02B3;
import X.C0DA5;
import X.C0DD4;
import X.C0DD5;
import X.C0DD9;
import X.C0DE8;
import X.C1742606lJ;
import X.C328100Cmr;
import X.C335500Cyn;
import X.C339620DCz;
import X.C349790Dgk;
import X.C349820Dgn;
import X.C349910Dgw;
import X.C349920Dgx;
import X.InterfaceC335600Cyx;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.CartCountChangeEvent;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEventFromSku;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadDataManager;
import com.bytedance.android.shopping.anchorv4.perf.preload.PreloadMultiDataDTO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IECMallService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.repository.AnchorV3Repository;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductState;
import com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAptChain;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.android.shopping.sku.outer.business.cart.core.SkuOuterAddToCartHelper;
import com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse;
import com.bytedance.android.shopping.utils.AnchorV4ToastUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS89S1200000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(TextView textView, String str, C0DD4 c0dd4, int i) {
        super(1);
        this.$t = i;
        this.l1 = textView;
        this.s0 = str;
        this.l2 = c0dd4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(TextView textView, String str, C0DD5 c0dd5, int i) {
        super(1);
        this.$t = i;
        this.l1 = textView;
        this.s0 = str;
        this.l2 = c0dd5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S1200000_7(PdpPreloadDataManager pdpPreloadDataManager, PdpPreloadDataManager pdpPreloadDataManager2, String str, List<? extends InterfaceC335600Cyx> list) {
        super(1);
        this.$t = list;
        this.l2 = pdpPreloadDataManager;
        this.s0 = pdpPreloadDataManager2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(SkuOuterAddToCartHelper skuOuterAddToCartHelper, String str, C349790Dgk c349790Dgk, int i) {
        super(1);
        this.$t = i;
        this.l2 = skuOuterAddToCartHelper;
        this.s0 = str;
        this.l1 = c349790Dgk;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        PdpPreloadDataManager pdpPreloadDataManager = (PdpPreloadDataManager) aLambdaS89S1200000_7.l2;
        Set<C02B3> set = pdpPreloadDataManager.LIZIZ;
        List<InterfaceC335600Cyx> list = (List) aLambdaS89S1200000_7.l1;
        String str = aLambdaS89S1200000_7.s0;
        synchronized (set) {
            for (InterfaceC335600Cyx interfaceC335600Cyx : list) {
                pdpPreloadDataManager.LIZIZ.remove(new C02B3(interfaceC335600Cyx.LIZ(), interfaceC335600Cyx.getProductId(), str));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        List<C335500Cyn> data = ((PreloadMultiDataDTO) obj).getData();
        if (data != null) {
            PdpPreloadDataManager pdpPreloadDataManager = (PdpPreloadDataManager) aLambdaS89S1200000_7.l2;
            String str = aLambdaS89S1200000_7.s0;
            for (C335500Cyn c335500Cyn : data) {
                pdpPreloadDataManager.LIZLLL(str, c335500Cyn.LIZIZ(), c335500Cyn.LIZJ(), c335500Cyn.LIZ());
            }
        }
        PdpPreloadDataManager pdpPreloadDataManager2 = (PdpPreloadDataManager) aLambdaS89S1200000_7.l2;
        Set<C02B3> set = pdpPreloadDataManager2.LIZIZ;
        List<InterfaceC335600Cyx> list = (List) aLambdaS89S1200000_7.l1;
        String str2 = aLambdaS89S1200000_7.s0;
        synchronized (set) {
            for (InterfaceC335600Cyx interfaceC335600Cyx : list) {
                pdpPreloadDataManager2.LIZIZ.remove(new C02B3(interfaceC335600Cyx.LIZ(), interfaceC335600Cyx.getProductId(), str2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        AnchorV4VM anchorV4VM = (AnchorV4VM) aLambdaS89S1200000_7.l1;
        Context context = (Context) aLambdaS89S1200000_7.l2;
        String str = aLambdaS89S1200000_7.s0;
        try {
            if (anchorV4VM.sl1().LIZ) {
                if (!((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                    AnchorV4ToastUtil.LIZ.getClass();
                    AnchorV4ToastUtil.LIZIZ(context, str);
                }
            } else if (C328100Cmr.LIZIZ.LIZ) {
                AnchorV4ToastUtil.LIZ.getClass();
                AnchorV4ToastUtil.LIZIZ(context, str);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.AnchorV4ToastUtil$showCartEntranceVideo$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        ClipboardManager clipboardManager;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) aLambdaS89S1200000_7.l1;
        String str = aLambdaS89S1200000_7.s0;
        C0DD4 c0dd4 = (C0DD4) aLambdaS89S1200000_7.l2;
        try {
            Object systemService = textView.getContext().getSystemService("clipboard");
            if (systemService instanceof ClipboardManager) {
                clipboardManager = (ClipboardManager) systemService;
            } else {
                clipboardManager = null;
            }
            ClipData clipDataNewPlainText = ClipData.newPlainText("copyText", str);
            if (clipboardManager != null) {
                ClipboardEntry.Companion companion = ClipboardEntry.Companion;
                Intrinsics.checkNotNull(clipDataNewPlainText);
                companion.setPrimaryClip(clipboardManager, clipDataNewPlainText, TokenCert.Companion.with("bpea-ec_inflow_product_title_long_press_copy"));
            }
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1742606lJ.LIZIZ(context, R.string.__res_0x7f1127e2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0dd4);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.pop3.InflowFullTitleSearchPopupView$initView$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS89S1200000_7 r5, java.lang.Object r6) {
        /*
            java.util.List r6 = (java.util.List) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r0 = 0
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r6, r0)
            com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse r4 = (com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse) r4
            r0 = 1
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r6, r0)
            com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse r3 = (com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse) r3
            java.lang.Object r0 = r5.l1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct) r0
            java.lang.String r2 = r0.getProductId()
            java.lang.Object r1 = r5.l2
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r1 = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel) r1
            if (r4 == 0) goto L2a
            if (r2 == 0) goto L2a
            X.0DFh r0 = new X.0DFh
            r0.<init>(r1, r4, r2)
            r1.W = r0
        L2a:
            if (r3 == 0) goto L5c
            java.util.List r0 = r3.getFeedItemAnchors()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r5.l2
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel) r0
            java.util.Set<java.lang.String> r1 = r0.U
            java.lang.Object r0 = r5.l1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct) r0
            java.lang.String r0 = r0.getProductId()
            if (r0 != 0) goto L4a
            java.lang.String r0 = ""
        L4a:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L5c
            java.lang.Object r1 = r5.l2
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r1 = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel) r1
            java.lang.String r0 = r5.s0
            r1.nl1(r3, r0)
        L59:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5c:
            java.lang.Object r0 = r5.l2
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel) r0
            X.0DFh r0 = r0.W
            if (r0 == 0) goto L67
            r0.run()
        L67:
            java.lang.Object r1 = r5.l2
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r1 = (com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel) r1
            r0 = 0
            r1.W = r0
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS89S1200000_7.invoke$4(kotlin.jvm.internal.ALambdaS89S1200000_7, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        ClipboardManager clipboardManager;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) aLambdaS89S1200000_7.l1;
        String str = aLambdaS89S1200000_7.s0;
        C0DD5 c0dd5 = (C0DD5) aLambdaS89S1200000_7.l2;
        try {
            Object systemService = textView.getContext().getSystemService("clipboard");
            if (systemService instanceof ClipboardManager) {
                clipboardManager = (ClipboardManager) systemService;
            } else {
                clipboardManager = null;
            }
            ClipData clipDataNewPlainText = ClipData.newPlainText("copyText", str);
            if (clipboardManager != null) {
                ClipboardEntry.Companion companion = ClipboardEntry.Companion;
                Intrinsics.checkNotNull(clipDataNewPlainText);
                companion.setPrimaryClip(clipboardManager, clipDataNewPlainText, TokenCert.Companion.with("bpea-ec_inflow_product_title_long_press_copy"));
            }
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1742606lJ.LIZIZ(context, R.string.__res_0x7f1127e2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0dd5);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.pop3.InflowTitleSearchPopupView$initView$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        SameProductState it = (SameProductState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isMainProductLoading()) {
            ((SameProductViewModel) aLambdaS89S1200000_7.l2).setState(AFLambdaS359S0000000_7.get$arr$(263));
            Observable observableObserveOn = AnchorV3Repository.LJJI(AnchorV3Repository.a, (AnchorV3PromotionRequestParam) aLambdaS89S1200000_7.l1, aLambdaS89S1200000_7.s0).observeOn(AndroidSchedulers.mainThread());
            final SameProductViewModel sameProductViewModel = (SameProductViewModel) aLambdaS89S1200000_7.l2;
            final String str = aLambdaS89S1200000_7.s0;
            observableObserveOn.subscribe(new Observer<PromotionPackResponse>() { // from class: com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel$loadMainProductCard$1$2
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
                    sameProductViewModel.setState(AFLambdaS359S0000000_7.get$arr$(264));
                    sameProductViewModel.o = true;
                    ECExceptionMonitor.ensureNotReachHere(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(PromotionPackResponse promotionPackResponse) {
                    String promotionId;
                    PromotionPackResponse resp = promotionPackResponse;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    String str2 = str;
                    Object obj2 = null;
                    if (resp.isValid()) {
                        List<PromotionProductStruct> promotions = resp.getPromotions();
                        Intrinsics.checkNotNull(promotions);
                        Iterator<T> it2 = promotions.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            PromotionProductBaseStruct baseInfo = ((PromotionProductStruct) next).getBaseInfo();
                            if (baseInfo != null) {
                                promotionId = baseInfo.getPromotionId();
                            } else {
                                promotionId = null;
                            }
                            if (Intrinsics.areEqual(promotionId, str2)) {
                                obj2 = next;
                                break;
                            }
                        }
                        PromotionProductStruct promotionProductStruct = (PromotionProductStruct) obj2;
                        if (promotionProductStruct == null) {
                            List<PromotionProductStruct> promotions2 = resp.getPromotions();
                            Intrinsics.checkNotNull(promotions2);
                            promotionProductStruct = promotions2.get(0);
                            if (promotionProductStruct == null) {
                                return;
                            }
                        }
                        sameProductViewModel.c = resp.getInnerFlowPageStyle();
                        SameProductViewModel sameProductViewModel2 = sameProductViewModel;
                        sameProductViewModel2.getClass();
                        sameProductViewModel2.d = promotionProductStruct;
                        if (sameProductViewModel2.e.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            PromotionProductStruct promotionProductStruct2 = sameProductViewModel2.d;
                            if (promotionProductStruct2 != null) {
                                arrayList.add(promotionProductStruct2);
                            }
                            sameProductViewModel2.e = arrayList;
                        }
                        sameProductViewModel2.setState(new ALambdaS891S0100000_7(sameProductViewModel2, 455));
                        sameProductViewModel.setState(AFLambdaS359S0000000_7.get$arr$(265));
                        sameProductViewModel.o = false;
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        String str;
        String str2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((LinearLayout) aLambdaS89S1200000_7.l1).getContext();
        C0DD9 c0dd9 = (C0DD9) aLambdaS89S1200000_7.l2;
        String str3 = aLambdaS89S1200000_7.s0;
        c0dd9.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = c0dd9.LJIL;
        feedProductEventTracker.getClass();
        String strLJFF = FeedProductEventTracker.LJFF(c0de8, "c12364.d801587");
        PageFinder pageFinderVia = PageFinder.via(c0dd9.LJIJI);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        C0DE8 c0de82 = c0dd9.LJIL;
        String str4 = null;
        if (c0de82 != null) {
            str = c0de82.LJIJJ;
        } else {
            str = null;
        }
        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(FeedProductEventTracker.LJI(c0de82, str)));
        String strLIZ = C0DA5.LIZ(str3, btmSDK.createJumpSourceBtmToken(strLJFF, pageFinderVia, bcmParams));
        if (strLIZ != null) {
            try {
                if (strLIZ.length() != 0 && (str2 = c0dd9.LJJI) != null && str2.length() != 0) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    builderBuildUpon.appendQueryParameter("search_image_url", c0dd9.LJJI);
                    strLIZ = builderBuildUpon.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.pop3.inf40", "fil1sc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        eCRouterService.openSchema(context, strLIZ);
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de83 = ((C0DD9) aLambdaS89S1200000_7.l2).LJIL;
        String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
        String type = LocationType.INFLOW_MAIN_CARD_IMAGE.getType();
        C0DD9 c0dd92 = (C0DD9) aLambdaS89S1200000_7.l2;
        String str5 = c0dd92.LJJ;
        C0DE8 c0de84 = c0dd92.LJIL;
        if (c0de84 != null) {
            str4 = c0de84.LJIJJ;
        }
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJJ("inflow_low_price_entrance_click", c0de83, jSONString, type, "c12364.d801587", str5, str4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0DD9) aLambdaS89S1200000_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        String str;
        String firstUrl;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        ECUrlModel eCUrlModel;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((LinearLayout) aLambdaS89S1200000_7.l1).getContext();
        C0DD5 c0dd5 = (C0DD5) aLambdaS89S1200000_7.l2;
        String str2 = aLambdaS89S1200000_7.s0;
        c0dd5.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = c0dd5.LJIJJLI;
        feedProductEventTracker.getClass();
        String strLJFF = FeedProductEventTracker.LJFF(c0de8, "c12364.d636043");
        PageFinder pageFinderVia = PageFinder.via(c0dd5.LJIJI);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        C0DE8 c0de82 = c0dd5.LJIJJLI;
        String str3 = null;
        if (c0de82 != null) {
            str = c0de82.LJIJJ;
        } else {
            str = null;
        }
        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(FeedProductEventTracker.LJI(c0de82, str)));
        String strLIZ = C0DA5.LIZ(str2, btmSDK.createJumpSourceBtmToken(strLJFF, pageFinderVia, bcmParams));
        C0DE8 c0de83 = c0dd5.LJIJJLI;
        if (c0de83 != null && (promotionLJFF = c0de83.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
            firstUrl = eCUrlModel.getFirstUrl();
        } else {
            firstUrl = null;
        }
        if (strLIZ != null) {
            try {
                if (strLIZ.length() != 0 && firstUrl != null && firstUrl.length() != 0) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    builderBuildUpon.appendQueryParameter("search_image_url", firstUrl);
                    strLIZ = builderBuildUpon.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.w.pop3.inf49", "fil1sc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        eCRouterService.openSchema(context, strLIZ);
        FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
        C0DE8 c0de84 = ((C0DD5) aLambdaS89S1200000_7.l2).LJIJJLI;
        String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
        String type = LocationType.INFLOW_MAIN_CARD_TITLE.getType();
        C0DD5 c0dd52 = (C0DD5) aLambdaS89S1200000_7.l2;
        String str4 = c0dd52.LJIL;
        C0DE8 c0de85 = c0dd52.LJIJJLI;
        if (c0de85 != null) {
            str3 = c0de85.LJIJJ;
        }
        feedProductEventTracker2.getClass();
        FeedProductEventTracker.LJJ("inflow_low_price_entrance_click", c0de84, jSONString, type, "c12364.d636043", str4, str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0DD5) aLambdaS89S1200000_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) {
        C0DE8 c0de8LIZIZ;
        C0DE8 c0de8LIZIZ2;
        String str;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        ECUrlModel eCUrlModel;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        Context context = ((LinearLayout) aLambdaS89S1200000_7.l1).getContext();
        C0DD4 c0dd4 = (C0DD4) aLambdaS89S1200000_7.l2;
        String str2 = aLambdaS89S1200000_7.s0;
        c0dd4.getClass();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
        C339620DCz c339620DCz = c0dd4.LJIJJLI;
        String firstUrl = null;
        if (c339620DCz != null) {
            c0de8LIZIZ = c339620DCz.LIZIZ();
        } else {
            c0de8LIZIZ = null;
        }
        inflowFullProductTracker.getClass();
        String strLIZJ = InflowFullProductTracker.LIZJ(c0de8LIZIZ, "c12364.d636043");
        PageFinder pageFinderVia = PageFinder.via(c0dd4.LJIJI);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        C339620DCz c339620DCz2 = c0dd4.LJIJJLI;
        if (c339620DCz2 != null) {
            c0de8LIZIZ2 = c339620DCz2.LIZIZ();
        } else {
            c0de8LIZIZ2 = null;
        }
        C339620DCz c339620DCz3 = c0dd4.LJIJJLI;
        if (c339620DCz3 != null) {
            str = c339620DCz3.LIZIZ().LJIJJ;
        } else {
            str = null;
        }
        bcmParams.put("video_guide_search", ECHybridGsonUtilKt.toJSONString(InflowFullProductTracker.LJFF(c0de8LIZIZ2, str)));
        String strLIZ = C0DA5.LIZ(str2, btmSDK.createJumpSourceBtmToken(strLIZJ, pageFinderVia, bcmParams));
        C339620DCz c339620DCz4 = c0dd4.LJIJJLI;
        if (c339620DCz4 != null && (promotionLJFF = c339620DCz4.LIZIZ().LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null) {
            firstUrl = eCUrlModel.getFirstUrl();
        }
        if (strLIZ != null) {
            try {
                if (strLIZ.length() != 0 && firstUrl != null && firstUrl.length() != 0) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    builderBuildUpon.appendQueryParameter("search_image_url", firstUrl);
                    strLIZ = builderBuildUpon.toString();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.pop3.inf64", "fil1sc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        eCRouterService.openSchema(context, strLIZ);
        C339620DCz c339620DCz5 = ((C0DD4) aLambdaS89S1200000_7.l2).LJIJJLI;
        if (c339620DCz5 != null) {
            C0DE8 c0de8LIZIZ3 = c339620DCz5.LIZIZ();
            LinearLayout linearLayout = (LinearLayout) aLambdaS89S1200000_7.l1;
            C0DD4 c0dd42 = (C0DD4) aLambdaS89S1200000_7.l2;
            InflowFullProductTracker inflowFullProductTracker2 = InflowFullProductTracker.LIZ;
            Context context2 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            InflowFullProductTracker.LJIIJ(inflowFullProductTracker2, context2, c0dd42.LJIJJLI, "inflow_low_price_entrance_click", ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList()), LocationType.INFLOW_MAIN_CARD_TITLE.getType(), "c12364.d636043", c0dd42.LJIL, c0de8LIZIZ3.LJIJJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C0DD4) aLambdaS89S1200000_7.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS89S1200000_7 aLambdaS89S1200000_7, Object obj) throws JSONException {
        Object obj2;
        Map map;
        String str;
        SkuYataAptChain skuYataAptChain;
        C349920Dgx c349920Dgx;
        C349910Dgw c349910Dgw;
        boolean z;
        Object obj3;
        Map map2;
        String str2;
        IECMallService eCMallService;
        View inflowCartView;
        View view;
        SkuOuterAddToCartResponse skuOuterAddToCartResponse = (SkuOuterAddToCartResponse) obj;
        String str3 = "";
        if (skuOuterAddToCartResponse.getStatusCode() == 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> mapLJI = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI();
            if (mapLJI != null) {
                linkedHashMap.putAll(mapLJI);
            }
            linkedHashMap.put("add_cart_opt_live", ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZ.getAddCartOptLive());
            Function0<Unit> function0 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LJI;
            if (function0 != null) {
                function0.invoke();
            }
            EventBus eventBus = EventBus.getDefault();
            int count = skuOuterAddToCartResponse.getCount();
            String strLJIIIZ = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL.LJIIIZ();
            Integer numValueOf = Integer.valueOf(((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJ());
            String strLIZJ = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            eventBus.post(new AddShopCartSuccessEvent(count, strLJIIIZ, numValueOf, strLIZJ, skuOuterAddToCartResponse.getCartNumWithBusinessLine(), ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZ(), ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL.LIZJ(), null, linkedHashMap, null, null, Boolean.valueOf(((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZ.isSchemaOpen()), null, Integer.valueOf(((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJFF), skuOuterAddToCartResponse.getAddCartNextSchema(), false, skuOuterAddToCartResponse.getCartId()));
            EventBus.getDefault().post(new CartCountChangeEvent(skuOuterAddToCartResponse.getCount()));
            EventBus.getDefault().post(new FeedAddShopCartSuccessEvent(skuOuterAddToCartResponse.getCount(), true));
            EventBus.getDefault().post(new FeedAddShopCartSuccessEventFromSku(skuOuterAddToCartResponse.getCount(), ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL.LJIIIZ(), true, ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL()));
            SkuOuterAddToCartHelper skuOuterAddToCartHelper = (SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2;
            skuOuterAddToCartHelper.LIZIZ(Integer.valueOf(((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJ()), aLambdaS89S1200000_7.s0, skuOuterAddToCartHelper.LIZJ.LIZJ(), skuOuterAddToCartResponse.getCartId());
            Function1<SkuCartResult, Unit> function1 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LJ;
            if (function1 != null) {
                function1.invoke(new SkuCartResult("", "", skuOuterAddToCartResponse.getCount(), 0L, "", ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL.LIZLLL(), ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZLLL.LJ(), ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI()));
            }
            SkuOuterAddToCartHelper skuOuterAddToCartHelper2 = (SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2;
            if ((!skuOuterAddToCartHelper2.LIZJ.LIZ.isFromVideoFeed() || skuOuterAddToCartHelper2.LIZJ.LIZ.getAddToastType() != 0) && !skuOuterAddToCartHelper2.LIZJ.LIZ.isFromMallFeed()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                SkuOuterAddToCartHelper skuOuterAddToCartHelper3 = (SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2;
                if (skuOuterAddToCartHelper3.LIZJ.LJ() == 302) {
                    SkuCommonToast.LIZJ("添加成功，在购物车等你");
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null && (eCMallService = iEShoppingService.getECMallService()) != null && (inflowCartView = eCMallService.getInflowCartView()) != null && (view = skuOuterAddToCartHelper3.LIZLLL) != null) {
                        SkuRunCatchExtKt.LIZ(null, "SkuOuterAddToCartHelper", new ALambdaS532S0200000_7(view, inflowCartView, 197));
                    }
                }
            } else {
                int addToastType = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LIZ.getAddToastType();
                if (addToastType != 0) {
                    if (addToastType == 1) {
                        SkuCommonToast.LIZJ("添加成功，上滑后可查看购物车");
                    }
                } else {
                    SkuCommonToast.LIZJ("添加成功，在购物车等你");
                }
            }
            if (((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI() != null && (!r3.isEmpty())) {
                Map<String, Object> mapLJI2 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI();
                if (mapLJI2 != null) {
                    obj3 = mapLJI2.get("buy_to_add");
                } else {
                    obj3 = null;
                }
                if ((obj3 instanceof Map) && (map2 = (Map) obj3) != null && (!map2.isEmpty())) {
                    Object obj4 = map2.get("success_toast");
                    if (obj4 instanceof String) {
                        str2 = (String) obj4;
                    } else {
                        str2 = null;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        SkuCommonToast.LIZJ(str2);
                    }
                }
            }
        } else {
            String statusMsg = skuOuterAddToCartResponse.getStatusMsg();
            if (statusMsg != null && !StringsKt__StringsKt.isBlank(statusMsg)) {
                SkuCommonToast.LIZJ(skuOuterAddToCartResponse.getStatusMsg());
            } else {
                SkuCommonToast.LIZJ("添加失败，请稍后重试");
            }
            if (((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI() != null && (!r3.isEmpty())) {
                Map<String, Object> mapLJI3 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZJ.LJI();
                if (mapLJI3 != null) {
                    obj2 = mapLJI3.get("buy_to_add");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof Map) && (map = (Map) obj2) != null && (!map.isEmpty())) {
                    Object obj5 = map.get("fail_toast");
                    if (obj5 instanceof String) {
                        str = (String) obj5;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        SkuCommonToast.LIZJ(str);
                    }
                }
            }
        }
        ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LJFF.LIZLLL(skuOuterAddToCartResponse, null);
        if (skuOuterAddToCartResponse.getStatusCode() != 0 && (c349920Dgx = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZ) != null && (c349910Dgw = c349920Dgx.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.ADD_CART_API_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(skuOuterAddToCartResponse.getStatusCode());
            sb.append("   msg:");
            sb.append(skuOuterAddToCartResponse.getStatusMsg());
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", String.valueOf(skuOuterAddToCartResponse.getStatusCode()));
            String statusMsg2 = skuOuterAddToCartResponse.getStatusMsg();
            if (statusMsg2 != null) {
                str3 = statusMsg2;
            }
            jSONObject.put("error_msg", str3);
            jSONObject.put("is_new_api", 0);
            jSONObject.put("log_id", skuOuterAddToCartResponse.getLogId());
            c349910Dgw.LIZ(skuErrorMonitorType, strRelease, jSONObject);
        }
        C349920Dgx c349920Dgx2 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZ;
        if (c349920Dgx2 != null && c349920Dgx2.LJFF != null) {
            SkuYataAddCartChain.LIZJ(skuOuterAddToCartResponse, null);
        }
        C349920Dgx c349920Dgx3 = ((SkuOuterAddToCartHelper) aLambdaS89S1200000_7.l2).LIZ;
        if (c349920Dgx3 != null && (skuYataAptChain = c349920Dgx3.LJI) != null) {
            C349790Dgk c349790Dgk = (C349790Dgk) aLambdaS89S1200000_7.l1;
            Intrinsics.checkNotNull(skuOuterAddToCartResponse);
            skuYataAptChain.LIZJ(c349790Dgk, skuOuterAddToCartResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a8  */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Dgm, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS89S1200000_7 r37, java.lang.Object r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS89S1200000_7.invoke$9(kotlin.jvm.internal.ALambdaS89S1200000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S1200000_7(PdpPreloadDataManager pdpPreloadDataManager, PdpPreloadDataManager pdpPreloadDataManager2, List<? extends InterfaceC335600Cyx> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = pdpPreloadDataManager;
        this.l1 = pdpPreloadDataManager2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(SameProductViewModel sameProductViewModel, AnchorV3PromotionRequestParam anchorV3PromotionRequestParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = sameProductViewModel;
        this.l1 = anchorV3PromotionRequestParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(PromotionProductBaseStruct promotionProductBaseStruct, ProductFeedViewModel productFeedViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionProductBaseStruct;
        this.l2 = productFeedViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(LinearLayout linearLayout, C0DD9 c0dd9, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = linearLayout;
        this.l2 = c0dd9;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(AnchorV4VM anchorV4VM, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorV4VM;
        this.l2 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(LinearLayout linearLayout, C0DD5 c0dd5, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = linearLayout;
        this.l2 = c0dd5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(LinearLayout linearLayout, C0DD4 c0dd4, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = linearLayout;
        this.l2 = c0dd4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S1200000_7(SkuOuterAddToCartHelper skuOuterAddToCartHelper, String str, C349820Dgn c349820Dgn, int i) {
        super(1);
        this.$t = i;
        this.l2 = skuOuterAddToCartHelper;
        this.s0 = str;
        this.l1 = c349820Dgn;
    }
}
