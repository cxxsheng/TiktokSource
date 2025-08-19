package kotlin.jvm.internal;

import X.C21713119ra;
import X.C2187981AdN;
import X.C2194041An9;
import X.InterfaceC2197131As8;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaCJBridgeService;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver;
import com.ss.android.ugc.aweme.miniluna.vip.LunaPayService;
import com.ss.android.ugc.aweme.miniluna.vip.PayResult;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.AndroidPay;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponse;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderInfoResponseV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS1S0600100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0600100_46 aLambdaS1S0600100_46, Object obj) throws JSONException {
        T tLIZ;
        Object objCreateFailure;
        OrderInfoResponse orderInfoResponse = (OrderInfoResponse) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S0600100_46.l1;
        if (orderInfoResponse != null) {
            LunaBaseResponse.Companion.getClass();
            tLIZ = C2187981AdN.LIZ(orderInfoResponse);
        } else {
            tLIZ = "can't get log id";
        }
        objectRef.element = tLIZ;
        Integer numLJJLIIIJLLLLLLLZ = orderInfoResponse.LJJLIIIJLLLLLLLZ();
        if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == 3) {
            C21713119ra.LIZIZ.LJ(LunaPayService.LIZ, new ALambdaS877S0100000_46(orderInfoResponse, 856));
            LunaPayService lunaPayService = (LunaPayService) aLambdaS1S0600100_46.l5;
            C2194041An9 c2194041An9 = (C2194041An9) aLambdaS1S0600100_46.l4;
            long j = aLambdaS1S0600100_46.j6;
            Map map = (Map) aLambdaS1S0600100_46.l2;
            String str = (String) ((Ref.ObjectRef) aLambdaS1S0600100_46.l1).element;
            lunaPayService.getClass();
            MiniLunaLoggerUtil.LJII(LunaPayService.LJFF(c2194041An9, orderInfoResponse, null, j, map, str));
            InterfaceC2197131As8 interfaceC2197131As8 = (InterfaceC2197131As8) aLambdaS1S0600100_46.l3;
            PayResult payResult = new PayResult();
            payResult.LIZ = 0;
            payResult.LIZIZ = 1003;
            interfaceC2197131As8.LIZIZ(payResult);
        } else {
            LunaPayService lunaPayService2 = (LunaPayService) aLambdaS1S0600100_46.l5;
            C2194041An9 c2194041An92 = (C2194041An9) aLambdaS1S0600100_46.l4;
            long j2 = aLambdaS1S0600100_46.j6;
            Map map2 = (Map) aLambdaS1S0600100_46.l2;
            String str2 = (String) ((Ref.ObjectRef) aLambdaS1S0600100_46.l1).element;
            lunaPayService2.getClass();
            MiniLunaLoggerUtil.LJII(LunaPayService.LJFF(c2194041An92, orderInfoResponse, null, j2, map2, str2));
            C21713119ra.LIZIZ.LJ(LunaPayService.LIZ, new ALambdaS877S0100000_46(orderInfoResponse, 857));
            LunaCJBridgeObserver lunaCJBridgeObserver = new LunaCJBridgeObserver((InterfaceC2197131As8) aLambdaS1S0600100_46.l3, (C2194041An9) aLambdaS1S0600100_46.l4, (Map) aLambdaS1S0600100_46.l2);
            lunaCJBridgeObserver.LIZLLL = orderInfoResponse.getOrderId();
            Integer numLJJLIIIJLJLI = orderInfoResponse.LJJLIIIJLJLI();
            if (numLJJLIIIJLJLI != null) {
                numLJJLIIIJLJLI.intValue();
            }
            ILunaCJBridgeService iLunaCJBridgeService = (ILunaCJBridgeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaCJBridgeService.class));
            if (iLunaCJBridgeService != null) {
                Context context = (Context) aLambdaS1S0600100_46.l0;
                LunaPayService lunaPayService3 = (LunaPayService) aLambdaS1S0600100_46.l5;
                C2194041An9 c2194041An93 = (C2194041An9) aLambdaS1S0600100_46.l4;
                String str3 = "";
                if (Intrinsics.areEqual(orderInfoResponse.LJJLJLI(), "h5")) {
                    String strLJJLIIJ = orderInfoResponse.LJJLIIJ();
                    if (strLJJLIIJ != null) {
                        str3 = strLJJLIIJ;
                    }
                    iLunaCJBridgeService.LIZJ(context, lunaCJBridgeObserver, str3);
                } else {
                    Intrinsics.checkNotNull(orderInfoResponse);
                    boolean z = c2194041An93.LJII;
                    lunaPayService3.getClass();
                    try {
                        String strLJJLIIJ2 = orderInfoResponse.LJJLIIJ();
                        if (strLJJLIIJ2 != null) {
                            str3 = strLJJLIIJ2;
                        }
                        objCreateFailure = new JSONObject(str3);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.vip.lun15", "hnatpay", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject == null) {
                        EnsureManager.ensureNotReachHere("payment_data parse failed");
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Intrinsics.checkNotNull(next);
                            linkedHashMap.put(next, jSONObject.optString(next));
                        }
                        if (Intrinsics.areEqual(orderInfoResponse.LJJLJ(), "sign")) {
                            iLunaCJBridgeService.LIZIZ(context, lunaCJBridgeObserver, linkedHashMap);
                        } else {
                            iLunaCJBridgeService.LIZ(context, lunaCJBridgeObserver, linkedHashMap, false, z, null);
                        }
                    }
                }
            } else {
                EnsureManager.ensureNotReachHere("createOrder get ILunaCJBridgeService failed");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0600100_46 aLambdaS1S0600100_46, Object obj) throws JSONException {
        T tLIZ;
        String orderId;
        String payDataType;
        Object objCreateFailure;
        String payData;
        String payData2;
        OrderInfoResponseV2 orderInfoResponseV2 = (OrderInfoResponseV2) obj;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS1S0600100_46.l1;
        if (orderInfoResponseV2 != null) {
            LunaBaseResponse.Companion.getClass();
            tLIZ = C2187981AdN.LIZ(orderInfoResponseV2);
        } else {
            tLIZ = "can't get log id";
        }
        objectRef.element = tLIZ;
        LunaPayService lunaPayService = (LunaPayService) aLambdaS1S0600100_46.l5;
        C2194041An9 c2194041An9 = (C2194041An9) aLambdaS1S0600100_46.l4;
        long j = aLambdaS1S0600100_46.j6;
        Map map = (Map) aLambdaS1S0600100_46.l2;
        String str = (String) ((Ref.ObjectRef) aLambdaS1S0600100_46.l1).element;
        lunaPayService.getClass();
        MiniLunaLoggerUtil.LJII(LunaPayService.LJI(c2194041An9, orderInfoResponseV2, null, j, map, str));
        C21713119ra.LIZIZ.LJ(LunaPayService.LIZ, new ALambdaS877S0100000_46(orderInfoResponseV2, 858));
        LunaCJBridgeObserver lunaCJBridgeObserver = new LunaCJBridgeObserver((InterfaceC2197131As8) aLambdaS1S0600100_46.l3, (C2194041An9) aLambdaS1S0600100_46.l4, (Map) aLambdaS1S0600100_46.l2);
        String payType = null;
        if (orderInfoResponseV2 != null) {
            orderId = orderInfoResponseV2.getOrderId();
        } else {
            orderId = null;
        }
        lunaCJBridgeObserver.LIZLLL = orderId;
        ILunaCJBridgeService iLunaCJBridgeService = (ILunaCJBridgeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILunaCJBridgeService.class));
        if (iLunaCJBridgeService != null) {
            Context context = (Context) aLambdaS1S0600100_46.l0;
            LunaPayService lunaPayService2 = (LunaPayService) aLambdaS1S0600100_46.l5;
            C2194041An9 c2194041An92 = (C2194041An9) aLambdaS1S0600100_46.l4;
            AndroidPay androidPay = orderInfoResponseV2.getAndroidPay();
            if (androidPay != null) {
                payDataType = androidPay.getPayDataType();
            } else {
                payDataType = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(payDataType, "h5");
            String str2 = "";
            if (zAreEqual) {
                AndroidPay androidPay2 = orderInfoResponseV2.getAndroidPay();
                if (androidPay2 != null && (payData2 = androidPay2.getPayData()) != null) {
                    str2 = payData2;
                }
                iLunaCJBridgeService.LIZJ(context, lunaCJBridgeObserver, str2);
            } else {
                Intrinsics.checkNotNull(orderInfoResponseV2);
                boolean z = c2194041An92.LJII;
                lunaPayService2.getClass();
                try {
                    AndroidPay androidPay3 = orderInfoResponseV2.getAndroidPay();
                    if (androidPay3 != null && (payData = androidPay3.getPayData()) != null) {
                        str2 = payData;
                    }
                    objCreateFailure = new JSONObject(str2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.vip.lun15", "handleNativePayV2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                if (jSONObject == null) {
                    EnsureManager.ensureNotReachHere("payment_data parse failed");
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        linkedHashMap.put(next, jSONObject.optString(next));
                    }
                    AndroidPay androidPay4 = orderInfoResponseV2.getAndroidPay();
                    if (androidPay4 != null) {
                        payType = androidPay4.getPayType();
                    }
                    if (Intrinsics.areEqual(payType, "sign")) {
                        iLunaCJBridgeService.LIZIZ(context, lunaCJBridgeObserver, linkedHashMap);
                    } else {
                        iLunaCJBridgeService.LIZ(context, lunaCJBridgeObserver, linkedHashMap, false, z, null);
                    }
                }
            }
        } else {
            EnsureManager.ensureNotReachHere("createOrder get ILunaCJBridgeService failed");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S0600100_46) (LINE:134414347) kotlin.jvm.internal.ALambdaS1S0600100_46.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S0600100_46(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, LunaPayService lunaPayService, C2194041An9 c2194041An9, long j, Map<String, ? extends Object> map, InterfaceC2197131As8 interfaceC2197131As8, Context context) {
        Object obj;
        super(1);
        this.$t = context;
        this.l1 = objectRef;
        this.l5 = objectRef2;
        this.l4 = lunaPayService;
        this.j6 = c2194041An9;
        this.l2 = obj;
        this.l3 = map;
        this.l0 = interfaceC2197131As8;
    }
}
