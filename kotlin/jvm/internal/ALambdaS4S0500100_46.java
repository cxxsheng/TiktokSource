package kotlin.jvm.internal;

import X.C21713119ra;
import X.C2187981AdN;
import X.C2188271Adq;
import X.C2194041An9;
import X.InterfaceC2197131As8;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.vip.LunaPayService;
import com.ss.android.ugc.aweme.miniluna.vip.PayResult;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS4S0500100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0500100_46 aLambdaS4S0500100_46, Object obj) throws JSONException {
        LunaBaseResponse lunaBaseResponse;
        Throwable th = (Throwable) obj;
        BaseResponse second = C2188271Adq.LIZJ(th).getSecond();
        if ((second instanceof LunaBaseResponse) && (lunaBaseResponse = (LunaBaseResponse) second) != null) {
            LunaBaseResponse.Companion.getClass();
            ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element = C2187981AdN.LIZ(lunaBaseResponse);
        } else {
            ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element = "can't get log id from throwable";
        }
        C21713119ra.LIZIZ.LJ(LunaPayService.LIZ, new ALambdaS843S0100000_12(th, 217));
        LunaPayService lunaPayService = (LunaPayService) aLambdaS4S0500100_46.l4;
        C2194041An9 c2194041An9 = (C2194041An9) aLambdaS4S0500100_46.l3;
        long j = aLambdaS4S0500100_46.j5;
        Map map = (Map) aLambdaS4S0500100_46.l1;
        String str = (String) ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element;
        lunaPayService.getClass();
        MiniLunaLoggerUtil.LJII(LunaPayService.LJFF(c2194041An9, null, th, j, map, str));
        InterfaceC2197131As8 interfaceC2197131As8 = (InterfaceC2197131As8) aLambdaS4S0500100_46.l2;
        PayResult payResult = new PayResult();
        payResult.LIZ = 0;
        payResult.LIZIZ = 0;
        payResult.LIZJ = "create order failed";
        interfaceC2197131As8.LIZIZ(payResult);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0500100_46 aLambdaS4S0500100_46, Object obj) throws JSONException {
        LunaBaseResponse lunaBaseResponse;
        Throwable th = (Throwable) obj;
        BaseResponse second = C2188271Adq.LIZJ(th).getSecond();
        if ((second instanceof LunaBaseResponse) && (lunaBaseResponse = (LunaBaseResponse) second) != null) {
            LunaBaseResponse.Companion.getClass();
            ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element = C2187981AdN.LIZ(lunaBaseResponse);
        } else {
            ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element = "can't get log id from throwable";
        }
        C21713119ra.LIZIZ.LJ(LunaPayService.LIZ, new ALambdaS843S0100000_12(th, 218));
        LunaPayService lunaPayService = (LunaPayService) aLambdaS4S0500100_46.l4;
        C2194041An9 c2194041An9 = (C2194041An9) aLambdaS4S0500100_46.l3;
        long j = aLambdaS4S0500100_46.j5;
        Map map = (Map) aLambdaS4S0500100_46.l1;
        String str = (String) ((Ref.ObjectRef) aLambdaS4S0500100_46.l0).element;
        lunaPayService.getClass();
        MiniLunaLoggerUtil.LJII(LunaPayService.LJI(c2194041An9, null, th, j, map, str));
        InterfaceC2197131As8 interfaceC2197131As8 = (InterfaceC2197131As8) aLambdaS4S0500100_46.l2;
        PayResult payResult = new PayResult();
        payResult.LIZ = 0;
        payResult.LIZIZ = 0;
        payResult.LIZJ = "create order failed";
        interfaceC2197131As8.LIZIZ(payResult);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS4S0500100_46) (LINE:117637129) kotlin.jvm.internal.ALambdaS4S0500100_46.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS4S0500100_46(LunaPayService lunaPayService, LunaPayService lunaPayService2, C2194041An9 c2194041An9, long j, Map<String, ? extends Object> map, Ref.ObjectRef<String> objectRef, InterfaceC2197131As8 interfaceC2197131As8) {
        Object obj;
        super(1);
        this.$t = interfaceC2197131As8;
        this.l4 = lunaPayService;
        this.l3 = lunaPayService2;
        this.j5 = c2194041An9;
        this.l1 = obj;
        this.l0 = map;
        this.l2 = objectRef;
    }
}
