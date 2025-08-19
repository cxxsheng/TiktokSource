package com.ss.android.ugc.aweme.tools.infini.cover.template;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$1 extends AdaptedFunctionReference implements Function1<String, Unit> {
    public CoverTemplateComponent$sceneActions$1$1(Object obj) {
        super(1, obj, CoverTemplateComponent.class, "fetchTemplateCategoryList", "fetchTemplateCategoryList(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        CoverTemplateComponent.x0((CoverTemplateComponent) this.receiver, str, false, 2);
    }
}
