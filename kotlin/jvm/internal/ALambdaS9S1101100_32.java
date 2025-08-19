package kotlin.jvm.internal;

import X.C1486800ogV;
import X.C1640740sgn;
import X.C1645290so8;
import X.C1645650soi;
import X.C21223317um;
import X.InterfaceC1643320skx;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import io.reactivex.SingleEmitter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS9S1101100_32 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S1101100_32 aLambdaS9S1101100_32, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1645290so8) aLambdaS9S1101100_32.l1).finishWithFailure();
        C1645650soi.LJIJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, th);
        C1640740sgn.LIZ.LJIIZILJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, th);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        C21223317um.LIZJ(4, "GetGiftDataMethod", message, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS9S1101100_32 aLambdaS9S1101100_32, Object obj) {
        Throwable th = (Throwable) obj;
        C1645650soi.LJIJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, th);
        C1640740sgn.LIZ.LJIIZILJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, th);
        ((SingleEmitter) aLambdaS9S1101100_32.l1).onError(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S1101100_32 aLambdaS9S1101100_32, Object obj) {
        List<? extends IGift> list = ((GiftsDetailResponse) ((ExtraResponse) obj).LIZJ).b;
        if (list != null && !list.isEmpty()) {
            ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLJILLL(list);
            C1645650soi.LJIJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, null);
            String str = aLambdaS9S1101100_32.s0;
            C1640740sgn.LIZ.LJIIZILJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, str, null);
            ((SingleEmitter) aLambdaS9S1101100_32.l1).onSuccess(1);
        } else {
            Throwable th = new Throwable("empty resp");
            C1640740sgn.LIZ.LJIIZILJ(aLambdaS9S1101100_32.j3, aLambdaS9S1101100_32.i2, aLambdaS9S1101100_32.s0, th);
            ((SingleEmitter) aLambdaS9S1101100_32.l1).onError(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:int), (r1 I:kotlin.jvm.internal.ALambdaS9S1101100_32) (LINE:84017159) kotlin.jvm.internal.ALambdaS9S1101100_32.i2 int, block:B:2:0x0000 */
    public ALambdaS9S1101100_32(String str, String str2, long j, int i, SingleEmitter<Object> singleEmitter) {
        int i2;
        super(1);
        this.$t = singleEmitter;
        this.s0 = str;
        this.j3 = str2;
        this.i2 = i2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S1101100_32(C1645290so8 c1645290so8, String str, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1645290so8;
        this.s0 = str;
        this.j3 = j;
        this.i2 = i;
    }
}
