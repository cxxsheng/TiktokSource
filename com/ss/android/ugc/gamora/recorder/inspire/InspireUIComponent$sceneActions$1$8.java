package com.ss.android.ugc.gamora.recorder.inspire;

import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class InspireUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<InspireCategory, Unit> {
    public InspireUIComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InspireUIComponent.class, "onTabSelect", "onTabSelect(Lcom/ss/android/ugc/aweme/inspire/model/InspireCategory;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InspireCategory inspireCategory) {
        ((InspireUIComponent) this.receiver).f = inspireCategory;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InspireCategory inspireCategory) {
        invoke2(inspireCategory);
        return Unit.INSTANCE;
    }
}
