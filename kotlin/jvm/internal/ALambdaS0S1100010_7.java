package kotlin.jvm.internal;

import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.collect.monitor.fps.CollectYataFpsMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonFpsMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.sku.common.monitor.fps.SkuYataFpsMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS0S1100010_7 extends Lambda implements Function0 {
    public final int $t;
    public double d2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1100010_7 aLambdaS0S1100010_7) {
        String str = aLambdaS0S1100010_7.s0;
        final CollectYataFpsMonitor collectYataFpsMonitor = (CollectYataFpsMonitor) aLambdaS0S1100010_7.l1;
        final double d = aLambdaS0S1100010_7.d2;
        AsyncTaskKt.LIZ(new Runnable() { // from class: X.0Dsj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                CollectYataFpsMonitor collectYataFpsMonitor2 = collectYataFpsMonitor;
                double d2 = d;
                collectYataFpsMonitor2.getClass();
                IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                if (iECMonitorService != null) {
                    String sceneName = collectYataFpsMonitor2.LIZJ.getSceneName();
                    JSONObject jSONObject = collectYataFpsMonitor2.LIZIZ;
                    jSONObject.put("fps", d2);
                    iECMonitorService.monitorEvent(sceneName, jSONObject, null, null);
                }
            }
        }, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1100010_7 aLambdaS0S1100010_7) {
        String str = aLambdaS0S1100010_7.s0;
        final SkuYataFpsMonitor skuYataFpsMonitor = (SkuYataFpsMonitor) aLambdaS0S1100010_7.l1;
        final double d = aLambdaS0S1100010_7.d2;
        AsyncTaskKt.LIZ(new Runnable() { // from class: X.0DmL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SkuYataFpsMonitor skuYataFpsMonitor2 = skuYataFpsMonitor;
                double d2 = d;
                skuYataFpsMonitor2.getClass();
                IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                if (iECMonitorService != null) {
                    String sceneName = skuYataFpsMonitor2.LIZJ.getSceneName();
                    JSONObject jSONObject = skuYataFpsMonitor2.LIZIZ;
                    jSONObject.put("fps", d2);
                    iECMonitorService.monitorEvent(sceneName, jSONObject, null, null);
                }
            }
        }, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1100010_7 aLambdaS0S1100010_7) {
        Lazy lazy = OrderCommonLog.LIZ;
        final OrderCommonFpsMonitor orderCommonFpsMonitor = (OrderCommonFpsMonitor) aLambdaS0S1100010_7.l1;
        final double d = aLambdaS0S1100010_7.d2;
        OrderCommonLog.LIZ("OrderCommonFpsMonitor", new Function0<String>() { // from class: com.bytedance.android.shopping.orderlist.common.monitor.fps.OrderCommonFpsMonitor$fpsTracker$2$1$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fpsType:");
                sb.append(orderCommonFpsMonitor.LIZIZ);
                sb.append("  fps:");
                sb.append(d);
                return StringBuilderCache.release(sb);
            }
        });
        final String str = aLambdaS0S1100010_7.s0;
        final OrderCommonFpsMonitor orderCommonFpsMonitor2 = (OrderCommonFpsMonitor) aLambdaS0S1100010_7.l1;
        final double d2 = aLambdaS0S1100010_7.d2;
        AsyncTaskKt.LIZ(new Runnable() { // from class: X.0E0H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ECEventService eCEventService = ECEventService.INSTANCE;
                String str2 = str;
                JSONObject jSONObject = (JSONObject) orderCommonFpsMonitor2.LIZLLL.getValue();
                double d3 = d2;
                OrderCommonFpsMonitor orderCommonFpsMonitor3 = orderCommonFpsMonitor2;
                jSONObject.put("fps", d3);
                jSONObject.put("fps_type", orderCommonFpsMonitor3.LIZIZ);
                eCEventService.logV3(str2, jSONObject);
            }
        }, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100010_7(String str, OrderCommonFpsMonitor orderCommonFpsMonitor, double d, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = orderCommonFpsMonitor;
        this.d2 = d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100010_7(String str, SkuYataFpsMonitor skuYataFpsMonitor, double d, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = skuYataFpsMonitor;
        this.d2 = d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1100010_7(String str, CollectYataFpsMonitor collectYataFpsMonitor, double d, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = collectYataFpsMonitor;
        this.d2 = d;
    }
}
