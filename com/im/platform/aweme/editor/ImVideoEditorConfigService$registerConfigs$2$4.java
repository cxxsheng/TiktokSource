package com.im.platform.aweme.editor;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public final /* synthetic */ class ImVideoEditorConfigService$registerConfigs$2$4 extends FunctionReferenceImpl implements Function1<FeatureConfigDraftModel, FeatureConfig> {
    public ImVideoEditorConfigService$registerConfigs$2$4(Object obj) {
        super(1, obj, ImVideoEditorConfigService.class, "createFeatureConfig", "createFeatureConfig(Lcom/ss/android/ugc/aweme/services/composer/draft/FeatureConfigDraftModel;)Lcom/ss/android/ugc/aweme/services/composer/feature/FeatureConfig;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final FeatureConfig invoke(FeatureConfigDraftModel featureConfigDraftModel) {
        this.receiver.getClass();
        return CreationDslKt.featureConfig(AFLambdaS365S0000000_12.get$arr$(118));
    }
}
