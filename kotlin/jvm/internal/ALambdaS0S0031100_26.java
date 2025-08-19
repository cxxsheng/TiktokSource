package kotlin.jvm.internal;

import X.C2139408Jp;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS0S0031100_26 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public boolean z0;
    public boolean z1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0031100_26 aLambdaS0S0031100_26, Object obj) {
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.j.setValue(new C2139408Jp(aLambdaS0S0031100_26.i3, aLambdaS0S0031100_26.z0, aLambdaS0S0031100_26.z2, aLambdaS0S0031100_26.z1, aLambdaS0S0031100_26.j4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0031100_26 aLambdaS0S0031100_26, Object obj) {
        SearchLongBarViewModel it = (SearchLongBarViewModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.j.setValue(new C2139408Jp(aLambdaS0S0031100_26.i3, aLambdaS0S0031100_26.z0, aLambdaS0S0031100_26.z2, aLambdaS0S0031100_26.z1, aLambdaS0S0031100_26.j4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0031100_26(int i, boolean z, boolean z2, boolean z3, long j, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.z0 = z;
        this.z2 = z2;
        this.z1 = z3;
        this.j4 = j;
    }
}
