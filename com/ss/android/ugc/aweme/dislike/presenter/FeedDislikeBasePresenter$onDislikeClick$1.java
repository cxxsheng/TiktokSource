package com.ss.android.ugc.aweme.dislike.presenter;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class FeedDislikeBasePresenter$onDislikeClick$1 extends FunctionReferenceImpl implements Function1<Aweme, Unit> {
    public FeedDislikeBasePresenter$onDislikeClick$1(Object obj) {
        super(1, obj, FeedDislikeBasePresenter.class, "deleteAweme", "deleteAweme(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme) {
        invoke2(aweme);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Aweme p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FeedDislikeBasePresenter) this.receiver).LJJJJLI(p0);
    }
}
