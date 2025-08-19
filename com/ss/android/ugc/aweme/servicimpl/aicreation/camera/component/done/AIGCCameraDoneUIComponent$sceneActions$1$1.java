package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.done;

import X.C2274291DtI;
import X.C680160QfL;
import X.C680860QgT;
import android.app.Activity;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCCameraNextStageKt;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCCameraDoneUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCCameraDoneUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, C680860QgT.class, "next", "next()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C680860QgT c680860QgT = (C680860QgT) this.receiver;
        c680860QgT.getClass();
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(c680860QgT, 416);
        Activity activityLJ = C2274291DtI.LJ(c680860QgT);
        C680160QfL c680160QfL = c680860QgT.e;
        KProperty<?>[] kPropertyArr = C680860QgT.k;
        AIGCCameraNextStageKt.LIZ(activityLJ, (AICreationLoraBusinessParams) c680160QfL.getValue(c680860QgT, kPropertyArr[1]), (AICreationLoraMobParams) c680860QgT.f.getValue(c680860QgT, kPropertyArr[2]), CollectionsKt__CollectionsKt.emptyList(), c680860QgT.s0().Nv(), aLambdaS847S0100000_16, "AIGCCameraDoneComponent");
        AIGCMobUtils.LJJII(c680860QgT.s0().Nv().size(), "button_finish");
    }
}
