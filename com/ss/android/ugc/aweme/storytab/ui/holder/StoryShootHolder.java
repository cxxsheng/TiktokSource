package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C1D0E;
import X.C2253121D0p;
import X.C2253271D1e;
import X.InterfaceC2253341D1l;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryShootHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C1D0E> {
    public final C2253121D0p a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC2253341D1l
    public final void LJLJJL() {
    }

    @Override // X.InterfaceC2253341D1l
    public final RecyclerView.ViewHolder LLZZJLIL() {
        return this;
    }

    @Override // X.InterfaceC2253341D1l
    public final void onAttachedToWindow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryShootHolder(View view, C2253121D0p socialTabContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(view, 883));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 752));
        FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) lazy.getValue();
        if (fixedRatioFrameLayout != null) {
            fixedRatioFrameLayout.setWhRatio(1.0f);
        }
    }

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, C1D0E data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TextView textView = (TextView) this.c.getValue();
        if (textView != null) {
            String strLJI = C2253271D1e.LIZIZ().LJI();
            if (strLJI == null) {
                strLJI = BrandService.INSTANCE.getString("拍{social_brand}");
            }
            textView.setText(strLJI);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS932S0100000_48(this, 472));
    }
}
