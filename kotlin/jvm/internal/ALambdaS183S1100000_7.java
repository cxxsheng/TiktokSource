package kotlin.jvm.internal;

import X.C0DZ4;
import X.C0E00;
import X.C0E6Y;
import X.C323040Ceh;
import X.C337620D5h;
import X.C347930Ddk;
import X.C349520DgJ;
import X.C349910Dgw;
import X.C349920Dgx;
import X.InterfaceC363180E5p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.common.biz.callback.YataRequestEventParams;
import com.bytedance.android.ec.yata.common.log.IYataLogInterface;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.ability.uplink.response.HandleUplinkResponseHandler;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.livesdk.livecommerce.utils.EnumEntranceInfoScene;
import com.bytedance.android.shopping.anchorv4.voavhs.blur.BlurImageView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.eventcenter.event.ScrollMode;
import com.bytedance.android.shopping.orderlist.common.freq.SingleFreqCache;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.linkedlist.BaseLinkedFootHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshLayout;
import com.bytedance.android.shopping.orderlist.search.container.OrderSearchResultRefreshHelper;
import com.bytedance.android.shopping.sku.common.data.SkuCommonSpecCalcHelper;
import com.bytedance.android.shopping.sku.common.function.SkuCommonSelfOpenSchema;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataSelfSaveBizFieldsCacheController;
import com.bytedance.android.shopping.sku.inner.tracker.SkuYataTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS183S1100000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(C347930Ddk c347930Ddk, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c347930Ddk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(ECParamTracker eCParamTracker, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCParamTracker;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(AbsPerfMonitor absPerfMonitor, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = absPerfMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(EnumEntranceInfoScene enumEntranceInfoScene, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = enumEntranceInfoScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(CartEventCenterComponent cartEventCenterComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cartEventCenterComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(OrderCommonBusinessMonitor orderCommonBusinessMonitor, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderCommonBusinessMonitor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(OrderListRefreshHelper orderListRefreshHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListRefreshHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(SkuCommonSpecCalcHelper skuCommonSpecCalcHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuCommonSpecCalcHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(SkuCommonSelfOpenSchema skuCommonSelfOpenSchema, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = skuCommonSelfOpenSchema;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, C0E00 c0e00, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0e00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, YataRequestEventParams yataRequestEventParams, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = yataRequestEventParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, SingleFreqCache singleFreqCache, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = singleFreqCache;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, BaseLinkedFootHelper baseLinkedFootHelper, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = baseLinkedFootHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, SkuYataTracker skuYataTracker, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = skuYataTracker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS183S1100000_7(String str, String str2, Object obj) {
        super(0);
        this.$t = obj;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS183S1100000_7(String str, String str2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ((BlurImageView) ((Ref.ObjectRef) aLambdaS183S1100000_7.l1).element).setImageAndBlur(aLambdaS183S1100000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        BlurImageView blurImageView = ((ItemMediaLayer) aLambdaS183S1100000_7.l1).g;
        if (blurImageView != null) {
            blurImageView.setImageAndBlur(aLambdaS183S1100000_7.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ECHostUIService.INSTANCE.showToast((Context) aLambdaS183S1100000_7.l1, aLambdaS183S1100000_7.s0, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ((OrderListRefreshHelper) aLambdaS183S1100000_7.l1).LIZLLL.LJIILJJIL(aLambdaS183S1100000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ((OrderSearchResultRefreshHelper) aLambdaS183S1100000_7.l1).LIZLLL.LJIILJJIL(aLambdaS183S1100000_7.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ECParamTracker eCParamTracker = (ECParamTracker) aLambdaS183S1100000_7.l1;
        Uri uri = Uri.parse(aLambdaS183S1100000_7.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return eCParamTracker.LJIIIIZZ(uri);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        ECParamTracker eCParamTracker = (ECParamTracker) aLambdaS183S1100000_7.l1;
        Uri uri = Uri.parse(aLambdaS183S1100000_7.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return eCParamTracker.LJIIIIZZ(uri);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            new Pair(aLambdaS183S1100000_7.s0, (Throwable) aLambdaS183S1100000_7.l1);
            eCLocalService.LIZIZ("response");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            new Pair(aLambdaS183S1100000_7.s0, aLambdaS183S1100000_7.l1);
            eCLocalService.LIZIZ("response");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useBridge bridgeName:");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append("  params:");
        sb.append((JSONObject) aLambdaS183S1100000_7.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(aLambdaS183S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(505));
        ((BaseLinkedFootHelper) aLambdaS183S1100000_7.l1).LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【开始】计算规格值  ");
        sb.append(((SkuCommonSpecCalcHelper) aLambdaS183S1100000_7.l1).LIZLLL(aLambdaS183S1100000_7.s0));
        sb.append("  的状态------------------------- ");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        C349520DgJ c349520DgJ = SkuYataSelfSaveBizFieldsCacheController.LIZ;
        HashMap<String, Object> map = c349520DgJ.get(aLambdaS183S1100000_7.s0);
        if (map == null) {
            map = new HashMap<>();
        }
        map.putAll((Map) aLambdaS183S1100000_7.l1);
        c349520DgJ.put(aLambdaS183S1100000_7.s0, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("script:");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append("   result:");
        sb.append(aLambdaS183S1100000_7.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS183S1100000_7 aLambdaS183S1100000_7) throws JSONException {
        IECAPTService iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class);
        if (iECAPTService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Live");
            sb.append((EnumEntranceInfoScene) aLambdaS183S1100000_7.l1);
            sb.append("-OpenSdk");
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", aLambdaS183S1100000_7.s0);
            iECAPTService.record(new C323040Ceh(strRelease, jSONObject));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save data, self_show_id: ");
        String str = aLambdaS183S1100000_7.s0;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", data: ");
        sb.append((SingleFreqCache) aLambdaS183S1100000_7.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        int iIntValue;
        Map<String, Integer> map = ((OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1).LJI;
        String str = aLambdaS183S1100000_7.s0;
        Integer num = (Integer) ((LinkedHashMap) map).get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(str, Integer.valueOf(iIntValue + 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doDispatchFinishInternal failed ");
        sb.append(((YataStoreData) aLambdaS183S1100000_7.l1).LIZJ.getMode());
        sb.append("  ");
        sb.append(aLambdaS183S1100000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("request_type", aLambdaS183S1100000_7.s0), TuplesKt.to("is_success", 0), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - ((OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1).LJFF)));
        orderCommonBusinessMonitor.LIZIZ(mapMutableMapOf);
        return mapMutableMapOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        OrderCommonBusinessMonitor orderCommonBusinessMonitor = (OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1;
        orderCommonBusinessMonitor.LJ = aLambdaS183S1100000_7.s0;
        orderCommonBusinessMonitor.LJFF = System.currentTimeMillis();
        ((LinkedHashMap) ((OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1).LJI).clear();
        ((OrderCommonBusinessMonitor) aLambdaS183S1100000_7.l1).LIZJ("loading_start", new ALambdaS102S1000000_1(aLambdaS183S1100000_7.s0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchTouchEvent   ");
        sb.append(((OrderListHeadRefreshLayout) aLambdaS183S1100000_7.l1).g);
        sb.append("  ");
        sb.append(aLambdaS183S1100000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName:");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append("  params:");
        sb.append(BtmExtKt.toJSONObject((Map) aLambdaS183S1100000_7.l1));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName:");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append("  fields:");
        sb.append(C337620D5h.LJIJJ(((C0E00) aLambdaS183S1100000_7.l1).LIZIZ));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName:");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append("  params:");
        sb.append(BtmExtKt.toJSONObject((Map) aLambdaS183S1100000_7.l1));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YATA-");
            sb.append(aLambdaS183S1100000_7.s0);
            iYataLogInterfaceLJFF.d(StringBuilderCache.release(sb), (String) ((Function0) aLambdaS183S1100000_7.l1).invoke());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        boolean z;
        Activity activity = (Activity) aLambdaS183S1100000_7.l1;
        String str = aLambdaS183S1100000_7.s0;
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            z = true;
            intent.putExtra("start_only_for_android", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ro.com380", "isjutappsu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920Dgx = ((SkuCommonSelfOpenSchema) aLambdaS183S1100000_7.l1).LIZLLL;
        if (c349920Dgx != null && (c349910Dgw = c349920Dgx.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SkuCommonSelfOpenSchema finalSchema is invalid; finalSchema:");
            sb.append(aLambdaS183S1100000_7.s0);
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("======== addSkuActionIndexIfNeed ");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append(", skuActionIndex:");
        sb.append(((SkuYataTracker) aLambdaS183S1100000_7.l1).LIZJ);
        sb.append("=======");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("======== addSkuActionIndexIfNeed ");
        sb.append(aLambdaS183S1100000_7.s0);
        sb.append(", skuContentShowIndex:");
        sb.append(((SkuYataTracker) aLambdaS183S1100000_7.l1).LIZLLL);
        sb.append("=======");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLJIIJJI = ((C347930Ddk) aLambdaS183S1100000_7.l1).LJIIJJI();
        if (c349920DgxLJIIJJI != null && (c349910Dgw = c349920DgxLJIIJJI.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onOpenCouponPanel schema is invalid;  baseSchema:");
            sb.append(aLambdaS183S1100000_7.s0);
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YATA-");
            sb.append(aLambdaS183S1100000_7.s0);
            iYataLogInterfaceLJFF.e(StringBuilderCache.release(sb), (String) ((Function0) aLambdaS183S1100000_7.l1).invoke());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YATA-");
            sb.append(aLambdaS183S1100000_7.s0);
            iYataLogInterfaceLJFF.i(StringBuilderCache.release(sb), (String) ((Function0) aLambdaS183S1100000_7.l1).invoke());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        YaTaLog.INSTANCE.getClass();
        IYataLogInterface iYataLogInterfaceLJFF = YaTaLog.LJFF();
        if (iYataLogInterfaceLJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("YATA-");
            sb.append(aLambdaS183S1100000_7.s0);
            iYataLogInterfaceLJFF.w(StringBuilderCache.release(sb), (String) ((Function0) aLambdaS183S1100000_7.l1).invoke());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("可能存在的异常 重复设置scene  old=");
        sb.append(((AbsPerfMonitor) aLambdaS183S1100000_7.l1).scene);
        sb.append("  new=");
        sb.append(aLambdaS183S1100000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        InterfaceC363180E5p interfaceC363180E5pLJ = ((HandleUplinkResponseHandler) aLambdaS183S1100000_7.l1).LIZIZ.LJ().LJ();
        Context contextLJI = ((HandleUplinkResponseHandler) aLambdaS183S1100000_7.l1).LIZIZ.LJI();
        String str = aLambdaS183S1100000_7.s0;
        if (str == null) {
            str = "";
        }
        interfaceC363180E5pLJ.toast(contextLJI, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        List<C0E6Y> listLJIILLIIL = ((CartEventCenterComponent) aLambdaS183S1100000_7.l1).LIZIZ.LIZIZ.LIZ.invoke().LJIILLIIL("body");
        if (listLJIILLIIL != null) {
            String str = aLambdaS183S1100000_7.s0;
            Iterator<C0E6Y> it = listLJIILLIIL.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    NodeData nodeData = it.next().getNodeInfo().getNodeData();
                    Object obj = null;
                    if (nodeData != null) {
                        Object objLJIIIZ = nodeData.LJIIIZ("basic_info", Reflection.getOrCreateKotlinClass(Map.class));
                        if (!(objLJIIIZ instanceof Map)) {
                            objLJIIIZ = null;
                        }
                        Map map = (Map) objLJIIIZ;
                        if (map != null) {
                            obj = map.get("cart_id");
                        }
                    }
                    if (Intrinsics.areEqual(C0DZ4.LJIILL(obj), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            CartBodyComponent cartBodyComponent = (CartBodyComponent) ((CartEventCenterComponent) aLambdaS183S1100000_7.l1).LJI.getValue();
            if (cartBodyComponent != null) {
                cartBodyComponent.LJIILLIIL(i, ScrollMode.CENTER);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ(aLambdaS183S1100000_7.s0, AFLambdaS303S0000000_7.get$arr$(LivePhotoEditExperiments.DEFAULT));
        ((BaseLinkedFootHelper) aLambdaS183S1100000_7.l1).LIZJ();
        ((BaseLinkedFootHelper) aLambdaS183S1100000_7.l1).LIZIZ.show();
        BaseLinkedFootHelper baseLinkedFootHelper = (BaseLinkedFootHelper) aLambdaS183S1100000_7.l1;
        if (baseLinkedFootHelper.LJFF != 1) {
            OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelGULFootRefresh", AFLambdaS303S0000000_7.get$arr$(490));
        } else {
            OrderCommonLog.LIZ("BaseLinkedFootHelper-cancelGULFootRefresh", AFLambdaS303S0000000_7.get$arr$(491));
            baseLinkedFootHelper.LIZJ();
            baseLinkedFootHelper.LJFF = 0;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS183S1100000_7 aLambdaS183S1100000_7) {
        Lazy lazy = ((YataRequestEventParams) aLambdaS183S1100000_7.l1).LIZ;
        KProperty[] kPropertyArr = YataRequestEventParams.LJIIIIZZ;
        return MapsKt__MapsKt.mapOf(TuplesKt.to("url", aLambdaS183S1100000_7.s0), TuplesKt.to("body", ((YataRequestEventParams) aLambdaS183S1100000_7.l1).LJII), TuplesKt.to("headers", lazy.getValue()), TuplesKt.to("content_type", ((YataRequestEventParams) aLambdaS183S1100000_7.l1).LIZIZ.getValue()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS183S1100000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<BlurImageView> objectRef2, String str) {
        super(0);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(OrderSearchResultRefreshHelper orderSearchResultRefreshHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderSearchResultRefreshHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(YataStoreData yataStoreData, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = yataStoreData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(ItemMediaLayer itemMediaLayer, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = itemMediaLayer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(HandleUplinkResponseHandler handleUplinkResponseHandler, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = handleUplinkResponseHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(OrderListHeadRefreshLayout orderListHeadRefreshLayout, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = orderListHeadRefreshLayout;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS183S1100000_7(Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }
}
