package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C1214150hak;
import X.C920120ZwV;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveFullScreenProductCardWidget extends AbstractC925730a5Y {
    public FrameLayout o;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(840));
    public Runnable q;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveFullScreenProductCardWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.usi;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        Intrinsics.areEqual(Eh().j, "xtab_homepage_allpage_single");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        FrameLayout frameLayout;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewGroup;
        } else {
            frameLayout = null;
        }
        this.o = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(frameLayout2, this.q);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(frameLayout2, this.q);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        boolean z = Eh() instanceof C920120ZwV;
        if (Intrinsics.areEqual(Eh().j, "xtab_homepage_allpage_single")) {
            FrameLayout frameLayout = this.o;
            if (frameLayout != null) {
                C1214150hak.LJIIIIZZ(frameLayout, DuxUnitExtensionKt.dp2px(12));
            }
            ICommerceService iCommerceService = (ICommerceService) this.p.getValue();
            if (iCommerceService != null) {
                iCommerceService.createProductCardView(this.context);
            }
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        VideoViewHolderProducerParams videoViewHolderProducerParams;
        BaseFeedPageParams baseFeedPageParams;
        FeedParam feedParamLJ;
        if (vHPreviewContext == null || !(vHPreviewContext instanceof C920120ZwV) || (c920120ZwV = (C920120ZwV) vHPreviewContext) == null || (videoViewHolderProducerParams = c920120ZwV.u2) == null || (baseFeedPageParams = videoViewHolderProducerParams.LJI) == null || (feedParamLJ = baseFeedPageParams.LJ()) == null || !Intrinsics.areEqual(vHPreviewContext.j, "xtab_homepage_allpage_single")) {
            return false;
        }
        return feedParamLJ.isCommerceMallVideoStyle();
    }
}
