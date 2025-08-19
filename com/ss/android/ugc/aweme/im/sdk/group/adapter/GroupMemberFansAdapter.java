package com.ss.android.ugc.aweme.im.sdk.group.adapter;

import X.AbstractC396590Fa2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupMemberFansViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class GroupMemberFansAdapter extends BaseSelectListAdapter<IMContact> {
    public final Context F;
    public final Lazy G;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.H;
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

    @Override // X.AbstractC1843740xyD
    /* renamed from: LLLZIL, reason: merged with bridge method [inline-methods] */
    public final IMContact getItem(int i) {
        List<T> list;
        if (i < LLLLZIL() || i >= getItemCount() || (list = this.mItems) == 0) {
            return null;
        }
        return (IMContact) list.get(i - LLLLZIL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GroupMemberFansAdapter(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = (Context) owner;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupMemberFansViewModel.class);
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 7));
        this.H = new ALambdaS996S0100000_8(this, 13);
        this.mShowFooter = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new GroupMemberFansViewHolder(owner, parent);
    }
}
