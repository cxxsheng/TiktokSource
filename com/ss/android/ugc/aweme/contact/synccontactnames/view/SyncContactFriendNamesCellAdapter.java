package com.ss.android.ugc.aweme.contact.synccontactnames.view;

import X.C192214101p;
import X.C1D5L;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.synccontactnames.model.SyncContactFriendNamesShowBeat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class SyncContactFriendNamesCellAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Function0<Unit> a;
    public String b = "";
    public RecyclerView c;
    public boolean d;
    public C192214101p e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.e != null) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.c = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.c = null;
    }

    public final void LLLLIL(C192214101p c192214101p) {
        if (!Intrinsics.areEqual(this.e, c192214101p)) {
            this.e = c192214101p;
            RecyclerView recyclerView = this.c;
            if (recyclerView != null && recyclerView.isComputingLayout()) {
                RecyclerView recyclerView2 = this.c;
                if (recyclerView2 != null) {
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.104z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.notifyDataSetChanged();
                        }
                    });
                    return;
                }
                return;
            }
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SyncContactFriendNamesCell syncContactFriendNamesCell = new SyncContactFriendNamesCell(parent);
        syncContactFriendNamesCell.a = new ALambdaS856S0100000_25(this, 135);
        return syncContactFriendNamesCell;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        SyncContactFriendNamesCell syncContactFriendNamesCell;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str3 = null;
        if ((holder instanceof SyncContactFriendNamesCell) && (syncContactFriendNamesCell = (SyncContactFriendNamesCell) holder) != null) {
            C192214101p c192214101p = this.e;
            DuxTextView duxTextView = syncContactFriendNamesCell.b;
            if (duxTextView != null) {
                if (c192214101p != null) {
                    str2 = c192214101p.LIZ;
                } else {
                    str2 = null;
                }
                duxTextView.setText(str2);
            }
            DuxTextView duxTextView2 = syncContactFriendNamesCell.c;
            if (duxTextView2 != null) {
                if (c192214101p != null) {
                    str = c192214101p.LIZIZ;
                } else {
                    str = null;
                }
                duxTextView2.setText(str);
            }
            DuxTextView duxTextView3 = syncContactFriendNamesCell.d;
            if (duxTextView3 != null) {
                if (c192214101p != null) {
                    str3 = c192214101p.LIZJ;
                }
                duxTextView3.setText(str3);
            }
        }
        if (!this.d) {
            this.d = true;
            SyncContactFriendNamesShowBeat.LJ.getClass();
            ((C1D5L) SyncContactFriendNamesShowBeat.LJI.getValue()).trigger();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("contacts_remark_sync_notice", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("action_type", "show"), TuplesKt.to("enter_from", this.b)), "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesCellAdapter", "com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesCellAdapter", "mobCellShow", "()V", "0");
        }
    }
}
