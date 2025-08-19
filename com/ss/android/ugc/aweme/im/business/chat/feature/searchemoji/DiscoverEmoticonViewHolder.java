package com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji;

import X.InterfaceC2155408Pt;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DiscoverEmoticonViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC2155408Pt a;
    public final Lazy b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverEmoticonViewHolder(View itemView, InterfaceC2155408Pt clickProxy) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickProxy, "clickProxy");
        this.a = clickProxy;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 375));
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.c = ZoomUtils.LJI(context, 68);
    }
}
