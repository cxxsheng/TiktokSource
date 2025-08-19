package com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel;

import X.AbstractC1843000xx1;
import X.C1843280xxT;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes31.dex */
public final class IncentiveChatSearchShareListAdapter extends SearchShareListAdapter {
    public final Lazy P;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> Q;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZLZ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final SearchShareListViewModel LLLZZ() {
        return (SearchShareListViewModel) this.P.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatSearchShareListAdapter(LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1843280xxT.class);
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 5));
        this.Q = new ALambdaS644S0200000_36(this, owner, 1);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww
    public final AbstractC1843000xx1 LLLZIIL(ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new IncentiveListViewHolder(owner, parent);
    }
}
