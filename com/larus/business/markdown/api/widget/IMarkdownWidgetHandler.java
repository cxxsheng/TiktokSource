package com.larus.business.markdown.api.widget;

import android.content.Context;
import android.view.ViewGroup;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import org.commonmark.node.Node;

/* loaded from: classes50.dex */
public interface IMarkdownWidgetHandler {
    boolean canHandle(Node node);

    IMarkdownWidgetCallback generateMarkdownWidget(Context context, int i, Node node, Node node2, Boolean bool, IMarkwonStruct iMarkwonStruct);

    int priority();

    IMarkdownWidgetCallback updateMarkdownWidget(Context context, int i, int i2, ViewGroup viewGroup, Node node, Boolean bool, IMarkwonStruct iMarkwonStruct);

    public static final class DefaultImpls {
        public static /* synthetic */ IMarkdownWidgetCallback generateMarkdownWidget$default(IMarkdownWidgetHandler iMarkdownWidgetHandler, Context context, int i, Node node, Node node2, Boolean bool, IMarkwonStruct iMarkwonStruct, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 16) != 0) {
                    bool = Boolean.FALSE;
                }
                if ((i2 & 32) != 0) {
                    iMarkwonStruct = null;
                }
                return iMarkdownWidgetHandler.generateMarkdownWidget(context, i, node, node2, bool, iMarkwonStruct);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateMarkdownWidget");
        }
    }
}
