package org.bouncycastle.cms;

import org.bouncycastle.util.Selector;

/* loaded from: classes41.dex */
public abstract class RecipientId implements Selector {
    public final int type;

    public RecipientId(int i) {
        this.type = i;
    }

    @Override // org.bouncycastle.util.Selector
    public abstract Object clone();

    public int getType() {
        return this.type;
    }
}
