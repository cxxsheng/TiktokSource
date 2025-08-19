package com.ss.android.ugc.aweme.music.v2.widgets;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.HeaderGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailRecyclerView$initLayoutManager$1 extends HeaderGridLayoutManager {
    public final /* synthetic */ MusicDetailRecyclerView c;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        RecyclerView.Adapter adapter;
        if (!super.canScrollVertically() || (adapter = this.c.getAdapter()) == null || adapter.getItemCount() <= 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            super.onLayoutChildren(recycler, state);
            if (!this.c.getHasRecordListLayout() && this.c.getHasFeedListLoad()) {
                this.c.setHasRecordListLayout(true);
                this.c.getMonitorService().provideAVPerformance().step("music_detail_page", "list_render");
                if (this.c.getMCanRecordFirstCoverShow()) {
                    this.c.getMonitorService().provideAVPerformance().end("music_detail_page", "first_cover_render");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.wid.MusicDetailRecyclerView$initLayoutManager$1", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("error_msg", e.getMessage());
            RecyclerView.Adapter adapter = this.c.getAdapter();
            if (adapter != null) {
                numValueOf = Integer.valueOf(adapter.getItemCount());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("total_count", numValueOf);
            eventMapBuilderNewBuilder.appendParam("music_id", this.c.getMusicId());
            eventMapBuilderNewBuilder.appendParam("aweme_id", this.c.getAwemeId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("music_detail_rv_layout_crash", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView", "com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView$initLayoutManager$1", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailRecyclerView$initLayoutManager$1(int i, MusicDetailRecyclerView musicDetailRecyclerView, Context context) {
        super(context, i);
        this.c = musicDetailRecyclerView;
        Intrinsics.checkNotNull(context);
    }
}
