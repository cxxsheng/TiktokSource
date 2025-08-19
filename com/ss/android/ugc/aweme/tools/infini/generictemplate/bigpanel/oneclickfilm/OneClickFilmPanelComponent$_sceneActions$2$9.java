package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import X.C0UD0;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$9(Object obj) {
        super(0, obj, OneClickFilmPanelComponent.class, "retry", "retry()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        ((IGenericEffectSource) oneClickFilmPanelComponent.I.getValue()).LJ(true, false);
        C0UD0 c0ud0E0 = oneClickFilmPanelComponent.E0();
        if (c0ud0E0 != null) {
            c0ud0E0.LJJ();
        }
    }
}
