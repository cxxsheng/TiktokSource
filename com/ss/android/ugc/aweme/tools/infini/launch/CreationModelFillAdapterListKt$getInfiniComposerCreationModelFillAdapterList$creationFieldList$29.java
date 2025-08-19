package com.ss.android.ugc.aweme.tools.infini.launch;

import X.C0TET;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29 extends FunctionReferenceImpl implements Function1<EditPermissionModel, Unit> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$29(Object obj) {
        super(1, obj, C0TET.class, "composeFillPermissionModel", "composeFillPermissionModel(Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;Lcom/ss/android/ugc/aweme/shortvideo/editmodel/EditPermissionModel;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EditPermissionModel editPermissionModel) {
        invoke2(editPermissionModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EditPermissionModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.receiver;
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        baseShortVideoContext.setEditPermissionModel(p0, AwemePermissionModifierTag.COMPOSE_FILL_PERMISSION_MODEL_FOR_PASS);
    }
}
