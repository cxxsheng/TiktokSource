package com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.adapter;

import X.AbstractC396590Fa2;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.IncentiveGroupSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class IncentiveGroupSelectListAdapter extends GroupSelectListAdapter {
    public final EnterRelationParams M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> f10636O;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupSelectListAdapter, com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.f10636O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveGroupSelectListAdapter(LifecycleOwner owner, EnterRelationParams enterRelationParams) {
        super(owner, false, enterRelationParams);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.M = enterRelationParams;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupListViewModel.class);
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 6));
        this.f10636O = new ALambdaS644S0200000_36(this, owner, 2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.adapter.GroupSelectListAdapter, com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new IncentiveGroupSelectViewHolder(owner, parent);
    }
}
