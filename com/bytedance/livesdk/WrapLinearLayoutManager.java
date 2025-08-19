package com.bytedance.livesdk;

import X.C1EWF;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class WrapLinearLayoutManager extends LinearLayoutManager {
    public WrapLinearLayoutManager(FragmentActivity fragmentActivity) {
        super(fragmentActivity, 1, false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.wra1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            C1EWF.LIZIZ(6, "WrapLinearLayoutManager ", "Exception " + e);
        }
    }
}
