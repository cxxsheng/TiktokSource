package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar;

import X.C2274291DtI;
import X.C680160QfL;
import X.C680870QgU;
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
public /* synthetic */ class AIGCTopBarUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCTopBarUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, C680870QgU.class, "next", "next()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C680870QgU c680870QgU = (C680870QgU) this.receiver;
        c680870QgU.getClass();
        ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(c680870QgU, 424);
        Activity activityLJ = C2274291DtI.LJ(c680870QgU);
        C680160QfL c680160QfL = c680870QgU.g;
        KProperty<?>[] kPropertyArr = C680870QgU.l;
        AIGCCameraNextStageKt.LIZ(activityLJ, (AICreationLoraBusinessParams) c680160QfL.getValue(c680870QgU, kPropertyArr[3]), (AICreationLoraMobParams) c680870QgU.h.getValue(c680870QgU, kPropertyArr[4]), CollectionsKt__CollectionsKt.emptyList(), c680870QgU.s0().Nv(), aLambdaS847S0100000_16, "AIGCTopBarUIStateComponent");
        AIGCMobUtils.LJJII(c680870QgU.s0().Nv().size(), "finish");
    }
}
