package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenProfileMineViewPaperViewHelper$initViewModel$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenProfileMineViewPaperViewHelper$initViewModel$1(Object obj) {
        super(1, obj, TeenProfileMineViewPaperViewHelper.class, "changeTab", "changeTab(I)V", 0);
    }

    public final void invoke(int i) throws Resources.NotFoundException {
        ((TeenProfileMineViewPaperViewHelper) this.receiver).LJ(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws Resources.NotFoundException {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
