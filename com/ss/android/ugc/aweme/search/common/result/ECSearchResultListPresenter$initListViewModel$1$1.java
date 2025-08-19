package com.ss.android.ugc.aweme.search.common.result;

import X.C892390Yss;
import X.C892400Yst;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class ECSearchResultListPresenter$initListViewModel$1$1 extends FunctionReferenceImpl implements Function2<BaseAdapter<SearchAggregateCommodity>, C892400Yst, Unit> {
    public ECSearchResultListPresenter$initListViewModel$1$1(Object obj) {
        super(2, obj, C892390Yss.class, "handleListUpdateEvent", "handleListUpdateEvent(Lcom/ss/android/ugc/aweme/common/adapter/BaseAdapter;Lcom/ss/android/ugc/aweme/search/common/event/ECSearchListEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(BaseAdapter<SearchAggregateCommodity> baseAdapter, C892400Yst c892400Yst) {
        invoke2(baseAdapter, c892400Yst);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BaseAdapter<SearchAggregateCommodity> baseAdapter, C892400Yst p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        C892390Yss.LIZ(baseAdapter, p1);
    }
}
