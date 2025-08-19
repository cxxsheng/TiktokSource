package com.larus.business.markdown.impl.markwon;

import X.C2298121Eqd;
import X.C2298271Eqs;
import X.C2298281Eqt;
import X.C2298291Equ;
import X.C2298301Eqv;
import X.C2298311Eqw;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.larus.business.markdown.api.FullScreenDetailSpanClickListener;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManagerKt;
import com.larus.business.markdown.api.model.CitationSpanClickListener;
import com.larus.business.markdown.api.model.CodeCopySpanClickListener;
import com.larus.business.markdown.api.model.ICodeCopyInfoSpan;
import com.larus.business.markdown.api.model.ICustomCitationSpan;
import com.larus.business.markdown.api.model.IMarkwonStruct;
import com.larus.business.markdown.api.model.MarkDownLinkInfo;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.larus.business.markdown.api.model.MarkwonPerformance;
import io.noties.markwon.core.spans.CustomCitationSpan;
import io.noties.markwon.core.spans.CustomLinkSpan;
import io.noties.markwon.core.spans.LinkSpan;
import io.noties.markwon.ext.tables.TableRowSpan2;
import io.noties.markwon.image.AsyncDrawableSpan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.node.Node;

/* loaded from: classes46.dex */
public final class MarkwonContent implements MarkdownContent {
    public static final Object LJIIJJI = new Object();
    public SpannableStringBuilder LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Node LIZLLL;
    public final IMarkwonStruct LJ;
    public final MarkwonPerformance LJFF;
    public final HashMap<String, Integer> LJI;
    public final WeakHashMap<View, List<C2298281Eqt>> LJII;
    public final WeakHashMap<View, List<C2298121Eqd>> LJIIIIZZ;
    public final WeakHashMap<View, List<C2298291Equ>> LJIIIZ;
    public final Lazy LJIIJ;
    public final boolean hasHtml;
    public final Lazy imageUrls$delegate;

    public final boolean getHasHtml() {
        return this.hasHtml;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public SpannableStringBuilder getMarkdown() {
        return this.LIZ;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final MarkwonPerformance getMarkwonPerformance() {
        return this.LJFF;
    }

    public IMarkwonStruct getMarkwonStruct() {
        return this.LJ;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final Node getNode() {
        return this.LIZLLL;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final HashMap<String, Integer> getNodeInfo() {
        return this.LJI;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public List<String> getImageUrls() {
        return (List) this.imageUrls$delegate.getValue();
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final CharSequence getReadText() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-readText>(...)");
        return (CharSequence) value;
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final List<ICodeCopyInfoSpan> getCopyInfoSpans() {
        SpannableStringBuilder markdown = getMarkdown();
        Object[] spans = markdown.getSpans(0, markdown.length(), ICodeCopyInfoSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
        return ArraysKt___ArraysKt.toList(spans);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final List<ICustomCitationSpan> getCustomCitationSpans() {
        SpannableStringBuilder markdown = getMarkdown();
        Object[] spans = markdown.getSpans(0, markdown.length(), ICustomCitationSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
        return ArraysKt___ArraysKt.toList(spans);
    }

    public List<AsyncDrawableSpan> getFormulaSpans() {
        SpannableStringBuilder markdown = getMarkdown();
        Object[] spans = markdown.getSpans(0, markdown.length(), AsyncDrawableSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
        return ArraysKt___ArraysKt.toList(spans);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final List<String> findSoftLinkSpan() {
        String host;
        ArrayList arrayList = new ArrayList();
        SpannableStringBuilder markdown = getMarkdown();
        Object[] spans = markdown.getSpans(0, markdown.length(), CustomLinkSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
        for (Object obj : spans) {
            LinkSpan linkSpan = (LinkSpan) obj;
            int spanStart = getMarkdown().getSpanStart(linkSpan);
            int spanEnd = getMarkdown().getSpanEnd(linkSpan);
            if (spanStart >= 0 && spanEnd <= getMarkdown().length() && spanStart < spanEnd) {
                CharSequence charSequenceSubSequence = getMarkdown().subSequence(spanStart, spanEnd);
                Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "markdown.subSequence(start, end)");
                if (charSequenceSubSequence.length() != 0 && ((host = Uri.parse(linkSpan.b).getHost()) == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "editNickName", false, 2, (Object) null))) {
                    arrayList.add(charSequenceSubSequence.toString());
                }
            }
        }
        return CollectionsKt___CollectionsKt.reversed(arrayList);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final List<MarkDownLinkInfo> getLinkSpanInfo() {
        ArrayList arrayList = new ArrayList();
        SpannableStringBuilder markdown = getMarkdown();
        Object[] spans = markdown.getSpans(0, markdown.length(), CustomLinkSpan.class);
        Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
        for (Object obj : spans) {
            LinkSpan linkSpan = (LinkSpan) obj;
            int spanStart = getMarkdown().getSpanStart(linkSpan);
            int spanEnd = getMarkdown().getSpanEnd(linkSpan);
            if (spanStart >= 0 && spanEnd <= getMarkdown().length() && spanStart < spanEnd) {
                CharSequence charSequenceSubSequence = getMarkdown().subSequence(spanStart, spanEnd);
                Intrinsics.checkNotNullExpressionValue(charSequenceSubSequence, "markdown.subSequence(start, end)");
                if (charSequenceSubSequence.length() > 0) {
                    arrayList.add(new MarkDownLinkInfo(linkSpan.b, charSequenceSubSequence.toString(), Integer.valueOf(spanStart), Integer.valueOf(spanEnd)));
                }
            }
        }
        return CollectionsKt___CollectionsKt.reversed(arrayList);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void setMarkdown(SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<set-?>");
        this.LIZ = spannableStringBuilder;
    }

    public void clearCodeCopySpanClickListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<C2298281Eqt> listRemove = this.LJII.remove(view);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                getMarkdown().removeSpan(it.next());
            }
        }
    }

    public void clearFullScreenDetailSpanClickListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<C2298291Equ> listRemove = this.LJIIIZ.remove(view);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                getMarkdown().removeSpan(it.next());
            }
        }
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void findAllSoftLinkSpans(View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        try {
            SpannableStringBuilder markdown = getMarkdown();
            Object[] spans = markdown.getSpans(0, markdown.length(), CustomLinkSpan.class);
            Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
            for (Object obj : spans) {
                ((CustomLinkSpan) obj).e = onClick;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void clearCustomCitationSpansListener(View view) {
        Object objCreateFailure;
        Throwable cause;
        String message;
        IMarkdownEnsureManager iMarkdownEnsureManagerLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        List<C2298121Eqd> listRemove = this.LJIIIIZZ.remove(view);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                getMarkdown().removeSpan(it.next());
            }
        }
        try {
            Object[] spans = getMarkdown().getSpans(0, getMarkdown().length(), TableRowSpan2.class);
            Intrinsics.checkNotNullExpressionValue(spans, "markdown.getSpans(0, mar…ableRowSpan2::class.java)");
            for (Object obj : spans) {
                ((TableRowSpan2) obj).LIZIZ(C2298121Eqd.class);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (cause = thM1869exceptionOrNullimpl.getCause()) != null && (message = thM1869exceptionOrNullimpl.getMessage()) != null && (iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ()) != null) {
            iMarkdownEnsureManagerLIZ.ensureNotReachHere(cause, message);
        }
    }

    public final void LIZ(Class cls, List list) {
        Object[] spans = getMarkdown().getSpans(0, getMarkdown().length(), cls);
        Intrinsics.checkNotNullExpressionValue(spans, "spans");
        int length = spans.length;
        for (int i = 0; i < length; i++) {
            int spanStart = getMarkdown().getSpanStart(spans[i]);
            int spanEnd = getMarkdown().getSpanEnd(spans[i]);
            if (spanStart >= 0 && spanStart <= spanEnd && spanEnd <= getMarkdown().length()) {
                Object obj = spans[i];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                ((ArrayList) list).add(new C2298271Eqs(spanStart, spanEnd, obj));
            }
        }
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void setCodeCopySpanClickListener(View view, final CodeCopySpanClickListener codeCopySpanClickListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        clearCodeCopySpanClickListener(view);
        if (codeCopySpanClickListener != null) {
            C2298301Eqv[] copyInfoSpans = (C2298301Eqv[]) getMarkdown().getSpans(0, getMarkdown().length(), C2298301Eqv.class);
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(copyInfoSpans, "copyInfoSpans");
            for (final C2298301Eqv span : copyInfoSpans) {
                int spanStart = getMarkdown().getSpanStart(span);
                int spanEnd = getMarkdown().getSpanEnd(span);
                int spanFlags = getMarkdown().getSpanFlags(span);
                Intrinsics.checkNotNullExpressionValue(span, "span");
                ClickableSpan clickableSpan = new ClickableSpan(this, span, codeCopySpanClickListener) { // from class: X.1Eqt
                    public final MarkdownContent a;
                    public final C2298301Eqv b;
                    public final CodeCopySpanClickListener c;

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        TextView textView;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.c.onClick(this.a, widget, this.b);
                        if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                            textView.setHighlightColor(0);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "parentContent");
                        Intrinsics.checkNotNullParameter(span, "codeCopyInfoSpan");
                        Intrinsics.checkNotNullParameter(codeCopySpanClickListener, "listener");
                        this.a = this;
                        this.b = span;
                        this.c = codeCopySpanClickListener;
                    }
                };
                arrayList.add(clickableSpan);
                getMarkdown().setSpan(clickableSpan, spanStart, spanEnd, spanFlags);
            }
            this.LJII.put(view, arrayList);
        }
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void setFullScreenDetailSpanClickListener(View view, final FullScreenDetailSpanClickListener fullScreenDetailSpanClickListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        clearFullScreenDetailSpanClickListener(view);
        if (fullScreenDetailSpanClickListener == null) {
            return;
        }
        C2298311Eqw[] infoSpans = (C2298311Eqw[]) getMarkdown().getSpans(0, getMarkdown().length(), C2298311Eqw.class);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(infoSpans, "infoSpans");
        for (final C2298311Eqw span : infoSpans) {
            int spanStart = getMarkdown().getSpanStart(span);
            int spanEnd = getMarkdown().getSpanEnd(span);
            int spanFlags = getMarkdown().getSpanFlags(span);
            Intrinsics.checkNotNullExpressionValue(span, "span");
            ClickableSpan clickableSpan = new ClickableSpan(this, span, fullScreenDetailSpanClickListener) { // from class: X.1Equ
                public final MarkdownContent a;
                public final C2298311Eqw b;
                public final FullScreenDetailSpanClickListener c;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    TextView textView;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.c.onClick(this.a, widget, this.b);
                    if ((widget instanceof TextView) && (textView = (TextView) widget) != null) {
                        textView.setHighlightColor(0);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "parentContent");
                    Intrinsics.checkNotNullParameter(span, "fullScreenDetailInfoSpan");
                    Intrinsics.checkNotNullParameter(fullScreenDetailSpanClickListener, "listener");
                    this.a = this;
                    this.b = span;
                    this.c = fullScreenDetailSpanClickListener;
                }
            };
            arrayList.add(clickableSpan);
            getMarkdown().setSpan(clickableSpan, spanStart, spanEnd, spanFlags);
        }
        this.LJIIIZ.put(view, arrayList);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void setCustomCitationSpansListener(View view, CitationSpanClickListener citationSpanClickListener) {
        Object objCreateFailure;
        Throwable cause;
        String message;
        IMarkdownEnsureManager iMarkdownEnsureManagerLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        clearCustomCitationSpansListener(view);
        try {
            Object[] spans = getMarkdown().getSpans(0, getMarkdown().length(), TableRowSpan2.class);
            Intrinsics.checkNotNullExpressionValue(spans, "markdown.getSpans(0, mar…ableRowSpan2::class.java)");
            for (Object obj : spans) {
                ((TableRowSpan2) obj).LJI(CustomCitationSpan.class, new ALambdaS933S0100000_49(citationSpanClickListener, 137));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (cause = thM1869exceptionOrNullimpl.getCause()) != null && (message = thM1869exceptionOrNullimpl.getMessage()) != null && (iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ()) != null) {
            iMarkdownEnsureManagerLIZ.ensureNotReachHere(cause, message);
        }
        CustomCitationSpan[] customCitationSpans = (CustomCitationSpan[]) getMarkdown().getSpans(0, getMarkdown().length(), CustomCitationSpan.class);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(customCitationSpans, "customCitationSpans");
        for (CustomCitationSpan span : customCitationSpans) {
            int spanStart = getMarkdown().getSpanStart(span);
            int spanEnd = getMarkdown().getSpanEnd(span);
            int spanFlags = getMarkdown().getSpanFlags(span);
            Intrinsics.checkNotNullExpressionValue(span, "span");
            C2298121Eqd c2298121Eqd = new C2298121Eqd(span, citationSpanClickListener);
            arrayList.add(c2298121Eqd);
            getMarkdown().setSpan(c2298121Eqd, spanStart, spanEnd, spanFlags);
        }
        this.LJIIIIZZ.put(view, arrayList);
    }

    @Override // com.larus.business.markdown.api.model.MarkdownContent
    public final void findCustomLinkSpan(String queryKey, String queryValue, Function0<Unit> callback, View.OnClickListener onClick) {
        Intrinsics.checkNotNullParameter(queryKey, "queryKey");
        Intrinsics.checkNotNullParameter(queryValue, "queryValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(queryKey);
        sb.append('=');
        sb.append(queryValue);
        String strRelease = StringBuilderCache.release(sb);
        try {
            SpannableStringBuilder markdown = getMarkdown();
            Object[] spans = markdown.getSpans(0, markdown.length(), CustomLinkSpan.class);
            Intrinsics.checkExpressionValueIsNotNull(spans, "getSpans(start, end, T::class.java)");
            for (Object obj : spans) {
                CustomLinkSpan customLinkSpan = (CustomLinkSpan) obj;
                String str = customLinkSpan.b;
                Intrinsics.checkNotNullExpressionValue(str, "span.link");
                if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, strRelease, 0, false, 6, (Object) null) >= 0) {
                    callback.invoke();
                    customLinkSpan.e = onClick;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public MarkwonContent(SpannableStringBuilder markdown, boolean z, boolean z2, boolean z3, Node node, IMarkwonStruct iMarkwonStruct, MarkwonPerformance markwonPerformance, HashMap<String, Integer> map) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        this.LIZ = markdown;
        this.LIZIZ = z;
        this.hasHtml = z2;
        this.LIZJ = z3;
        this.LIZLLL = node;
        this.LJ = iMarkwonStruct;
        this.LJFF = markwonPerformance;
        this.LJI = map;
        this.LJII = new WeakHashMap<>();
        this.LJIIIIZZ = new WeakHashMap<>();
        this.LJIIIZ = new WeakHashMap<>();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 109));
        this.imageUrls$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 108));
    }
}
