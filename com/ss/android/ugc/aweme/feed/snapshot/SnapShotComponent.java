package com.ss.android.ugc.aweme.feed.snapshot;

import X.C1267060iy5;
import X.C20226413yN;
import X.C20226813yR;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SnapShotComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SnapShotComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapShotComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C20226413yN.LIZ.getClass();
        C20226413yN.LIZ("SnapShotComponent");
        VerticalViewPager verticalViewPager = this.a.feedViewPagerContext().LJFF();
        if ((verticalViewPager instanceof VerticalViewPager) && view != null) {
            C1267060iy5.LIZ("initSnapShotSurfaceAndSlide========================");
            SnapShotGestureController snapShotGestureControllerLIZ = SnapShotManager.LIZ();
            snapShotGestureControllerLIZ.getClass();
            Intrinsics.checkNotNullParameter(verticalViewPager, "verticalViewPager");
            if (!snapShotGestureControllerLIZ.LIZ && SnapShotPlayer.LIZLLL) {
                if (SurfaceSnapShotAB.LIZ().getPlayStrategy() == 2) {
                    if (SnapShotFeedDataMonitor.LIZJ) {
                        SnapShotPlayer.LIZJ((ViewGroup) view);
                    } else {
                        snapShotGestureControllerLIZ.LIZ(SnapShotGestureController.QuitAction.NOT_CACHE_DATA);
                        return;
                    }
                }
                snapShotGestureControllerLIZ.LJ = verticalViewPager;
                ViewParent parent = verticalViewPager.getParent();
                while (parent != null && !(parent instanceof LoadMoreFrameLayout)) {
                    parent = parent.getParent();
                }
                snapShotGestureControllerLIZ.LIZLLL = (LoadMoreFrameLayout) parent;
                C1267060iy5.LIZ("handleVerticalSlideFollow...");
                C20226813yR c20226813yR = snapShotGestureControllerLIZ.LJIILIIL;
                if (c20226813yR != null) {
                    verticalViewPager.C4.add(c20226813yR);
                }
            }
        }
    }
}
