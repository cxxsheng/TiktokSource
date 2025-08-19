package com.bytedance.creativex.recorder.beauty;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class RecordBeautyLogicComponent$updatePanelComposerData$1 extends FunctionReferenceImpl implements Function2<String, String, int[]> {
    public RecordBeautyLogicComponent$updatePanelComposerData$1(Object obj) {
        super(2, obj, RecordBeautyLogicComponent.class, "checkComposerNodeExclusion", "checkComposerNodeExclusion(Ljava/lang/String;Ljava/lang/String;)[I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final int[] invoke(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ((RecordBeautyLogicComponent) this.receiver).checkComposerNodeExclusion(p0, p1);
    }
}
