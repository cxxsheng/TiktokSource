package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20 extends FunctionReferenceImpl implements Function1<POIModel, Unit> {
    public CreationModelFillAdapterListKt$getInfiniCreationModelFillAdapterList$creationFieldList$20(Object obj) {
        super(1, obj, CreationData.class, "setPOIModel", "setPOIModel(Lcom/ss/ugc/aweme/poi/POIModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(POIModel pOIModel) {
        invoke2(pOIModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(POIModel pOIModel) {
        ((BaseShortVideoContext) this.receiver).setPOIModel(pOIModel);
    }
}
