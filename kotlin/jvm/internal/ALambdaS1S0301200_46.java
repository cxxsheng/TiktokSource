package kotlin.jvm.internal;

import X.C21713119ra;
import X.C2187981AdN;
import X.C2188271Adq;
import X.InterfaceC2197131As8;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.local.ApiLocalException;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCJBridgeObserver;
import com.ss.android.ugc.aweme.miniluna.vip.PayResult;
import com.ss.android.ugc.aweme.miniluna.vip.model.PayChannel;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.OrderStatusResponse;
import com.ss.android.ugc.aweme.miniluna.vip.network.bean.VipInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class ALambdaS1S0301200_46 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;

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
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0301200_46 aLambdaS1S0301200_46, Object obj) throws JSONException {
        Boolean boolValueOf;
        OrderStatusResponse orderStatusResponse = (OrderStatusResponse) obj;
        C21713119ra.LIZIZ.LJ(LunaCJBridgeObserver.LJ, new ALambdaS188S0101000_46(aLambdaS1S0301200_46.i3, (PayChannel) aLambdaS1S0301200_46.l1, 1));
        LunaCJBridgeObserver lunaCJBridgeObserver = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
        int i = aLambdaS1S0301200_46.i3;
        lunaCJBridgeObserver.getClass();
        if (LunaCJBridgeObserver.LJ(i)) {
            LunaCJBridgeObserver lunaCJBridgeObserver2 = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
            MiniLunaLoggerUtil.LJJI(lunaCJBridgeObserver2.LIZIZ(lunaCJBridgeObserver2.LIZIZ, aLambdaS1S0301200_46.j5, (PayChannel) aLambdaS1S0301200_46.l1, aLambdaS1S0301200_46.i3, "success", lunaCJBridgeObserver2.LIZJ));
        }
        InterfaceC2197131As8 interfaceC2197131As8 = ((LunaCJBridgeObserver) aLambdaS1S0301200_46.l2).LIZ;
        PayResult payResult = new PayResult();
        int i2 = aLambdaS1S0301200_46.i3;
        payResult.LIZ = 1;
        payResult.LIZIZ = Integer.valueOf(i2);
        VipInfo vipInfoLJJLIIIJLLLLLLLZ = orderStatusResponse.LJJLIIIJLLLLLLLZ();
        Long lValueOf = null;
        if (vipInfoLJJLIIIJLLLLLLLZ != null) {
            boolValueOf = Boolean.valueOf(vipInfoLJJLIIIJLLLLLLLZ.isVip());
        } else {
            boolValueOf = null;
        }
        payResult.LIZLLL = boolValueOf;
        VipInfo vipInfoLJJLIIIJLLLLLLLZ2 = orderStatusResponse.LJJLIIIJLLLLLLLZ();
        if (vipInfoLJJLIIIJLLLLLLLZ2 != null) {
            lValueOf = Long.valueOf(vipInfoLJJLIIIJLLLLLLLZ2.getExpireDate());
        }
        payResult.LJ = lValueOf;
        interfaceC2197131As8.LIZIZ(payResult);
        LunaCJBridgeObserver lunaCJBridgeObserver3 = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
        MiniLunaLoggerUtil.LJJIII(LunaCJBridgeObserver.LIZJ(lunaCJBridgeObserver3.LIZIZ, orderStatusResponse, null, aLambdaS1S0301200_46.j4, (PayChannel) aLambdaS1S0301200_46.l1, aLambdaS1S0301200_46.i3, lunaCJBridgeObserver3.LIZJ, (String) ((Ref.ObjectRef) aLambdaS1S0301200_46.l0).element));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0301200_46 aLambdaS1S0301200_46, Object obj) throws JSONException {
        String str;
        LunaBaseResponse lunaBaseResponse;
        Throwable th = (Throwable) obj;
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS1S0301200_46.l0).element).length() == 0) {
            BaseResponse second = C2188271Adq.LIZJ(th).getSecond();
            if ((second instanceof LunaBaseResponse) && (lunaBaseResponse = (LunaBaseResponse) second) != null) {
                LunaBaseResponse.Companion.getClass();
                ((Ref.ObjectRef) aLambdaS1S0301200_46.l0).element = C2187981AdN.LIZ(lunaBaseResponse);
            } else {
                ((Ref.ObjectRef) aLambdaS1S0301200_46.l0).element = "no log id without lunaBaseResponse";
            }
        }
        C21713119ra.LIZIZ.LJ(LunaCJBridgeObserver.LJ, new ALambdaS188S0101000_46(aLambdaS1S0301200_46.i3, (PayChannel) aLambdaS1S0301200_46.l1, 2));
        LunaCJBridgeObserver lunaCJBridgeObserver = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
        int i = aLambdaS1S0301200_46.i3;
        lunaCJBridgeObserver.getClass();
        if (LunaCJBridgeObserver.LJ(i)) {
            if (th instanceof ApiLocalException) {
                str = "cancel";
            } else {
                str = "fail";
            }
            LunaCJBridgeObserver lunaCJBridgeObserver2 = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
            MiniLunaLoggerUtil.LJJI(lunaCJBridgeObserver2.LIZIZ(lunaCJBridgeObserver2.LIZIZ, aLambdaS1S0301200_46.j5, (PayChannel) aLambdaS1S0301200_46.l1, aLambdaS1S0301200_46.i3, str, lunaCJBridgeObserver2.LIZJ));
        }
        InterfaceC2197131As8 interfaceC2197131As8 = ((LunaCJBridgeObserver) aLambdaS1S0301200_46.l2).LIZ;
        PayResult payResult = new PayResult();
        int i2 = aLambdaS1S0301200_46.i3;
        payResult.LIZ = 0;
        payResult.LIZIZ = Integer.valueOf(i2);
        interfaceC2197131As8.LIZIZ(payResult);
        LunaCJBridgeObserver lunaCJBridgeObserver3 = (LunaCJBridgeObserver) aLambdaS1S0301200_46.l2;
        MiniLunaLoggerUtil.LJJIII(LunaCJBridgeObserver.LIZJ(lunaCJBridgeObserver3.LIZIZ, null, th, aLambdaS1S0301200_46.j4, (PayChannel) aLambdaS1S0301200_46.l1, aLambdaS1S0301200_46.i3, lunaCJBridgeObserver3.LIZJ, (String) ((Ref.ObjectRef) aLambdaS1S0301200_46.l0).element));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0000: IPUT (r11 I:int), (r2 I:kotlin.jvm.internal.ALambdaS1S0301200_46) (LINE:117637120) kotlin.jvm.internal.ALambdaS1S0301200_46.$t int, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S0301200_46) (LINE:117637131) kotlin.jvm.internal.ALambdaS1S0301200_46.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S0301200_46(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, LunaCJBridgeObserver lunaCJBridgeObserver, int i, long j, PayChannel payChannel, long j2) {
        int i2;
        Object obj;
        super(1);
        this.$t = i2;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.i3 = lunaCJBridgeObserver;
        this.j5 = i;
        this.l1 = obj;
        this.j4 = payChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000d: IPUT (r10 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S0301200_46) (LINE:117702669) kotlin.jvm.internal.ALambdaS1S0301200_46.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS1S0301200_46) (LINE:117702665) kotlin.jvm.internal.ALambdaS1S0301200_46.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS1S0301200_46(LunaCJBridgeObserver lunaCJBridgeObserver, LunaCJBridgeObserver lunaCJBridgeObserver2, int i, long j, PayChannel payChannel, long j2, Ref.ObjectRef<String> objectRef) {
        Object obj;
        Object obj2;
        super(1);
        this.$t = objectRef;
        this.l2 = lunaCJBridgeObserver;
        this.i3 = lunaCJBridgeObserver2;
        this.j5 = i;
        this.l1 = obj;
        this.j4 = payChannel;
        this.l0 = obj2;
    }
}
