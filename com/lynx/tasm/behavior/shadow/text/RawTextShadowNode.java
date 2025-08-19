package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Dynamic;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.ShadowNode;

/* loaded from: classes46.dex */
public class RawTextShadowNode extends ShadowNode {
    public boolean mIsPseudo;
    public String mText;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean isVirtual() {
        return true;
    }

    public String getText() {
        return this.mText;
    }

    public boolean isPseudo() {
        return this.mIsPseudo;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTagName());
        sb.append(" [text: ");
        sb.append(this.mText);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    @LynxProp(name = "pseudo")
    public void setPsuedo(boolean z) {
        this.mIsPseudo = z;
    }

    @LynxProp(name = "text")
    public void setText(Dynamic dynamic) {
        this.mText = TextHelper.convertRawTextValue(dynamic);
        markDirty();
    }
}
