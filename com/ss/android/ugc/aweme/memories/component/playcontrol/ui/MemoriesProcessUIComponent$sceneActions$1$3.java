package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import X.InterfaceC1374890lm0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesProcessUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    public MemoriesProcessUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, MemoriesProcessUIComponent.class, "canProgressTouch", "canProgressTouch()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        MemoriesProcessUIComponent memoriesProcessUIComponent = (MemoriesProcessUIComponent) this.receiver;
        return Boolean.valueOf(((InterfaceC1374890lm0) memoriesProcessUIComponent.d.getValue(memoriesProcessUIComponent, MemoriesProcessUIComponent.i[2])).US0(memoriesProcessUIComponent.s0().r5().getData().getUuid()));
    }
}
