package kotlin.jvm.internal;

import X.InterfaceC2199061AvF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS42S0000100_46 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0000100_46(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0000100_46 aLambdaS42S0000100_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChanged(aLambdaS42S0000100_46.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0000100_46 aLambdaS42S0000100_46, Object obj) {
        InterfaceC2199061AvF it = (InterfaceC2199061AvF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChangedFast(aLambdaS42S0000100_46.j0);
        return Unit.INSTANCE;
    }
}
