package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0ZIV;
import Y.ASListenerS12S0100000_21;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class b0 implements RecyclerViewAbstract {
    public final RecyclerView LIZ;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LIZIZ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LIZLLL() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJII() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIIIZZ(int i) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIILL() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIZILJ(int i) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final boolean LJIJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIJI(Runnable runnable) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final boolean canScrollVertically() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getFirstVisibleItemPosition() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getPaddingTop() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final RecyclerView getRecyclerView() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIJJI() {
        return RecyclerViewAbstract.DefaultImpls.getLastCompletelyVisibleItemPosition(this);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int computeVerticalScrollOffset() {
        return this.LIZ.computeVerticalScrollOffset();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final Context getContext() {
        return RecyclerViewAbstract.DefaultImpls.getContext(this);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getOrientation() {
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getOrientation() == 0) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJI(OnScrollListenerOnce onScrollListenerOnce) {
        RecyclerViewAbstract.DefaultImpls.addOnScrollListenerOnce(this, onScrollListenerOnce);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIL(w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public b0(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = recyclerView;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        runnable.run();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIJ(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.removeOnLayoutChangeListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILIIL(C0ZIV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.addOnLayoutChangeListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILLIIL(w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.addOnScrollListener(new ASListenerS12S0100000_21(listener, 11));
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIIZ(a0.b runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LIZ.getItemAnimator() != null) {
            RecyclerView.ItemAnimator itemAnimator = this.LIZ.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator);
            itemAnimator.isRunning(new c0(runnable));
            return;
        }
        runnable.run();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0) {
        RecyclerViewAbstract.DefaultImpls.LIZ(map, function0);
    }
}
