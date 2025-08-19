package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3 extends FunctionReferenceImpl implements Function0<EditReportModel> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$3(Object obj) {
        super(0, obj, CreationData.class, "getEditReportModel", "getEditReportModel()Lcom/ss/android/ugc/aweme/shortvideo/editmodel/EditReportModel;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final EditReportModel invoke() {
        return ((BaseShortVideoContext) this.receiver).getEditReportModel();
    }
}
