package m.l.lynx.svs.svsimpl.initialize.xaudio;

import X.C2200341AxJ;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class AudioEventContext {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(961));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(578));

    public final C2200341AxJ LIZ() {
        return (C2200341AxJ) this.LIZIZ.getValue();
    }

    public final GlobalInfo LIZIZ() {
        return (GlobalInfo) this.LIZ.getValue();
    }
}
