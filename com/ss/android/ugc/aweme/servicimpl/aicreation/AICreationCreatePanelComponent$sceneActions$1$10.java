package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C421110GWk;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function2<List<? extends C421110GWk>, List<? extends C421110GWk>, Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$10(Object obj) {
        super(2, obj, AICreationCreatePanelComponent.class, "realUpdateCustomKeywords", "realUpdateCustomKeywords(Ljava/util/List;Ljava/util/List;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C421110GWk> list, List<C421110GWk> list2) {
        ((AICreationCreatePanelComponent) this.receiver).B0(list, list2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C421110GWk> list, List<? extends C421110GWk> list2) {
        invoke2((List<C421110GWk>) list, (List<C421110GWk>) list2);
        return Unit.INSTANCE;
    }
}
