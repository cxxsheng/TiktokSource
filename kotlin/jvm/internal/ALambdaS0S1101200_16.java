package kotlin.jvm.internal;

import X.C704380RdJ;
import X.C705360Ret;
import X.InterfaceC705040ReN;
import Y.ACallableS1S1101100_16;
import bolts.Task;
import com.ss.android.ugc.aweme.tools.extract.DefaultFrameExtractor$buildExtractTask$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S1101200_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public long j3;
    public long j4;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1101200_16 aLambdaS0S1101200_16, Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C705360Ret c705360Ret = (C705360Ret) aLambdaS0S1101200_16.l1;
        long j = jCurrentTimeMillis - c705360Ret.LJJIFFI;
        Task.call(new ACallableS1S1101100_16(iIntValue, c705360Ret, aLambdaS0S1101200_16.s0, aLambdaS0S1101200_16.j3, 0), Task.UI_THREAD_EXECUTOR);
        InterfaceC705040ReN interfaceC705040ReN = ((C705360Ret) aLambdaS0S1101200_16.l1).LJIJJLI;
        if (interfaceC705040ReN != null) {
            ((C704380RdJ) interfaceC705040ReN).LIZ(System.currentTimeMillis() - aLambdaS0S1101200_16.j4);
        }
        C705360Ret c705360Ret2 = (C705360Ret) aLambdaS0S1101200_16.l1;
        int i2 = aLambdaS0S1101200_16.i2 + 1;
        c705360Ret2.getClass();
        DefaultFrameExtractor$buildExtractTask$1 defaultFrameExtractor$buildExtractTask$1 = new DefaultFrameExtractor$buildExtractTask$1(c705360Ret2, i2);
        int i3 = ((C705360Ret) aLambdaS0S1101200_16.l1).LJJIIJZLJL;
        if (j > i3) {
            i = 0;
        } else {
            i = (int) (i3 - j);
        }
        c705360Ret2.LIZIZ(i, defaultFrameExtractor$buildExtractTask$1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1101200_16 aLambdaS0S1101200_16, Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C705360Ret c705360Ret = (C705360Ret) aLambdaS0S1101200_16.l1;
        long j = jCurrentTimeMillis - c705360Ret.LJJIFFI;
        Task.call(new ACallableS1S1101100_16(iIntValue, c705360Ret, aLambdaS0S1101200_16.s0, aLambdaS0S1101200_16.j3, 2), Task.UI_THREAD_EXECUTOR);
        InterfaceC705040ReN interfaceC705040ReN = ((C705360Ret) aLambdaS0S1101200_16.l1).LJIJJLI;
        if (interfaceC705040ReN != null) {
            ((C704380RdJ) interfaceC705040ReN).LIZ(System.currentTimeMillis() - aLambdaS0S1101200_16.j4);
        }
        C705360Ret c705360Ret2 = (C705360Ret) aLambdaS0S1101200_16.l1;
        int i2 = aLambdaS0S1101200_16.i2 + 1;
        c705360Ret2.getClass();
        DefaultFrameExtractor$buildExtractTask$1 defaultFrameExtractor$buildExtractTask$1 = new DefaultFrameExtractor$buildExtractTask$1(c705360Ret2, i2);
        int i3 = ((C705360Ret) aLambdaS0S1101200_16.l1).LJJIIJZLJL;
        if (j > i3) {
            i = 0;
        } else {
            i = (int) (i3 - j);
        }
        c705360Ret2.LIZIZ(i, defaultFrameExtractor$buildExtractTask$1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1101200_16(C705360Ret c705360Ret, long j, int i, String str, long j2, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c705360Ret;
        this.j4 = j;
        this.i2 = i;
        this.s0 = str;
        this.j3 = j2;
    }
}
