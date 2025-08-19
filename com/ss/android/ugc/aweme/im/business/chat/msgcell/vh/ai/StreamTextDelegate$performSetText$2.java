package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai;

import X.C1899560zQF;
import android.text.Spannable;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes29.dex */
public /* synthetic */ class StreamTextDelegate$performSetText$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public StreamTextDelegate$performSetText$2(Object obj) {
        super(0, obj, StreamTextDelegate.class, "onDotSpanInvalidate", "onDotSpanInvalidate()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C1899560zQF c1899560zQF;
        IMMsgTextView iMMsgTextView;
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        CharSequence text;
        StreamTextDelegate streamTextDelegate = (StreamTextDelegate) this.receiver;
        streamTextDelegate.getClass();
        if ((IMFormatFpsOptExp.LJ && System.currentTimeMillis() - streamTextDelegate.LIZJ < 500) || (c1899560zQF = streamTextDelegate.LIZLLL) == null || (iMMsgTextView = streamTextDelegate.LIZ) == null || (richTextSpanInterceptNoTextView = iMMsgTextView.getRichTextSpanInterceptNoTextView()) == null || (text = richTextSpanInterceptNoTextView.getText()) == null || !(text instanceof Spannable)) {
            return;
        }
        Spannable spannable = (Spannable) text;
        int spanStart = spannable.getSpanStart(c1899560zQF);
        int spanEnd = spannable.getSpanEnd(c1899560zQF);
        if (spanStart < 0 || spanEnd < 0) {
            return;
        }
        spannable.removeSpan(c1899560zQF);
        spannable.setSpan(c1899560zQF, spanStart, spanEnd, 33);
    }
}
