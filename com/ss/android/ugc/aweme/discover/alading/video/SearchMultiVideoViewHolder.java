package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0Y8U;
import X.InterfaceC872300Y3t;
import X.InterfaceC873500Y8j;
import android.view.View;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchMultiVideoViewHolder extends AbsSearchViewHolder implements C0Y8U {
    public InterfaceC872300Y3t h;
    public a0 i;
    public final boolean j;
    public final Lazy k;

    public /* synthetic */ SearchMultiVideoViewHolder() {
        throw null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0Y8U
    public final ScrollStateObserver n2() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final boolean o2() {
        return true;
    }

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final a0 l2() {
        return this.i;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        s2().LJIIIIZZ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        s2().LJIIIZ();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        s2().LJJLI();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        s2().LJJLIIIJLJLI();
    }

    @Override // X.C0Y8W
    public final void LJLJJI() {
        s2().LJLJJI();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        s2().onDestroy();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        s2().onPause();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        s2().onResume();
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        s2().releaseMedia();
    }

    @Override // X.C0Y8U
    public final void xd() {
        s2().xd();
    }

    @Override // X.C0Y8U
    public final boolean Hl() {
        return s2().Hl();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return s2().LJJLIIIJLLLLLLLZ();
    }

    @Override // X.C0Y8U
    public final InterfaceC873500Y8j RQ() {
        return s2().RQ();
    }

    @Override // X.C0Y8U
    public final boolean XG() {
        return s2().XG();
    }

    @Override // X.C0Y8U
    public final boolean getActive() {
        return s2().getActive();
    }

    @Override // X.C0Y8U
    public final int getRank() {
        return s2().getRank();
    }

    public C0Y8U s2() {
        return (C0Y8U) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final void r2(a0 a0Var) {
        this.i = a0Var;
    }

    @Override // X.C0Y8U
    public final void Qf(SearchMultiVideoAladdinCard searchMultiVideoAladdinCard) {
        s2().Qf(searchMultiVideoAladdinCard);
    }

    @Override // X.C0Y8U
    public final void setActive(boolean z) {
        s2().setActive(z);
    }

    @Override // X.C0Y8U
    public final void setRank(int i) {
        s2().setRank(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        s2().onViewAttachedToWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        s2().onViewDetachedFromWindow(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMultiVideoViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = interfaceC872300Y3t;
        this.i = a0Var;
        this.j = z;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 22));
    }
}
