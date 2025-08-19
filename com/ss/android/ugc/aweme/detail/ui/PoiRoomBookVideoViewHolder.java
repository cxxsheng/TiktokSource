package com.ss.android.ugc.aweme.detail.ui;

import X.InterfaceC2223508gg;
import Y.AObserverS384S0200000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiRoomBookVideoViewHolder extends PoiExclusiveViewHolder {
    public View k4;

    @Override // com.ss.android.ugc.aweme.detail.ui.PoiExclusiveViewHolder
    public final View LJLJI() {
        return this.k4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.ui.PoiExclusiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJZ() {
        super.LJJJJZ();
        View view = this.k4;
        if (view == 0 || !(view instanceof InterfaceC2223508gg)) {
            return;
        }
        view.setVisibility(0);
        ((InterfaceC2223508gg) view).setupContent(this.mAweme);
        this.a.al1("update_collect_status", new AObserverS384S0200000_4(view, this, 2), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRoomBookVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.U.LJ().getPoiFeedParam().getFallbackPoiStruct();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJJ(ViewGroup viewGroup) {
        if (this.k4 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FeedParam feedParamLJ = this.U.LJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
            this.k4 = iPoiCreateInstanceServiceLJJJJIZL.LJJIL(context, feedParamLJ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            if (viewGroup != null) {
                viewGroup.addView(this.k4, layoutParams);
            }
        }
    }
}
