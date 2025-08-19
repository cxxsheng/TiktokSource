package com.ss.android.ugc.aweme.poi.rate.adapter;

import X.C0DXE;
import X.C20778616Cn;
import X.InterfaceC869940Xxl;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS141S0101000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiOrderRateAdapter extends C0DXE<C20778616Cn> {
    public final InterfaceC869940Xxl<PoiOrderRateWithVideoViewHolder> A;
    public final String B;
    public final RecyclerView z;

    @Override // X.C0DXG, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.x.findItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof PoiOrderRateWithVideoViewHolder) {
            this.A.LJFF(holder);
        }
    }

    @Override // X.C0DXG
    public final void LLLLLZL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS141S0101000_42(0, this, 4), (Function2) null, new ALambdaS926S0100000_42(this, 430), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS141S0101000_42(1, this, 4), (Function2) null, AFLambdaS362S0000000_9.get$arr$(183), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS141S0101000_42(2, this, 4), (Function2) null, AFLambdaS362S0000000_9.get$arr$(184), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiOrderRateAdapter(LifecycleOwner parent, RecyclerView recyclerView, ListMiddleware listMiddleware, InterfaceC869940Xxl listener, String trackerData) {
        super(parent, new DiffUtil.ItemCallback<C20778616Cn>() { // from class: X.0GoW
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C20778616Cn p0, C20778616Cn p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return C709902j8.LIZ(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C20778616Cn c20778616Cn, C20778616Cn c20778616Cn2) {
                String strLIZJ;
                C20778616Cn p0 = c20778616Cn;
                C20778616Cn p1 = c20778616Cn2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                C411310Fxm c411310Fxm = p0.LIZ;
                String strLIZJ2 = null;
                if (c411310Fxm != null) {
                    strLIZJ = c411310Fxm.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C411310Fxm c411310Fxm2 = p1.LIZ;
                if (c411310Fxm2 != null) {
                    strLIZJ2 = c411310Fxm2.LIZJ();
                }
                return TextUtils.equals(strLIZJ, strLIZJ2);
            }
        }, listMiddleware);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        this.z = recyclerView;
        this.A = listener;
        this.B = trackerData;
    }
}
