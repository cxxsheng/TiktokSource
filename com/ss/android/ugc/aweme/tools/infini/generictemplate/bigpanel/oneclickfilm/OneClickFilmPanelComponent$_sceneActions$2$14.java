package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$14 extends FunctionReferenceImpl implements Function4<Boolean, String, Boolean, String, Unit> {
    public OneClickFilmPanelComponent$_sceneActions$2$14(Object obj) {
        super(4, obj, OneClickFilmPanelComponent.class, "monitorPanelListLoad", "monitorPanelListLoad(ZLjava/lang/String;ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Boolean bool2, String str2) {
        invoke(bool.booleanValue(), str, bool2.booleanValue(), str2);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, String p1, boolean z2, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(p1, "p1");
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) this.receiver;
        String categoryName = oneClickFilmPanelComponent.z0().getCategoryName(p1);
        if (z) {
            num = null;
        } else if (z2) {
            num = -10005;
        } else {
            num = -10006;
        }
        GenericEffectPanelMob.LJI(z, categoryName, p1, oneClickFilmPanelComponent.M31(), num, str, oneClickFilmPanelComponent.B0(), null, 128);
    }
}
