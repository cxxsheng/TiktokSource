package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2 extends FunctionReferenceImpl implements Function0<EditContextModel> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$projectFieldList$2(Object obj) {
        super(0, obj, CreationData.class, "getEditContextModel", "getEditContextModel()Lcom/ss/android/ugc/aweme/shortvideo/editmodel/EditContextModel;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final EditContextModel invoke() {
        return ((BaseShortVideoContext) this.receiver).getEditContextModel();
    }
}
