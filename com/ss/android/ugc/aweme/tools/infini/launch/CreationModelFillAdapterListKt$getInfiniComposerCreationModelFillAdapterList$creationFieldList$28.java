package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28 extends FunctionReferenceImpl implements Function1<PublishModel, Unit> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$28(Object obj) {
        super(1, obj, CreationData.class, "setPublishModel", "setPublishModel(Lcom/ss/ugc/aweme/creative/PublishModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PublishModel publishModel) {
        invoke2(publishModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PublishModel publishModel) {
        ((BaseShortVideoContext) this.receiver).setPublishModel(publishModel);
    }
}
