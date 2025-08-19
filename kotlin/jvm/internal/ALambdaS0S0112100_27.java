package kotlin.jvm.internal;

import X.C1249490iVk;
import X.C1296300jjF;
import com.bytedance.timon.log.TMLogCollector;
import com.bytedance.timon.log.TMLogCollectorWrapper;
import com.bytedance.timon.log.codec_v2.Shield;
import com.bytedance.timon.log.codec_v2.TagPacket;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class ALambdaS0S0112100_27 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0112100_27 aLambdaS0S0112100_27) {
        TMLogCollectorWrapper tMLogCollectorWrapper = (TMLogCollectorWrapper) aLambdaS0S0112100_27.l0;
        int i = tMLogCollectorWrapper.LJIJ + 1;
        tMLogCollectorWrapper.LJIJ = i;
        if (i < tMLogCollectorWrapper.LJIJJ) {
            tMLogCollectorWrapper.LJIIZILJ.add(new ALambdaS858S0100000_27(aLambdaS0S0112100_27, 92));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0112100_27 aLambdaS0S0112100_27) throws JSONException {
        C1249490iVk c1249490iVk = ((TMLogCollector) aLambdaS0S0112100_27.l0).LJIILIIL;
        if (c1249490iVk != null) {
            C1296300jjF c1296300jjF = TagPacket.LIZ;
            c1249490iVk.LIZ(new Shield((int) (aLambdaS0S0112100_27.j4 - ((Number) TagPacket.LIZIZ.getValue()).longValue()), aLambdaS0S0112100_27.i3, aLambdaS0S0112100_27.i2, aLambdaS0S0112100_27.z1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0112100_27(TMLogCollectorWrapper tMLogCollectorWrapper, int i, int i2, boolean z, long j, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = tMLogCollectorWrapper;
        this.i3 = i;
        this.i2 = i2;
        this.z1 = z;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0112100_27(TMLogCollector tMLogCollector, long j, int i, int i2, boolean z, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = tMLogCollector;
        this.j4 = j;
        this.i3 = i;
        this.i2 = i2;
        this.z1 = z;
    }
}
