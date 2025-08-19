package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.C1826230xVy;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class InfiniGenericEffectPanelComponent$_sceneActions$2$15 extends FunctionReferenceImpl implements Function4<Boolean, String, Boolean, String, Unit> {
    public InfiniGenericEffectPanelComponent$_sceneActions$2$15(Object obj) {
        super(4, obj, C1826230xVy.class, "monitorPanelListLoad", "monitorPanelListLoad(ZLjava/lang/String;ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Boolean bool2, String str2) {
        invoke(bool.booleanValue(), str, bool2.booleanValue(), str2);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, String p1, boolean z2, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(p1, "p1");
        C1826230xVy c1826230xVy = (C1826230xVy) this.receiver;
        String categoryName = c1826230xVy.A0().getCategoryName(p1);
        if (z) {
            num = null;
        } else if (z2) {
            num = -10005;
        } else {
            num = -10006;
        }
        GenericEffectPanelMob.LJI(z, categoryName, p1, c1826230xVy.M31(), num, str, null, null, 192);
    }
}
