package com.dragon.reader.lib.support.framechange;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class TextSizeChange extends IFrameChange {
    public final int LIZJ;

    @Override // com.dragon.reader.lib.support.framechange.IFrameChange
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("{textSize=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TextSizeChange(int i) {
        super(true, true);
        this.LIZJ = i;
    }
}
