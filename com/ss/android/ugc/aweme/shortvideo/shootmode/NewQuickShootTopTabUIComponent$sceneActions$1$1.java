package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.InterfaceC687120QqZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class NewQuickShootTopTabUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<InterfaceC687120QqZ, Integer, Unit> {
    public NewQuickShootTopTabUIComponent$sceneActions$1$1(Object obj) {
        super(2, obj, NewQuickShootTopTabUIComponent.class, "switchTab", "switchTab(Lcom/ss/android/ugc/aweme/shortvideo/shootmode/IShootModeUIConfig;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC687120QqZ interfaceC687120QqZ, Integer num) {
        invoke(interfaceC687120QqZ, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC687120QqZ p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewQuickShootTopTabUIComponent newQuickShootTopTabUIComponent = (NewQuickShootTopTabUIComponent) this.receiver;
        newQuickShootTopTabUIComponent.z0().pG(i, p0.LIZIZ(), false);
        ChangeTabMobKt.LIZ(newQuickShootTopTabUIComponent.c, newQuickShootTopTabUIComponent.getShortVideoContext(), newQuickShootTopTabUIComponent.n.getLabel(), p0.LIZIZ().getLabel(), i, true);
        newQuickShootTopTabUIComponent.n = p0.LIZIZ();
    }
}
