package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class BottomBarComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public BottomBarComponent$sceneActions$1$4(Object obj) {
        super(0, obj, BottomBarComponent.class, "reeditClick", "reeditClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BottomBarComponent bottomBarComponent = (BottomBarComponent) this.receiver;
        ReeditApi reeditApi = (ReeditApi) bottomBarComponent.d.getValue(bottomBarComponent, BottomBarComponent.n[2]);
        if (reeditApi != null) {
            reeditApi.Tb0(ReeditApi.ReeditFrom.BOTTOM_BAR);
        }
    }
}
