package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public /* synthetic */ class C2FeedBaseCard$2$1 extends FunctionReferenceImpl implements Function1<Aweme, Boolean> {
    public C2FeedBaseCard$2$1(Object obj) {
        super(1, obj, C2Card.class, "isViewTypeMatched", "isViewTypeMatched(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Aweme p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((C2Card) this.receiver).LJJIZ(p0));
    }
}
