package com.ss.android.ugc.aweme.im.sdk.module.stranger;

import X.C1866710yZG;
import X.C559630LqQ;
import android.content.Context;
import android.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerSafeLinearLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean supportsPredictiveItemAnimations() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerSafeLinearLayoutManager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.str36", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            Pair[] pairArr = new Pair[3];
            String message = e.getMessage();
            Object obj = "";
            if (message == null) {
                message = "";
            }
            pairArr[0] = TuplesKt.to("message", message);
            Throwable cause = e.getCause();
            if (cause != null) {
                obj = cause;
            }
            pairArr[1] = TuplesKt.to("cause", String.valueOf(obj));
            pairArr[2] = TuplesKt.to("stranger_abtest_open", ProfileManager.VERSION);
            C1866710yZG.LJFF("event_stranger_layoutmanager_excp", MapsKt__MapsKt.mutableMapOf(pairArr));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLayoutChildren e:");
            sb.append(Log.getStackTraceString(e));
            IMLog.i(StringBuilderCache.release(sb));
            C559630LqQ.LJI(e, false, false, 14);
        }
    }
}
