package com.bytedance.android.livesdk.livecommerce.iron.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes52.dex */
public class PromotionLinearLayoutManager extends LinearLayoutManager {
    public boolean a;

    public PromotionLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.pro103", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ir.wid.pro103", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
        }
    }

    public PromotionLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
