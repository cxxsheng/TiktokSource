package org.commonmark.node;

import X.InterfaceC2328501FyX;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public class Link extends Node {
    public String LIZLLL;
    public String LJ;

    public Link() {
    }

    @Override // org.commonmark.node.Node
    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destination=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    @Override // org.commonmark.node.Node
    public final void LIZ(InterfaceC2328501FyX interfaceC2328501FyX) {
        interfaceC2328501FyX.LJIIJJI(this);
    }

    public void setDestination(String str) {
        this.LIZLLL = str;
    }

    public void setTitle(String str) {
        this.LJ = str;
    }

    public Link(String str, String str2) {
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
