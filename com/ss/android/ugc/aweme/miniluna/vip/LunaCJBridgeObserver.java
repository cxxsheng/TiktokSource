package com.ss.android.ugc.aweme.miniluna.vip;

import X.C19855112fa;
import X.C21713119ra;
import X.C2194031An8;
import X.C2194041An9;
import X.InterfaceC19855512fe;
import X.InterfaceC2197131As8;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniluna.vip.model.PayChannel;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderStatusResponse;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.ValidateResponse;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class LunaCJBridgeObserver implements InterfaceC19855512fe {
    public static final String LJ;
    public final InterfaceC2197131As8 LIZ;
    public final C2194041An9 LIZIZ;
    public final Map<String, Object> LIZJ;
    public String LIZLLL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagPay.");
        sb.append("LunaCJBridgeObserver");
        LJ = StringBuilderCache.release(sb);
    }

    public static boolean LJ(int i) {
        if (i == C19855112fa.LIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02df A[PHI: r10
      0x02df: PHI (r10v1 java.lang.String) = (r10v8 java.lang.String), (r10v17 java.lang.String) binds: [B:33:0x0096, B:31:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0092 A[PHI: r10
      0x0092: PHI (r10v8 java.lang.String) = (r10v0 java.lang.String), (r10v17 java.lang.String), (r10v10 java.lang.String) binds: [B:28:0x007b, B:31:0x0090, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x01d4 -> B:104:0x01d6). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC19855512fe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C19855712fg r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver.LIZ(X.12fg):void");
    }

    @Override // X.InterfaceC19855512fe
    public void onEvent(final String action, final Map<String, String> paramMap) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        C21713119ra.LIZIZ.LJ(LJ, new Function0<String>() { // from class: com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver.onEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent - ");
                sb.append(action);
                sb.append(" - ");
                sb.append(paramMap);
                return StringBuilderCache.release(sb);
            }
        });
        try {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(action, paramMap, "com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver", "com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.vip.lun4", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public LunaCJBridgeObserver(InterfaceC2197131As8 payObserver, C2194041An9 orderRequest, Map<String, ? extends Object> eventContext) {
        Intrinsics.checkNotNullParameter(payObserver, "payObserver");
        Intrinsics.checkNotNullParameter(orderRequest, "orderRequest");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        this.LIZ = payObserver;
        this.LIZIZ = orderRequest;
        this.LIZJ = eventContext;
    }

    public final Map<String, Object> LIZIZ(C2194041An9 c2194041An9, long j, PayChannel payChannel, int i, String str, Map<String, ? extends Object> map) {
        Map<String, Object> mapLIZ = C2194031An8.LIZ(c2194041An9, map);
        String str2 = this.LIZLLL;
        if (str2 != null) {
            mapLIZ.put("order_id", str2);
        }
        mapLIZ.put("request_time", Long.valueOf(j));
        mapLIZ.put("purchase_method", payChannel.getKey());
        mapLIZ.put("error_code", Integer.valueOf(i));
        mapLIZ.put("code", Integer.valueOf(i));
        if (i == 0) {
            mapLIZ.put("status", "success");
        } else if (i == C19855112fa.LIZLLL) {
            mapLIZ.put("status", "cancel");
        } else {
            mapLIZ.put("status", "fail");
        }
        if (str != null) {
            mapLIZ.put("status", str);
        }
        return mapLIZ;
    }

    public static Map LIZJ(C2194041An9 c2194041An9, OrderStatusResponse orderStatusResponse, Throwable th, long j, PayChannel payChannel, int i, Map map, String str) {
        String str2;
        String message;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        Map mapLIZ = C2194031An8.LIZ(c2194041An9, map);
        mapLIZ.put("request_time", Long.valueOf(jUptimeMillis));
        mapLIZ.put("pay_code", Integer.valueOf(i));
        mapLIZ.put("purchase_method", payChannel.getKey());
        if (orderStatusResponse != null && orderStatusResponse.getOrderStatus() == 5) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        mapLIZ.put("status", str2);
        if (orderStatusResponse != null) {
            mapLIZ.put("code", Integer.valueOf(orderStatusResponse.getOrderStatus()));
            String orderId = orderStatusResponse.getOrderId();
            if (orderId != null) {
                mapLIZ.put("order_id", orderId);
            }
            if (orderStatusResponse.LJJLIIIJLJLI() != null) {
                mapLIZ.put("purchase_value", Float.valueOf(r0.getAmount() / 1000000));
            }
        }
        if (th != null && (message = th.getMessage()) != null) {
            mapLIZ.put("error_info", message);
        }
        mapLIZ.put("check_order_log_id", str);
        return mapLIZ;
    }

    public static Map LIZLLL(C2194041An9 c2194041An9, ValidateResponse validateResponse, Throwable th, long j, PayChannel payChannel, int i, Map map, String str, Long l) {
        String str2;
        String message;
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        Map mapLIZ = C2194031An8.LIZ(c2194041An9, map);
        mapLIZ.put("request_time", Long.valueOf(jUptimeMillis));
        mapLIZ.put("pay_code", Integer.valueOf(i));
        mapLIZ.put("purchase_method", payChannel.getKey());
        if (validateResponse != null && validateResponse.getOrderStatus() == 5) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        mapLIZ.put("status", str2);
        if (validateResponse != null) {
            mapLIZ.put("code", Integer.valueOf(validateResponse.getOrderStatus()));
            String orderId = validateResponse.getOrderId();
            if (orderId != null) {
                mapLIZ.put("order_id", orderId);
            }
            if (l != null) {
                mapLIZ.put("purchase_value", Float.valueOf(l.longValue() / 100));
            }
        }
        if (th != null && (message = th.getMessage()) != null) {
            mapLIZ.put("error_info", message);
        }
        mapLIZ.put("check_order_log_id", str);
        return mapLIZ;
    }
}
