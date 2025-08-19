package com.bytedance.android.shopping.feed.viewholder;

import X.C0DCT;
import X.C1886380z4z;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.shopping.anchorv3.repository.dto.FallbackPage;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.facebook.drawee.view.GenericDraweeView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DeletedMainProductCardVH extends JediSimpleViewHolder<C0DCT<FallbackPage>> {
    public final Lazy a;
    public final Lazy b;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeletedMainProductCardVH(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 574));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 575));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(C0DCT<FallbackPage> c0dct) {
        C0DCT<FallbackPage> item = c0dct;
        Intrinsics.checkNotNullParameter(item, "item");
        FallbackPage fallbackPage = item.LIZIZ;
        if (fallbackPage != null) {
            Object value = this.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ImageHelper.LIZIZ((GenericDraweeView) value, fallbackPage.getIcon(), new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
            Object value2 = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setText(fallbackPage.getText());
        }
    }
}
