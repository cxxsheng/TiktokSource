package com.ss.android.ugc.aweme.detail.ui;

import X.InterfaceC2223508gg;
import Y.AObserverS384S0200000_4;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiFlippedRestaurantVideoViewHolder extends PoiExclusiveViewHolder {
    public View k4;
    public final PoiStruct l4;

    @Override // com.ss.android.ugc.aweme.detail.ui.PoiExclusiveViewHolder
    public final View LJLJI() {
        return this.k4;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.PoiExclusiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJZ() {
        super.LJJJJZ();
        KeyEvent.Callback callback = this.k4;
        if (callback == null || !(callback instanceof InterfaceC2223508gg)) {
            return;
        }
        ((InterfaceC2223508gg) callback).setupContent(this.mAweme);
        this.a.al1("update_collect_status", new AObserverS384S0200000_4(callback, this, 0), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFlippedRestaurantVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.l4 = this.U.LJ().getPoiFeedParam().getFallbackPoiStruct();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJJ(ViewGroup viewGroup) {
        if (this.k4 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PoiStruct poiStruct = this.l4;
            FeedParam feedParamLJ = this.U.LJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
            this.k4 = iPoiCreateInstanceServiceLJJJJIZL.LJJJJ(context, poiStruct, feedParamLJ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            if (viewGroup != null) {
                viewGroup.addView(this.k4, layoutParams);
            }
        }
    }
}
