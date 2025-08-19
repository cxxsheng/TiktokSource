package com.ss.android.ugc.aweme.social.camera.config;

import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISocialCameraFeature {
    void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2);

    void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig);

    FeatureConfig LIZJ(FeatureConfig featureConfig);

    FeatureConfig LIZLLL();

    String name();

    public static final class DefaultImpls {
        public static void LIZ(ISocialCameraFeature iSocialCameraFeature, Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> register) {
            Intrinsics.checkNotNullParameter(register, "register");
            register.invoke(iSocialCameraFeature.name(), new ALambdaS896S0100000_12(iSocialCameraFeature, 851));
        }
    }
}
