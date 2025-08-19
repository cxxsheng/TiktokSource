package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.feature;

import X.C03D3;
import X.C1688520tvr;
import X.C1B63;
import X.C1B8J;
import X.InterfaceC1231840i3H;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ResumeVideosComponent extends C1B8J implements ActivityStack.OnAppBackGroundListener, InterfaceC1231840i3H {
    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C1B63 c1b63;
        RecyclerView recyclerView;
        int iFindLastVisibleItemPosition;
        int iFindLastVisibleItemPosition2;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        String aid;
        if (Intrinsics.areEqual(ActivityStack.getValidTopActivity(), LJIILIIL().getFragment().getActivity()) && (c1b63 = LJIILIIL().getViewContext().LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindFirstVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition = numMaxOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull2 = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull2 != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull2.intValue();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z = layoutManager instanceof LinearLayoutManager;
                if (z && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition2 = 0;
                }
            }
            Pair pair = new Pair(Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition2));
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            C03D3 c03d3 = C03D3.c;
            int i = iIntValue2 + 1;
            List<Aweme> list = CollectionsKt___CollectionsKt.toList(LJIILIIL().getDataContext());
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : list) {
                if (aweme != null && (!MLChannelFirstBannerUtils.LJIIJ(aweme)) && (aid = aweme.getAid()) != null) {
                    arrayList.add(aid);
                }
            }
            List<String> listLIZLLL = C1688520tvr.LIZLLL(iIntValue, i + 1, arrayList);
            c03d3.getClass();
            Intrinsics.checkNotNullParameter(listLIZLLL, "<set-?>");
            C03D3.d = listLIZLLL;
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
        OScrollStateHelper oScrollStateHelperLJIIJJI;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (oScrollStateHelperLJIIJJI = c1b63.LJIIJJI()) != null) {
            Fragment owner = LJIILIIL().getFragment();
            Intrinsics.checkNotNullParameter(owner, "owner");
            oScrollStateHelperLJIIJJI.x.onPause(owner);
        }
    }
}
