package kotlin.jvm.internal;

import X.C0DE8;
import X.C334020CwP;
import X.C338450D8m;
import X.C341890DLs;
import X.C341900DLt;
import X.C363700E7p;
import X.InterfaceC325800Cj9;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInstallmentItemResponse;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.ECCheckPayNotificationVO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.repository.AnchorV3Repository;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.ui.ec.widget.tools.UnitExtensionKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.model.Stroke;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.feed.TagUiParams;
import com.vivo.push.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS133S1100000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(C334020CwP c334020CwP, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c334020CwP;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(SkuViewModel skuViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = skuViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(AnchorV4Fragment anchorV4Fragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorV4Fragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(BaseProductDetailPage baseProductDetailPage, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseProductDetailPage;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(ItemMediaLayer itemMediaLayer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = itemMediaLayer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(ProductFeedViewModel productFeedViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = productFeedViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(String str, SkuViewModel skuViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = skuViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(String str, BaseLinkedFootHelper baseLinkedFootHelper, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = baseLinkedFootHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = num;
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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        IEShoppingService iEShoppingService = (IEShoppingService) obj;
        if (iEShoppingService != null) {
            iEShoppingService.showSearchSimilarAuthorizationDialog((Context) aLambdaS133S1100000_7.l1, aLambdaS133S1100000_7.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        PromotionPackResponse it = (PromotionPackResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = (AnchorV3PromotionRequestParam) aLambdaS133S1100000_7.l1;
        String str = aLambdaS133S1100000_7.s0;
        anchorV3Repository.getClass();
        AnchorV3Repository.LJJ(anchorV3PromotionRequestParam, str, it);
        C338450D8m.LIZ(it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        PromotionPackResponse it = (PromotionPackResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnchorV3Repository anchorV3Repository = AnchorV3Repository.a;
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = (AnchorV3PromotionRequestParam) aLambdaS133S1100000_7.l1;
        String str = aLambdaS133S1100000_7.s0;
        anchorV3Repository.getClass();
        AnchorV3Repository.LJJ(anchorV3PromotionRequestParam, str, it);
        C338450D8m.LIZ(it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        InflowGuessFeedResponse inflowGuessFeedResponse = (InflowGuessFeedResponse) obj;
        ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aLambdaS133S1100000_7.l1;
        Intrinsics.checkNotNull(inflowGuessFeedResponse);
        productFeedViewModel.nl1(inflowGuessFeedResponse, aLambdaS133S1100000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        InflowGuessFeedResponse inflowGuessFeedResponse = (InflowGuessFeedResponse) obj;
        ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aLambdaS133S1100000_7.l1;
        Intrinsics.checkNotNull(inflowGuessFeedResponse);
        productFeedViewModel.nl1(inflowGuessFeedResponse, aLambdaS133S1100000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        DownLinkDataResponse it = (DownLinkDataResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(aLambdaS133S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(BuildConfig.VERSION_CODE));
        ((BaseLinkedFootHelper) aLambdaS133S1100000_7.l1).LIZIZ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) throws JSONException {
        JSONObject updateMarketAddress = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(updateMarketAddress, "$this$updateMarketAddress");
        updateMarketAddress.put("receive_address_id", aLambdaS133S1100000_7.s0);
        updateMarketAddress.put("address_type", ((Integer) aLambdaS133S1100000_7.l1).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C334020CwP) aLambdaS133S1100000_7.l1).c.put(aLambdaS133S1100000_7.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        InflowGuessFeedResponse inflowGuessFeedResponse = (InflowGuessFeedResponse) obj;
        ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aLambdaS133S1100000_7.l1;
        Intrinsics.checkNotNull(inflowGuessFeedResponse);
        int iFl1 = ((ProductFeedViewModel) aLambdaS133S1100000_7.l1).fl1(aLambdaS133S1100000_7.s0);
        String str = aLambdaS133S1100000_7.s0;
        productFeedViewModel.jl1(inflowGuessFeedResponse, iFl1, str, ((ProductFeedViewModel) aLambdaS133S1100000_7.l1).bl1(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        SkuInstallmentItemResponse skuInstallmentItemResponse = (SkuInstallmentItemResponse) obj;
        if (skuInstallmentItemResponse.getStatusCode() == 0) {
            SkuInstallmentItemInfo installmentInfo = skuInstallmentItemResponse.getInstallmentInfo();
            if (installmentInfo != null) {
                SkuViewModel skuViewModel = (SkuViewModel) aLambdaS133S1100000_7.l1;
                String str = aLambdaS133S1100000_7.s0;
                Map<String, SkuInstallmentItemInfo> map = skuViewModel.V.get();
                if (map != null) {
                    map.put(str, installmentInfo);
                }
            }
            ((SkuViewModel) aLambdaS133S1100000_7.l1).T.setValue(skuInstallmentItemResponse.getInstallmentInfo());
        } else {
            SkuViewModel skuViewModel2 = (SkuViewModel) aLambdaS133S1100000_7.l1;
            skuViewModel2.fl1(skuViewModel2.rl1(R.string.__res_0x7f11832f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        int dp;
        Stroke stroke = (Stroke) obj;
        Intrinsics.checkNotNullParameter(stroke, "$this$stroke");
        Float strokeWidth = ((TagUiParams) aLambdaS133S1100000_7.l1).getStrokeWidth();
        if (strokeWidth != null) {
            dp = DimensUtilKt.getDp(strokeWidth);
        } else {
            dp = 0;
        }
        stroke.setWidth(dp);
        stroke.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(aLambdaS133S1100000_7.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnchorV4Activity) aLambdaS133S1100000_7.l1).a4().LJIIL().LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comment_preload_data", aLambdaS133S1100000_7.s0)), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnchorV4Fragment) aLambdaS133S1100000_7.l1).getConfigPageAdapterComponent().LJIIL().LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comment_preload_data", aLambdaS133S1100000_7.s0)), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        AnchorV4Adapter anchorV4AdapterLJIIL;
        AnchorV4State it = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = ((BaseProductDetailPage) aLambdaS133S1100000_7.l1).r.LIZIZ();
        if (interfaceC325800Cj9LIZIZ != null && (anchorV4AdapterLJIIL = interfaceC325800Cj9LIZIZ.LJIIL()) != null) {
            anchorV4AdapterLJIIL.LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comment_preload_data", aLambdaS133S1100000_7.s0)), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        DraweeController controller = (DraweeController) obj;
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (PdpMessageOpt.LIZIZ()) {
            PdpMessageOpt.LIZ(controller, ((ItemMediaLayer) aLambdaS133S1100000_7.l1).a.getAnchorV4VM().c);
        } else {
            OptCardUtil.INSTANCE.changeFrescoExecutor(aLambdaS133S1100000_7.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager.stopMetricDurationMonitor(aLambdaS133S1100000_7.s0, MetricNames.API_DURATION);
        SkuViewModel skuViewModel = (SkuViewModel) aLambdaS133S1100000_7.l1;
        skuViewModel.fl1(skuViewModel.rl1(R.string.__res_0x7f1182ca));
        try {
            commerceMonitorManager.reportAndRemoveDurationMonitor(aLambdaS133S1100000_7.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.SkuViewModel$applyCouponAuto$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZIZ("ec_sku", "/aweme/v2/shop/coupon/apply/auto/").LJIIIIZZ(-1, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, UnitExtensionKt.dp2px(16), UnitExtensionKt.dp2px(16), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(((C341890DLs) aLambdaS133S1100000_7.l1).getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                C341890DLs c341890DLs = (C341890DLs) aLambdaS133S1100000_7.l1;
                c341890DLs.s = bitmapDrawable;
                ECToast eCToast = ECToast.INSTANCE;
                Context context = c341890DLs.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECToast.LIZIZ(eCToast, context, aLambdaS133S1100000_7.s0, bitmapDrawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowBenefitBannerView$showToast$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            ECToast eCToast2 = ECToast.INSTANCE;
            Context context2 = ((C341890DLs) aLambdaS133S1100000_7.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECToast.LIZIZ(eCToast2, context2, aLambdaS133S1100000_7.s0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, UnitExtensionKt.dp2px(16), UnitExtensionKt.dp2px(16), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(((C341900DLt) aLambdaS133S1100000_7.l1).getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                ECToast eCToast = ECToast.INSTANCE;
                Context context = ((C341900DLt) aLambdaS133S1100000_7.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ECToast.LIZIZ(eCToast, context, aLambdaS133S1100000_7.s0, bitmapDrawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowRedPacketView$showToast$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        } else {
            ECToast eCToast2 = ECToast.INSTANCE;
            Context context2 = ((C341900DLt) aLambdaS133S1100000_7.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECToast.LIZIZ(eCToast2, context2, aLambdaS133S1100000_7.s0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        ECCheckPayNotificationVO eCCheckPayNotificationVOConvertCheckPayNotification;
        ECCheckPayNotificationVO eCCheckPayNotificationVO;
        long nextReleaseTime;
        String msgTemplate;
        SkuCheckPayNotificationResponse response = (SkuCheckPayNotificationResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getStatusCode() == 0 && (eCCheckPayNotificationVOConvertCheckPayNotification = ECCheckPayNotificationVO.Companion.convertCheckPayNotification(response.getNotification())) != null) {
            SkuViewModel skuViewModel = (SkuViewModel) aLambdaS133S1100000_7.l1;
            String strRl1 = aLambdaS133S1100000_7.s0;
            skuViewModel.A4 = eCCheckPayNotificationVOConvertCheckPayNotification.getNextTick();
            if (eCCheckPayNotificationVOConvertCheckPayNotification.getHasStock() > 0) {
                ECCheckPayNotificationVO eCCheckPayNotificationVO2 = skuViewModel.D4;
                if (eCCheckPayNotificationVO2 != null && eCCheckPayNotificationVO2.getHasStock() <= 0) {
                    skuViewModel.ol1();
                }
                skuViewModel.cl1(false);
            } else if (eCCheckPayNotificationVOConvertCheckPayNotification.isSoldOut()) {
                ECCheckPayNotificationVO eCCheckPayNotificationVO3 = skuViewModel.D4;
                long countDownMinute = 0;
                if ((eCCheckPayNotificationVO3 != null && eCCheckPayNotificationVO3.getLeftNextReleaseTime() > 0) || ((eCCheckPayNotificationVO = skuViewModel.D4) != null && eCCheckPayNotificationVO.getCountDownMinute() > 0)) {
                    ECCheckPayNotificationVO eCCheckPayNotificationVO4 = skuViewModel.D4;
                    if (eCCheckPayNotificationVO4 != null) {
                        nextReleaseTime = eCCheckPayNotificationVO4.getNextReleaseTime();
                    } else {
                        nextReleaseTime = 0;
                    }
                    eCCheckPayNotificationVOConvertCheckPayNotification.setNextReleaseTime(nextReleaseTime);
                    ECCheckPayNotificationVO eCCheckPayNotificationVO5 = skuViewModel.D4;
                    if (eCCheckPayNotificationVO5 != null) {
                        countDownMinute = eCCheckPayNotificationVO5.getCountDownMinute();
                    }
                    eCCheckPayNotificationVOConvertCheckPayNotification.setCountDownMinute(countDownMinute);
                    ECCheckPayNotificationVO eCCheckPayNotificationVO6 = skuViewModel.D4;
                    if (eCCheckPayNotificationVO6 != null) {
                        msgTemplate = eCCheckPayNotificationVO6.getMsgTemplate();
                    } else {
                        msgTemplate = null;
                    }
                    eCCheckPayNotificationVOConvertCheckPayNotification.setMsgTemplate(msgTemplate);
                    skuViewModel.D4 = null;
                    skuViewModel.B4 = skuViewModel.A4 - 2;
                } else {
                    skuViewModel.ol1();
                    if (strRl1 == null) {
                        strRl1 = skuViewModel.rl1(R.string.__res_0x7f1182cf);
                    }
                    skuViewModel.fl1(strRl1);
                    skuViewModel.cl1(false);
                }
            } else {
                String str = skuViewModel.A;
                if (str == null) {
                    str = "";
                }
                skuViewModel.C4 = str;
                skuViewModel.D4 = eCCheckPayNotificationVOConvertCheckPayNotification;
            }
            skuViewModel.E4.setValue(eCCheckPayNotificationVOConvertCheckPayNotification);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$18(kotlin.jvm.internal.ALambdaS133S1100000_7 r7, java.lang.Object r8) {
        /*
            X.0E7p r8 = (X.C363700E7p) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            if (r0 == 0) goto L10
            r0.invoke(r8)
        L10:
            java.lang.String r4 = r7.s0
            java.lang.String r0 = "bizCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.hashCode()
            r3 = 1
            r2 = 0
            switch(r0) {
                case -1922265581: goto L3f;
                case -896206182: goto L4f;
                case -418876333: goto L61;
                case -266295981: goto L73;
                case 334272938: goto L85;
                case 985486746: goto L97;
                case 1239574425: goto La9;
                case 2036191737: goto Lbb;
                default: goto L20;
            }
        L20:
            com.bytedance.android.ec.sdk.helper.ECLocalError r2 = com.bytedance.android.ec.sdk.helper.ECLocalError.INSTANCE
            java.lang.String r3 = "Yata"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "必须配置YataSetting开关"
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5 = 0
            r7 = 12
            r6 = r5
            r8 = r5
            com.bytedance.android.ec.sdk.helper.ECLocalError.i$default(r2, r3, r4, r5, r6, r7, r8)
        L3c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            java.lang.String r1 = "yata_collects"
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto L20
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r3, r2)
            goto L3c
        L4f:
            java.lang.String r0 = "yata_buynow"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "buynow"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r2)
            goto L3c
        L61:
            java.lang.String r0 = "yata_skubuy"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "skubuy"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r3)
            goto L3c
        L73:
            java.lang.String r0 = "yata_sku"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "sku"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r3)
            goto L3c
        L85:
            java.lang.String r0 = "yata_cart"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "cart"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r3, r2)
            goto L3c
        L97:
            java.lang.String r0 = "yata_continue_pay"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "continue_pay"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r2)
            goto L3c
        La9:
            java.lang.String r0 = "yata_order_search_result"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "search_result"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r3)
            goto L3c
        Lbb:
            java.lang.String r0 = "yata_order_list"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L20
            java.lang.String r1 = "order_list"
            java.util.Map r0 = com.bytedance.android.ec.core.abtest.ECSettingKeys.getEC_YATA_SWITCH_CONFIG()
            X.C363670E7m.LIZ(r1, r8, r0, r2, r3)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS133S1100000_7.invoke$18(kotlin.jvm.internal.ALambdaS133S1100000_7, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS133S1100000_7 aLambdaS133S1100000_7, Object obj) {
        String productId;
        Object next;
        PromotionProductStruct promotionInfo;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        String productId2;
        PromotionProductStruct promotionInfo2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionProductStruct;
        PromotionProductPrivilegesStruct privilegeInfo2;
        PromotionProductActivitiesStruct activities2;
        PromotionDepositPresaleActivity depositPresaleActivity2;
        int sales;
        PromotionProductBaseStruct baseInfo2;
        ProductFeedState state = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        PromotionProductStruct promotionProductStruct2 = ((ProductFeedContentFragment) aLambdaS133S1100000_7.l1).xV().j;
        if (promotionProductStruct2 != null && (baseInfo2 = promotionProductStruct2.getBaseInfo()) != null) {
            productId = baseInfo2.getProductId();
        } else {
            productId = null;
        }
        int sales2 = 0;
        if (Intrinsics.areEqual(productId, aLambdaS133S1100000_7.s0) && (promotionProductStruct = ((ProductFeedContentFragment) aLambdaS133S1100000_7.l1).xV().j) != null && (privilegeInfo2 = promotionProductStruct.getPrivilegeInfo()) != null && (activities2 = privilegeInfo2.getActivities()) != null && (depositPresaleActivity2 = activities2.getDepositPresaleActivity()) != null) {
            ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aLambdaS133S1100000_7.l1;
            ActivityVO activityVO = state.getActivityVO();
            if (activityVO != null) {
                sales = activityVO.getSales() + 1;
            } else {
                sales = 0;
            }
            depositPresaleActivity2.setAppointCount(sales);
            depositPresaleActivity2.setAppointStatus(2);
            ActivityVO activityVO2 = state.getActivityVO();
            if (activityVO2 != null) {
                activityVO2.setSales(depositPresaleActivity2.getAppointCount());
            }
            ActivityVO activityVO3 = state.getActivityVO();
            if (activityVO3 != null) {
                activityVO3.setAppoint(true);
            }
            ProductFeedAdapter productFeedAdapter = productFeedContentFragment.f7116m;
            if (productFeedAdapter != null) {
                productFeedAdapter.notifyItemChanged(0, state.getActivityVO());
            }
        }
        List<C0DE8> guessULikeList = state.getGuessULikeList();
        String str = aLambdaS133S1100000_7.s0;
        Iterator<T> it = guessULikeList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Promotion promotionLJFF = ((C0DE8) next).LJFF();
                if (promotionLJFF != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo2.getBaseInfo()) != null) {
                    productId2 = baseInfo.getProductId();
                } else {
                    productId2 = null;
                }
                if (Intrinsics.areEqual(productId2, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0DE8 c0de8 = (C0DE8) next;
        if (c0de8 == null) {
            return null;
        }
        ProductFeedContentFragment productFeedContentFragment2 = (ProductFeedContentFragment) aLambdaS133S1100000_7.l1;
        Promotion promotionLJFF2 = c0de8.LJFF();
        if (promotionLJFF2 == null || (promotionInfo = promotionLJFF2.getPromotionInfo()) == null || (privilegeInfo = promotionInfo.getPrivilegeInfo()) == null || (activities = privilegeInfo.getActivities()) == null || (depositPresaleActivity = activities.getDepositPresaleActivity()) == null) {
            return null;
        }
        ActivityVO activityVO4 = state.getActivityVO();
        if (activityVO4 != null) {
            sales2 = activityVO4.getSales() + 1;
        }
        depositPresaleActivity.setAppointCount(sales2);
        depositPresaleActivity.setAppointStatus(2);
        ActivityVO activityVO5 = state.getActivityVO();
        if (activityVO5 != null) {
            activityVO5.setSales(depositPresaleActivity.getAppointCount());
        }
        ActivityVO activityVO6 = state.getActivityVO();
        if (activityVO6 != null) {
            activityVO6.setAppoint(true);
        }
        ProductFeedAdapter productFeedAdapter2 = productFeedContentFragment2.f7116m;
        if (productFeedAdapter2 == null) {
            return null;
        }
        productFeedAdapter2.notifyItemChanged(state.getGuessULikeList().indexOf(c0de8) + 2, state.getActivityVO());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(C341890DLs c341890DLs, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c341890DLs;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(TagUiParams tagUiParams, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = tagUiParams;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS133S1100000_7(Function1 function1, Function1<? super C363700E7p, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(C341900DLt c341900DLt, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c341900DLt;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorV3PromotionRequestParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(ProductFeedContentFragment productFeedContentFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = productFeedContentFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS133S1100000_7(AnchorV4Activity anchorV4Activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorV4Activity;
        this.s0 = str;
    }
}
