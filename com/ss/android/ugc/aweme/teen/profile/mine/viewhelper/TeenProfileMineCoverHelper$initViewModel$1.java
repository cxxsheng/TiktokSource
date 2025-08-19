package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class TeenProfileMineCoverHelper$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenProfileMineCoverHelper$initViewModel$1(Object obj) {
        super(1, obj, TeenProfileMineCoverHelper.class, "updateUserCover", "updateUserCover(I)V", 0);
    }

    public final void invoke(int i) {
        ((TeenProfileMineCoverHelper) this.receiver).LJ(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
