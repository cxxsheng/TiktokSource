package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard;

import X.C191Z;
import X.InterfaceC21510018zv;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes26.dex */
public final /* synthetic */ class BaseMixCardMigratorController$initCNYPendantDepend$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseMixCardMigratorController$initCNYPendantDepend$1(Object obj) {
        super(1, obj, BaseMixCardMigratorController.class, "changeVisibility", "changeVisibility(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        BaseMixCardMigratorController baseMixCardMigratorController = (BaseMixCardMigratorController) this.receiver;
        C191Z c191zLIZIZ = baseMixCardMigratorController.x.LIZIZ();
        if (c191zLIZIZ != null && (interfaceC21510018zvLIZLLL = c191zLIZIZ.LIZLLL(baseMixCardMigratorController.LJJLJ())) != null && (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) != null) {
            iComponentViewLJIIJ.setVisible(z);
        }
    }
}
