package kotlin.jvm.internal;

import X.C0GWQ;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes2.dex */
public class ALambdaS30S1201000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S1201000_9 aLambdaS30S1201000_9) {
        ((IFetcherCallback) aLambdaS30S1201000_9.l1).onFetchFailed((LoadType) aLambdaS30S1201000_9.l2, aLambdaS30S1201000_9.i3, aLambdaS30S1201000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S1201000_9 aLambdaS30S1201000_9) {
        ((IFetcherCallback) aLambdaS30S1201000_9.l1).onFetchFailed((LoadType) aLambdaS30S1201000_9.l2, aLambdaS30S1201000_9.i3, aLambdaS30S1201000_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S1201000_9(IFetcherCallback iFetcherCallback, IFetcherCallback<? super C0GWQ> iFetcherCallback2, LoadType loadType, int i, String str) {
        super(0);
        this.$t = str;
        this.l1 = iFetcherCallback;
        this.l2 = iFetcherCallback2;
        this.i3 = loadType;
        this.s0 = i;
    }
}
