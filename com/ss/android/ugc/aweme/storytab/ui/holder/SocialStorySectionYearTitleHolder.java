package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C1D0K;
import X.C2253121D0p;
import X.C2253271D1e;
import X.InterfaceC2253341D1l;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class SocialStorySectionYearTitleHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C1D0K> {
    public final Lazy a;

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

    @Override // X.InterfaceC2253341D1l
    public final void LLFFF(int i, C1D0K c1d0k) {
        C1D0K data = c1d0k;
        Intrinsics.checkNotNullParameter(data, "data");
        TextView textView = (TextView) this.a.getValue();
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(data.LIZ);
            sb.append(" 年");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialStorySectionYearTitleHolder(View view, C2253121D0p socialTabContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 585));
        this.a = lazy;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ViewGroup.LayoutParams(-1, -2));
        View view2 = (View) lazy.getValue();
        if (view2 != null) {
            LayoutParamExtensionsKt.LJII((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - Math.max(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - (C2253271D1e.LIZ() * 2), 1)) - C2253271D1e.LIZ(), view2);
        }
        View view3 = (View) lazy.getValue();
        if (view3 != null) {
            LayoutParamExtensionsKt.setLayoutMarginBottom(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - C2253271D1e.LIZ());
        }
    }
}
