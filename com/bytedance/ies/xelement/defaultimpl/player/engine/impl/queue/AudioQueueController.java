package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue;

import X.C2200371AxM;
import X.C2349791Grm;
import X.C2349801Grn;
import X.C2349831Grq;
import X.InterfaceC2200461AxV;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200561Axf;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349811Gro;
import X.InterfaceC2349861Grt;
import X.InterfaceC2349871Gru;
import X.InterfaceC2349901Grx;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioQueueController implements InterfaceC2200461AxV, InterfaceC2349901Grx, InterfaceC2200561Axf {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(69));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 187));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(70));

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2349761Grj LJIILIIL() {
        return LIZIZ().LIZIZ;
    }

    @Override // X.InterfaceC2200461AxV
    public final PlayMode getPlayMode() {
        return LIZIZ().LIZJ;
    }

    public final C2349801Grn LIZIZ() {
        return (C2349801Grn) this.b.getValue();
    }

    public final C2349791Grm LIZJ() {
        return (C2349791Grm) this.c.getValue();
    }

    public final void LIZLLL() {
        ((AudioQueueListenerDispatcher) this.a.getValue()).LIZJ();
        LIZJ().LIZIZ();
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        c2349801GrnLIZIZ.LIZIZ = null;
        c2349801GrnLIZIZ.LIZLLL = null;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIIL() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null && interfaceC2349871Gru.LIZ(c2349801GrnLIZIZ.LIZIZ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIILJJIL() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null && interfaceC2349871Gru.LIZIZ(c2349801GrnLIZIZ.LIZIZ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final boolean LJIILL() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null && interfaceC2349871Gru.LIZJ(c2349801GrnLIZIZ.LIZIZ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ LJIJJLI() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null) {
            return interfaceC2349871Gru.LIZIZ(c2349801GrnLIZIZ.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ getCurrent() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null) {
            return interfaceC2349871Gru.LIZ(c2349801GrnLIZIZ.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2200461AxV
    public final InterfaceC2200501AxZ getNext() {
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349871Gru interfaceC2349871Gru = c2349801GrnLIZIZ.LIZLLL;
        if (interfaceC2349871Gru != null) {
            return interfaceC2349871Gru.LIZJ(c2349801GrnLIZIZ.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIIIZ(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        LIZJ().LJIIIZ(interceptor);
    }

    @Override // X.InterfaceC2200561Axf
    public final void LJIJI(InterfaceC2349811Gro interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        LIZJ().LJIJI(interceptor);
    }

    public final void LIZ(InterfaceC2349861Grt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((AudioQueueListenerDispatcher) this.a.getValue()).LIZ(listener);
    }

    @Override // X.InterfaceC2349901Grx
    public final void LJIJJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((AudioQueueListenerDispatcher) this.a.getValue()).LJIJJ(listener);
    }

    public final void LJ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        PlayMode playMode2 = LIZJ().LJIIIIZZ(playMode);
        c2349801GrnLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(playMode2, "playMode");
        c2349801GrnLIZIZ.LIZJ = playMode2;
        c2349801GrnLIZIZ.LIZLLL = C2349831Grq.LIZ(playMode2);
        c2349801GrnLIZIZ.LIZ.LJIILJJIL(playMode2);
    }

    public final void LJFF(InterfaceC2349761Grj interfaceC2349761Grj) {
        InterfaceC2200501AxZ interfaceC2200501AxZ;
        List<InterfaceC2200501AxZ> listLIZIZ;
        C2349801Grn c2349801GrnLIZIZ = LIZIZ();
        InterfaceC2349761Grj interfaceC2349761GrjLIZ = LIZJ().LIZ(interfaceC2349761Grj);
        c2349801GrnLIZIZ.LIZIZ = interfaceC2349761GrjLIZ;
        c2349801GrnLIZIZ.LIZ.LJIIJ(interfaceC2349761GrjLIZ);
        if (interfaceC2349761GrjLIZ != null && (listLIZIZ = interfaceC2349761GrjLIZ.LIZIZ()) != null) {
            interfaceC2200501AxZ = (InterfaceC2200501AxZ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, interfaceC2349761GrjLIZ.getCurrentIndex());
        } else {
            interfaceC2200501AxZ = null;
        }
        c2349801GrnLIZIZ.LIZ(interfaceC2200501AxZ);
    }

    @Override // X.InterfaceC2200461AxV
    public final void LJIILLIIL(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        LIZIZ().LIZ(LIZJ().LJIILL(interfaceC2200501AxZ, c2200371AxM));
    }
}
