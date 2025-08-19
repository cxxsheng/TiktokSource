package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.AbstractC20195513tO;
import X.C1231060i21;
import X.C1231120i27;
import X.C20140813kZ;
import X.C554320Lhr;
import X.C554370Lhw;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class ListenAwemeMidRecommendFlow extends AbstractC20195513tO {
    public long A;
    public long B;
    public long C;
    public Job D;
    public final C1231120i27 E;
    public int F;
    public final C1231060i21 G;
    public final Fragment x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C20140813kZ> ql1() {
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(62);
        return new C554370Lhw<C20140813kZ>(aFLambdaS384S0000000_26) { // from class: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeMidRecommendFlow$initDataSet$1
            @Override // X.C554370Lhw
            public final void LIZ(C20140813kZ c20140813kZ) {
                C20140813kZ item = c20140813kZ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZLLL.Hl1(item);
            }

            @Override // X.C554370Lhw
            public final void LIZLLL(List<C20140813kZ> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS384S0000000_26.get$arr$(61));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        this.D = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.G, null, new ListenAwemeMidRecommendFlow$doLoadMoreDownwards$1(this, map, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.G, null, new ListenAwemeMidRecommendFlow$doRefresh$1(this, map, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeMidRecommendFlow(Fragment fragment, C20140813kZ c20140813kZ) {
        super(new C554320Lhr(true, false, false, false, 26));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = fragment;
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(432));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 357));
        this.A = -1L;
        this.E = new C1231120i27("/aweme/v2/medium/listen_channel/feed/");
        this.G = new C1231060i21(CoroutineExceptionHandler.Key, this);
        ArrayList arrayList = new ArrayList();
        if (c20140813kZ != null) {
            arrayList.add(c20140813kZ);
        }
        Gl1(arrayList, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Il1(java.lang.String r16, java.util.HashMap<java.lang.String, java.lang.Object> r17, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.FeedItemList> r18) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeMidRecommendFlow.Il1(java.lang.String, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
