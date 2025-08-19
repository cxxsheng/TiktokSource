package com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder;

import X.C1843290xxU;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public final class VipShareViewHolder extends SearchShareMemberListViewHolder {
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    public final SearchShareListViewModel l2() {
        return (SearchShareListViewModel) this.q.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipShareViewHolder(LifecycleOwner owner, ViewGroup parent) {
        super(owner, parent, false, 12, 0);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1843290xxU.class);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 31));
    }
}
