package com.ss.android.ugc.aweme.feed.adapter;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.internal.Utils;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes28.dex */
public final class CarVideoViewHolder_ViewBinding extends VideoViewHolder_ViewBinding {
    public CarVideoViewHolder LIZIZ;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder_ViewBinding, butterknife.Unbinder
    public final void unbind() {
        CarVideoViewHolder carVideoViewHolder = this.LIZIZ;
        if (carVideoViewHolder != null) {
            this.LIZIZ = null;
            carVideoViewHolder.k4 = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public CarVideoViewHolder_ViewBinding(CarVideoViewHolder carVideoViewHolder, View view) {
        super(carVideoViewHolder, view);
        this.LIZIZ = carVideoViewHolder;
        carVideoViewHolder.k4 = (ConstraintLayout) Utils.findOptionalViewAsType(view, R.id.mb8, "field 'title'", ConstraintLayout.class);
    }
}
