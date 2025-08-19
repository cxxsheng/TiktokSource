package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai;

import X.C1899560zQF;
import Y.AUListenerS224S0200000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamDotSpanAppender;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StreamTextDelegate {
    public static final /* synthetic */ int LJFF = 0;
    public IMMsgTextView LIZ;
    public final Lazy LIZIZ;
    public long LIZJ;
    public C1899560zQF LIZLLL;
    public final Lazy LJ;

    public final void LIZIZ() {
        CharSequence text = null;
        if (IMFormatFpsOptExp.LIZJ()) {
            C1899560zQF c1899560zQF = this.LIZLLL;
            if (c1899560zQF != null) {
                IMMsgTextView iMMsgTextView = this.LIZ;
                if (iMMsgTextView != null) {
                    text = iMMsgTextView.getText();
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                int spanStart = spannableStringBuilder.getSpanStart(c1899560zQF);
                int spanEnd = spannableStringBuilder.getSpanEnd(c1899560zQF);
                if (spanEnd > spanStart && spanEnd >= 0 && spanStart >= 0) {
                    spannableStringBuilder.removeSpan(c1899560zQF);
                    spannableStringBuilder.delete(spanStart, spanEnd);
                }
                IMMsgTextView iMMsgTextView2 = this.LIZ;
                if (iMMsgTextView2 != null) {
                    iMMsgTextView2.setText(spannableStringBuilder);
                }
                c1899560zQF.LIZ();
                return;
            }
            return;
        }
        IMMsgTextView iMMsgTextView3 = this.LIZ;
        if (iMMsgTextView3 != null) {
            StreamDotSpanAppender streamDotSpanAppender = (StreamDotSpanAppender) this.LIZIZ.getValue();
            IMMsgTextView iMMsgTextView4 = this.LIZ;
            if (iMMsgTextView4 != null) {
                text = iMMsgTextView4.getText();
            }
            iMMsgTextView3.setText(streamDotSpanAppender.LIZIZ(text));
        }
        ((StreamDotSpanAppender) this.LIZIZ.getValue()).LIZLLL();
    }

    public StreamTextDelegate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(context, 515));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 516));
    }

    public final void LIZ(CharSequence charSequence, boolean z, boolean z2) {
        CharSequence text;
        IMMsgTextView iMMsgTextView = this.LIZ;
        if (iMMsgTextView == null) {
            IMLog2.LIZJ(IMModuleTag.AI_CHAT, "performSetText textView is null");
            return;
        }
        if (IMFormatFpsOptExp.LIZJ()) {
            if (((Boolean) IMFormatFpsOptExp.LIZJ.getValue()).booleanValue() && z2 && charSequence != null && z && (text = iMMsgTextView.getRichTextSpanInterceptNoTextView().getText()) != null) {
                C1899560zQF c1899560zQF = this.LIZLLL;
                if ((text instanceof Editable) && c1899560zQF != null) {
                    Editable editable = (Editable) text;
                    int spanStart = editable.getSpanStart(c1899560zQF);
                    int spanEnd = editable.getSpanEnd(c1899560zQF);
                    if (spanStart >= 0 && spanEnd >= 0 && charSequence.length() >= spanStart) {
                        if (Intrinsics.areEqual(charSequence.subSequence(0, spanStart).toString(), text.subSequence(0, spanStart).toString())) {
                            String string = charSequence.subSequence(spanStart, charSequence.length()).toString();
                            if (string.length() > 0) {
                                editable.insert(spanStart, string);
                                iMMsgTextView.i = charSequence;
                                this.LIZJ = System.currentTimeMillis();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("performSetText，insert,start=");
                                sb.append(spanStart);
                                sb.append(",incrementText=");
                                sb.append(string);
                                sb.append(",fullText=");
                                sb.append((Object) charSequence);
                                String log = StringBuilderCache.release(sb);
                                Intrinsics.checkNotNullParameter(log, "log");
                                return;
                            }
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("performSetText, substring not equals,spanIndex=");
                        sb2.append(spanStart);
                        String log2 = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(log2, "log");
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("performSetText, spanIndex not valid,spanIndex=");
                        sb3.append(spanStart);
                        sb3.append(",end=");
                        sb3.append(spanEnd);
                        sb3.append(",current=");
                        sb3.append((Object) text);
                        sb3.append(",fulltext=");
                        sb3.append((Object) charSequence);
                        String log3 = StringBuilderCache.release(sb3);
                        Intrinsics.checkNotNullParameter(log3, "log");
                    }
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("performSetText direct set, needDotSpan=");
            sb4.append(z);
            sb4.append(",tryIncrementInsert=");
            sb4.append(z2);
            String log4 = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(log4, "log");
            if (z) {
                C1899560zQF c1899560zQF2 = this.LIZLLL;
                if (c1899560zQF2 == null) {
                    Context context = iMMsgTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1899560zQF2 = new C1899560zQF(context);
                    this.LIZLLL = c1899560zQF2;
                }
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(charSequence).append("[.]", c1899560zQF2, 33);
                TextView.BufferType type = TextView.BufferType.SPANNABLE;
                Intrinsics.checkNotNullParameter(type, "type");
                if (TextUtils.isEmpty(spannableStringBuilderAppend)) {
                    iMMsgTextView.i = "";
                }
                iMMsgTextView.i = spannableStringBuilderAppend;
                iMMsgTextView.b.setVisibility(8);
                iMMsgTextView.c.setVisibility(0);
                iMMsgTextView.c.setText(spannableStringBuilderAppend, type);
                iMMsgTextView.h = false;
                Animator animator = c1899560zQF2.a;
                if (animator == null || !animator.isRunning()) {
                    StreamTextDelegate$performSetText$2 streamTextDelegate$performSetText$2 = new StreamTextDelegate$performSetText$2(this);
                    Animator animator2 = c1899560zQF2.a;
                    if (animator2 != null && animator2.isRunning()) {
                        c1899560zQF2.LIZ();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.3f, 0.8f);
                    valueAnimatorOfFloat.setDuration(500L);
                    valueAnimatorOfFloat.setRepeatCount(-1);
                    if (c1899560zQF2.g) {
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS224S0200000_29(streamTextDelegate$performSetText$2, c1899560zQF2, 2));
                    } else {
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS224S0200000_29(streamTextDelegate$performSetText$2, c1899560zQF2, 3));
                    }
                    valueAnimatorOfFloat.start();
                    c1899560zQF2.a = valueAnimatorOfFloat;
                }
                this.LIZJ = System.currentTimeMillis();
                return;
            }
            iMMsgTextView.setText(charSequence);
            C1899560zQF c1899560zQF3 = this.LIZLLL;
            if (c1899560zQF3 == null) {
                return;
            }
            c1899560zQF3.LIZ();
            return;
        }
        if (z) {
            StreamDotSpanAppender streamDotSpanAppender = (StreamDotSpanAppender) this.LIZIZ.getValue();
            streamDotSpanAppender.getClass();
            SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder(charSequence).append("[.]", streamDotSpanAppender.LIZ(), 33);
            Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
            iMMsgTextView.setText(spannableStringBuilderAppend2);
            return;
        }
        iMMsgTextView.setText(charSequence);
    }
}
