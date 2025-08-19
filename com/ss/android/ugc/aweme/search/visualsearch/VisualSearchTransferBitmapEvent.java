package com.ss.android.ugc.aweme.search.visualsearch;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;

/* loaded from: classes20.dex */
public final class VisualSearchTransferBitmapEvent extends BaseSearchMobEvent<VisualSearchTransferBitmapEvent> {
    public VisualSearchTransferBitmapEvent() {
        super("visual_search_transfer_bitmap");
    }

    public final void LJLJL(int i) {
        LJJI("check_type", String.valueOf(i));
    }

    public final void LJLJLJ(int i) {
        LJJI("result_type", String.valueOf(i));
    }
}
