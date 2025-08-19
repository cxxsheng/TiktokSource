package io.noties.markwon.inject;

import org.commonmark.node.Node;

/* loaded from: classes47.dex */
public interface IInjectParser {
    Node parseMarkdown(String str);

    boolean supportMultiThread();
}
