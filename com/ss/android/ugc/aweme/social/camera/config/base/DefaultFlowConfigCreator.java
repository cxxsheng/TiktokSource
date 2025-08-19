package com.ss.android.ugc.aweme.social.camera.config.base;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;

/* loaded from: classes5.dex */
public final class DefaultFlowConfigCreator implements ISocialCameraFlow {
    public static final DefaultFlowConfigCreator LIZ = new DefaultFlowConfigCreator();

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
    public final String name() {
        return "social_camera_flow_name";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
    public final FlowConfig LIZJ() {
        return CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(759));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
    public final void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2) {
        ISocialCameraFlow.DefaultImpls.LIZ(this, function2);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFlow
    public final FlowConfig LIZIZ(FlowConfig flowConfig) {
        return LIZJ();
    }
}
