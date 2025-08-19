package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GFA;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationComponent$loadPortraitModel$1 implements C0GFA {
    public final /* synthetic */ AICreationComponent LIZ;

    @Override // X.C0GFA
    public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
    }

    @Override // X.C0GFA
    public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
    }

    public AICreationComponent$loadPortraitModel$1(AICreationComponent aICreationComponent) {
        this.LIZ = aICreationComponent;
    }

    @Override // X.C0GFA
    public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0GFA
    public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
        AiPortraitModelStruct model;
        if (aiProfileModelResponse == null || aiProfileModelResponse.getModel() == null || ((model = aiProfileModelResponse.getModel()) != null && model.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFailed.getValue())) {
            this.LIZ.setState(AFLambdaS362S0000000_9.get$arr$(599));
        } else {
            this.LIZ.setState(new ALambdaS893S0100000_9(aiProfileModelResponse, 1084));
        }
    }
}
