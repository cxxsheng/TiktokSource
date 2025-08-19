package com.ss.android.ugc.aweme.tools.infini.cover.template;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public CoverTemplateComponent$sceneActions$1$9(Object obj) {
        super(2, obj, CoverTemplateComponent.class, "mobClickTemplateTypeTab", "mobClickTemplateTypeTab(IZ)V", 0);
    }

    public final void invoke(int i, boolean z) {
        ((CoverTemplateComponent) this.receiver).P0(i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
