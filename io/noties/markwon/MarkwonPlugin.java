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
public interface MarkwonPlugin {
    void afterRender(TextView textView, Node node, InterfaceC2299621Et3 interfaceC2299621Et3);

    void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 interfaceC2299621Et3);

    void afterSetText(TextView textView);

    void beforeRender(TextView textView, Node node);

    void beforeRender(CharSequence charSequence, Node node);

    void beforeSetText(TextView textView, Spanned spanned);

    void configure(InterfaceC2221811Bqq interfaceC2221811Bqq);

    void configureConfiguration(MarkwonConfiguration.Builder builder);

    void configureParser(C2300031Eti c2300031Eti);

    void configureSpansFactory(MarkwonSpansFactory.Builder builder);

    void configureTheme(C2299521Est c2299521Est);

    void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS);

    String processMarkdown(String str);
}
