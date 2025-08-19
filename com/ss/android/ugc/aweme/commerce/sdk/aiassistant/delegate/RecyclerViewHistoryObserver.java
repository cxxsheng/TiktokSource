package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.C2324421Frx;
import X.InterfaceC1101290eei;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.model.Payload;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RecyclerViewHistoryObserver extends RecyclerView.AdapterDataObserver {
    public final RecyclerView.Adapter<?> LIZ;
    public final C2324421Frx LIZIZ;

    public final void LIZIZ() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        C2324421Frx c2324421Frx = this.LIZIZ;
        AFLambdaS410S0000000_50 find = AFLambdaS410S0000000_50.get$arr$(57);
        c2324421Frx.getClass();
        Intrinsics.checkNotNullParameter(find, "find");
        ArrayList arrayList = new ArrayList();
        LinearLayoutManager linearLayoutManager = c2324421Frx.LJFF;
        if (linearLayoutManager != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            while (true) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(c2324421Frx.LJII, iFindFirstVisibleItemPosition);
                if (orNull != null && ((Boolean) find.invoke(orNull)).booleanValue()) {
                    arrayList.add(orNull);
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.LIZIZ.LIZIZ((InterfaceC1101290eei) it.next(), Payload.UPDATE_LAST_NEW_MSG);
        }
    }

    public RecyclerViewHistoryObserver(RecyclerView.Adapter<?> adapter, C2324421Frx listController) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(listController, "listController");
        this.LIZ = adapter;
        this.LIZIZ = listController;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i, int i2) {
        int i3;
        super.onItemRangeInserted(i, i2);
        int itemCount = this.LIZ.getItemCount() - i2;
        if (i == itemCount && i - 1 >= 0 && i3 < itemCount) {
            this.LIZ.notifyItemChanged(i3);
            LIZIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i, int i2) {
        int i3;
        super.onItemRangeRemoved(i, i2);
        int itemCount = this.LIZ.getItemCount();
        if (i == itemCount && i - 1 >= 0 && i3 < itemCount) {
            this.LIZ.notifyItemChanged(i3);
            LIZIZ();
        }
    }
}
