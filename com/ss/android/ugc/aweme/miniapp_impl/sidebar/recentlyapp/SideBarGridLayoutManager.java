package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C1BQX;
import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarGridLayoutManager extends GridLayoutManager {
    public RecyclerView.Adapter<?> a;
    public final Lazy b;

    public static final class a {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter<?> adapter, RecyclerView.Adapter<?> adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        ThreadUtils.LIZ((Runnable) this.b.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarGridLayoutManager(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.si.rec10.sid5", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            C1BQX.LIZIZ.LIZ("SideBarGridLayoutManager", e.toString());
            EnsureManager.ensureNotReachHere(e, "SideBarGridLayoutManager_onLayoutChildren");
            ThreadUtils.runOnUiThread((Runnable) this.b.getValue());
        }
    }
}
