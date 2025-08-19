package com.ss.android.ugc.aweme.alading.live;

import X.C0Y82;
import X.InterfaceC871950Y2k;
import X.InterfaceC873080Y6t;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchMediaItemPlayHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveItemViewHolder implements InterfaceC873080Y6t {
    public final SearchLiveCoreOld a;
    public final Lazy b;
    public final Lazy c;
    public InterfaceC871950Y2k d;

    @Override // X.InterfaceC873080Y6t
    public final SearchVideoDataProvider T0() {
        return null;
    }

    @Override // X.InterfaceC873080Y6t
    public final InterfaceC871950Y2k LJJJJL() {
        return this.d;
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        LIZ().LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        LIZ().LJIIIZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        LIZ().LJJLI();
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        LIZ().onDestroy();
    }

    public final SearchMediaItemPlayHelper LIZ() {
        return (SearchMediaItemPlayHelper) this.b.getValue();
    }

    @Override // X.InterfaceC873080Y6t
    public final C0Y82 LLJL() {
        return (C0Y82) this.c.getValue();
    }

    @Override // X.InterfaceC873080Y6t
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.d = interfaceC871950Y2k;
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        LIZ().LJLJLLL(j);
    }

    public SearchLiveItemViewHolder(SearchLiveCoreOld liveHolder) {
        Intrinsics.checkNotNullParameter(liveHolder, "liveHolder");
        this.a = liveHolder;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 4));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 3));
    }
}
