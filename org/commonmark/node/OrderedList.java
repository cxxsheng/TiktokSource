package org.commonmark.node;

import X.AbstractC2328601Fyh;
import X.InterfaceC2328501FyX;

/* loaded from: classes47.dex */
public class OrderedList extends AbstractC2328601Fyh {
    public int LJ;
    public int LJFF;
    public char LJI;

    public int getStartNumber() {
        return this.LJ;
    }

    @Override // org.commonmark.node.Node
    public final void LIZ(InterfaceC2328501FyX interfaceC2328501FyX) {
        interfaceC2328501FyX.LJJIIJZLJL(this);
    }

    public void setOriginalStartNumber(int i) {
        this.LJFF = i;
    }

    public void setStartNumber(int i) {
        this.LJ = i;
    }
}
