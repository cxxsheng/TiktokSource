package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C0Y11;
import X.C0Y9Q;
import X.InterfaceC872300Y3t;
import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchCommodityLiveViewHolder extends SearchBaseLiveViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public a0 f9374m;

    @Override // com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final a0 l2() {
        return this.f9374m;
    }

    @Override // com.ss.android.ugc.aweme.search.viewholder.SearchBaseLiveViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final void r2(a0 a0Var) {
        this.f9374m = a0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchCommodityLiveViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 playVideoObserver, a0 a0Var, Boolean bool) {
        super(itemView, interfaceC872300Y3t, playVideoObserver, a0Var, bool);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.f9374m = a0Var;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            this.i = C0Y9Q.LIZ(new ALambdaS244S0300000_21(this, interfaceC872300Y3t, playVideoObserver, 1));
        }
    }
}
