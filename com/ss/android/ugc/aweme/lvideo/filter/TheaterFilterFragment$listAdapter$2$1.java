package com.ss.android.ugc.aweme.lvideo.filter;

import X.C09LK;
import com.ss.android.ugc.aweme.lvideo.filter.viewbinder.CardEventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public /* synthetic */ class TheaterFilterFragment$listAdapter$2$1 extends FunctionReferenceImpl implements Function2<CardEventType, C09LK, Unit> {
    public TheaterFilterFragment$listAdapter$2$1(Object obj) {
        super(2, obj, TheaterFilterFragment.class, "onCardEvent", "onCardEvent(Lcom/ss/android/ugc/aweme/lvideo/filter/viewbinder/CardEventType;Lcom/ss/android/ugc/aweme/lvideo/filter/model/CoverModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(CardEventType cardEventType, C09LK c09lk) {
        invoke2(cardEventType, c09lk);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CardEventType p0, C09LK p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((TheaterFilterFragment) this.receiver).onCardEvent(p0, p1);
    }
}
