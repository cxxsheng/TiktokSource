package com.im.platform.aweme.editor;

import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public final /* synthetic */ class ImVideoEditorConfigService$registerConfigs$2$1 extends FunctionReferenceImpl implements Function1<BizDataComposerDraftModel, BizDataCompat> {
    public ImVideoEditorConfigService$registerConfigs$2$1(Object obj) {
        super(1, obj, ImVideoEditorConfigService.class, "createBizData", "createBizData(Lcom/ss/android/ugc/aweme/services/composer/draft/BizDataComposerDraftModel;)Lcom/ss/android/ugc/aweme/services/composer/common/BizDataCompat;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BizDataCompat invoke(BizDataComposerDraftModel bizDataComposerDraftModel) {
        ImVideoEditorConfigService imVideoEditorConfigService = (ImVideoEditorConfigService) this.receiver;
        imVideoEditorConfigService.getClass();
        return CreationDslKt.bizData(new ALambdaS485S0200000_12(bizDataComposerDraftModel, imVideoEditorConfigService, 19));
    }
}
