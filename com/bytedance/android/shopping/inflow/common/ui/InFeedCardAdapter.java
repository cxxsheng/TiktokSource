package com.bytedance.android.shopping.inflow.common.ui;

import X.C1886380z4z;
import X.C20620215fh;
import X.C342080DMl;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.inflow.common.ui.vh.InFeedCardProductVH;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InFeedCardAdapter extends JediBaseSingleTypeAdapter<FeedCard> {
    public final Lazy A;
    public final FeedCardProductGlobalRecycler w;
    public final HashMap<PromotionProductStruct, C20620215fh> x;
    public boolean y;
    public RecyclerView.ViewHolder z;

    @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLLLJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new InFeedCardProductVH(new C342080DMl(context), this.x, this.w, (C1886380z4z) this.A.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedCardAdapter(LifecycleOwner owner, FeedCardProductGlobalRecycler feedCardRecycler) {
        super(owner, null, 6);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(feedCardRecycler, "feedCardRecycler");
        this.w = feedCardRecycler;
        this.x = new HashMap<>();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(410));
    }

    public final void LLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        InFeedCardProductVH inFeedCardProductVH;
        InFeedCardProductVH inFeedCardProductVH2;
        if (!Intrinsics.areEqual(this.z, viewHolder) && (viewHolder instanceof InFeedCardProductVH)) {
            RecyclerView.ViewHolder viewHolder2 = this.z;
            if ((viewHolder2 instanceof InFeedCardProductVH) && (inFeedCardProductVH2 = (InFeedCardProductVH) viewHolder2) != null) {
                inFeedCardProductVH2.k2(false);
            }
            this.z = viewHolder;
            if ((viewHolder instanceof InFeedCardProductVH) && (inFeedCardProductVH = (InFeedCardProductVH) viewHolder) != null) {
                inFeedCardProductVH.k2(true);
            }
        }
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if ((holder instanceof InFeedCardProductVH) && !this.y) {
            this.y = true;
            LLLLLLL(0, holder);
        }
    }
}
