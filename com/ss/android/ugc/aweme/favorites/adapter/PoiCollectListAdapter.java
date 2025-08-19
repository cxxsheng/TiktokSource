package com.ss.android.ugc.aweme.favorites.adapter;

import X.C05PK;
import X.C0DXE;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCollectListAdapter extends C0DXE<C05PK> {
    public final LifecycleOwner z;

    @Override // X.C0DXG, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        C05PK c05pk = (C05PK) DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if (c05pk != null) {
            return c05pk.LIZ;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.C0DXG
    public final void LLLLLZL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, 1, (Function2) null, AFLambdaS401S0000000_42.get$arr$(39), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, 0, (Function2) null, AFLambdaS401S0000000_42.get$arr$(40), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, 2, (Function2) null, AFLambdaS354S0000000_2.get$arr$(118), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, 3, (Function2) null, AFLambdaS354S0000000_2.get$arr$(119), 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCollectListAdapter(LifecycleOwner parent, ListMiddleware listMiddleware) {
        super(parent, null, listMiddleware, 2);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.z = parent;
    }
}
