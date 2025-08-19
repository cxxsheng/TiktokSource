package com.bytedance.android.livesdk.overscroll.adapters;

import X.InterfaceC2383701ICv;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes49.dex */
public class RecyclerViewOverScrollDecorAdapter implements IOverScrollDecoratorAdapter {
    public final RecyclerView a;
    public final InterfaceC2383701ICv b;

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final View getView() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final boolean LIZ() {
        if (this.b.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter
    public final boolean LIZIZ() {
        if (this.b.LIZIZ()) {
            return true;
        }
        return false;
    }

    public RecyclerViewOverScrollDecorAdapter(RecyclerView recyclerView) {
        int orientation;
        this.a = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                orientation = ((StaggeredGridLayoutManager) layoutManager).getOrientation();
            } else {
                throw new IllegalArgumentException("Recycler views with custom layout managers are not supported by this adapter out of the box.Try implementing and providing an explicit 'impl' parameter to the other c'tors, or otherwise create a custom adapter subclass of your own.");
            }
        } else {
            orientation = ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (orientation == 0) {
            this.b = new InterfaceC2383701ICv() { // from class: X.1ICt
                @Override // X.InterfaceC2383701ICv
                public final boolean LIZ() {
                    return !this.LIZ.a.canScrollHorizontally(1);
                }

                @Override // X.InterfaceC2383701ICv
                public final boolean LIZIZ() {
                    return !this.LIZ.a.canScrollHorizontally(-1);
                }
            };
        } else {
            this.b = new InterfaceC2383701ICv() { // from class: X.1ICu
                @Override // X.InterfaceC2383701ICv
                public final boolean LIZ() {
                    return !this.LIZ.a.canScrollVertically(1);
                }

                @Override // X.InterfaceC2383701ICv
                public final boolean LIZIZ() {
                    return !this.LIZ.a.canScrollVertically(-1);
                }
            };
        }
    }
}
