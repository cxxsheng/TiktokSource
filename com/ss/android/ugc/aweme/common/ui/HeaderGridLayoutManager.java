package com.ss.android.ugc.aweme.common.ui;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class HeaderGridLayoutManager extends GridLayoutManager {
    public final SparseIntArray a;
    public final SparseIntArray b;

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() <= 0) {
            return 0;
        }
        try {
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                int decoratedTop = getDecoratedTop(viewFindViewByPosition);
                ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                i = -(decoratedTop - ((ViewGroup.MarginLayoutParams) ((GridLayoutManager.LayoutParams) layoutParams)).topMargin);
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < iFindFirstVisibleItemPosition; i2++) {
                i += this.a.get(i2, 0) + this.b.get(i2, 0);
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ui.HeaderGridLayoutManager", "com8ver2scr1off1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i = 0;
        do {
            View childAt = getChildAt(i);
            if (childAt == null) {
                return;
            }
            int position = getPosition(childAt);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
            if (layoutParams2.getSpanIndex() == 0) {
                this.a.put(position, childAt.getHeight());
                this.b.put(position, getTopDecorationHeight(childAt) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin);
            } else {
                this.a.put(position, 0);
                this.b.put(position, 0);
            }
            i++;
        } while (i < childCount);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderGridLayoutManager(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SparseIntArray(20);
        this.b = new SparseIntArray(20);
    }
}
