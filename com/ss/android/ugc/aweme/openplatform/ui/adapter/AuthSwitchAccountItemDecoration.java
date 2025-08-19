package com.ss.android.ugc.aweme.openplatform.ui.adapter;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AuthSwitchAccountItemDecoration extends RecyclerView.ItemDecoration {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(159));
    public float b;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        if (this.b == 0.0f) {
            this.b = UIUtils.dip2Px(parent.getContext(), 0.5f);
        }
        int childCount = parent.getChildCount() - 1;
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
            c.drawRect(parent.getPaddingLeft() + 0.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + 0.0f, (parent.getWidth() - parent.getPaddingRight()) + 0.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + this.b, (Paint) this.a.getValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
    }
}
