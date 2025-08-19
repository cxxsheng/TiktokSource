package com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.model;

import X.C554370Lhw;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.HashMap;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class C2PreloadFlow extends BaseDataFlowViewModel<C2Model, C554370Lhw<C2Model>> {
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C2Model> ql1() {
        return new C554370Lhw<>(null);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2PreloadFlow$doLoadMoreDownwards$1(this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2PreloadFlow$doRefresh$1(this, null), 2, null);
    }
}
