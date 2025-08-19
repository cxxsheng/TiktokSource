package io.noties.markwon;

import X.C2299521Est;
import X.C2300031Eti;
import X.InterfaceC2221811Bqq;
import X.InterfaceC2298631ErS;
import X.InterfaceC2299621Et3;
import android.text.Spanned;
import android.widget.TextView;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public abstract class AbstractMarkwonPlugin implements MarkwonPlugin {
    public void afterRender(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void afterSetText(TextView textView) {
    }

    public void beforeRender(Node node) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void beforeSetText(TextView textView, Spanned spanned) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configure(InterfaceC2221811Bqq interfaceC2221811Bqq) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configureConfiguration(MarkwonConfiguration.Builder builder) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configureParser(C2300031Eti c2300031Eti) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configureTheme(C2299521Est c2299521Est) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public String processMarkdown(String str) {
        return str;
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void beforeRender(CharSequence charSequence, Node node) {
        beforeRender(node);
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void beforeRender(TextView textView, Node node) {
        beforeRender(node);
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        afterRender(node, interfaceC2299621Et3);
    }

    @Override // io.noties.markwon.MarkwonPlugin
    public void afterRender(TextView textView, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        afterRender(node, interfaceC2299621Et3);
    }
}
