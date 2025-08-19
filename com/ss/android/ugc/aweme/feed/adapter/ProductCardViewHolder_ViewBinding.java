package com.ss.android.ugc.aweme.feed.adapter;

import android.view.View;
import android.view.ViewStub;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes28.dex */
public class ProductCardViewHolder_ViewBinding extends VideoViewHolder_ViewBinding {
    public ProductCardViewHolder LIZIZ;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        ProductCardViewHolder productCardViewHolder = this.LIZIZ;
        if (productCardViewHolder != null) {
            this.LIZIZ = null;
            productCardViewHolder.k4 = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public ProductCardViewHolder_ViewBinding(ProductCardViewHolder productCardViewHolder, View view) {
        super(productCardViewHolder, view);
        this.LIZIZ = productCardViewHolder;
        productCardViewHolder.k4 = (ViewStub) Utils.findRequiredViewAsType(view, R.id.zat, "field 'mProductCardViewStub'", ViewStub.class);
    }
}
