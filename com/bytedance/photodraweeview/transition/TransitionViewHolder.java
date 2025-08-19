package com.bytedance.photodraweeview.transition;

import X.C20792616Hx;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class TransitionViewHolder extends RecyclerView.ViewHolder implements TransitionListener {
    public final View view;

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
    }

    public final View getView() {
        return this.view;
    }

    public final TransitionLayout getTransitionLayout() {
        View view = this.itemView;
        if (view != null) {
            return (TransitionLayout) view;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.photodraweeview.transition.TransitionLayout");
    }

    public TransitionViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        TransitionLayout transitionLayout = new TransitionLayout(context);
        transitionLayout.addView(view, -1, -1);
        TransitionPhotoDraweeView transitionPhotoDraweeViewLIZ = C20792616Hx.LIZ(view);
        if (transitionPhotoDraweeViewLIZ != null) {
            transitionPhotoDraweeViewLIZ.setHorizontalNestedScrollEnabled(true);
            transitionLayout.setDelegateDragTransitionView(transitionPhotoDraweeViewLIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(transitionLayout, new RecyclerView.LayoutParams(-1, -1));
        super(transitionLayout);
        this.view = view;
        getTransitionLayout().addTransitionListener(this);
    }
}
