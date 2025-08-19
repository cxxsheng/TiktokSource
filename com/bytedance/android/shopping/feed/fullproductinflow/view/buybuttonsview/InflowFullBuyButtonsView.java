package com.bytedance.android.shopping.feed.fullproductinflow.view.buybuttonsview;

import X.C0DCA;
import X.C0DD0;
import X.C0DE8;
import X.C0DRN;
import X.C0XNL;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C336930D2q;
import X.C337470D4s;
import X.C337700D5p;
import X.C338880DAd;
import X.C338910DAg;
import X.C338960DAl;
import X.C338980DAn;
import X.C338990DAo;
import X.C339380DCb;
import X.C339410DCe;
import X.C339620DCz;
import X.C357840Dtj;
import Y.ACallableS0S1310000_7;
import Y.AConsumerS95S0100000_7;
import Y.AObjectS68S0200000_7;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.FeedAddShopCartSuccessEventFromSku;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ButtonType;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ClickProductPosition;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InflowFullBuyButtonsView extends LinearLayout {
    public static final /* synthetic */ int i = 0;
    public C339620DCz a;
    public List<C339410DCe> b;
    public final Lazy c;
    public int d;
    public final Lazy e;
    public int f;
    public final Lazy g;
    public TextView h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final C339380DCb getAddCartListener() {
        return (C339380DCb) this.c.getValue();
    }

    private final int getMaxShowWidth() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int getMaxShowWidthV2() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final void LIZLLL(String str) {
        View view;
        View viewLIZIZ;
        ProductCardViewModel productCardViewModel;
        ProductCardViewModel productCardViewModel2;
        C339620DCz c339620DCz = this.a;
        String str2 = null;
        if (c339620DCz != null && (productCardViewModel2 = c339620DCz.LJIJI) != null) {
            view = productCardViewModel2.LJIIJJI;
        } else {
            view = null;
        }
        if (str == null) {
            if (c339620DCz != null && (productCardViewModel = c339620DCz.LJIJI) != null) {
                str = productCardViewModel.LJIIL;
                str2 = str;
            }
        } else {
            str2 = str;
        }
        if (view != null && str2 != null && (viewLIZIZ = C336930D2q.LIZIZ()) != null) {
            C0DRN.LIZ(view, viewLIZIZ, str2, view.getWidth(), AFLambdaS303S0000000_7.get$arr$(376));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCartSuccess(FeedAddShopCartSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowFullBuyButtonsView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product count = ");
        sb.append(event.getCount());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        EventBusWrapper.post(new C337700D5p(event.getCount()));
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.buy10.inf107", "com_bytedance_android_shopping_feed_fullproductinflow_view_buybuttonsview_InflowFullBuyButtonsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCartSuccessFromSku(FeedAddShopCartSuccessEventFromSku event) {
        String string;
        C0DD0 c0dd0LIZJ;
        Long lLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowFullBuyButtonsView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product count = ");
        sb.append(event.getCount());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        EventBusWrapper.post(new C337700D5p(event.getCount()));
        C339620DCz c339620DCz = this.a;
        if (c339620DCz == null || (c0dd0LIZJ = c339620DCz.LIZJ()) == null || (lLIZJ = c0dd0LIZJ.LIZJ()) == null || (string = lLIZJ.toString()) == null) {
            string = "";
        }
        if (Intrinsics.areEqual(event.getPromotionId(), string)) {
            LIZLLL(event.getSkuImage());
        }
    }

    public final void LIZIZ(ECDraweeView eCDraweeView) {
        ProductCardViewModel productCardViewModel;
        Fragment fragment;
        C0DE8 c0de8LIZIZ;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        int i2;
        Fragment fragment2;
        String str;
        String logExtra;
        JSONObject jsonObject;
        ProductCardViewModel productCardViewModel2;
        C339620DCz c339620DCz = this.a;
        if (c339620DCz != null && (productCardViewModel = c339620DCz.LJIJI) != null && (fragment = productCardViewModel.LJIIIZ) != null && (promotionLJFF = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            C339620DCz c339620DCz2 = this.a;
            if (c339620DCz2 != null) {
                i2 = c339620DCz2.LIZIZ().LJIL;
            } else {
                i2 = 0;
            }
            BtmModel btmModel = new BtmModel();
            C339620DCz c339620DCz3 = this.a;
            String strOptString = null;
            if (c339620DCz3 != null && (productCardViewModel2 = c339620DCz3.LJIJI) != null) {
                fragment2 = productCardViewModel2.LJIIJ;
            } else {
                fragment2 = null;
            }
            PageFinder pageFinderVia = PageFinder.via(fragment2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBtm(C338910DAg.LIZ(Integer.valueOf(i2), "c998135.d46439"));
            BcmParams bcmParams = new BcmParams();
            if (c0de8LIZIZ.LJIJJLI) {
                str = "product";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            bcmParams.put("bst_group_type", str);
            PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
            if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
                strOptString = jsonObject.optString("standard_chain_param");
            }
            C338990DAo.LIZ(bcmParams, strOptString);
            btmModel.setBcm(bcmParams);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C338880DAd.LIZ(context, this.a, eCDraweeView, fragment, btmModel, getAddCartListener());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFullBuyButtonsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 566));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 101));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(context, this, 102));
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [X.0DCu] */
    public final void LIZJ(View view, final boolean z) {
        ProductCardViewModel productCardViewModel;
        Fragment fragment;
        final C0DE8 c0de8LIZIZ;
        Promotion promotionLJFF;
        final PromotionProductStruct promotionInfo;
        int i2;
        Fragment fragment2;
        String str;
        String strOptString;
        ProductCardViewModel productCardViewModel2;
        String logExtra;
        JSONObject jsonObject;
        ProductCardViewModel productCardViewModel3;
        C339620DCz c339620DCz = this.a;
        if (c339620DCz != null && (productCardViewModel = c339620DCz.LJIJI) != null && (fragment = productCardViewModel.LJIIIZ) != null && (promotionLJFF = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
            C339620DCz c339620DCz2 = this.a;
            if (c339620DCz2 != null) {
                i2 = c339620DCz2.LIZIZ().LJIL;
            } else {
                i2 = 0;
            }
            Fragment fragment3 = null;
            final BtmItemBuilder btmItemBuilder = new BtmItemBuilder(C338910DAg.LIZ(Integer.valueOf(i2), "c998135.d178620"), null);
            C339620DCz c339620DCz3 = this.a;
            if (c339620DCz3 != null && (productCardViewModel3 = c339620DCz3.LJIJI) != null) {
                fragment2 = productCardViewModel3.LJIIJ;
            } else {
                fragment2 = null;
            }
            btmItemBuilder.withPageFinder(PageFinder.via(fragment2));
            String strLIZ = C338910DAg.LIZ(Integer.valueOf(i2), "c998135.d178620");
            BtmModel btmModel = new BtmModel();
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBtm(strLIZ);
            BcmParams bcmParams = new BcmParams();
            if (c0de8LIZIZ.LJIJJLI) {
                str = "product";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            bcmParams.put("bst_group_type", str);
            PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
            if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
                strOptString = jsonObject.optString("standard_chain_param");
            } else {
                strOptString = null;
            }
            C338990DAo.LIZ(bcmParams, strOptString);
            btmModel.setBcm(bcmParams);
            final BtmModel btmModel2 = new BtmModel();
            btmModel2.setBtm(C338910DAg.LIZ(Integer.valueOf(i2), "c998135.d178620"));
            C339620DCz c339620DCz4 = this.a;
            if (c339620DCz4 != null && (productCardViewModel2 = c339620DCz4.LJIJI) != null) {
                fragment3 = productCardViewModel2.LJIIJ;
            }
            PageFinder pageFinderVia2 = PageFinder.via(fragment3);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            btmModel2.setPageFinder(pageFinderVia2);
            C338880DAd.LIZIZ(view, fragment.getActivity(), this.a, new ILogClickBuyButtonCallback() { // from class: X.0DCu
                @Override // com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback
                public final void logWhenClickBuyButton(String enterPageType, boolean z2, Map<String, String> map) {
                    C0DE8 c0de8LIZIZ2;
                    Promotion promotionLJFF2;
                    PromotionProductStruct promotionInfo2;
                    Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
                    InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C339620DCz c339620DCz5 = this.a.a;
                    ClickProductPosition clickProductPosition = ClickProductPosition.CLICK_AREA_BUTTON;
                    InflowFullProductTracker.LJII(inflowFullProductTracker, context, c339620DCz5, clickProductPosition.getPosition());
                    if (C0DCA.LJIJJ()) {
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        InflowFullProductTracker.LJIIIIZZ(inflowFullProductTracker, context2, this.a.a, clickProductPosition.getPosition(), String.valueOf(c0de8LIZIZ.LJIL), enterPageType, null, btmModel2, 3718);
                    } else {
                        Context context3 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        InflowFullProductTracker.LJIIIIZZ(inflowFullProductTracker, context3, this.a.a, clickProductPosition.getPosition(), String.valueOf(c0de8LIZIZ.LJIL), enterPageType, btmItemBuilder.obtainEventBtmParams(), null, 3846);
                    }
                    if (C339470DCk.LIZIZ(promotionInfo)) {
                        Context context4 = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C339620DCz c339620DCz6 = this.a.a;
                        boolean z3 = z;
                        String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
                        if (c339620DCz6 != null && (promotionLJFF2 = (c0de8LIZIZ2 = c339620DCz6.LIZIZ()).LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null) {
                            if (!C0DCA.LJIJJ()) {
                                Single.fromCallable(new ACallableS0S1310000_7(c339620DCz6, promotionInfo2, c0de8LIZIZ2, z3, strObtainEventBtmParams, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                            } else {
                                Activity activityFindActivity = ECUIExtensionsKt.findActivity(context4);
                                if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                                    C339580DCv c339580DCv = new C339580DCv();
                                    c339580DCv.a = C339470DCk.LIZIZ(promotionInfo2) ? 1 : 0;
                                    c339580DCv.b = C339470DCk.LIZ(promotionInfo2);
                                    c339580DCv.c = z3 ? 1 : 0;
                                    if (c0de8LIZIZ2.LJIJJLI) {
                                        c339580DCv.d = "guess_you_like_product";
                                    }
                                    c339580DCv.appendParam("btm_id", strObtainEventBtmParams);
                                    c339580DCv.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz6, InflowFullProductTracker.LIZLLL()));
                                    c339580DCv.appendParam(InflowFullProductTracker.LIZ(c339620DCz6.LIZIZ()));
                                    EventPostUtils.LIZ(c339580DCv, InflowFullProductTracker.LIZIZ.get(activityFindActivity), false, null);
                                } else {
                                    Single.fromCallable(new ACallableS0S1310000_7(c339620DCz6, promotionInfo2, c0de8LIZIZ2, z3, strObtainEventBtmParams, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                                }
                            }
                        }
                    }
                    EventBusWrapper.post(new C331890Csy());
                }
            }, new ALambdaS480S0200000_7(this, c0de8LIZIZ, 94), btmItemBuilder, btmModel, z);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.util.AttributeSet, java.lang.Long, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    public final void LIZ(C339620DCz innerFlowProduct, int i2) {
        List<C339410DCe> listLIZ;
        int size;
        boolean z;
        int iIntValue;
        int iIntValue2;
        int maxShowWidth;
        int dp;
        Object objCreateFailure;
        int iLIZIZ;
        Integer numLIZIZ;
        Integer numLIZJ;
        int maxShowWidth2;
        int dp2;
        LifecycleOwner lifecycleOwner;
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(innerFlowProduct, "innerFlowProduct");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowFullBuyButtonsView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abilityContainerViewWidth = ");
        sb.append(i2);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        this.a = innerFlowProduct;
        C338960DAl c338960DAlLIZ = innerFlowProduct.LIZ();
        ControllerListener controllerListener = 0;
        if (c338960DAlLIZ != null) {
            listLIZ = c338960DAlLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        this.b = listLIZ;
        this.d = i2;
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (productCardViewModel = innerFlowProduct.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LJII.getValue()) != null) {
            liveData.observe(lifecycleOwner, new AObjectS68S0200000_7(innerFlowProduct, this, 3));
        }
        List<C339410DCe> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        List<C339410DCe> list2 = this.b;
        if (list2 != null) {
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C339410DCe c339410DCe = (C339410DCe) obj;
                Integer numLIZIZ2 = c339410DCe.LIZIZ();
                int type = ButtonType.ADD_CART.getType();
                boolean z2 = true;
                if (numLIZIZ2 != null && numLIZIZ2.intValue() == type) {
                    if (i3 != size - 1) {
                        z2 = false;
                    }
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ECDraweeView eCDraweeView = new ECDraweeView(context2, controllerListener, 0);
                    ECUrlModel eCUrlModelLIZJ = c339410DCe.LIZJ();
                    if (eCUrlModelLIZJ != null) {
                        maxShowWidth2 = eCDraweeView.getDp(Integer.valueOf(eCUrlModelLIZJ.getWidth()));
                    } else {
                        maxShowWidth2 = 0;
                    }
                    if (z2 && getMaxShowWidth() < maxShowWidth2) {
                        maxShowWidth2 = getMaxShowWidth();
                    }
                    this.f += maxShowWidth2;
                    eCDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                    ECUrlModel eCUrlModelLIZJ2 = c339410DCe.LIZJ();
                    if (eCUrlModelLIZJ2 != null) {
                        dp2 = eCDraweeView.getDp(Integer.valueOf(eCUrlModelLIZJ2.getHeight()));
                    } else {
                        dp2 = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new FrameLayout.LayoutParams(maxShowWidth2, dp2));
                    ImageHelper.LIZIZ(eCDraweeView, c339410DCe.LIZJ(), new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), controllerListener, controllerListener, controllerListener, controllerListener);
                    C321390Cc2.LIZIZ(eCDraweeView, controllerListener, controllerListener, new ALambdaS230S0300000_7(c339410DCe, this, eCDraweeView, 15));
                    addView(eCDraweeView);
                } else {
                    if (i3 == size - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C338980DAn c338980DAnLJ = c339410DCe.LJ();
                    String strLIZ = controllerListener;
                    if (c338980DAnLJ != null) {
                        strLIZ = c338980DAnLJ.LIZ();
                    }
                    C338980DAn c338980DAnLJ2 = c339410DCe.LJ();
                    if (c338980DAnLJ2 != null && (numLIZJ = c338980DAnLJ2.LIZJ()) != null) {
                        iIntValue = numLIZJ.intValue();
                    } else {
                        iIntValue = LivePhotoEditExperiments.DEFAULT;
                    }
                    C338980DAn c338980DAnLJ3 = c339410DCe.LJ();
                    if (c338980DAnLJ3 != null && (numLIZIZ = c338980DAnLJ3.LIZIZ()) != null) {
                        iIntValue2 = numLIZIZ.intValue();
                    } else {
                        iIntValue2 = 14;
                    }
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    if (C0DCA.LJIILL()) {
                        ECUrlModel eCUrlModelLIZJ3 = c339410DCe.LIZJ();
                        if (eCUrlModelLIZJ3 != null) {
                            maxShowWidth = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZJ3.getWidth()));
                        } else {
                            maxShowWidth = 0;
                        }
                        int maxShowWidthV2 = getMaxShowWidthV2() - this.f;
                        if (maxShowWidthV2 > 0) {
                            maxShowWidth = maxShowWidthV2;
                        }
                        if (!z && size > 1) {
                            maxShowWidth /= size;
                        }
                    } else {
                        ECUrlModel eCUrlModelLIZJ4 = c339410DCe.LIZJ();
                        if (eCUrlModelLIZJ4 != null) {
                            maxShowWidth = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZJ4.getWidth()));
                        } else {
                            maxShowWidth = 0;
                        }
                        if (z && getMaxShowWidth() < maxShowWidth) {
                            maxShowWidth = getMaxShowWidth();
                        }
                    }
                    this.f += maxShowWidth;
                    Context context3 = frameLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    ECDraweeView eCDraweeView2 = new ECDraweeView(context3, null, 0);
                    eCDraweeView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                    ECUrlModel eCUrlModelLIZJ5 = c339410DCe.LIZJ();
                    if (eCUrlModelLIZJ5 != null) {
                        dp = eCDraweeView2.getDp(Integer.valueOf(eCUrlModelLIZJ5.getHeight()));
                    } else {
                        dp = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, new FrameLayout.LayoutParams(maxShowWidth, dp));
                    ImageHelper.LIZIZ(eCDraweeView2, c339410DCe.LIZJ(), new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
                    frameLayout.addView(eCDraweeView2);
                    TextView textView = new TextView(frameLayout.getContext());
                    textView.setIncludeFontPadding(false);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    if (strLIZ != null) {
                        try {
                            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.v.buy10.inf107", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Integer num = (Integer) objCreateFailure;
                        if (num != null) {
                            textView.setTextColor(num.intValue());
                        }
                    }
                    textView.setTextSize(1, iIntValue2);
                    textView.setMaxLines(1);
                    C337470D4s.LJFF(textView, textView.getPaint(), iIntValue);
                    String strLIZLLL = c339410DCe.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    textView.setText(strLIZLLL);
                    Integer numLIZIZ3 = c339410DCe.LIZIZ();
                    int type2 = ButtonType.TIMING_APPOINT.getType();
                    if (numLIZIZ3 != null && numLIZIZ3.intValue() == type2) {
                        this.h = textView;
                    }
                    frameLayout.addView(textView);
                    setGravity(16);
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = maxShowWidth;
                        ECUrlModel eCUrlModelLIZJ6 = c339410DCe.LIZJ();
                        if (eCUrlModelLIZJ6 != null) {
                            iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(eCUrlModelLIZJ6.getHeight()));
                        } else {
                            iLIZIZ = 0;
                        }
                        layoutParams2.height = iLIZIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    }
                    controllerListener = 0;
                    C321390Cc2.LIZIZ(frameLayout, null, null, new ALambdaS230S0300000_7(c339410DCe, this, frameLayout, 16));
                    addView(frameLayout);
                }
                i3 = i4;
                controllerListener = controllerListener;
            }
        }
        setGravity(16);
    }
}
