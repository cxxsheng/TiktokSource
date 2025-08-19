package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class BaseSearchLiveCommodityViewHolder$bindMainPictureLabel$1 extends FunctionReferenceImpl implements Function1<BaseSearchResultMobEvent<?>, Unit> {
    public BaseSearchLiveCommodityViewHolder$bindMainPictureLabel$1(Object obj) {
        super(1, obj, BaseSearchLiveCommodityViewHolder.class, "initComodityMobEvent", "initComodityMobEvent(Lcom/ss/android/ugc/aweme/search/mob/BaseSearchResultMobEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        invoke2(baseSearchResultMobEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BaseSearchResultMobEvent<?> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        BaseSearchLiveCommodityViewHolder baseSearchLiveCommodityViewHolder = (BaseSearchLiveCommodityViewHolder) this.receiver;
        baseSearchLiveCommodityViewHolder.getClass();
        baseSearchLiveCommodityViewHolder.D2().LJIIIZ(p0);
    }
}
