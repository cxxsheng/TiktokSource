package com.ss.android.ugc.aweme.commerce.sdk.aiguide.lynxui.markdown;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class ECAIMarkdownLynxShadowNode$mMarkdown$2$1 extends FunctionReferenceImpl implements Function0<Integer> {
    public ECAIMarkdownLynxShadowNode$mMarkdown$2$1(Object obj) {
        super(0, obj, ECAIMarkdownLynxShadowNode.class, "getViewWidth", "getViewWidth()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int iFloatValue;
        Float f = ((ECAIMarkdownLynxShadowNode) this.receiver).d;
        if (f != null) {
            iFloatValue = (int) f.floatValue();
        } else {
            iFloatValue = 0;
        }
        return Integer.valueOf(iFloatValue);
    }
}
