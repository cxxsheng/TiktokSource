package com.ss.android.ugc.aweme.detail.ui;

import X.InterfaceC2223508gg;
import Y.AObserverS384S0200000_4;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiRankDetailFeedVideoViewHolder extends PoiExclusiveViewHolder {
    public View k4;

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
        this.a.al1("update_collect_status", new AObserverS384S0200000_4(callback, this, 1), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRankDetailFeedVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJJJJ(ViewGroup viewGroup) {
        if (this.k4 == null) {
            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
            FragmentActivity fragmentActivityRequireActivity = this.M.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            FeedParam feedParamLJ = this.U.LJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
            this.k4 = iPoiCreateInstanceServiceLJJJJIZL.LJIIIZ(fragmentActivityRequireActivity, feedParamLJ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.leftMargin = (int) UIUtils.dip2Px(this.I, 16.0f);
            layoutParams.rightMargin = (int) UIUtils.dip2Px(this.I, 16.0f);
            layoutParams.gravity = 80;
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(this.I, 20.0f);
            if (viewGroup != null) {
                viewGroup.addView(this.k4, layoutParams);
            }
        }
    }
}
