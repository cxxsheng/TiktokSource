package kotlin.jvm.internal;

import X.C048S;
import X.C0OP7;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.network.response.ECApplyCouponResponse;
import com.bytedance.android.livesdk.livecommerce.promotioncard.dynamic.dynamicslotcarry.view.SearchCarryView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS19S1400000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S1400000_14 aLambdaS19S1400000_14, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            ((NativePrefetch) aLambdaS19S1400000_14.l4).LJJI(jSONObject, (Uri) aLambdaS19S1400000_14.l3, ((Ref.IntRef) aLambdaS19S1400000_14.l1).element, aLambdaS19S1400000_14.s0, (JSONObject) aLambdaS19S1400000_14.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S1400000_14 aLambdaS19S1400000_14, Object obj) {
        String str;
        ECApplyCouponResponse eCApplyCouponResponse = (ECApplyCouponResponse) obj;
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager.stopMetricDurationMonitor(aLambdaS19S1400000_14.s0, MetricNames.API_DURATION);
        String strString = null;
        if (eCApplyCouponResponse != null) {
            str = eCApplyCouponResponse.statusMessage;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (eCApplyCouponResponse != null) {
                strString = eCApplyCouponResponse.statusMessage;
            }
        } else {
            strString = PluginResourcesKt.string((Context) aLambdaS19S1400000_14.l2, R.string.__res_0x7f11065c);
        }
        PromotionJumpDispatcher promotionJumpDispatcher = (PromotionJumpDispatcher) aLambdaS19S1400000_14.l4;
        Context context = (Context) aLambdaS19S1400000_14.l2;
        promotionJumpDispatcher.getClass();
        if (context != null) {
            if (strString == null) {
                strString = "";
            }
            C0OP7.LJIILLIIL(context, strString);
        }
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS19S1400000_14.l1;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("req_apply_coupon_success", null, true, null, null, null);
        }
        ((Function0) aLambdaS19S1400000_14.l3).invoke();
        commerceMonitorManager.reportAndRemoveDurationMonitor(aLambdaS19S1400000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S1400000_14 aLambdaS19S1400000_14, Object obj) {
        Throwable th = (Throwable) obj;
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        commerceMonitorManager.stopMetricDurationMonitor(aLambdaS19S1400000_14.s0, MetricNames.API_DURATION);
        String strString = PluginResourcesKt.string((Context) aLambdaS19S1400000_14.l2, R.string.__res_0x7f11065c);
        PromotionJumpDispatcher promotionJumpDispatcher = (PromotionJumpDispatcher) aLambdaS19S1400000_14.l4;
        Context context = (Context) aLambdaS19S1400000_14.l2;
        promotionJumpDispatcher.getClass();
        if (context != null) {
            if (strString == null) {
                strString = "";
            }
            C0OP7.LJIILLIIL(context, strString);
        }
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS19S1400000_14.l1;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("req_apply_coupon_fail", th.getMessage(), false, null, null, null);
        }
        ((Function0) aLambdaS19S1400000_14.l3).invoke();
        try {
            commerceMonitorManager.reportAndRemoveDurationMonitor(aLambdaS19S1400000_14.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.h.PromotionJumpDispatcher$autoApplyCoupon$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S1400000_14 aLambdaS19S1400000_14, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PromotionParams promotionParams = (PromotionParams) aLambdaS19S1400000_14.l2;
        if (promotionParams != null) {
            SearchCarryView searchCarryView = (SearchCarryView) aLambdaS19S1400000_14.l4;
            C048S c048s = (C048S) aLambdaS19S1400000_14.l3;
            String str = aLambdaS19S1400000_14.s0;
            ECPromotion eCPromotion = (ECPromotion) aLambdaS19S1400000_14.l1;
            IPromotionJumpDispatcher iPromotionJumpDispatcher = searchCarryView.h;
            if (iPromotionJumpDispatcher != null) {
                Context context = c048s.getContext();
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm(str);
                PageFinder pageFinderVia = PageFinder.via((View) searchCarryView);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                btmModel.setPageFinder(pageFinderVia);
                iPromotionJumpDispatcher.LJ(context, promotionParams, "card", false, btmModel, null, 0);
            }
            Map<String, String> map = eCPromotion.eventParams;
            String str2 = eCPromotion.productId;
            if (str2 == null) {
                str2 = "";
            }
            searchCarryView.LIZIZ("livesdk_list_related_horizontal_goods_click", str, map, str2, promotionParams);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S1400000_14(String str, String str2, Context context, PromotionJumpDispatcher promotionJumpDispatcher, InterfaceC623520OQx interfaceC623520OQx, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l2 = str2;
        this.l4 = context;
        this.l1 = promotionJumpDispatcher;
        this.l3 = interfaceC623520OQx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1400000_14(NativePrefetch nativePrefetch, Uri uri, Ref.IntRef intRef, String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l4 = nativePrefetch;
        this.l3 = uri;
        this.l1 = intRef;
        this.s0 = str;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S1400000_14(PromotionParams promotionParams, SearchCarryView searchCarryView, C048S c048s, String str, ECPromotion eCPromotion, int i) {
        super(1);
        this.$t = i;
        this.l2 = promotionParams;
        this.l4 = searchCarryView;
        this.l3 = c048s;
        this.s0 = str;
        this.l1 = eCPromotion;
    }
}
