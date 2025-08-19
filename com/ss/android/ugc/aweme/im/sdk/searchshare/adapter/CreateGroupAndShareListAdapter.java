package com.ss.android.ugc.aweme.im.sdk.searchshare.adapter;

import X.AbstractC396590Fa2;
import X.C1840280xsd;
import X.C396440FZn;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class CreateGroupAndShareListAdapter extends BaseSelectListAdapter<IMContact> {
    public final Lazy F;
    public boolean G;
    public RecyclerView H;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> I;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.I;
    }

    public final RelationMemberListViewModel LLLZIL() {
        return (RelationMemberListViewModel) this.F.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.H = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.H = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupAndShareListAdapter(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 24));
        this.I = new ALambdaS996S0100000_8(this, 18);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindBasicViewHolder(holder, i);
        if (i >= LLLLZIL() && getItem(i) != null) {
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.CreateGroupAndShareListAdapter.onBindBasicViewHolder.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    CreateGroupAndShareListAdapter createGroupAndShareListAdapter = CreateGroupAndShareListAdapter.this;
                    if (createGroupAndShareListAdapter.G) {
                        return;
                    }
                    int i2 = i;
                    RecyclerView recyclerView = createGroupAndShareListAdapter.H;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    C1840280xsd.LIZ(i2, layoutManager, CreateGroupAndShareListAdapter.this.x.LIZ(), new ALambdaS920S0100000_36(CreateGroupAndShareListAdapter.this, 414));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        C396440FZn c396440FZn = new C396440FZn(parent, owner);
        c396440FZn.f1550t = false;
        return c396440FZn;
    }
}
