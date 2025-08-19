package kotlin.jvm.internal;

import X.C2334891GLc;
import com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS138S1000000_51 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S1000000_51 aLambdaS138S1000000_51) {
        String str = IMFluencyTaskPoolMgr.LIZIZ;
        if (str == null || Intrinsics.areEqual(str, aLambdaS138S1000000_51.s0)) {
            C2334891GLc c2334891GLc = (C2334891GLc) ((LinkedHashMap) IMFluencyTaskPoolMgr.LIZ).get(aLambdaS138S1000000_51.s0);
            if (c2334891GLc != null && 1 != c2334891GLc.LIZIZ) {
                c2334891GLc.LJ(1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S1000000_51 aLambdaS138S1000000_51) {
        String str = IMFluencyTaskPoolMgr.LIZIZ;
        if (str == null || Intrinsics.areEqual(str, aLambdaS138S1000000_51.s0)) {
            C2334891GLc c2334891GLc = (C2334891GLc) ((LinkedHashMap) IMFluencyTaskPoolMgr.LIZ).get(aLambdaS138S1000000_51.s0);
            if (c2334891GLc != null && c2334891GLc.LIZIZ != 0) {
                c2334891GLc.LJ(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1000000_51(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
