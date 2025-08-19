package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0U87;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$3 extends AdaptedFunctionReference implements Function1<C0U87, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniPixelTemplateComponent.class, "changePack", "changePack(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/TemplatePackData;ZLcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0U87 c0u87) {
        invoke2(c0u87);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0U87 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        KProperty<Object>[] kPropertyArr = InfiniPixelTemplateComponent.L0;
        infiniPixelTemplateComponent.x0(p0, false, null);
    }
}
