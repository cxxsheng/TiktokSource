package com.ss.android.ugc.aweme.im.service.rips;

import X.C1860220yOn;
import X.C1860870yPq;
import X.InterfaceC1857280yK3;
import X.InterfaceC1857730yKm;
import X.InterfaceC1861800yRL;
import X.InterfaceC1861840yRP;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class SessionInteract implements InterfaceC1857280yK3 {
    public final String a;
    public final int b;
    public long c;
    public InterfaceC1857730yKm d;
    public WeakReference<InterfaceC1861800yRL> e;
    public boolean f;
    public int g;

    public abstract InterfaceC1857730yKm LJII();

    public void LJIILLIIL(C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
    }

    public void LJIIL() {
        this.d = null;
        LJIIJ();
    }

    public InterfaceC1857730yKm LJIIJ() {
        InterfaceC1857730yKm interfaceC1857730yKm = this.d;
        if (interfaceC1857730yKm != null) {
            Intrinsics.checkNotNull(interfaceC1857730yKm);
            return interfaceC1857730yKm;
        }
        InterfaceC1857730yKm interfaceC1857730yKmLJII = LJII();
        this.d = interfaceC1857730yKmLJII;
        return interfaceC1857730yKmLJII;
    }

    public final void LJIIZILJ() {
        InterfaceC1861800yRL interfaceC1861800yRL;
        InterfaceC1861840yRP interfaceC1861840yRPLIZ;
        WeakReference<InterfaceC1861800yRL> weakReference = this.e;
        if (weakReference != null && (interfaceC1861800yRL = weakReference.get()) != null && (interfaceC1861840yRPLIZ = interfaceC1861800yRL.LIZ()) != null) {
            interfaceC1861840yRPLIZ.LIZ(this);
        }
    }

    public final int LJIIIZ() {
        UnreadState unreadStateLIZIZ;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ2 != null && unreadStateLIZIZ2.LIZLLL() > 0 && (unreadStateLIZIZ = LJIIJ().LIZIZ()) != null && (unreadStyleLIZJ = unreadStateLIZIZ.LIZJ()) != null) {
            int i = C1860870yPq.LIZ[unreadStyleLIZJ.ordinal()];
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                }
            }
            return i2;
        }
        return 0;
    }

    public final void LJIIIIZZ(SessionInteract sessionInteract) {
        Intrinsics.checkNotNullParameter(sessionInteract, "sessionInteract");
        this.g = sessionInteract.g;
    }

    public final void LJIIJJI(InterfaceC1861800yRL interactContext) {
        Intrinsics.checkNotNullParameter(interactContext, "interactContext");
        this.e = new WeakReference<>(interactContext);
        this.d = null;
        LJIIJ();
    }

    public void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.g = i;
    }

    public void LJIILL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.f = false;
    }

    public SessionInteract(String id, int i, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = id;
        this.b = i;
        this.c = j;
        this.g = -1;
    }

    public void LJIILIIL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.f = true;
        this.g = i;
        NoticeSessionUtilsKt.LIZJ("SessionInteract_onSessionShowMob", new ALambdaS561S0200000_36(this, mobContext, 153), true);
    }
}
