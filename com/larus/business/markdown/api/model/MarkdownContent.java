package com.larus.business.markdown.api.model;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.larus.business.markdown.api.FullScreenDetailSpanClickListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public interface MarkdownContent {
    void findAllSoftLinkSpans(View.OnClickListener onClickListener);

    void findCustomLinkSpan(String str, String str2, Function0<Unit> function0, View.OnClickListener onClickListener);

    List<String> findSoftLinkSpan();

    List<ICodeCopyInfoSpan> getCopyInfoSpans();

    List<ICustomCitationSpan> getCustomCitationSpans();

    List<String> getImageUrls();

    List<MarkDownLinkInfo> getLinkSpanInfo();

    SpannableStringBuilder getMarkdown();

    MarkwonPerformance getMarkwonPerformance();

    Node getNode();

    HashMap<String, Integer> getNodeInfo();

    CharSequence getReadText();

    void setCodeCopySpanClickListener(View view, CodeCopySpanClickListener codeCopySpanClickListener);

    void setCustomCitationSpansListener(View view, CitationSpanClickListener citationSpanClickListener);

    void setFullScreenDetailSpanClickListener(View view, FullScreenDetailSpanClickListener fullScreenDetailSpanClickListener);

    void setMarkdown(SpannableStringBuilder spannableStringBuilder);
}
