package com.ss.android.ugc.aweme.video.hashtag;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class FakeHorizontalHashTagListModule$mHorizontalHashTagListAdapter$2$3 extends FunctionReferenceImpl implements Function2<Integer, AVChallenge, Unit> {
    public FakeHorizontalHashTagListModule$mHorizontalHashTagListAdapter$2$3(Object obj) {
        super(2, obj, FakeHorizontalHashTagListModule.class, "onItemClick", "onItemClick(ILcom/ss/android/ugc/aweme/shortvideo/AVChallenge;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, AVChallenge aVChallenge) {
        invoke(num.intValue(), aVChallenge);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, AVChallenge p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((FakeHorizontalHashTagListModule) this.receiver).LJ(p1);
    }
}
