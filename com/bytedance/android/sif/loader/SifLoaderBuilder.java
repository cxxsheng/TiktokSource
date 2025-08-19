package com.bytedance.android.sif.loader;

import X.AbstractC1544040qAp;
import X.AbstractC1553150qPW;
import X.C1548050qHI;
import X.InterfaceC1034020cuD;
import X.InterfaceC1512600pM7;
import X.InterfaceC1530150poQ;
import X.InterfaceC1541730q76;
import X.InterfaceC1542170q7o;
import X.InterfaceC1543840qAV;
import X.InterfaceC1543850qAW;
import X.InterfaceC1544050qAq;
import X.InterfaceC1544330qBI;
import X.InterfaceC1544340qBJ;
import X.InterfaceC1544350qBK;
import X.InterfaceC1544640qBn;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifLoaderBuilder {
    public final String LIZ;
    public InterfaceC1541730q76 LIZIZ;
    public Bundle LIZJ;
    public final Lazy LIZLLL;
    public IBulletLifeCycle LJ;
    public ContextProviderFactory LJFF;
    public InterfaceC1544640qBn LJI;
    public C1548050qHI LJII;
    public IBulletLoadLifeCycle LJIIIIZZ;
    public InterfaceC1542170q7o LJIIIZ;
    public InterfaceC1512600pM7 LJIIJ;
    public InterfaceC1544350qBK LJIIJJI;
    public InterfaceC1544340qBJ LJIIL;
    public final boolean LJIILIIL;
    public InterfaceC1034020cuD LJIILJJIL;
    public InterfaceC1544330qBI LJIILL;
    public AbstractC1553150qPW LJIILLIIL;
    public Map<String, ? extends Object> LJIIZILJ;
    public final Lazy LJIJ;
    public InterfaceC1530150poQ LJIJI;
    public AbstractC1544040qAp LJIJJ;
    public InterfaceC1544050qAq LJIJJLI;
    public InterfaceC1543840qAV LJIL;
    public InterfaceC1543850qAW LJJ;
    public final int LJJI;

    public SifLoaderBuilder(String url, InterfaceC1541730q76 containerStrategy) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(containerStrategy, "containerStrategy");
        this.LIZ = url;
        this.LIZIZ = containerStrategy;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(24));
        this.LJFF = new ContextProviderFactory();
        this.LJIILIIL = true;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(91));
        this.LJJI = -1;
    }
}
