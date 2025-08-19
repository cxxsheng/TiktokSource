package com.im.platform.aweme.editor;

import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.ugc.aweme.EditorComposer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public final /* synthetic */ class ImVideoEditorConfigService$registerConfigs$2$2 extends FunctionReferenceImpl implements Function1<InfiniEditorComposerDraftModel, EditorComposer> {
    public ImVideoEditorConfigService$registerConfigs$2$2(Object obj) {
        super(1, obj, ImVideoEditorConfigService.class, "createEditor", "createEditor(Lcom/ss/android/ugc/aweme/services/composer/draft/InfiniEditorComposerDraftModel;)Lcom/ss/ugc/aweme/EditorComposer;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final EditorComposer invoke(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel) {
        ImVideoEditorConfigService imVideoEditorConfigService = (ImVideoEditorConfigService) this.receiver;
        imVideoEditorConfigService.getClass();
        return CreationDslKt.infiniEditor(new ALambdaS485S0200000_12(infiniEditorComposerDraftModel, imVideoEditorConfigService, 20));
    }
}
