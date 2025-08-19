package com.ss.android.ugc.aweme.feed.llm.assist;

import X.C0XNL;
import X.C1225470ht0;
import X.C1ET6;
import X.C1ET7;
import X.C1ET8;
import android.content.Context;
import android.graphics.Rect;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveOptSetting;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class PrinterTextView extends DuxTextView {

    /* renamed from: m, reason: collision with root package name */
    public static final HashSet<Integer> f9884m = new HashSet<>();
    public static final long n = 100;
    public final C1ET6 i;
    public boolean j;
    public final int k;
    public final List<C1ET8> l;

    public final void LJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow ");
        sb.append(this.i);
        sb.append(',');
        sb.append((Object) this.i.e);
        C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb));
    }

    public final void LJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow ");
        sb.append(this.i);
        sb.append(',');
        sb.append((Object) this.i.e);
        C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow ");
        sb.append(this.i);
        sb.append(',');
        sb.append((Object) this.i.e);
        C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb));
    }

    public final void LJIJJLI(C1ET8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.l).contains(listener)) {
            ((ArrayList) this.l).add(listener);
        }
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.llm.ass36.PrinterTextView", "com_ss_android_ugc_aweme_feed_llm_assist_PrinterTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrinterTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new C1ET6(this);
        this.k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.l = new ArrayList();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        C1ET6 c1et6 = this.i;
        int compoundPaddingStart = (size - getCompoundPaddingStart()) - getCompoundPaddingEnd();
        CharSequence charSequence = c1et6.e;
        if (charSequence != null && c1et6.f == null && (c1et6.h || c1et6.l.j)) {
            DynamicLayout dynamicLayout = new DynamicLayout(charSequence, c1et6.l.getPaint(), compoundPaddingStart, Layout.Alignment.ALIGN_NORMAL, c1et6.l.getLineSpacingMultiplier(), c1et6.l.getLineSpacingExtra(), c1et6.l.getIncludeFontPadding());
            c1et6.f = dynamicLayout;
            if (dynamicLayout.getLineCount() <= 1) {
                c1et6.g = FeedDescExternalKt.LIZJ(dynamicLayout, 0);
            } else {
                dynamicLayout.getLineBounds(0, new Rect());
                c1et6.g = r0.width();
            }
            if (c1et6.h && compoundPaddingStart != 0 && charSequence.length() >= c1et6.i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calculateSplitIfNeed currentCharSequence = ");
                sb.append((Object) c1et6.e);
                C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("calculateSplitIfNeed maxWidth=");
                sb2.append(compoundPaddingStart);
                sb2.append(",maxMeasureWith= ");
                sb2.append(c1et6.g);
                C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb2));
                if (dynamicLayout.getLineCount() > 1) {
                    int lineStart = dynamicLayout.getLineStart(dynamicLayout.getLineCount() - 1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("calculateSplitIfNeed start=");
                    sb3.append(lineStart);
                    sb3.append(",left = ");
                    sb3.append(charSequence.length() - c1et6.i);
                    C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb3));
                    if (lineStart > charSequence.length() - c1et6.i) {
                        if (charSequence instanceof SpannableStringBuilder) {
                            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                            SpannableStringBuilder spannableStringBuilderInsert = spannableStringBuilder.insert(spannableStringBuilder.length() - c1et6.i, (CharSequence) "\n");
                            if (Intrinsics.areEqual(c1et6.e, c1et6.l.getText())) {
                                c1et6.l.setText(spannableStringBuilderInsert);
                            }
                            c1et6.e = spannableStringBuilderInsert;
                        } else {
                            StringBuilder sb4 = new StringBuilder(charSequence);
                            sb4.insert(charSequence.length() - c1et6.i, "\n");
                            String string = sb4.toString();
                            c1et6.e = string;
                            c1et6.l.setText(string);
                        }
                    }
                }
            }
        }
        if (this.j) {
            setMeasuredDimension(Math.min(size, Math.min(getMeasuredWidth() + this.k, ((int) this.i.g) + getCompoundPaddingEnd() + getCompoundPaddingStart())), getMeasuredHeight());
            C1ET6 c1et62 = this.i;
            int i3 = c1et62.k;
            if (i3 == 1) {
                if (c1et62.j) {
                    c1et62.j = false;
                    Iterator it = ((ArrayList) this.l).iterator();
                    while (it.hasNext()) {
                        ((C1ET8) it.next()).LIZ(getMeasuredWidth(), getMeasuredHeight());
                    }
                    return;
                }
                Iterator it2 = ((ArrayList) this.l).iterator();
                while (it2.hasNext()) {
                    ((C1ET8) it2.next()).LIZJ(getMeasuredWidth(), getMeasuredHeight());
                }
                return;
            }
            if (i3 == 2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onMeasure stop currentCharSequence=");
                sb5.append((Object) getText());
                C1225470ht0.LIZ("PrintTextView", StringBuilderCache.release(sb5));
                Iterator it3 = ((ArrayList) this.l).iterator();
                while (it3.hasNext()) {
                    ((C1ET8) it3.next()).LIZLLL(getMeasuredWidth(), getMeasuredHeight());
                }
                return;
            }
            return;
        }
        Iterator it4 = ((ArrayList) this.l).iterator();
        while (it4.hasNext()) {
            C1ET8 c1et8 = (C1ET8) it4.next();
            getMeasuredWidth();
            getMeasuredHeight();
            c1et8.LIZIZ();
        }
    }

    public static void LJJI(PrinterTextView printerTextView, CharSequence charSequence, boolean z) {
        printerTextView.getClass();
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        printerTextView.j = false;
        C1ET6 c1et6 = printerTextView.i;
        c1et6.getClass();
        c1et6.e = charSequence;
        c1et6.h = z;
        c1et6.i = 4;
        c1et6.f = null;
        c1et6.LIZIZ(2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("printStaticText ");
        sb.append((Object) charSequence);
        C1225470ht0.LIZ("PrinterTextView", StringBuilderCache.release(sb));
    }

    public static boolean LJJIFFI(PrinterTextView printerTextView, CharSequence charSequence, int i, boolean z) {
        C1ET7 c1et7 = new C1ET7();
        printerTextView.getClass();
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        C1ET6 c1et6 = printerTextView.i;
        c1et6.getClass();
        c1et6.e = charSequence;
        c1et6.c = 40L;
        c1et6.a = c1et7;
        c1et6.h = z;
        c1et6.i = 4;
        c1et6.f = null;
        HashSet<Integer> hashSet = f9884m;
        boolean z2 = true;
        if (hashSet.contains(Integer.valueOf(i)) && ((Boolean) LLMInteractiveOptSetting.LIZ.getValue()).booleanValue()) {
            c1et6.LIZIZ(2);
        } else {
            c1et6.LIZIZ(1);
        }
        hashSet.add(Integer.valueOf(i));
        if (c1et6.k != 1) {
            z2 = false;
        }
        printerTextView.j = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("printText ");
        sb.append((Object) charSequence);
        sb.append(",enableExpandBackground=");
        sb.append(printerTextView.j);
        sb.append(",enableEndWordSplit=");
        sb.append(z);
        C1225470ht0.LIZ("PrinterTextView", StringBuilderCache.release(sb));
        return printerTextView.j;
    }
}
