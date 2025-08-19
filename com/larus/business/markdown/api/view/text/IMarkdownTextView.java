package com.larus.business.markdown.api.view.text;

import android.widget.TextView;
import com.larus.business.markdown.api.model.MarkdownContent;

/* loaded from: classes46.dex */
public interface IMarkdownTextView {
    TextView asTextView();

    MarkdownContent getMarkdownContent();

    int getMarkdownWidth();

    int getSelectedColor();

    boolean isSelected(int i, int i2);

    void setMarkdown(MarkdownContent markdownContent);

    void setMarkdownWidth(int i);
}
