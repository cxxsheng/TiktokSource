package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class ADVEditorEffectPanelComponent$uiAction$2$15 extends FunctionReferenceImpl implements Function4<Boolean, String, Boolean, String, Unit> {
    public ADVEditorEffectPanelComponent$uiAction$2$15(Object obj) {
        super(4, obj, ADVEditorEffectPanelComponent.class, "monitorPanelListLoad", "monitorPanelListLoad(ZLjava/lang/String;ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Boolean bool2, String str2) {
        invoke(bool.booleanValue(), str, bool2.booleanValue(), str2);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, String p1, boolean z2, String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(p1, "p1");
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = (ADVEditorEffectPanelComponent) this.receiver;
        String categoryName = aDVEditorEffectPanelComponent.x0().fp0().getCategoryName(p1);
        if (z) {
            num = null;
        } else if (z2) {
            num = -10005;
        } else {
            num = -10006;
        }
        GenericEffectPanelMob.LJI(z, categoryName, p1, aDVEditorEffectPanelComponent.A0().M31(), num, str, null, new ALambdaS920S0100000_36(aDVEditorEffectPanelComponent, 524), 64);
    }
}
