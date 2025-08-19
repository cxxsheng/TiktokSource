package com.larus.business.markdown.impl.markwon;

import X.C0XNL;
import X.C1CST;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.depend.IMarkdownLogger;
import com.larus.business.markdown.api.depend.IMarkdownLoggerKt;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import defpackage.v2;
import io.noties.markwon.Markwon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MarkdownTextView extends C1CST implements IMarkdownTextView {
    public int d;
    public MarkwonContent e;

    public MarkdownTextView() {
        throw null;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final TextView asTextView() {
        return this;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getSelectedColor() {
        return 1719254015;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public final boolean isSelected(int i, int i2) {
        return false;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public MarkdownContent getMarkdownContent() {
        return this.e;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public int getMarkdownWidth() {
        return this.d;
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdownWidth(int i) {
        this.d = i;
    }

    @Override // X.C1CST, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.larus.business.markdown.api.view.text.IMarkdownTextView
    public void setMarkdown(MarkdownContent markdownContent) {
        MarkwonContent markwonContent;
        SpannableStringBuilder markdown;
        IMarkwonStruct markwonStruct;
        Markwon markwon;
        if (markdownContent != null && !(markdownContent instanceof MarkwonContent)) {
            IMarkdownLogger markdownLoggerDelegate = IMarkdownLoggerKt.getMarkdownLoggerDelegate();
            if (markdownLoggerDelegate != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupport markdown: ");
                sb.append(markdownContent);
                markdownLoggerDelegate.e("mark_down", StringBuilderCache.release(sb));
            }
        } else {
            if (markdownContent instanceof MarkwonContent) {
                markwonContent = (MarkwonContent) markdownContent;
            }
            this.e = markwonContent;
            if (markwonContent == null && (markdown = markwonContent.getMarkdown()) != null && (markwonStruct = markwonContent.getMarkwonStruct()) != null && (markwon = markwonStruct.getMarkwon()) != null) {
                markwon.setParsedMarkdown(this, markdown, null);
                return;
            }
            return;
        }
        markwonContent = null;
        this.e = markwonContent;
        if (markwonContent == null) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
