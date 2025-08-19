package com.bytedance.android.shopping.feed.cardlist.anchor.list;

import X.C0D66;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorInflowCardAdapter extends C0D66<Object> {

    /* renamed from: t, reason: collision with root package name */
    public final LifecycleOwner f7111t;
    public final AnchorV3Param u;
    public final Lazy v;

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.r.findItemViewType(i);
    }

    @Override // X.AbstractC344560DVz
    public final void LLLLJI(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 326), (Function2) null, new ALambdaS891S0100000_7(this, 327), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 328), (Function2) null, AFLambdaS359S0000000_7.get$arr$(170), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 329), (Function2) null, AFLambdaS359S0000000_7.get$arr$(171), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorInflowCardAdapter(LifecycleOwner lifeCycleOwner, AnchorV3Param anchorV3Param) {
        super(lifeCycleOwner, new DiffUtil.ItemCallback<Object>() { // from class: X.0DOa
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if ((oldItem instanceof C339860DDx) && (newItem instanceof C339860DDx)) {
                    if (((C339860DDx) oldItem).LIZ == ((C339860DDx) newItem).LIZ) {
                        return true;
                    }
                    return false;
                }
                if ((oldItem instanceof C0DE8) && (newItem instanceof C0DE8)) {
                    return true;
                }
                boolean z = oldItem instanceof InflowListItem;
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if ((oldItem instanceof InflowListItem) && (newItem instanceof InflowListItem)) {
                    return Intrinsics.areEqual(((InflowListItem) oldItem).LIZLLL(), ((InflowListItem) newItem).LIZLLL());
                }
                if ((oldItem instanceof C0DE8) && (newItem instanceof C0DE8)) {
                    return true;
                }
                if ((oldItem instanceof C339860DDx) && (newItem instanceof C339860DDx)) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.f7111t = lifeCycleOwner;
        this.u = anchorV3Param;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(371));
    }
}
