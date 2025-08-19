package com.ss.android.ugc.aweme.im.sdk.detail.historymedia;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes6.dex */
public final class ChatDetailHistoryMediaLayout$loadData$1 extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.historymedia.ChatDetailHistoryMediaLayout$loadData$1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
        }
    }
}
