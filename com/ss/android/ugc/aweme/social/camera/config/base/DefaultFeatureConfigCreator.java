package com.ss.android.ugc.aweme.social.camera.config.base;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultFeatureConfigCreator implements ISocialCameraFeature {
    public static final DefaultFeatureConfigCreator LIZ = new DefaultFeatureConfigCreator();
    public static final DefaultFeatureConfigMerger LIZIZ = new DefaultFeatureConfigMerger();

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final String name() {
        return "social_camera_feature_name";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final FeatureConfig LIZLLL() {
        return CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(663));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final void LIZ(Function2<? super String, ? super Function1<? super FeatureConfigDraftModel, ? extends FeatureConfig>, Unit> function2) {
        ISocialCameraFeature.DefaultImpls.LIZ(this, function2);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final FeatureConfig LIZJ(FeatureConfig featureConfig) {
        FeatureConfig featureConfigLIZLLL = LIZLLL();
        if (featureConfigLIZLLL == null) {
            SocialLog socialLog = SocialLog.LIZ;
            SocialLog.LJ(5, "IndependentPathFeatureConfigCreator", "merge social camera but params not compat", null);
        }
        new ALambdaS261S0300000_38(featureConfig, featureConfig, featureConfigLIZLLL, 26).invoke(LIZIZ);
        if (featureConfig == null) {
            if (featureConfigLIZLLL == null) {
                return LIZLLL();
            }
            return featureConfigLIZLLL;
        }
        return featureConfig;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraFeature
    public final void LIZIZ(FeatureConfigDraftModel featureConfigDraftModel, FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
    }
}
