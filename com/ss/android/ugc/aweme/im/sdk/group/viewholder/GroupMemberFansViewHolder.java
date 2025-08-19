package com.ss.android.ugc.aweme.im.sdk.group.viewholder;

import X.AbstractC397190Fb0;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public final class GroupMemberFansViewHolder extends RelationMemberViewHolder {
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder
    public final String q2() {
        GroupMemberFansViewModel groupMemberFansViewModel;
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.C;
        if (!(abstractC397190Fb0 instanceof GroupMemberFansViewModel) || (groupMemberFansViewModel = (GroupMemberFansViewModel) abstractC397190Fb0) == null) {
            return null;
        }
        return groupMemberFansViewModel.f10741t;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder
    public final List<IMContact> t2() {
        GroupMemberFansViewModel groupMemberFansViewModel;
        AbstractC397190Fb0<?> abstractC397190Fb0 = this.C;
        if (!(abstractC397190Fb0 instanceof GroupMemberFansViewModel) || (groupMemberFansViewModel = (GroupMemberFansViewModel) abstractC397190Fb0) == null) {
            return null;
        }
        return groupMemberFansViewModel.u;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.RelationMemberViewHolder
    public final AbstractC397190Fb0<?> u2() {
        Object context = this.s.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(GroupMemberFansViewModel.class);
        return (AbstractC397190Fb0) LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8((LifecycleOwner) context, orCreateKotlinClass, orCreateKotlinClass, 11)).getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberFansViewHolder(LifecycleOwner owner, ViewGroup parent) {
        super(owner, parent, 0, (Integer) null, 28);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
