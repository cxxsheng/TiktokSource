package com.ss.android.ugc.aweme.top.view.impl;

import X.C1391150mCE;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class CKBeautyListViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final C1391150mCE b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final View h2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View i2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View j2() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final SimpleDraweeView k2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    public final TextView l2() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final View m2() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKBeautyListViewHolder(View view, C1391150mCE config) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = view;
        this.b = config;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1160));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1164));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1166));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1165));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1163));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1161));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1162));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1167));
    }
}
