package com.im.platform.aweme.editor;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public final /* synthetic */ class ImVideoEditorConfigService$registerConfigs$2$3 extends FunctionReferenceImpl implements Function1<PublishComposerDraftModel, PublishComposerCompat> {
    public ImVideoEditorConfigService$registerConfigs$2$3(Object obj) {
        super(1, obj, ImVideoEditorConfigService.class, "createPublish", "createPublish(Lcom/ss/android/ugc/aweme/services/composer/draft/PublishComposerDraftModel;)Lcom/ss/android/ugc/aweme/services/composer/publish/PublishComposerCompat;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final PublishComposerCompat invoke(PublishComposerDraftModel publishComposerDraftModel) {
        ImVideoEditorConfigService imVideoEditorConfigService = (ImVideoEditorConfigService) this.receiver;
        imVideoEditorConfigService.getClass();
        return CreationDslKt.publish(new ALambdaS485S0200000_12(publishComposerDraftModel, imVideoEditorConfigService, 21));
    }
}
