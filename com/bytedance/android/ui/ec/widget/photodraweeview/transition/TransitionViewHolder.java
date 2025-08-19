package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import X.C20577815Xh;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class TransitionViewHolder extends RecyclerView.ViewHolder implements TransitionListener {
    public final View view;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionBegin(int i) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public void onTransitionEnd(int i) {
    }

    public final View getView() {
        return this.view;
    }

    public final TransitionLayout getTransitionLayout() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionLayout");
        return (TransitionLayout) view;
    }

    public TransitionViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TransitionLayout transitionLayout = new TransitionLayout(context, null, 0);
        transitionLayout.addView(view, -1, -1);
        TransitionPhotoDraweeView transitionPhotoDraweeViewLIZ = C20577815Xh.LIZ(view);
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
