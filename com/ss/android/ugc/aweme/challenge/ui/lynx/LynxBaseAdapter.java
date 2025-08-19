package com.ss.android.ugc.aweme.challenge.ui.lynx;

import X.C0LYE;
import X.C1333320kgx;
import X.InterfaceC1329980kbZ;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.challenge.model.ChallengeMixFeed;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.AbsChallengeViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LynxBaseAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final RecyclerView a;
    public List<ChallengeMixFeed> b;
    public final Lazy c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ChallengeMixFeed> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<ChallengeMixFeed> list = this.b;
        Intrinsics.checkNotNull(list);
        return list.get(i).LIZIZ();
    }

    public LynxBaseAdapter(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(158));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof InterfaceC1329980kbZ) {
            ((InterfaceC1329980kbZ) holder).onViewRecycled();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1329980kbZ interfaceC1329980kbZ;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        List<ChallengeMixFeed> list = this.b;
        Intrinsics.checkNotNull(list);
        ChallengeMixFeed challengeMixFeed = list.get(i);
        if ((viewHolder instanceof InterfaceC1329980kbZ) && (interfaceC1329980kbZ = (InterfaceC1329980kbZ) viewHolder) != null) {
            DynamicPatch dynamicPatchLIZ = challengeMixFeed.LIZ();
            Intrinsics.checkNotNull(dynamicPatchLIZ);
            interfaceC1329980kbZ.LLJJI(dynamicPatchLIZ, i, challengeMixFeed.LIZJ());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i == 998) {
            return new AbsChallengeViewHolder(viewGroup) { // from class: X.0BD9
                public final ViewGroup c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewGroup);
                    Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup rootView = (ViewGroup) viewGroup;
                    Intrinsics.checkNotNullParameter(viewGroup, "itemView");
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    this.c = rootView;
                }
            };
        }
        int i2 = C1333320kgx.d;
        RecyclerView recyclerView = this.a;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1333320kgx(new C0LYE(context), recyclerView);
    }
}
