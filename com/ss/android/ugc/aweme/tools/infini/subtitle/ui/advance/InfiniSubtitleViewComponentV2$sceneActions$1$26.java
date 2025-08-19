package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniSubtitleViewComponentV2$sceneActions$1$26 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniSubtitleViewComponentV2$sceneActions$1$26(Object obj) {
        super(0, obj, InfiniSubtitleViewComponentV2.class, "isStyleMode", "isStyleMode()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (((InfiniSubtitleViewComponentV2) this.receiver).C == EnterType.STYLE) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
