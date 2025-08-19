package com.bytedance.android.shopping.feed.cardlist.contentcard.list;

import X.C0D66;
import X.C344260DUv;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ContentCardInflowListAdapter extends C0D66<Object> {

    /* renamed from: t, reason: collision with root package name */
    public final LifecycleOwner f7113t;
    public final Integer u;
    public final Lazy v;
    public final Lazy w;
    public final Function1 x;

    @Override // X.AbstractC344560DVz
    public final void LLLLJI(ViewHolderFactoryRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 338), (Function2) null, new ALambdaS891S0100000_7(this, 339), 2, (Object) null);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        InflowListItem inflowListItem;
        C344260DUv c344260DUvLIZJ;
        Object item$default = DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if ((item$default instanceof InflowListItem) && (c344260DUvLIZJ = (inflowListItem = (InflowListItem) item$default).LIZJ()) != null && c344260DUvLIZJ.LIZJ() != null) {
            Map map = (Map) this.w.getValue();
            Integer numValueOf = Integer.valueOf(inflowListItem.LIZJ().LIZJ().hashCode());
            Object objValueOf = map.get(numValueOf);
            if (objValueOf == null) {
                int size = ((Map) this.w.getValue()).size() + 1;
                this.r.register(size, (Function2<? super Integer, ? super RecyclerView, Unit>) null, this.x);
                objValueOf = Integer.valueOf(size);
                map.put(numValueOf, objValueOf);
            }
            return ((Number) objValueOf).intValue();
        }
        return this.r.findItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentCardInflowListAdapter(LifecycleOwner lifecycleOwner, Integer num) {
        super(lifecycleOwner, new DiffUtil.ItemCallback<Object>() { // from class: X.0DPB
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Object oldItem, Object newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Object oldItem, Object newItem) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (!(oldItem instanceof InflowListItem) || !(newItem instanceof InflowListItem)) {
                    return false;
                }
                InflowListItem inflowListItem = (InflowListItem) oldItem;
                InflowListItem inflowListItem2 = (InflowListItem) newItem;
                if (!Intrinsics.areEqual(inflowListItem.LIZLLL(), inflowListItem2.LIZLLL())) {
                    return false;
                }
                C344260DUv c344260DUvLIZJ = inflowListItem.LIZJ();
                String strLIZJ2 = null;
                if (c344260DUvLIZJ != null) {
                    strLIZJ = c344260DUvLIZJ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                C344260DUv c344260DUvLIZJ2 = inflowListItem2.LIZJ();
                if (c344260DUvLIZJ2 != null) {
                    strLIZJ2 = c344260DUvLIZJ2.LIZJ();
                }
                if (!Intrinsics.areEqual(strLIZJ, strLIZJ2)) {
                    return false;
                }
                return true;
            }
        });
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f7113t = lifecycleOwner;
        this.u = num;
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(373));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(72));
        this.x = new ALambdaS891S0100000_7(this, 337);
    }
}
