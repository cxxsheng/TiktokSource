package com.ss.android.ugc.aweme.im.group.impl.business.collect.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatFileViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public String f;
    public Function1<? super FileContent, Unit> g;

    public final DuxTextView h2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatFileViewHolder(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d16d3, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 490));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 491));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 492));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 489));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 488));
    }
}
