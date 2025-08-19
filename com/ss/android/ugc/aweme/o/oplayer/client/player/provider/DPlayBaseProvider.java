package com.ss.android.ugc.aweme.o.oplayer.client.player.provider;

import X.AbstractC1685700trJ;
import X.C1689600txb;
import X.InterfaceC1685740trN;
import X.InterfaceC1689550txW;
import X.InterfaceC1689630txe;
import X.InterfaceC1689670txi;
import X.InterfaceC1689690txk;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class DPlayBaseProvider extends AbstractC1685700trJ implements InterfaceC1685740trN {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final ISimPlayer LJJJLZIJ() {
        return this.a.LIZ();
    }

    public final InterfaceC1689690txk LJJJJIZL() {
        return (InterfaceC1689690txk) this.e.getValue();
    }

    public final InterfaceC1689670txi LJJJLIIL() {
        return (InterfaceC1689670txi) this.d.getValue();
    }

    public final InterfaceC1689550txW LJJJLL() {
        return (InterfaceC1689550txW) this.f.getValue();
    }

    public final InterfaceC1689630txe LJJL() {
        return (InterfaceC1689630txe) this.i.getValue();
    }

    public final C1689600txb LJJLIIIJ() {
        return (C1689600txb) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DPlayBaseProvider(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 713));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 708));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 706));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 709));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 707));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 712));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 711));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 710));
    }
}
