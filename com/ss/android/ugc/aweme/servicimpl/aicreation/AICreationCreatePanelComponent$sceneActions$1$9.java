package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GV6;
import X.C421110GWk;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function1<List<? extends C421110GWk>, Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$9(Object obj) {
        super(1, obj, AICreationCreatePanelComponent.class, "openAddKeywordsPage", "openAddKeywordsPage(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends C421110GWk> list) {
        invoke2((List<C421110GWk>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<C421110GWk> list) {
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        ((C0GV6) aICreationCreatePanelComponent.j.getValue(aICreationCreatePanelComponent, AICreationCreatePanelComponent.o[5])).X70(list);
    }
}
