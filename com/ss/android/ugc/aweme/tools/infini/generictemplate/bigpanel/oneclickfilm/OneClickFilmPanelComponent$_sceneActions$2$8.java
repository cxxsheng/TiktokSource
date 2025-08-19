package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$8(Object obj) {
        super(0, obj, OneClickFilmPanelComponent.class, "clickClear", "clickClear()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        ((IGenericEffectViewMob) oneClickFilmPanelComponent.G.getValue()).mobTabClick("none", "none");
        if (oneClickFilmPanelComponent.z0().getCurrentEffect() != null) {
            oneClickFilmPanelComponent.z0().stickerChanges().clickSticker(null);
            oneClickFilmPanelComponent.u0(null, null);
        }
        oneClickFilmPanelComponent.w = null;
    }
}
