package com.ss.android.ugc.aweme.discover.commodity.holder.optimize;

import X.C0YJO;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final /* synthetic */ class BaseSearchProductOnlyViewHolder$bindMainPictureLabel$1 extends FunctionReferenceImpl implements Function1<BaseSearchResultMobEvent<?>, Unit> {
    public BaseSearchProductOnlyViewHolder$bindMainPictureLabel$1(Object obj) {
        super(1, obj, BaseSearchProductOnlyViewHolder.class, "initMobEvent", "initMobEvent(Lcom/ss/android/ugc/aweme/search/mob/BaseSearchResultMobEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        invoke2(baseSearchResultMobEvent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(BaseSearchResultMobEvent<?> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C0YJO) this.receiver).x2(p0);
    }
}
