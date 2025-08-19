package com.ss.android.ugc.aweme.storytab.ui.holder;

import X.C1D0F;
import X.C2253121D0p;
import X.InterfaceC2253341D1l;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SocialStorySectionDateHolder extends RecyclerView.ViewHolder implements InterfaceC2253341D1l<C1D0F> {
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
    public final void LLFFF(int i, C1D0F c1d0f) {
        C1D0F data = c1d0f;
        Intrinsics.checkNotNullParameter(data, "data");
        int i2 = data.LJ + 1;
        TextView textView = (TextView) this.a.getValue();
        if (textView != null) {
            textView.setText(String.valueOf(i2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialStorySectionDateHolder(View view, C2253121D0p socialTabContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 584));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ViewGroup.LayoutParams(-1, -2));
    }
}
