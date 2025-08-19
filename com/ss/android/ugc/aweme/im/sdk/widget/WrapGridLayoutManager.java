package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C553460LgT;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes6.dex */
public class WrapGridLayoutManager extends GridLayoutManager {
    public RecyclerView.Adapter a;

    public WrapGridLayoutManager(Context context, int i) {
        super(context, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z;
        String name;
        if (getItemCount() > 0) {
            z = true;
            if (C553460LgT.LIZIZ <= 0) {
                C553460LgT.LIZIZ = System.currentTimeMillis();
                IMLog.LIZIZ("media_choose_boost", "开始布局");
            }
        } else {
            z = false;
        }
        try {
            super.onLayoutChildren(recycler, state);
            if (z) {
                C553460LgT.LIZ();
            }
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.wra2", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.w.wra2", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            RecyclerView.Adapter adapter = this.a;
            if (adapter == null) {
                name = "";
            } else {
                name = adapter.getClass().getName();
            }
            IMLog.LIZLLL("WrapGridLayoutManager", "onLayoutChildren npe, adapter=".concat(name), e2);
        }
    }

    public WrapGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
