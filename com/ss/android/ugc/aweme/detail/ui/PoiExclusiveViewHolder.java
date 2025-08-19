package com.ss.android.ugc.aweme.detail.ui;

import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class PoiExclusiveViewHolder extends VideoViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final boolean LJJLIIIJL() {
        return true;
    }

    public abstract View LJLJI();

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public void LJJJJZ() {
        if (this.mAweme == null) {
            View viewLJLJI = LJLJI();
            if (viewLJLJI != null) {
                viewLJLJI.setVisibility(8);
                return;
            }
            return;
        }
        openCleanMode(true);
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
        if (penetrateTouchRelativeLayout != null) {
            penetrateTouchRelativeLayout.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiExclusiveViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
