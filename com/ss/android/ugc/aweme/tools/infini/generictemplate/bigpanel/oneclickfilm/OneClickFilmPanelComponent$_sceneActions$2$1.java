package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$1(Object obj) {
        super(0, obj, OneClickFilmPanelComponent.class, "onPanelShow", "onPanelShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((OneClickFilmPanelComponent) this.receiver).z0().setShowStartTime(System.currentTimeMillis());
    }
}
