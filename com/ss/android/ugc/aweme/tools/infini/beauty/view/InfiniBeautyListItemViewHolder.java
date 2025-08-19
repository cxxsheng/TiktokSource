package com.ss.android.ugc.aweme.tools.infini.beauty.view;

import X.C962200b2N;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfiniBeautyListItemViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final View h2() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View i2() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final SimpleDraweeView j2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final DmtTextView k2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBeautyListItemViewHolder(View view, C962200b2N config) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = view;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 835));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 839));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 841));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 838));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 836));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 837));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 840));
    }
}
