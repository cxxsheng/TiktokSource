package com.ss.android.ugc.aweme.detail.jingxuan;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public final /* synthetic */ class JxPadCleanModeComponent$checkCleanContainerInit$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public JxPadCleanModeComponent$checkCleanContainerInit$3(Object obj) {
        super(0, obj, JxPadCleanModeComponent.class, "onEndTouch", "onEndTouch()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        JxPadCleanModeComponent jxPadCleanModeComponent = (JxPadCleanModeComponent) this.receiver;
        if (jxPadCleanModeComponent.x) {
            jxPadCleanModeComponent.x = false;
        } else {
            if (!jxPadCleanModeComponent.a.feedPlayerContext().LJIJJLI(jxPadCleanModeComponent.getCurrentAweme())) {
                return;
            }
            jxPadCleanModeComponent.LJLIL();
        }
    }
}
