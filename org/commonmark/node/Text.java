package org.commonmark.node;

import X.InterfaceC2328501FyX;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public class Text extends Node {
    public String LIZLLL;

    public Text() {
    }

    @Override // org.commonmark.node.Node
    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("literal=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // org.commonmark.node.Node
    public final void LIZ(InterfaceC2328501FyX interfaceC2328501FyX) {
        interfaceC2328501FyX.LJFF(this);
    }

    public void setLiteral(String str) {
        this.LIZLLL = str;
    }

    public Text(String str) {
        this.LIZLLL = str;
    }
}
