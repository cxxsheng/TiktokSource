package com.ss.android.ugc.aweme.pad_impl.channel.widget;

import O.O;
import X.C109X;
import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PadBaseLinearLayoutManager extends LinearLayoutManager {
    public final String a;
    public final boolean b;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        View childAt;
        super.onLayoutCompleted(state);
        if (this.b && getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
            TimonTransmit.android_view_View_post(childAt, new Runnable() { // from class: X.10Cj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    ArrayMap<String, C19250010Cp> arrayMap = C10DP.LIZ;
                    String pageKey = this.a.a;
                    Intrinsics.checkNotNullParameter(pageKey, "pageKey");
                    C10DP.LIZ(pageKey).LIZIZ();
                    EventBusWrapper.post(new C958770awq());
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.w.pad49", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadBaseLinearLayoutManager", O.C("layout Children error:", e.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadBaseLinearLayoutManager(Context context, boolean z, String pageKey) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = pageKey;
        this.b = z;
    }
}
