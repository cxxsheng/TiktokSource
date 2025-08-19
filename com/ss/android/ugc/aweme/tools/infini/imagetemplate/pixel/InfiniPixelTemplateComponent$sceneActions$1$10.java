package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U9H;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$10 extends AdaptedFunctionReference implements Function1<C0U9H, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$10(Object obj) {
        super(1, obj, InfiniPixelTemplateComponent.class, "requestTemplateListWithKey", "requestTemplateListWithKey(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/TemplateTab;Lcom/ss/android/ugc/aweme/shortvideo/editmodel/SlideGenericTemplateModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0U9H c0u9h) {
        invoke2(c0u9h);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0U9H p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = InfiniPixelTemplateComponent.L0;
        infiniPixelTemplateComponent.Z0(p0, null);
    }
}
