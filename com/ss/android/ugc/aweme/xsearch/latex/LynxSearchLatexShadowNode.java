package com.ss.android.ugc.aweme.xsearch.latex;

import X.C192220101v;
import com.edu.onetex.latex.icon.LaTeXIcon;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.MeasureFunc;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Triple;

/* loaded from: classes43.dex */
public final class LynxSearchLatexShadowNode extends BaseTextShadowNode implements MeasureFunc {
    public String a;
    public LaTeXIcon b;
    public Triple<Integer, Integer, Float> c;

    public LynxSearchLatexShadowNode() {
        setMeasureFunc(this);
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public final Object getExtraBundle() {
        return new C192220101v(this.b, this.c);
    }

    @LynxProp(name = MiPushMessage.KEY_CONTENT)
    public final void setText(String str) {
        this.a = str;
        markDirty();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012c  */
    @Override // com.lynx.tasm.behavior.shadow.MeasureFunc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long measure(com.lynx.tasm.behavior.shadow.LayoutNode r24, float r25, com.lynx.tasm.behavior.shadow.MeasureMode r26, float r27, com.lynx.tasm.behavior.shadow.MeasureMode r28) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.latex.LynxSearchLatexShadowNode.measure(com.lynx.tasm.behavior.shadow.LayoutNode, float, com.lynx.tasm.behavior.shadow.MeasureMode, float, com.lynx.tasm.behavior.shadow.MeasureMode):long");
    }
}
