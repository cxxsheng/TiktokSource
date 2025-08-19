package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GMS;
import X.C0GMT;
import X.C2274291DtI;
import X.InterfaceC420390GTq;
import android.app.Activity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireBottomAICreationEntranceComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InspireBottomAICreationEntranceComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InspireBottomAICreationEntranceComponent.class, "onClick", "onClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiPortraitModelListResponse value;
        LiveData<AiPortraitModelListResponse> liveDataGO0;
        InspireBottomAICreationEntranceComponent inspireBottomAICreationEntranceComponent = (InspireBottomAICreationEntranceComponent) this.receiver;
        inspireBottomAICreationEntranceComponent.getClass();
        Activity activityLJ = C2274291DtI.LJ(inspireBottomAICreationEntranceComponent);
        ShortVideoContext shortVideoContext = (ShortVideoContext) inspireBottomAICreationEntranceComponent.d.getValue(inspireBottomAICreationEntranceComponent, InspireBottomAICreationEntranceComponent.h[0]);
        InterfaceC420390GTq interfaceC420390GTq = (InterfaceC420390GTq) inspireBottomAICreationEntranceComponent.findReadyComponent(inspireBottomAICreationEntranceComponent, InterfaceC420390GTq.class);
        if (interfaceC420390GTq != null && (liveDataGO0 = interfaceC420390GTq.gO0()) != null) {
            value = liveDataGO0.getValue();
        } else {
            value = null;
        }
        new C0GMS(C0GMT.LIZ(activityLJ, shortVideoContext, null, "inspiration", "inspiration_start", null, value, null, null, null, 3788)).LIZ();
    }
}
