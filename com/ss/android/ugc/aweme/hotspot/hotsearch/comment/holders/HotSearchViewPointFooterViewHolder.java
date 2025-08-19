package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import android.view.View;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HotSearchViewPointFooterViewHolder extends EzFooterViewHolder {
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void h2() {
        m2();
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        m2();
    }

    public final DoubleColorBallAnimationView l2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DoubleColorBallAnimationView) value;
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        ViewExtensionsKt.LJIIIIZZ(l2());
        l2().startAnimate();
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewExtensionsKt.makeGone((View) value);
    }

    public final void m2() {
        ViewExtensionsKt.makeGone(l2());
        l2().stopAnimate();
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ViewExtensionsKt.LJIIIIZZ((View) value);
    }

    public HotSearchViewPointFooterViewHolder() {
        super(R.layout.__res_0x7f0d1616, false);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 466));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 467));
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        if (z) {
            ViewExtensionsKt.makeGone(l2());
            l2().stopAnimate();
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ViewExtensionsKt.makeGone((View) value);
            return;
        }
        m2();
    }
}
