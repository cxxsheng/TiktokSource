package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C09CI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes28.dex */
public final /* synthetic */ class JxPadCleanModeComponent$checkCleanContainerInit$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public JxPadCleanModeComponent$checkCleanContainerInit$2(Object obj) {
        super(0, obj, JxPadCleanModeComponent.class, "onIntercept", "onIntercept()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        JxPadCleanModeComponent jxPadCleanModeComponent = (JxPadCleanModeComponent) this.receiver;
        if (jxPadCleanModeComponent.u) {
            jxPadCleanModeComponent.LJJZ();
            C09CI.LIZ(false, jxPadCleanModeComponent.a, "slide");
        }
    }
}
