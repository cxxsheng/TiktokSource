package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.C1304790jww;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenBaseFeedTopBarComponent$initViewModel$1 extends FunctionReferenceImpl implements Function1<Aweme, Unit> {
    public TeenBaseFeedTopBarComponent$initViewModel$1(Object obj) {
        super(1, obj, C1304790jww.class, "trySyncGuessWord", "trySyncGuessWord(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme) {
        invoke2(aweme);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Aweme aweme) {
        ((C1304790jww) this.receiver).LLILII(aweme);
    }
}
