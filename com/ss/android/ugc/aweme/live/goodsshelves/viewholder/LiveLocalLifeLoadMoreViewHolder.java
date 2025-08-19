package com.ss.android.ugc.aweme.live.goodsshelves.viewholder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveLocalLifeLoadMoreViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalLifeLoadMoreViewHolder(View itemView) {
        ViewGroup viewGroup;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(652));
        this.a = lazy;
        if ((itemView instanceof FrameLayout) && (viewGroup = (ViewGroup) itemView) != null) {
            View view = (View) lazy.getValue();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            viewGroup.addView(view, layoutParams);
        }
    }
}
