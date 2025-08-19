package com.ss.android.ugc.aweme.tools.infini.redpacket;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniRedPacketUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniRedPacketUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniRedPacketUIComponent.class, "hideRedPacketPage", "hideRedPacketPage()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((InfiniRedPacketUIComponent) this.receiver).ze();
    }
}
