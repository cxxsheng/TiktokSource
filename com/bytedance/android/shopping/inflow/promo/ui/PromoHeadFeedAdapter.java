package com.bytedance.android.shopping.inflow.promo.ui;

import X.AbstractC328880Co7;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromoHeadFeedAdapter extends AbstractC328880Co7<FeedCard> {
    public final LifecycleOwner w;
    public final List<FeedCard> x;

    @Override // X.C0DW0, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.u.findItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoHeadFeedAdapter(LifecycleOwner owner) {
        super(owner, null, 6);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.w = owner;
        this.x = new ArrayList();
    }

    @Override // X.C0DW0
    public final void LLLLLL(ViewHolderFactoryRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 402), (Function2) null, new ALambdaS891S0100000_7(this, 403), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 404), (Function2) null, new ALambdaS891S0100000_7(this, 405), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 406), (Function2) null, new ALambdaS891S0100000_7(this, 407), 2, (Object) null);
    }

    @Override // X.AbstractC328880Co7, com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<FeedCard> list) {
        Integer type;
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.x).clear();
        ((ArrayList) this.x).addAll(list);
        ArrayList arrayList = new ArrayList();
        if ((!list.isEmpty()) && (type = ((FeedCard) CollectionsKt___CollectionsKt.first((List) list)).getType()) != null && type.intValue() == 1) {
            arrayList.add(CollectionsKt___CollectionsKt.first((List) list));
        } else {
            arrayList.addAll(list);
        }
        DiffableAdapter.DefaultImpls.submitList(this, arrayList);
    }
}
