package com.bytedance.android.shopping.anchorv4.perf.preload;

import X.C0O9Y;
import X.C0O9Z;
import X.InterfaceC1182010gku;
import X.InterfaceC335770CzE;
import Y.ASListenerS7S0100000_14;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PdpPreloadHandle implements InterfaceC1182010gku {
    public final String LIZ;
    public final InterfaceC335770CzE LIZIZ;
    public RecyclerView LIZJ;
    public C0O9Z LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1182010gku
    public final void LIZ() {
        if (this.LIZJ != null) {
            this.LJ = true;
            LIZJ();
            return;
        }
        throw new IllegalStateException("should call setupListView first");
    }

    public final void LIZJ() {
        RecyclerView recyclerView;
        int height;
        boolean z;
        if (!this.LJ || (recyclerView = this.LIZJ) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (View view : ViewKt.getChildren(recyclerView)) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (view.getTop() < 0) {
                height = view.getBottom();
            } else if (view.getBottom() > recyclerView.getHeight()) {
                height = recyclerView.getHeight() - view.getTop();
            } else {
                height = view.getHeight();
            }
            if (height == view.getHeight()) {
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new C0O9Y(view, childAdapterPosition, height, z));
        }
        ThreadUtilKt.LIZIZ(new ALambdaS539S0200000_14((List) arrayList, (List<C0O9Y>) this, (PdpPreloadHandle) 44));
    }

    public PdpPreloadHandle(PdpPreloadDataManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = "search";
        this.LIZIZ = manager;
    }

    @Override // X.InterfaceC1182010gku
    public final void LIZIZ(RecyclerView listView, C0O9Z callback) {
        Intrinsics.checkNotNullParameter(listView, "listView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ = listView;
        this.LIZLLL = callback;
        listView.addOnScrollListener(new ASListenerS7S0100000_14(this, 5));
    }
}
