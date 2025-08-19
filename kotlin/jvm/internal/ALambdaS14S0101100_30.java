package kotlin.jvm.internal;

import X.C1428350nAE;
import X.C1430760nE7;
import X.C1431040nEZ;
import X.C1465310o7q;
import X.C1475810oOm;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS14S0101100_30 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0101100_30 aLambdaS14S0101100_30, Object obj) throws JSONException {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        C1475810oOm c1475810oOm = (C1475810oOm) c1430760nE7.data;
        C1465310o7q.LJFF("PayMethod", "fetch order status success, order id: ", c1475810oOm.LIZ, ", order status: ", Integer.valueOf(c1475810oOm.LIZIZ));
        T t2 = c1430760nE7.data;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.PayOrderStatusResponse");
        int i = ((C1475810oOm) t2).LIZIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        PayMethod payMethod = (PayMethod) aLambdaS14S0101100_30.l0;
                        OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                        payMethod.LJJ(openApiErrorInfo, R.string.__res_0x7f11a8f3);
                        C1431040nEZ.LIZIZ(((PayMethod) aLambdaS14S0101100_30.l0).b, 4, openApiErrorInfo, null, -2);
                    }
                } else {
                    ((PayMethod) aLambdaS14S0101100_30.l0).LJJIFFI();
                    PayMethod payMethod2 = (PayMethod) aLambdaS14S0101100_30.l0;
                    OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.NO_SUFFICIENT_BALANCE;
                    payMethod2.LJJ(openApiErrorInfo2, R.string.__res_0x7f11a8f3);
                    C1431040nEZ.LIZIZ(((PayMethod) aLambdaS14S0101100_30.l0).b, 4, openApiErrorInfo2, null, -2);
                }
            } else {
                PayMethod payMethod3 = (PayMethod) aLambdaS14S0101100_30.l0;
                payMethod3.LJJI(aLambdaS14S0101100_30.j2, payMethod3.k);
            }
        } else if (aLambdaS14S0101100_30.i1 == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("query still fail, order id: ");
            sb.append(((PayMethod) aLambdaS14S0101100_30.l0).k);
            C1465310o7q.LJIIJ("PayMethod", StringBuilderCache.release(sb));
            PayMethod payMethod4 = (PayMethod) aLambdaS14S0101100_30.l0;
            OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.UNKNOWN_ORDER_STATUS;
            payMethod4.LJJ(openApiErrorInfo3, R.string.__res_0x7f11a8f6);
            C1431040nEZ.LIZIZ(((PayMethod) aLambdaS14S0101100_30.l0).b, 4, openApiErrorInfo3, null, -2);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("continue query, order id: ");
            sb2.append(((PayMethod) aLambdaS14S0101100_30.l0).k);
            C1465310o7q.LJFF("PayMethod", StringBuilderCache.release(sb2));
            ((PayMethod) aLambdaS14S0101100_30.l0).LJIJ(aLambdaS14S0101100_30.i1 - 1, aLambdaS14S0101100_30.j2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0101100_30 aLambdaS14S0101100_30, Object obj) throws JSONException {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        C1465310o7q.LJFF("PayMethod", "fetch order status fail, error: ", th, ", order id: ", ((PayMethod) aLambdaS14S0101100_30.l0).k);
        if ((th instanceof CustomApiServerException) && (apiException = (ApiException) th) != null) {
            PayMethod payMethod = (PayMethod) aLambdaS14S0101100_30.l0;
            long j = aLambdaS14S0101100_30.j2;
            int i = aLambdaS14S0101100_30.i1;
            int errorCode = apiException.getErrorCode();
            if (errorCode != 10001) {
                if (errorCode != 10011 && errorCode != 4014040) {
                    C1465310o7q.LJFF("PayMethod", "fetch again, code: ", Integer.valueOf(apiException.getErrorCode()), ", order id:", payMethod.k);
                    payMethod.LJIJ(i - 1, j);
                } else {
                    C1465310o7q.LJFF("PayMethod", "order status error, code: ", Integer.valueOf(apiException.getErrorCode()), ", order id: ", payMethod.k);
                    OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                    payMethod.LJIJJLI(openApiErrorInfo);
                    C1431040nEZ.LIZIZ(payMethod.b, 4, openApiErrorInfo, null, apiException.getErrorCode());
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch service unavailable, order id: ");
                sb.append(payMethod.k);
                C1465310o7q.LJFF("PayMethod", StringBuilderCache.release(sb));
                payMethod.LJIJ(i - 1, j);
            }
        } else if (!(th instanceof SocketTimeoutException) && !(th instanceof IOException) && !(th instanceof NetworkErrorException)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown fetch error, order id: ");
            sb2.append(((PayMethod) aLambdaS14S0101100_30.l0).k);
            C1465310o7q.LJ("PayMethod", StringBuilderCache.release(sb2));
            PayMethod payMethod2 = (PayMethod) aLambdaS14S0101100_30.l0;
            Intrinsics.checkNotNull(th);
            payMethod2.LJIL(th);
            C1431040nEZ.LIZIZ(((PayMethod) aLambdaS14S0101100_30.l0).b, 4, OpenApiErrorInfo.INTERNAL_ERROR, th, C1428350nAE.LIZ(th));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fetch request timeout, fetch again, order id: ");
            sb3.append(((PayMethod) aLambdaS14S0101100_30.l0).k);
            C1465310o7q.LJIIJ("PayMethod", StringBuilderCache.release(sb3));
            ((PayMethod) aLambdaS14S0101100_30.l0).LJIJ(aLambdaS14S0101100_30.i1 - 1, aLambdaS14S0101100_30.j2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0101100_30(PayMethod payMethod, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = payMethod;
        this.j2 = j;
        this.i1 = i;
    }
}
