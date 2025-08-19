package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.tt.miniapp.report.usability.communication.ExtendInfoMessenger;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS206S0101000_11 extends Lambda implements Function3 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS206S0101000_11(Chain chain, Chain<NetResult<String>> chain2, int i) {
        super(3);
        this.$t = i;
        this.l0 = chain;
        this.i1 = chain2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS206S0101000_11(ExtendInfoMessenger extendInfoMessenger, int i, int i2) {
        super(3);
        this.$t = i2;
        this.l0 = extendInfoMessenger;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS206S0101000_11 aLambdaS206S0101000_11, Object obj, Object obj2, Object obj3) {
        Flow foldJoin = (Flow) obj;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(acc, "acc");
        return ((Chain) aLambdaS206S0101000_11.l0).map(new ALambdaS199S0101000_11(acc, (Accumulate<Integer>) aLambdaS206S0101000_11.i1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS206S0101000_11 aLambdaS206S0101000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((ExtendInfoMessenger) aLambdaS206S0101000_11.l0).fetchingIds.remove(Integer.valueOf(aLambdaS206S0101000_11.i1));
        ((ExtendInfoMessenger) aLambdaS206S0101000_11.l0).pageLatches.remove(Integer.valueOf(aLambdaS206S0101000_11.i1));
        if (th != null) {
            BdpLogger.e("ErrorInfoMessenger", "Fetch tma runtime info error", th);
            return th;
        }
        return null;
    }
}
