package com.bytedance.android.shopping.mall.homepage.card.headercard.channel;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelCardLayoutType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ChannelLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelLayoutManager(final ChannelAdapter adapter, Context context) {
        super(context, 4);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(context, "context");
        setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0N5D
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                int itemViewType = adapter.getItemViewType(i);
                if (itemViewType >= ChannelCardLayoutType.SINGLE_PIT_CARD.getValue() && itemViewType < ChannelCardLayoutType.DOUBLE_PITS_CARD.getValue()) {
                    return 1;
                }
                if (itemViewType >= ChannelCardLayoutType.DOUBLE_PITS_CARD.getValue() && itemViewType < ChannelCardLayoutType.THREE_PITS_CARD.getValue()) {
                    return 2;
                }
                if (itemViewType >= ChannelCardLayoutType.THREE_PITS_CARD.getValue() && itemViewType < ChannelCardLayoutType.BIG_CARD.getValue()) {
                    return 2;
                }
                if (itemViewType >= ChannelCardLayoutType.BIG_CARD.getValue()) {
                    return 4;
                }
                return 0;
            }
        });
        GridLayoutManager.SpanSizeLookup spanSizeLookup = getSpanSizeLookup();
        if (spanSizeLookup != null) {
            spanSizeLookup.setSpanIndexCacheEnabled(true);
        }
    }
}
