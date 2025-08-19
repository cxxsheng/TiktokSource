package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.status;

import X.AbstractC2400731Irk;
import X.C1214790hbm;
import X.C2400761Irn;
import X.C2400771Iro;
import X.C2400781Irp;
import X.InterfaceC1214990hc6;
import X.InterfaceC2400791Irq;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes20.dex */
public final class TopOneFoldStatusManager implements InterfaceC2400791Irq {
    public final InterfaceC1214990hc6 LIZ;
    public final ArrayList<FeedStructModel> LIZIZ;
    public final ArrayList<View> LIZJ;
    public final HashMap<FeedStructModel, Integer> LIZLLL;
    public AbstractC2400731Irk LJ;
    public FeedStructModel LJFF;

    @Override // X.InterfaceC2400791Irq
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2400791Irq
    public final void LIZLLL() {
    }

    public final boolean LJFF() {
        AbstractC2400731Irk abstractC2400731Irk = this.LJ;
        if (!(abstractC2400731Irk instanceof C2400771Iro) && !(abstractC2400731Irk instanceof C2400761Irn)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2400791Irq
    public final void resetData() {
        this.LIZLLL.clear();
        this.LJFF = null;
    }

    public final void LJI() {
        this.LIZIZ.clear();
        ArrayList<View> arrayList = this.LIZJ;
        if (arrayList != null) {
            Iterator<View> it = arrayList.iterator();
            while (it.hasNext()) {
                View next = it.next();
                C1214790hbm.LIZ.getClass();
                C1214790hbm.LIZ(next);
                this.LIZ.B("onUnFoldView", new ALambdaS910S0100000_26(next, 93));
            }
        }
        this.LIZJ.clear();
        this.LIZLLL.clear();
    }

    @Override // X.InterfaceC2400791Irq
    public final void LIZIZ(AbstractC2400731Irk status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LJ = status;
    }

    public final void LJ(int i) {
        this.LJ.LIZ(i);
    }

    @Override // X.InterfaceC2400791Irq
    public final void LIZ(boolean z) {
        LJI();
        if (z) {
            this.LIZ.LLJL();
        } else {
            this.LIZ.B("onExpand", AFLambdaS384S0000000_26.get$arr$(33));
        }
    }

    public TopOneFoldStatusManager(InterfaceC1214990hc6 iTopOneManagerApi) {
        Intrinsics.checkNotNullParameter(iTopOneManagerApi, "iTopOneManagerApi");
        this.LIZ = iTopOneManagerApi;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new C2400781Irp(this);
    }

    public final void LJII(RecyclerView.ViewHolder holder) {
        Object tag;
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (CollectionsKt___CollectionsKt.contains(this.LIZJ, holder.itemView)) {
            this.LIZ.B("onUnFoldView", new ALambdaS910S0100000_26(holder, 94));
            C1214790hbm c1214790hbm = C1214790hbm.LIZ;
            View view2 = holder.itemView;
            c1214790hbm.getClass();
            C1214790hbm.LIZ(view2);
            TypeIntrinsics.asMutableCollection(this.LIZJ).remove(holder.itemView);
        }
        View view3 = holder.itemView;
        Object tag2 = null;
        if (view3 != null) {
            tag = view3.getTag(R.id.xhc);
        } else {
            tag = null;
        }
        if (Intrinsics.areEqual(tag, "top_one_card")) {
            View view4 = holder.itemView;
            if (view4 != null) {
                view4.setTag(R.id.xhc, "");
            }
            View view5 = holder.itemView;
            if (view5 != null) {
                view5.setTag(R.id.xhd, "");
            }
            View view6 = holder.itemView;
            if (view6 != null) {
                tag2 = view6.getTag(R.id.xha);
            }
            if (Intrinsics.areEqual(tag2, "top_one_bottom_empty_card_tag") && (view = holder.itemView) != null) {
                view.setTag(R.id.xha, "");
            }
        }
    }
}
