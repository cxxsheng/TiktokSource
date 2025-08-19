package com.ss.android.ugc.aweme.commercialize.profile.impl;

import X.C11B4;
import X.InterfaceC19353910gw;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AbsProfileAdBottomLayout implements InterfaceC19353910gw, View.OnClickListener {
    public final LinearLayout a;
    public final Lazy b;
    public final Lazy c;
    public Context d;
    public Aweme e;
    public C11B4 f;

    public final TextView LIZ() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public AbsProfileAdBottomLayout(LinearLayout adBottomLayout) {
        Intrinsics.checkNotNullParameter(adBottomLayout, "adBottomLayout");
        this.a = adBottomLayout;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 481));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 480));
    }
}
