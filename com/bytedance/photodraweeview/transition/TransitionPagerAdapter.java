package com.bytedance.photodraweeview.transition;

import X.C20791716Ho;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.photodraweeview.IRestoreTransitionProvider;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionLayout;
import com.bytedance.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class TransitionPagerAdapter<T extends TransitionViewHolder> extends RecyclerView.Adapter<T> implements OnPageSelectedListener {
    public boolean a;
    public boolean b;
    public TransitionListener c;
    public IRestoreTransitionProvider f;
    public int g;
    public RecyclerView h;
    public final ArrayList<TransitionListener> d = new ArrayList<>();
    public final HashSet<TransitionViewHolder> e = new HashSet<>();
    public final Rect i = new Rect();
    public final C20791716Ho j = new TransitionListener() { // from class: X.16Ho
        @Override // com.bytedance.photodraweeview.transition.TransitionListener
        public final void onTransitionBegin(int i) {
            this.a.getInternalTransitionListener().onTransitionBegin(i);
        }

        @Override // com.bytedance.photodraweeview.transition.TransitionListener
        public final void onTransitionEnd(int i) {
            this.a.getInternalTransitionListener().onTransitionEnd(i);
            if (i == 0) {
                this.a.setEnterAnimationRunning(false);
            }
        }

        @Override // com.bytedance.photodraweeview.transition.TransitionListener
        public final void onTransitionChanged(int i, float f) {
            this.a.getInternalTransitionListener().onTransitionChanged(i, f);
        }
    };

    public void onDestroy() {
    }

    public void onPageSelected(int i) {
    }

    public void onPageUnselected(int i) {
    }

    public final int getDismissAnimationType$photodraweeview_release() {
        return this.g;
    }

    public final IRestoreTransitionProvider getRestoreTransitionProvider$photodraweeview_release() {
        return this.f;
    }

    public final boolean isEnterAnimationRunning() {
        return this.b;
    }

    public final TransitionListener getInternalTransitionListener() {
        TransitionListener transitionListener = this.c;
        if (transitionListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("internalTransitionListener");
        }
        return transitionListener;
    }

    public final void setDismissAnimationType$photodraweeview_release(int i) {
        this.g = i;
    }

    public final void setEnterAnimationRunning(boolean z) {
        this.b = z;
    }

    public final void setRestoreTransitionProvider$photodraweeview_release(IRestoreTransitionProvider iRestoreTransitionProvider) {
        this.f = iRestoreTransitionProvider;
    }

    public final void setInternalTransitionListener(TransitionListener transitionListener) {
        Intrinsics.checkNotNullParameter(transitionListener, "<set-?>");
        this.c = transitionListener;
    }

    public final void addTransitionListener(TransitionListener transitionListener) {
        Intrinsics.checkNotNullParameter(transitionListener, "transitionListener");
        this.d.add(transitionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.h = recyclerView;
    }

    public final void removeTransitionListener(TransitionListener transitionListener) {
        Intrinsics.checkNotNullParameter(transitionListener, "transitionListener");
        this.d.remove(transitionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(T holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow((TransitionPagerAdapter<T>) holder);
        Iterator<TransitionListener> it = this.d.iterator();
        while (it.hasNext()) {
            holder.getTransitionLayout().removeTransitionListener(it.next());
        }
        holder.getTransitionLayout().removeTransitionListener(this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(T holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((TransitionPagerAdapter<T>) holder);
        this.e.add(holder);
        Iterator<TransitionListener> it = this.d.iterator();
        while (it.hasNext()) {
            holder.getTransitionLayout().addTransitionListener(it.next());
        }
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        }
        holder.getTransitionLayout().setPos(recyclerView.getChildAdapterPosition(holder.itemView));
        holder.getTransitionLayout().setRestoreTransitionProvider(this.f);
        holder.getTransitionLayout().setDismissAnimationType(this.g);
        holder.getTransitionLayout().addTransitionListener(this.j);
        if (this.a) {
            this.a = false;
            final TransitionLayout transitionLayout = holder.getTransitionLayout();
            final Rect startRect = this.i;
            transitionLayout.getClass();
            Intrinsics.checkNotNullParameter(startRect, "startRect");
            if (!transitionLayout.h.isRunning()) {
                TimonTransmit.android_view_View_post(transitionLayout, new Runnable() { // from class: X.16Hp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TransitionLayout transitionLayout2 = transitionLayout;
                        transitionLayout2.j = 0;
                        transitionLayout2.a.set(startRect);
                        transitionLayout.setEnterTransitionStartRect(startRect);
                        transitionLayout.h.start();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    public final void setEnterAnimationParams$photodraweeview_release(int i, Rect startRect) {
        Intrinsics.checkNotNullParameter(startRect, "startRect");
        if (i >= getItemCount()) {
            return;
        }
        this.a = true;
        this.b = true;
        this.i.set(startRect);
    }
}
