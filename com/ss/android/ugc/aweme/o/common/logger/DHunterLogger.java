package com.ss.android.ugc.aweme.o.common.logger;

import X.InterfaceC1240890iHs;
import X.InterfaceC1689870ty2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DHunterLogger implements InterfaceC1689870ty2 {
    public final String LIZ;
    public final Lazy LIZIZ;

    public DHunterLogger(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 208));
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ((InterfaceC1240890iHs) this.LIZIZ.getValue()).LIZ(message);
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        ((InterfaceC1240890iHs) this.LIZIZ.getValue()).LIZIZ(message, th);
    }

    @Override // X.InterfaceC1689870ty2
    public final void LIZJ(String msg, Map map, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((InterfaceC1240890iHs) this.LIZIZ.getValue()).LJ(msg, th);
    }
}
