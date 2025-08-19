package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.flash;

import X.C0R1H;
import X.C680150QfK;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCCameraFlashUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCCameraFlashUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, AIGCCameraFlashUIComponent.class, "clickFlashIcon", "clickFlashIcon()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AIGCCameraFlashUIComponent aIGCCameraFlashUIComponent = (AIGCCameraFlashUIComponent) this.receiver;
        int i = aIGCCameraFlashUIComponent.e;
        int i2 = 2;
        if (i != 0) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 3;
            }
        }
        aIGCCameraFlashUIComponent.e = i2;
        aIGCCameraFlashUIComponent.setState(new ALambdaS31S0001000_16(i2, 11));
        C680150QfK c680150QfK = aIGCCameraFlashUIComponent.d;
        KProperty<?>[] kPropertyArr = AIGCCameraFlashUIComponent.i;
        ((C0R1H) c680150QfK.getValue(aIGCCameraFlashUIComponent, kPropertyArr[0])).SP0(i2);
        ((C0R1H) aIGCCameraFlashUIComponent.d.getValue(aIGCCameraFlashUIComponent, kPropertyArr[0])).O31(i2);
    }
}
