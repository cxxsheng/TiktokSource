package com.ss.android.ugc.aweme.social.camera.config;

import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISocialCameraFlow {
    void LIZ(Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> function2);

    FlowConfig LIZIZ(FlowConfig flowConfig);

    FlowConfig LIZJ();

    String name();

    public static final class DefaultImpls {
        public static void LIZ(ISocialCameraFlow iSocialCameraFlow, Function2<? super String, ? super Function1<? super FlowConfigDraftModel, ? extends FlowConfig>, Unit> register) {
            Intrinsics.checkNotNullParameter(register, "register");
            register.invoke(iSocialCameraFlow.name(), new ALambdaS896S0100000_12(iSocialCameraFlow, 852));
        }
    }
}
