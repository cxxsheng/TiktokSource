package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0Y11;
import X.C0Y8U;
import X.InterfaceC872300Y3t;
import X.InterfaceC873490Y8i;
import X.InterfaceC873500Y8j;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchMultiVideoSubHolder implements InterfaceC873500Y8j {
    public final RecyclerView a;
    public final View b;
    public C0Y11 c;
    public InterfaceC872300Y3t d;
    public final boolean e;
    public boolean f;
    public InterfaceC873490Y8i g;
    public final Lazy h;
    public final Lazy i;
    public Aweme j;
    public C0Y8U k;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        InterfaceC873490Y8i interfaceC873490Y8i = this.g;
        if (interfaceC873490Y8i != null) {
            interfaceC873490Y8i.LJJLI();
        }
    }

    public a0 LIZ() {
        return (a0) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public final boolean LJJZZI() {
        if (this.e && this.f) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC873680Y9b
    public void LJIIIIZZ() {
        if (this.e) {
            this.f = false;
        }
        LIZ().LJIJ();
        InterfaceC873490Y8i interfaceC873490Y8i = this.g;
        if (interfaceC873490Y8i != null) {
            interfaceC873490Y8i.LJIIIIZZ();
        }
        C0Y11 c0y11 = this.c;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public void LJIIIZ() {
        if (this.e) {
            this.f = false;
        }
        LIZ().LJIJ();
        InterfaceC873490Y8i interfaceC873490Y8i = this.g;
        if (interfaceC873490Y8i != null) {
            interfaceC873490Y8i.pauseAll();
        }
        C0Y11 c0y11 = this.c;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public void LJJLIIIJLJLI() {
        if (this.e) {
            this.f = true;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y8h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ().LJIILL();
            }
        });
        C0Y11 c0y11 = this.c;
        if (c0y11 != null) {
            c0y11.IU(this.j);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        if (this.e) {
            this.f = false;
        }
        LIZ().LIZ();
        InterfaceC873490Y8i interfaceC873490Y8i = this.g;
        if (interfaceC873490Y8i != null) {
            interfaceC873490Y8i.pauseAll();
        }
        C0Y11 c0y11 = this.c;
        if (c0y11 != null) {
            c0y11.jb();
        }
    }

    public SearchMultiVideoSubHolder(RecyclerView listView, View itemView, C0Y11 c0y11, InterfaceC872300Y3t interfaceC872300Y3t, boolean z) {
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = listView;
        this.b = itemView;
        this.c = c0y11;
        this.d = interfaceC872300Y3t;
        this.e = z;
        this.f = !z;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 180));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 179));
    }
}
