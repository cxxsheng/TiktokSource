package kotlin.jvm.internal;

import X.C1428350nAE;
import X.C1430760nE7;
import X.C1431040nEZ;
import X.C1465310o7q;
import X.C1475040oNX;
import X.C1475810oOm;
import X.C1478180oSb;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS8S1101100_30 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S1101100_30 aLambdaS8S1101100_30, Object obj) throws JSONException {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "$this$json");
        json.put("fps", aLambdaS8S1101100_30.i2);
        json.put("type", aLambdaS8S1101100_30.s0);
        JSONObject jSONObjectPut = json.put("duration", String.valueOf((aLambdaS8S1101100_30.j3 - ((C1478180oSb) aLambdaS8S1101100_30.l1).LJ) / 1000));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1101100_30 aLambdaS8S1101100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        C1475810oOm c1475810oOm = (C1475810oOm) c1430760nE7.data;
        C1465310o7q.LJFF("PayMethodV3", "fetch order status success, order id: ", c1475810oOm.LIZ, ", order status: ", Integer.valueOf(c1475810oOm.LIZIZ));
        T t2 = c1430760nE7.data;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.network.PayOrderStatusResponse");
        int i = ((C1475810oOm) t2).LIZIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (aLambdaS8S1101100_30.i2 == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("query still fail, order id: ");
                            sb.append(aLambdaS8S1101100_30.s0);
                            C1465310o7q.LJIIJ("PayMethodV3", StringBuilderCache.release(sb));
                            C1475040oNX c1475040oNX = (C1475040oNX) aLambdaS8S1101100_30.l1;
                            OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.UNKNOWN_ORDER_STATUS;
                            c1475040oNX.LJIJJ(openApiErrorInfo, aLambdaS8S1101100_30.s0, R.string.__res_0x7f11a8f6);
                            C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS8S1101100_30.l1).b, 4, openApiErrorInfo, null, -3);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("continue query, order id: ");
                            sb2.append(aLambdaS8S1101100_30.s0);
                            C1465310o7q.LJFF("PayMethodV3", StringBuilderCache.release(sb2));
                            ((C1475040oNX) aLambdaS8S1101100_30.l1).LJIJ(aLambdaS8S1101100_30.i2 - 1, aLambdaS8S1101100_30.j3, aLambdaS8S1101100_30.s0);
                        }
                    } else {
                        C1475040oNX c1475040oNX2 = (C1475040oNX) aLambdaS8S1101100_30.l1;
                        OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                        c1475040oNX2.LJIJJ(openApiErrorInfo2, aLambdaS8S1101100_30.s0, R.string.__res_0x7f11a8f3);
                        C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS8S1101100_30.l1).b, 4, openApiErrorInfo2, null, -2);
                    }
                } else {
                    ((C1475040oNX) aLambdaS8S1101100_30.l1).LJJI(aLambdaS8S1101100_30.s0);
                    C1475040oNX c1475040oNX3 = (C1475040oNX) aLambdaS8S1101100_30.l1;
                    OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.NO_SUFFICIENT_BALANCE;
                    c1475040oNX3.LJIJJ(openApiErrorInfo3, aLambdaS8S1101100_30.s0, R.string.__res_0x7f11a8f3);
                    C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS8S1101100_30.l1).b, 4, openApiErrorInfo3, null, -2);
                }
            } else {
                ((C1475040oNX) aLambdaS8S1101100_30.l1).LJJ(aLambdaS8S1101100_30.j3, aLambdaS8S1101100_30.s0);
            }
        } else if (aLambdaS8S1101100_30.i2 == 1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("query still fail, order id: ");
            sb3.append(aLambdaS8S1101100_30.s0);
            C1465310o7q.LJIIJ("PayMethodV3", StringBuilderCache.release(sb3));
            C1475040oNX c1475040oNX4 = (C1475040oNX) aLambdaS8S1101100_30.l1;
            OpenApiErrorInfo openApiErrorInfo4 = OpenApiErrorInfo.UNKNOWN_ORDER_STATUS;
            c1475040oNX4.LJIJJ(openApiErrorInfo4, aLambdaS8S1101100_30.s0, R.string.__res_0x7f11a8f6);
            C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS8S1101100_30.l1).b, 4, openApiErrorInfo4, null, -2);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("continue query, order id: ");
            sb4.append(aLambdaS8S1101100_30.s0);
            C1465310o7q.LJFF("PayMethodV3", StringBuilderCache.release(sb4));
            ((C1475040oNX) aLambdaS8S1101100_30.l1).LJIJ(aLambdaS8S1101100_30.i2 - 1, aLambdaS8S1101100_30.j3, aLambdaS8S1101100_30.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1101100_30 aLambdaS8S1101100_30, Object obj) {
        ApiException apiException;
        Throwable th = (Throwable) obj;
        C1465310o7q.LJFF("PayMethodV3", "fetch order status fail, error: ", th, ", order id: ", aLambdaS8S1101100_30.s0);
        if ((th instanceof CustomApiServerException) && (apiException = (ApiException) th) != null) {
            String str = aLambdaS8S1101100_30.s0;
            C1475040oNX c1475040oNX = (C1475040oNX) aLambdaS8S1101100_30.l1;
            long j = aLambdaS8S1101100_30.j3;
            int i = aLambdaS8S1101100_30.i2;
            int errorCode = apiException.getErrorCode();
            if (errorCode != 10001) {
                if (errorCode != 10011 && errorCode != 4014040) {
                    C1465310o7q.LJFF("PayMethodV3", "fetch again, code: ", Integer.valueOf(apiException.getErrorCode()), ", order id:", str);
                    c1475040oNX.LJIJ(i - 1, j, str);
                } else {
                    C1465310o7q.LJFF("PayMethodV3", "order status error, code: ", Integer.valueOf(apiException.getErrorCode()), ", order id: ", str);
                    OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.ORDER_STATUS_ERROR;
                    c1475040oNX.LJIJJ(openApiErrorInfo, str, R.string.__res_0x7f11a8f3);
                    C1431040nEZ.LIZLLL(c1475040oNX.b, 4, openApiErrorInfo, null, apiException.getErrorCode());
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch service unavailable, order id: ");
                sb.append(str);
                C1465310o7q.LJFF("PayMethodV3", StringBuilderCache.release(sb));
                c1475040oNX.LJIJ(i - 1, j, str);
            }
        } else if (!(th instanceof SocketTimeoutException) && !(th instanceof IOException) && !(th instanceof NetworkErrorException)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown fetch error, order id: ");
            sb2.append(aLambdaS8S1101100_30.s0);
            C1465310o7q.LJ("PayMethodV3", StringBuilderCache.release(sb2));
            C1475040oNX c1475040oNX2 = (C1475040oNX) aLambdaS8S1101100_30.l1;
            Intrinsics.checkNotNull(th);
            C1475040oNX.LJIL(c1475040oNX2, th);
            C1431040nEZ.LIZLLL(((C1475040oNX) aLambdaS8S1101100_30.l1).b, 4, OpenApiErrorInfo.INTERNAL_ERROR, th, C1428350nAE.LIZ(th));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fetch request timeout, fetch again, order id: ");
            sb3.append(aLambdaS8S1101100_30.s0);
            C1465310o7q.LJIIJ("PayMethodV3", StringBuilderCache.release(sb3));
            ((C1475040oNX) aLambdaS8S1101100_30.l1).LJIJ(aLambdaS8S1101100_30.i2 - 1, aLambdaS8S1101100_30.j3, aLambdaS8S1101100_30.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1101100_30(String str, C1475040oNX c1475040oNX, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = c1475040oNX;
        this.j3 = j;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1101100_30(C1475040oNX c1475040oNX, long j, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1475040oNX;
        this.j3 = j;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1101100_30(int i, String str, long j, C1478180oSb c1478180oSb, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.j3 = j;
        this.l1 = c1478180oSb;
    }
}
