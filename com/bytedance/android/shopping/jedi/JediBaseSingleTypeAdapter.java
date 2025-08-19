package com.bytedance.android.shopping.jedi;

import X.C0DW3;
import X.C329230Cog;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfig;
import com.bytedance.jedi.arch.ext.list.differ.JediDifferConfigKt;
import com.bytedance.jedi.arch.ext.list.differ.JediListPrefetcher;
import com.bytedance.jedi.ext.adapter.JediListUpdateCallback;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class JediBaseSingleTypeAdapter<T> extends C0DW3<JediViewHolder> implements DiffableAdapter<T> {
    public final JediAsyncListDiffer<T> v;

    public abstract JediViewHolder LLLLLLJ(ViewGroup viewGroup);

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final JediAsyncListDiffer<T> getMDiffer() {
        return this.v;
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final List<T> getCurrentList() {
        return DiffableAdapter.DefaultImpls.getCurrentList(this);
    }

    @Override // X.AbstractC342640DOp, com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount();
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.v.getItemCount() + LLLLLJIL();
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends T> list) {
        DiffableAdapter.DefaultImpls.submitList(this, list);
    }

    @Override // X.C0DW0
    public final void LLLLLL(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, 0, (Function2) null, new ALambdaS891S0100000_7(this, (JediBaseSingleTypeAdapter<Object>) 412), 2, (Object) null);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final void submitList(List<? extends T> list, Function0<Unit> function0) {
        DiffableAdapter.DefaultImpls.submitList(this, list, function0);
    }

    @Override // com.bytedance.jedi.arch.ext.list.DiffableAdapter
    public final T getItem(int i, boolean z) {
        return (T) DiffableAdapter.DefaultImpls.getItem(this, i, z);
    }

    @Override // X.C0DW0
    public final T LLLLLJLJLL(int i, boolean z) {
        return this.v.getItem(i - LLLLLJIL(), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JediBaseSingleTypeAdapter(LifecycleOwner parent, DiffUtil.ItemCallback diffCallback, int i) {
        super(parent);
        diffCallback = (i & 2) != 0 ? new C329230Cog() : diffCallback;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        JediDifferConfig config = JediDifferConfigKt.asDifferConfig(diffCallback, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.v = new JediAsyncListDiffer<>(new JediListUpdateCallback(this, new ALambdaS891S0100000_7(this, (JediBaseSingleTypeAdapter<Object>) 411)), config, (JediListPrefetcher) null);
    }
}
