package com.ss.android.ugc.aweme.feed.danmaku.ui;

import android.widget.TextView;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class DanmakuListStatusViewHolder extends EzFooterViewHolder {
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void h2() {
        o2();
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        o2();
    }

    public final DoubleColorBallAnimationView l2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    public final TextView m2() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        ViewExtensionsKt.LJIIIIZZ(l2());
        l2().startAnimate();
        ViewExtensionsKt.makeGone(m2());
    }

    public final void o2() {
        ViewExtensionsKt.makeGone(l2());
        l2().stopAnimate();
        ViewExtensionsKt.LJIIIIZZ(m2());
    }

    public DanmakuListStatusViewHolder() {
        super(R.layout.__res_0x7f0d1145, false);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 348));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 349));
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        o2();
    }
}
