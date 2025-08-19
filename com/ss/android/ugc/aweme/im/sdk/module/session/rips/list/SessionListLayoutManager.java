package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.utils.UExKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class SessionListLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
        super.calculateExtraLayoutSpace(state, extraLayoutSpace);
        if (findFirstVisibleItemPosition() > 1) {
            extraLayoutSpace[0] = (int) UExKt.dp(72);
            extraLayoutSpace[1] = (int) UExKt.dp(72);
        } else {
            extraLayoutSpace[0] = 0;
            extraLayoutSpace[1] = (int) UExKt.dp(72);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void collectAdjacentPrefetchPositions(int i, int i2, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int itemCount;
        Intrinsics.checkNotNullParameter(layoutPrefetchRegistry, "layoutPrefetchRegistry");
        super.collectAdjacentPrefetchPositions(i, i2, state, layoutPrefetchRegistry);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (state != null) {
            itemCount = state.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i2 > 0) {
            int i3 = iFindFirstVisibleItemPosition + 1;
            if (i3 < itemCount) {
                while (i3 < itemCount) {
                    layoutPrefetchRegistry.addPosition(i3, 0);
                    i3++;
                }
                return;
            }
            return;
        }
        int i4 = iFindFirstVisibleItemPosition - 1;
        if (i4 >= 0) {
            do {
                layoutPrefetchRegistry.addPosition(i4, 0);
                i4--;
            } while (-1 < i4);
        }
    }
}
