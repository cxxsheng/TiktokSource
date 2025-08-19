package com.bytedance.android.shopping.commentv3.uitree.list.rvkit;

import X.C357840Dtj;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.anchorv3.comment.WrapContentGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OffsetLayoutManager extends WrapContentGridLayoutManager {
    public final RecyclerView a;
    public final Lazy b;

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
            if (childAt != null) {
                ((HashMap) this.b.getValue()).put(Integer.valueOf(getPosition(childAt)), Integer.valueOf(childAt.getHeight()));
            }
            i++;
        } while (i < childCount);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(RecyclerView.State state) {
        float y;
        int iIntValue;
        int itemViewType;
        int i;
        RecyclerView.Adapter adapter;
        int itemViewType2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (getChildCount() == 0) {
            return 0;
        }
        try {
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                y = viewFindViewByPosition.getY();
            } else {
                y = 0.0f;
            }
            float fLIZIZ = -y;
            for (int i2 = 0; i2 < iFindFirstVisibleItemPosition; i2++) {
                Integer num = (Integer) ((HashMap) this.b.getValue()).get(Integer.valueOf(i2));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                fLIZIZ += iIntValue;
                RecyclerView.Adapter adapter2 = this.a.getAdapter();
                if (adapter2 != null) {
                    itemViewType = adapter2.getItemViewType(i2);
                } else {
                    itemViewType = 0;
                }
                if (itemViewType != 5 && itemViewType != 51 && itemViewType != 8 && itemViewType != Integer.MIN_VALUE && itemViewType != 2 && itemViewType != 21 && (i = i2 + 1) <= iFindFirstVisibleItemPosition && (adapter = this.a.getAdapter()) != null && (itemViewType2 = adapter.getItemViewType(i)) != 0 && itemViewType2 != 5 && itemViewType2 != 51 && itemViewType2 != 8 && itemViewType2 != Integer.MIN_VALUE && itemViewType2 != 2 && itemViewType2 != 21) {
                    fLIZIZ += C357840Dtj.LIZIZ(8);
                }
            }
            return (int) fLIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.lis.rvkit.OffsetLayoutManager", "com8ver2scr1off1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffsetLayoutManager(Context context, RecyclerView hostRv) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(hostRv, "hostRv");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = hostRv;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(71));
    }
}
