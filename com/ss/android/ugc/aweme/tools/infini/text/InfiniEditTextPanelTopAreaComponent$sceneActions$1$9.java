package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0S0N;
import X.InterfaceC740880Sv5;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "switchToTextTemplateTab", "switchToTextTemplateTab()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) this.receiver;
        InterfaceC740880Sv5 interfaceC740880Sv5X0 = infiniEditTextPanelTopAreaComponent.x0();
        List<String> list = C0S0N.LIZ;
        interfaceC740880Sv5X0.LJLJL(C0S0N.LIZ("TEXT_TEMPLATE", CreationReviewerExtKt.q0(infiniEditTextPanelTopAreaComponent.getCreationData())));
    }
}
