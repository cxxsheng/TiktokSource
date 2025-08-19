package kotlin.jvm.internal;

import X.AnonymousClass1477;
import X.C20193613t5;
import X.C202558147l;
import X.InterfaceC202542146v;
import X.InterfaceC893803Un;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS53S0001000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0001000_40(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0001000_40 aLambdaS53S0001000_40, Object obj) {
        InterfaceC893803Un it = (InterfaceC893803Un) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlayCompleted(aLambdaS53S0001000_40.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0001000_40 aLambdaS53S0001000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onPageScrollStateChanged(aLambdaS53S0001000_40.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S0001000_40 aLambdaS53S0001000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.onPageSelected(aLambdaS53S0001000_40.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0001000_40 aLambdaS53S0001000_40, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null) {
                interfaceC202542146v.LJIIJ(aLambdaS53S0001000_40.i0, aweme);
            }
            BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
            if (bizMsgSynchronizer != null) {
                bizMsgSynchronizer.LJIIJ(new C202558147l(Boolean.TRUE, null, null, 6));
            }
        }
        return Unit.INSTANCE;
    }
}
