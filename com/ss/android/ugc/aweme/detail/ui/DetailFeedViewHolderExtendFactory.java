package com.ss.android.ugc.aweme.detail.ui;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.ultra.ui.UltraDetailActivity;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes12.dex */
public final class DetailFeedViewHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile DetailFeedViewHolderExtendFactory LIZ;

    public static DetailFeedViewHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (DetailFeedViewHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new DetailFeedViewHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(final VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C1384410m1M(param) { // from class: X.0jjt
            public final VideoViewHolderProducerParams a;

            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = param;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJFF(IFeedViewHolder holder) {
                C1296630jjm c1296630jjm;
                ISwipeBackListener.SwipeState swipeStateLIZ;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Activity activityP = this.a.LIZLLL.getActivityP();
                if (activityP instanceof DetailActivity) {
                    DetailActivity detailActivity = (DetailActivity) activityP;
                    BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) detailActivity.LLIFFJFJJ();
                    if (baseListFragmentPanel == null) {
                        C1AS4.LIZIZ.LIZ("DetailActivity", "setFeedBindHolderListener fragmentPanel == null");
                    } else if (detailActivity.J4() && detailActivity.F.LIZ() != ISwipeBackListener.SwipeState.IDLE && holder != baseListFragmentPanel.getCurViewHolderWithCache()) {
                        C1AS4 c1as4 = C1AS4.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAfterHolderBind onBindHolderEvent: ");
                        sb.append(holder);
                        sb.append(", swipeState: ");
                        sb.append(detailActivity.F.LIZ());
                        c1as4.LIZLLL("DetailActivity", StringBuilderCache.release(sb));
                        detailActivity.k4(holder);
                    }
                }
                if ((activityP instanceof UltraDetailActivity) && (c1296630jjm = (C1296630jjm) ((UltraDetailActivity) activityP).Y3().LZ(Reflection.getOrCreateKotlinClass(C1296630jjm.class))) != null) {
                    InterfaceC1296500jjZ interfaceC1296500jjZ = c1296630jjm.d;
                    if (interfaceC1296500jjZ != null) {
                        swipeStateLIZ = interfaceC1296500jjZ.LIZ();
                    } else {
                        swipeStateLIZ = null;
                    }
                    if (swipeStateLIZ != ISwipeBackListener.SwipeState.IDLE && !Intrinsics.areEqual(holder, c1296630jjm.LJIILL().R90().getCurViewHolderWithCache())) {
                        c1296630jjm.LJIL(holder);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!(param.LIZLLL.getActivityP() instanceof DetailActivity) && !(param.LIZLLL.getActivityP() instanceof UltraDetailActivity)) {
            return false;
        }
        return true;
    }
}
