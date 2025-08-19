package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0Y8U;
import X.InterfaceC873500Y8j;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMultiVideoHolder implements C0Y8U {
    public final View a;
    public final boolean b;
    public a0 c;
    public int d;
    public boolean f;
    public boolean g;
    public boolean i;
    public InterfaceC873500Y8j j;
    public boolean e = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 178));

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // X.C0Y8U
    public final void xd() {
        this.g = true;
    }

    @Override // X.C0Y8U
    public final boolean Hl() {
        return this.g;
    }

    @Override // X.C0Y8U
    public final InterfaceC873500Y8j RQ() {
        return this.j;
    }

    @Override // X.C0Y8U
    public final boolean XG() {
        return this.f;
    }

    @Override // X.C0Y8U
    public final boolean getActive() {
        return this.e;
    }

    @Override // X.C0Y8U
    public final int getRank() {
        return this.d;
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        releaseMedia();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        LJIIIIZZ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        InterfaceC873500Y8j interfaceC873500Y8j = this.j;
        if (interfaceC873500Y8j != null) {
            interfaceC873500Y8j.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        InterfaceC873500Y8j interfaceC873500Y8j = this.j;
        if (interfaceC873500Y8j != null) {
            interfaceC873500Y8j.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        InterfaceC873500Y8j interfaceC873500Y8j = this.j;
        if (interfaceC873500Y8j != null) {
            interfaceC873500Y8j.LJJLI();
        }
    }

    @Override // X.C0Y8U
    public final ScrollStateObserver n2() {
        return LIZ();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        LJJLI();
        this.g = false;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC873500Y8j interfaceC873500Y8j = this.j;
        if (interfaceC873500Y8j != null) {
            interfaceC873500Y8j.releaseMedia();
        }
    }

    public final SearchMultiVideoScrollObserver LIZ() {
        return (SearchMultiVideoScrollObserver) this.h.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        InterfaceC873500Y8j interfaceC873500Y8j = this.j;
        if (interfaceC873500Y8j != null) {
            return interfaceC873500Y8j.LJJLIIIJLLLLLLLZ();
        }
        return null;
    }

    @Override // X.C0Y8W
    public final void LJLJJI() {
        SearchMultiVideoScrollObserver searchMultiVideoScrollObserverLIZ = LIZ();
        if (searchMultiVideoScrollObserverLIZ != null) {
            searchMultiVideoScrollObserverLIZ.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        if (this.e) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            SearchMediaCenter.LIZLLL(this);
            InterfaceC873500Y8j interfaceC873500Y8j = this.j;
            if (interfaceC873500Y8j != null) {
                interfaceC873500Y8j.LJJLIIIJLJLI();
            }
        }
    }

    @Override // X.C0Y8U
    public final void Qf(SearchMultiVideoAladdinCard searchMultiVideoAladdinCard) {
        this.j = searchMultiVideoAladdinCard;
    }

    @Override // X.C0Y8U
    public final void setActive(boolean z) {
        this.e = z;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.i = false;
        SearchMediaCenter.LIZ.LJIJ(this);
        if (this.b) {
            releaseMedia();
        }
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.LJIJJ(LIZ());
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.i = true;
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.LJIJI(LIZ());
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y8K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 a0Var2 = this.a.c;
                if (a0Var2 != null) {
                    a0Var2.LJII();
                }
            }
        });
    }

    @Override // X.C0Y8U
    public final void setRank(int i) {
        SearchMultiVideoScrollObserver searchMultiVideoScrollObserverLIZ = LIZ();
        Intrinsics.checkNotNull(searchMultiVideoScrollObserverLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver");
        searchMultiVideoScrollObserverLIZ.l = i;
        if (this.i) {
            a0 a0Var = this.c;
            if (a0Var != null) {
                a0Var.LJIJJ(LIZ());
            }
            a0 a0Var2 = this.c;
            if (a0Var2 != null) {
                a0Var2.LJIJI(LIZ());
            }
        }
        this.d = i;
    }

    public SearchMultiVideoHolder(View view, a0 a0Var, boolean z) {
        this.a = view;
        this.b = z;
        this.c = a0Var;
    }
}
