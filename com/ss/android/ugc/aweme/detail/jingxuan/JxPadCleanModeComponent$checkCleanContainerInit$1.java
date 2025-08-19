package com.ss.android.ugc.aweme.detail.jingxuan;

import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes28.dex */
public final /* synthetic */ class JxPadCleanModeComponent$checkCleanContainerInit$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public JxPadCleanModeComponent$checkCleanContainerInit$1(Object obj) {
        super(0, obj, JxPadCleanModeComponent.class, "onTouch", "onTouch()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CountDownTimer countDownTimer = ((JxPadCleanModeComponent) this.receiver).j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
