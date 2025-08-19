package com.ss.android.ugc.aweme.poi.impression;

import X.C1EP7;
import X.C1EPV;
import X.C1EPX;
import X.C2284691EOa;
import X.C2284721EOd;
import android.database.DataSetObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.impression.ImpressionManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class ImpressionManager<T> {
    public static C2284721EOd LJI;
    public final int LIZ = 100;
    public final Map<Object, List<Object>> LIZIZ = new HashMap();
    public final Map<Object, C1EPX<Object>> LIZJ = new HashMap();
    public final Map<Object, C1EPV> LIZLLL = new HashMap();
    public final WeakHashMap<C1EP7, Object> LJ = new WeakHashMap<>();
    public final C2284691EOa LJFF;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EOa] */
    public ImpressionManager() {
        new WeakHashMap();
        new DataSetObserver(this) { // from class: X.1EOb
            public final /* synthetic */ ImpressionManager<Object> LIZ;

            @Override // android.database.DataSetObserver
            public final void onChanged() {
                for (C1EP7 c1ep7 : this.LIZ.LJ.keySet()) {
                    if (c1ep7 != null) {
                        c1ep7.LIZIZ();
                    }
                }
            }

            {
                this.LIZ = this;
            }
        };
        this.LJFF = new RecyclerView.AdapterDataObserver(this) { // from class: X.1EOa
            public final /* synthetic */ ImpressionManager<Object> LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                LIZIZ();
            }

            public final void LIZIZ() {
                for (C1EP7 c1ep7 : this.LIZ.LJ.keySet()) {
                    if (c1ep7 != null) {
                        c1ep7.LIZIZ();
                    }
                }
            }

            {
                this.LIZ = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
                LIZIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                super.onItemRangeChanged(i, i2, obj);
                LIZIZ();
            }
        };
    }

    public final void LIZIZ(RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        try {
            adapter.registerAdapterDataObserver(this.LJFF);
            onChanged();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.imp4.imp7", "biada", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }
}
