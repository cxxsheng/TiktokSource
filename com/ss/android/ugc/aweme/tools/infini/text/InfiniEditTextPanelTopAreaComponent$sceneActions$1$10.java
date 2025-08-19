package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelTopAreaComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniEditTextPanelTopAreaComponent$sceneActions$1$10(Object obj) {
        super(0, obj, InfiniEditTextPanelTopAreaComponent.class, "canShowMentionOrHash", "canShowMentionOrHash()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(!((InfiniEditTextPanelTopAreaComponent) this.receiver).x0().gE());
    }
}
