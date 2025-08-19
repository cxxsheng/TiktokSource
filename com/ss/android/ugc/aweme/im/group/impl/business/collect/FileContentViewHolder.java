package com.ss.android.ugc.aweme.im.group.impl.business.collect;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileContentViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    public final View h2() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileContentViewHolder(ViewGroup viewGroup, Fragment fragment) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d17f2, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 484));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 481));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 482));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 483));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(fragment, 485));
    }
}
