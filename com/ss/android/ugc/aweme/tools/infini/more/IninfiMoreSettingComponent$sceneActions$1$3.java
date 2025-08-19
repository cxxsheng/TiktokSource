package com.ss.android.ugc.aweme.tools.infini.more;

import X.InterfaceC425640Gfn;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class IninfiMoreSettingComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public IninfiMoreSettingComponent$sceneActions$1$3(Object obj) {
        super(0, obj, IninfiMoreSettingComponent.class, "openSettingsPanel", "openSettingsPanel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        IninfiMoreSettingComponent ininfiMoreSettingComponent = (IninfiMoreSettingComponent) this.receiver;
        InterfaceC425640Gfn interfaceC425640Gfn = (InterfaceC425640Gfn) ininfiMoreSettingComponent.d.getValue(ininfiMoreSettingComponent, IninfiMoreSettingComponent.g[0]);
        if (interfaceC425640Gfn != null) {
            interfaceC425640Gfn.ZH0();
        }
    }
}
