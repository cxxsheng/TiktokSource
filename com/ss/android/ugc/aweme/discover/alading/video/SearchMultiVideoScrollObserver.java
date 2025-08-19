package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0Y9X;
import X.InterfaceC873680Y9b;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMultiVideoScrollObserver extends C0Y9X {
    public final InterfaceC873680Y9b k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9341m;
    public final Lazy n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return "SearchMultiVideoScrollObserver";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        return this.k.LJJLIIIJLLLLLLLZ();
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        super.LJIJ();
        this.k.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ = this.k.LJJLIIIJLLLLLLLZ();
        if (viewLJJLIIIJLLLLLLLZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.f9341m.getValue());
            ((Rect) this.n.getValue()).set(((int[]) this.f9341m.getValue())[0], ((int[]) this.f9341m.getValue())[1], ((int[]) this.f9341m.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.f9341m.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        }
        return (Rect) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJ(int i) {
        if (this.o) {
            super.LJJIIJ(i);
        }
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        super.LJIJJLI(i);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y9Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.k.LJJLIIIJLJLI();
            }
        });
    }

    @Override // X.C0Y9X, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        super.LJJI(i);
        if (i != 0 && i != 1) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y9Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.k.LJJLIIIJLJLI();
            }
        });
    }

    public SearchMultiVideoScrollObserver(InterfaceC873680Y9b videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.k = videoView;
        this.f9341m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(173));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(174));
        this.o = true;
    }
}
