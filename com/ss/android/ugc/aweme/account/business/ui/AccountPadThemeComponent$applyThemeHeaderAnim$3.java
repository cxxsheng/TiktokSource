package com.ss.android.ugc.aweme.account.business.ui;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes13.dex */
public /* synthetic */ class AccountPadThemeComponent$applyThemeHeaderAnim$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public AccountPadThemeComponent$applyThemeHeaderAnim$3(Object obj) {
        super(0, obj, ValueAnimator.class, "reverse", "reverse()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ValueAnimator) this.receiver).reverse();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
