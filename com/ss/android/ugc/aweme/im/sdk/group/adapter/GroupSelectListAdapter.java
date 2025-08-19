package com.ss.android.ugc.aweme.im.sdk.group.adapter;

import X.AbstractC396590Fa2;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.viewholder.LandscapeGroupSelectViewHolder;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class GroupSelectListAdapter extends BaseSelectListAdapter<IMContact> {
    public static final /* synthetic */ int L = 0;
    public final boolean F;
    public final EnterRelationParams G;
    public final Lazy H;
    public RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> f10708J;
    public boolean K;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.f10708J;
    }

    public final GroupListViewModel LLLZL() {
        return (GroupListViewModel) this.H.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int size;
        List<T> list = this.mItems;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + LLLLZIL();
    }

    @Override // X.AbstractC1843740xyD, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.I = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.I = null;
    }

    @Override // X.AbstractC1843740xyD
    /* renamed from: LLLZIL, reason: merged with bridge method [inline-methods] */
    public final IMContact getItem(int i) {
        List<T> list;
        if (i < LLLLZIL() || i >= getItemCount() || (list = this.mItems) == 0) {
            return null;
        }
        return (IMContact) list.get(i - LLLLZIL());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        GroupListViewModel groupListViewModelLLLZL = LLLZL();
        if (groupListViewModelLLLZL != null && groupListViewModelLLLZL.f == 21) {
            return 1;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindBasicViewHolder(holder, i);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0FZt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GroupListViewModel groupListViewModelLLLZL = this.a.LLLZL();
                if (groupListViewModelLLLZL != null) {
                    GroupSelectListAdapter groupSelectListAdapter = this.a;
                    ImMemberListMonitor.LIZIZ.invoke(Integer.valueOf(groupListViewModelLLLZL.f), groupSelectListAdapter.I, Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis), "bind_ok", Integer.valueOf(groupSelectListAdapter.getBasicItemCount()));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (i == 1) {
            return new LandscapeGroupSelectViewHolder(owner, parent, this.F, this.K);
        }
        return new GroupSelectViewHolder(owner, parent, this.F);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSelectListAdapter(LifecycleOwner owner, boolean z, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = z;
        this.G = enterRelationParams;
        this.mShowFooter = true;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupListViewModel.class);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 10));
        this.f10708J = new ALambdaS644S0200000_36(this, owner, 4);
    }
}
