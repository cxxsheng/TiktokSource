package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import X.C0DS7;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class TransitionPagerAdapter<T extends TransitionViewHolder> extends RecyclerView.Adapter<T> {
    public View enterAnimLayout;
    public boolean hideViewBeforeEnterAnim;
    public TransitionListener internalTransitionListener;
    public boolean isEnterAnimationRunning;
    public boolean needEnterAnimation;
    public RecyclerView recyclerView;
    public final ArrayList<TransitionListener> transitionListeners = new ArrayList<>();
    public final HashSet<TransitionViewHolder> holders = new HashSet<>();
    public SparseArray<Rect> transitionStartRectMap = new SparseArray<>();
    public Rect startRect = new Rect();
    public final C0DS7 transitionListener = new TransitionListener(this) { // from class: X.0DS7
        public final /* synthetic */ TransitionPagerAdapter<T> a;

        {
            this.a = this;
        }

        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
        public final void onTransitionBegin(int i) {
            View view;
            TransitionListener internalTransitionListener = this.a.getInternalTransitionListener();
            if (internalTransitionListener != null) {
                internalTransitionListener.onTransitionBegin(i);
            }
            if (this.a.getHideViewBeforeEnterAnim() && i == 0 && (view = this.a.enterAnimLayout) != null) {
                view.setVisibility(0);
            }
        }

        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
        public final void onTransitionEnd(int i) {
            TransitionListener internalTransitionListener = this.a.getInternalTransitionListener();
            if (internalTransitionListener != null) {
                internalTransitionListener.onTransitionEnd(i);
            }
            if (i == 0) {
                this.a.setEnterAnimationRunning(false);
            }
        }

        @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
        public final void onTransitionChanged(int i, float f) {
            TransitionListener internalTransitionListener = this.a.getInternalTransitionListener();
            if (internalTransitionListener != null) {
                internalTransitionListener.onTransitionChanged(i, f);
            }
        }
    };

    public void onDestroy() {
    }

    private final Rect getStartRect() {
        return this.startRect;
    }

    public final boolean getHideViewBeforeEnterAnim() {
        return this.hideViewBeforeEnterAnim;
    }

    public final TransitionListener getInternalTransitionListener() {
        return this.internalTransitionListener;
    }

    public final boolean isEnterAnimationRunning() {
        return this.isEnterAnimationRunning;
    }

    public final void setEnterAnimationRunning(boolean z) {
        this.isEnterAnimationRunning = z;
    }

    public final void setHideViewBeforeEnterAnim(boolean z) {
        this.hideViewBeforeEnterAnim = z;
    }

    public final void setInternalTransitionListener(TransitionListener transitionListener) {
        this.internalTransitionListener = transitionListener;
    }

    private final void setStartRect(Rect rect) {
        this.startRect.set(rect);
    }

    public final void addTransitionListener(TransitionListener transitionListener) {
        Intrinsics.checkNotNullParameter(transitionListener, "transitionListener");
        this.transitionListeners.add(transitionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerView = recyclerView;
    }

    public final void removeTransitionListener(TransitionListener transitionListener) {
        Intrinsics.checkNotNullParameter(transitionListener, "transitionListener");
        this.transitionListeners.remove(transitionListener);
    }

    public final void setOnScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(T holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow((TransitionPagerAdapter<T>) holder);
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            holder.getTransitionLayout().removeTransitionListener(it.next());
        }
        holder.getTransitionLayout().removeTransitionListener(this.transitionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(T holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((TransitionPagerAdapter<T>) holder);
        this.holders.add(holder);
        Iterator<TransitionListener> it = this.transitionListeners.iterator();
        while (it.hasNext()) {
            holder.getTransitionLayout().addTransitionListener(it.next());
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(holder.itemView);
        TransitionLayout transitionLayout = holder.getTransitionLayout();
        Rect rect = this.transitionStartRectMap.get(childAdapterPosition, new Rect());
        Intrinsics.checkNotNullExpressionValue(rect, "get(...)");
        transitionLayout.setStartRect(rect);
        holder.getTransitionLayout().addTransitionListener(this.transitionListener);
        if (this.needEnterAnimation) {
            this.needEnterAnimation = false;
            holder.getTransitionLayout().startEnterTransition(getStartRect());
            TransitionLayout transitionLayout2 = holder.getTransitionLayout();
            this.enterAnimLayout = transitionLayout2;
            if (this.hideViewBeforeEnterAnim && transitionLayout2 != null) {
                transitionLayout2.setVisibility(4);
            }
        }
    }

    public final void setEnterAnimationParams(int i, Rect startRect) {
        Intrinsics.checkNotNullParameter(startRect, "startRect");
        if (i >= getItemCount()) {
            return;
        }
        this.transitionStartRectMap.put(i, startRect);
        this.needEnterAnimation = true;
        this.isEnterAnimationRunning = true;
        setStartRect(startRect);
    }
}
