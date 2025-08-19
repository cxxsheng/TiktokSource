package kotlin.jvm.internal;

import X.C1430760nE7;
import X.C1431040nEZ;
import X.C1465310o7q;
import X.C1475040oNX;
import X.C1475700oOb;
import X.C1475760oOh;
import X.C1475800oOl;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS24S1100100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1100100_30 aLambdaS24S1100100_30, Object obj) throws JSONException {
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) ((PayMethod) aLambdaS24S1100100_30.l1).b.getService(OpenPlatformMonitorService.class);
        ((PayMethod) aLambdaS24S1100100_30.l1).getClass();
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LJIIL("payDiamonds", "ttlive_open_platform_pay_order_create", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        C1431040nEZ.LIZIZ(((PayMethod) aLambdaS24S1100100_30.l1).b, 3, null, null, 0);
        PayMethod payMethod = (PayMethod) aLambdaS24S1100100_30.l1;
        T t2 = ((C1430760nE7) obj).data;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.CreateOrderIdResponse");
        String orderId = ((C1475700oOb) t2).LIZ;
        Intrinsics.checkNotNullExpressionValue(orderId, "orderId");
        payMethod.k = orderId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create order id success, id: ");
        sb.append(((PayMethod) aLambdaS24S1100100_30.l1).k);
        C1465310o7q.LJFF("PayMethod", StringBuilderCache.release(sb));
        PayMethod payMethod2 = (PayMethod) aLambdaS24S1100100_30.l1;
        payMethod2.LJIJJ(aLambdaS24S1100100_30.j2, payMethod2.k, aLambdaS24S1100100_30.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1100100_30 aLambdaS24S1100100_30, Object obj) throws JSONException {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        T t2 = c1430760nE7.data;
        if (t2 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid pay diamond response, order id: ");
            sb.append(aLambdaS24S1100100_30.s0);
            C1465310o7q.LJ("PayMethod", StringBuilderCache.release(sb));
            PayMethod payMethod = (PayMethod) aLambdaS24S1100100_30.l1;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.ORDER_STATUS_ERROR;
            payMethod.LJIJJLI(openApiErrorInfo);
            C1431040nEZ.LIZIZ(((PayMethod) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo, null, -1);
        } else {
            C1475760oOh c1475760oOh = (C1475760oOh) t2;
            C1465310o7q.LJFF("PayMethod", "pay diamond success, order id: ", c1475760oOh.LIZ, ", status: ", Integer.valueOf(c1475760oOh.LIZIZ));
            T t3 = c1430760nE7.data;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsResponse");
            int i = ((C1475760oOh) t3).LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            PayMethod payMethod2 = (PayMethod) aLambdaS24S1100100_30.l1;
                            OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                            int i2 = PayMethod.o;
                            payMethod2.LJJ(openApiErrorInfo2, R.string.__res_0x7f11a8f3);
                            C1431040nEZ.LIZIZ(((PayMethod) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo2, null, 4);
                        }
                    } else {
                        ((PayMethod) aLambdaS24S1100100_30.l1).LJJIFFI();
                        PayMethod payMethod3 = (PayMethod) aLambdaS24S1100100_30.l1;
                        OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.NO_SUFFICIENT_BALANCE;
                        payMethod3.LJJ(openApiErrorInfo3, R.string.__res_0x7f11a8f3);
                        C1431040nEZ.LIZIZ(((PayMethod) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo3, null, -1);
                    }
                } else {
                    ((PayMethod) aLambdaS24S1100100_30.l1).LJJI(aLambdaS24S1100100_30.j2, aLambdaS24S1100100_30.s0);
                }
            } else {
                ((PayMethod) aLambdaS24S1100100_30.l1).LJIJ(3, aLambdaS24S1100100_30.j2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S1100100_30 aLambdaS24S1100100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        T t2 = c1430760nE7.data;
        if (t2 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid pay diamond response, order id: ");
            sb.append(aLambdaS24S1100100_30.s0);
            C1465310o7q.LJ("PayMethodV3", StringBuilderCache.release(sb));
            C1475040oNX c1475040oNX = (C1475040oNX) aLambdaS24S1100100_30.l1;
            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.ORDER_STATUS_ERROR;
            c1475040oNX.LJIJJ(openApiErrorInfo, aLambdaS24S1100100_30.s0, R.string.__res_0x7f11a8f3);
            C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo, null, -1);
        } else {
            C1475800oOl c1475800oOl = (C1475800oOl) t2;
            C1465310o7q.LJFF("PayMethodV3", "pay diamond success, order id: ", c1475800oOl.LIZ, ", status: ", Integer.valueOf(c1475800oOl.LIZIZ));
            T t3 = c1430760nE7.data;
            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.PayDiamondsV2Response");
            int i = ((C1475800oOl) t3).LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            ((C1475040oNX) aLambdaS24S1100100_30.l1).LJIJ(3, aLambdaS24S1100100_30.j2, aLambdaS24S1100100_30.s0);
                        } else {
                            C1475040oNX c1475040oNX2 = (C1475040oNX) aLambdaS24S1100100_30.l1;
                            OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                            c1475040oNX2.LJIJJ(openApiErrorInfo2, aLambdaS24S1100100_30.s0, R.string.__res_0x7f11a8f3);
                            C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo2, null, 4);
                        }
                    } else {
                        ((C1475040oNX) aLambdaS24S1100100_30.l1).LJJI(aLambdaS24S1100100_30.s0);
                        C1475040oNX c1475040oNX3 = (C1475040oNX) aLambdaS24S1100100_30.l1;
                        OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.NO_SUFFICIENT_BALANCE;
                        c1475040oNX3.LJIJJ(openApiErrorInfo3, aLambdaS24S1100100_30.s0, R.string.__res_0x7f11a8f3);
                        C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS24S1100100_30.l1).b, 4, openApiErrorInfo3, null, -1);
                    }
                } else {
                    ((C1475040oNX) aLambdaS24S1100100_30.l1).LJJ(aLambdaS24S1100100_30.j2, aLambdaS24S1100100_30.s0);
                }
            } else {
                ((C1475040oNX) aLambdaS24S1100100_30.l1).LJIJ(3, aLambdaS24S1100100_30.j2, aLambdaS24S1100100_30.s0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1100100_30(PayMethod payMethod, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = payMethod;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1100100_30(String str, C1475040oNX c1475040oNX, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c1475040oNX;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1100100_30(String str, PayMethod payMethod, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = payMethod;
        this.j2 = j;
    }
}
