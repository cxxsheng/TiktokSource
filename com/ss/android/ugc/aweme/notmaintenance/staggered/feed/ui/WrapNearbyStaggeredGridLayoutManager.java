package com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;

/* loaded from: classes22.dex */
public class WrapNearbyStaggeredGridLayoutManager extends WrapStaggeredGridLayoutManager {
    public WrapNearbyStaggeredGridLayoutManager() {
        super(2);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ui.wra6", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("meet a NullPointerException in RecyclerView");
        }
    }

    public WrapNearbyStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
