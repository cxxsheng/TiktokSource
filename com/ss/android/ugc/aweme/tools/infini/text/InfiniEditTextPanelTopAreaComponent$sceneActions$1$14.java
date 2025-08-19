package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$14(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "isApplyTextTemplate", "isApplyTextTemplate()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (((InfiniEditTextPanelTopAreaComponent) this.receiver).x0().fP() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
