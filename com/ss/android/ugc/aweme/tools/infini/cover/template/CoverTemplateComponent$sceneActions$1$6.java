package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0U9H;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function3<C0U9H, SlideGenericTemplateModel, String, Unit> {
    public CoverTemplateComponent$sceneActions$1$6(Object obj) {
        super(3, obj, CoverTemplateComponent.class, "requestTemplateListWithKey", "requestTemplateListWithKey(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/TemplateTab;Lcom/ss/android/ugc/aweme/shortvideo/editmodel/SlideGenericTemplateModel;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C0U9H c0u9h, SlideGenericTemplateModel slideGenericTemplateModel, String str) {
        invoke2(c0u9h, slideGenericTemplateModel, str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0U9H p0, SlideGenericTemplateModel slideGenericTemplateModel, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CoverTemplateComponent) this.receiver).Q0(p0, slideGenericTemplateModel, str);
    }
}
