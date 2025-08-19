package kotlin.jvm.internal;

import X.AbstractC464630I3u;
import X.C464640I3v;
import android.content.Context;
import android.os.Bundle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS59S0301000_10 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0301000_10 aLambdaS59S0301000_10) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0301000_10 aLambdaS59S0301000_10) {
        C464640I3v.LIZ((Context) aLambdaS59S0301000_10.l1, aLambdaS59S0301000_10.i3 + 1, (List) aLambdaS59S0301000_10.l0, (Bundle) aLambdaS59S0301000_10.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S0301000_10(Context context, Context context2, int i, List<? extends AbstractC464630I3u> list, Bundle bundle) {
        super(0);
        this.$t = bundle;
        this.l1 = context;
        this.i3 = context2;
        this.l0 = i;
        this.l2 = list;
    }
}
