package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2 extends FunctionReferenceImpl implements Function1<EditContextModel, Unit> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$2(Object obj) {
        super(1, obj, CreationData.class, "setEditContextModel", "setEditContextModel(Lcom/ss/android/ugc/aweme/shortvideo/editmodel/EditContextModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EditContextModel editContextModel) {
        invoke2(editContextModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EditContextModel editContextModel) {
        ((BaseShortVideoContext) this.receiver).setEditContextModel(editContextModel);
    }
}
