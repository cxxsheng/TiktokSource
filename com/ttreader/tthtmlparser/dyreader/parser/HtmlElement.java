package com.ttreader.tthtmlparser.dyreader.parser;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class HtmlElement {
    public String content;
    public int eIdx;
    public int eOrder;
    public int endOffsetInPara;
    public int length;
    public int pIdx;
    public int startOffsetInPara;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HtmlElement{content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", pIdx=");
        sb.append(this.pIdx);
        sb.append(", eOrder=");
        sb.append(this.eOrder);
        sb.append(", eIdx=");
        sb.append(this.eIdx);
        sb.append(", startOffsetInPara=");
        sb.append(this.startOffsetInPara);
        sb.append(", endOffsetInPara=");
        sb.append(this.endOffsetInPara);
        sb.append(", length=");
        sb.append(this.length);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public HtmlElement(String str, int i, int i2, int i3, int i4, int i5) {
        this.content = str;
        this.pIdx = i;
        this.eOrder = i2;
        this.eIdx = i3;
        this.startOffsetInPara = i4;
        this.endOffsetInPara = i5;
        this.length = i5 - i4;
    }
}
