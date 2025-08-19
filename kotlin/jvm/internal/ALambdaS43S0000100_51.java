package kotlin.jvm.internal;

import X.InterfaceC2349911Gry;
import X.InterfaceC2349921Grz;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS43S0000100_51 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
    public ALambdaS43S0000100_51(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S0000100_51 aLambdaS43S0000100_51, Object obj) {
        InterfaceC2349921Grz it = (InterfaceC2349921Grz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChanged(aLambdaS43S0000100_51.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S0000100_51 aLambdaS43S0000100_51, Object obj) {
        InterfaceC2349921Grz it = (InterfaceC2349921Grz) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChangedFast(aLambdaS43S0000100_51.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S0000100_51 aLambdaS43S0000100_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChanged(aLambdaS43S0000100_51.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS43S0000100_51 aLambdaS43S0000100_51, Object obj) {
        InterfaceC2349911Gry it = (InterfaceC2349911Gry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onPlaybackTimeChangedFast(aLambdaS43S0000100_51.j0);
        return Unit.INSTANCE;
    }
}
