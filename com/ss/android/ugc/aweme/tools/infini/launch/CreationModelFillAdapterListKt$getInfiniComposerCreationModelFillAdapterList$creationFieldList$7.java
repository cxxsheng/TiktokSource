package com.ss.android.ugc.aweme.tools.infini.launch;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CreationModelFillAdapterListKt$getInfiniComposerCreationModelFillAdapterList$creationFieldList$7(Object obj) {
        super(1, obj, CreationData.class, "setMainBusinessData", "setMainBusinessData(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((BaseShortVideoContext) this.receiver).setMainBusinessData(str);
    }
}
