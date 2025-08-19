package com.bytedance.ies.xelement.text.inlinetruncation;

import android.text.SpannableStringBuilder;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public final class LynxInlineTruncationShadowNode extends TextShadowNode {
    public boolean stick;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean isVirtual() {
        return true;
    }

    public final CharSequence getSpannableString() {
        return this.mSpannableString;
    }

    public final boolean getStick() {
        return this.stick;
    }

    @LynxProp(name = "stick")
    public final void setStick(boolean z) {
        this.stick = z;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void generateStyleSpan(SpannableStringBuilder spannableStringBuilder, List<BaseTextShadowNode.SetSpanOperation> list) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        super.generateStyleSpan(spannableStringBuilder2, arrayList);
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ((BaseTextShadowNode.SetSpanOperation) arrayList.get(size)).execute(spannableStringBuilder2);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        if (needGenerateEventTargetSpan()) {
            spannableStringBuilder2.setSpan(toEventTargetSpan(), 0, spannableStringBuilder2.length(), 18);
        }
        this.mSpannableString = spannableStringBuilder2;
    }
}
