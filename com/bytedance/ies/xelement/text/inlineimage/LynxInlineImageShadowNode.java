package com.bytedance.ies.xelement.text.inlineimage;

import com.lynx.tasm.behavior.ui.text.AbsInlineImageSpan;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LynxInlineImageShadowNode extends FrescoInlineImageShadowNode {
    @Override // com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode
    public final void setSpanVerticalAlign(AbsInlineImageSpan span) {
        Intrinsics.checkNotNullParameter(span, "span");
        span.setVerticalAlign(11, 0.0f);
    }
}
