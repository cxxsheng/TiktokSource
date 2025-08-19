package com.ss.android.ugc.aweme.ml.video.panel.viewholder;

import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzListFooterViewHolderConst extends EzFooterViewHolder {
    public final Lazy c;
    public final Lazy d;

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void k2() {
        View view = (View) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-vAnim>(...)");
        ViewExtensionsKt.LJIIIIZZ(view);
    }

    public EzListFooterViewHolderConst() {
        super(R.layout.__res_0x7f0d22e7, false);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 535));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 536));
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void h2() {
        View view = (View) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-tvText>(...)");
        ViewExtensionsKt.makeGone(view);
        View view2 = (View) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-vAnim>(...)");
        ViewExtensionsKt.makeGone(view2);
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void i2() {
        View view = (View) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-tvText>(...)");
        ViewExtensionsKt.makeGone(view);
        View view2 = (View) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-vAnim>(...)");
        ViewExtensionsKt.makeGone(view2);
    }

    @Override // com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder
    public final void j2(boolean z) {
        View view = (View) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-vAnim>(...)");
        ViewExtensionsKt.makeGone(view);
        if (z) {
            View view2 = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-tvText>(...)");
            ViewExtensionsKt.makeGone(view2);
        } else {
            View view3 = (View) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-tvText>(...)");
            ViewExtensionsKt.LJIIIIZZ(view3);
            ((TextView) this.c.getValue()).setText("暂时没有更多了");
        }
    }
}
