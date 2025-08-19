package io.noties.markwon;

import org.commonmark.node.Node;

/* loaded from: classes47.dex */
public interface MarkwonSpansFactory {

    /* loaded from: classes46.dex */
    public interface Builder {
        <N extends Node> Builder setFactory(Class<N> cls, SpanFactory spanFactory);
    }
}
