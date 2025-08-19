package com.ss.android.ugc.aweme.view;

import X.C1210990hVe;
import X.InterfaceC1041020d5V;
import X.InterfaceC1041080d5b;
import X.InterfaceC1041170d5k;
import X.InterfaceC1042280d7X;
import X.InterfaceC2298091Eqa;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class CommentTextView extends C1210990hVe {
    public static final Companion Companion = new Companion();
    public boolean b;
    public OnSpanClickListener c;
    public InterfaceC1042280d7X d;
    public InterfaceC1041170d5k e;
    public InterfaceC1041080d5b f;
    public int g;
    public float h;
    public int i;
    public SpannableString j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13672m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public InterfaceC1041020d5V r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public TransmitHandler f13673t;
    public int u;

    /* loaded from: classes18.dex */
    public interface ITextExtraStructFilter {
        boolean LIZ(TextExtraStruct textExtraStruct);
    }

    /* loaded from: classes18.dex */
    public interface OnSpanClickListener {
        void onClick(View view, TextExtraStruct textExtraStruct);
    }

    public final int getPreMeasuredHeight() {
        return 0;
    }

    public final int getPreMeasuredWidth() {
        return 0;
    }

    public final boolean getHasClickSpan() {
        return this.q;
    }

    public final boolean getMCanTopicAndSearchEntityBold() {
        return this.n;
    }

    public final boolean getMIsHashTagClickable() {
        return this.p;
    }

    public final boolean getMIsHashTagEnhance() {
        return this.o;
    }

    public final int getOutSetSpanColor() {
        return this.l;
    }

    public final int getPrefixSpanColor() {
        return this.f13672m;
    }

    public final InterfaceC1041020d5V getScrollYChange() {
        return this.r;
    }

    public final int getSpanColor() {
        return this.i;
    }

    public final float getSpanSize() {
        return this.h;
    }

    public final int getSpanStyle() {
        return this.g;
    }

    public final SpannableString getSpannableString() {
        return this.j;
    }

    public final int getTopicSpanColor() {
        return this.u;
    }

    private final InterfaceC2298091Eqa getCustomSpanBuilder() {
        return new InterfaceC2298091Eqa() { // from class: X.1EqZ
            @Override // X.InterfaceC2298091Eqa
            public final boolean LIZ() {
                return this.LIZ.getMIsHashTagClickable();
            }

            @Override // X.InterfaceC2298091Eqa
            public final boolean LJFF() {
                return this.LIZ.getMIsHashTagEnhance();
            }

            @Override // X.InterfaceC2298091Eqa
            public final float LJII() {
                return this.LIZ.getTextSize();
            }

            @Override // X.InterfaceC2298091Eqa
            public final InterfaceC1042280d7X LJIIIIZZ() {
                return this.LIZ.d;
            }

            @Override // X.InterfaceC2298091Eqa
            public final int LJIIJ() {
                return this.LIZ.getSpanColor();
            }

            @Override // X.InterfaceC2298091Eqa
            public final int LIZIZ() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f0601f2);
            }

            @Override // X.InterfaceC2298091Eqa
            public final int LIZLLL() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.TextPrimary);
            }

            @Override // X.InterfaceC2298091Eqa
            public final AbsoluteSizeSpan LJ() {
                return new AbsoluteSizeSpan((int) this.LIZ.getSpanSize());
            }

            @Override // X.InterfaceC2298091Eqa
            public final StyleSpan LJIIJJI() {
                return new StyleSpan(this.LIZ.getSpanStyle());
            }

            @Override // X.InterfaceC2298091Eqa
            public final AbsoluteSizeSpan LJI(int i) {
                return new AbsoluteSizeSpan(i);
            }

            @Override // X.InterfaceC2298091Eqa
            public final C2298071EqY LIZJ(TextExtraStruct textExtraStruct) {
                CommentTextView commentTextView = this.LIZ;
                CommentTextView.OnSpanClickListener onSpanClickListener = commentTextView.c;
                int spanColor = commentTextView.getSpanColor();
                CommentTextView commentTextView2 = this.LIZ;
                return new C2298071EqY(commentTextView, onSpanClickListener, textExtraStruct, spanColor, commentTextView2.e, commentTextView2.f);
            }

            @Override // X.InterfaceC2298091Eqa
            public final C2298071EqY LJIIIZ(TextExtraStruct textExtraStruct, InterfaceC1041170d5k interfaceC1041170d5k) {
                CommentTextView commentTextView = this.LIZ;
                return new C2298071EqY(commentTextView, commentTextView.c, textExtraStruct, commentTextView.getSpanColor(), interfaceC1041170d5k, this.LIZ.f);
            }
        };
    }

    @Override // android.widget.TextView, android.view.View
    public final void computeScroll() {
        InterfaceC1041020d5V interfaceC1041020d5V;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        super.computeScroll();
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0 && (interfaceC1041020d5V = this.r) != null) {
            interfaceC1041020d5V.onChange(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public CharSequence getText() {
        try {
            CharSequence text = super.getText();
            Intrinsics.checkNotNull(text);
            return text;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.com119", "gte", "java/lang/Exception", ProfileManager.VERSION);
            CharSequence text2 = super.getText();
            Intrinsics.checkNotNull(text2);
            return text2;
        }
    }

    public final void init() {
        this.b = false;
        this.g = 0;
        this.h = getTextSize();
        this.i = getCurrentTextColor();
        setHighlightColor(0);
    }

    public final void setCanScroll(boolean z) {
        this.k = z;
    }

    public final void setHasClickSpan(boolean z) {
        this.q = z;
    }

    public final void setMCanTopicAndSearchEntityBold(boolean z) {
        this.n = z;
    }

    public final void setMIsHashTagClickable(boolean z) {
        this.p = z;
    }

    public final void setMIsHashTagEnhance(boolean z) {
        this.o = z;
    }

    public final void setOutSetSpanColor(int i) {
        this.l = i;
    }

    public final void setPrefixSpanColor(int i) {
        this.f13672m = i;
    }

    public final void setScrollYChange(InterfaceC1041020d5V interfaceC1041020d5V) {
        this.r = interfaceC1041020d5V;
    }

    public final void setShowUnderline(boolean z) {
        this.b = z;
    }

    public final void setSpanSize(float f) {
        this.h = f;
    }

    public final void setSpanStyle(int i) {
        this.g = i;
    }

    public final void setSpannableString(SpannableString spannableString) {
        this.j = spannableString;
    }

    public final void setTopicSpanColor(int i) {
        this.u = i;
    }

    public final void setOnSpanLongClickListener(InterfaceC1041080d5b l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.f = l;
    }

    public final void setSpanClickListener(OnSpanClickListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.c = l;
    }

    public final void setSpanShowListener(InterfaceC1042280d7X l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.d = l;
    }

    public final void setSpanTouchListener(InterfaceC1041170d5k l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.e = l;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.k && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.k && super.canScrollVertically(i)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public CommentTextView(Context context) {
        super(context);
        this.k = true;
        this.n = true;
        this.o = true;
        this.p = true;
        init();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @Override // X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            r14 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.TimeCommentExp.LIZ()
            r8 = 0
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "c.s.a.u.aw.v.com119"
            r7 = 0
            r6 = 1
            if (r0 == 0) goto L6f
            java.lang.Class<X.1EqY> r5 = X.C2298071EqY.class
            if (r15 == 0) goto L9a
            java.lang.CharSequence r10 = r14.getText()
            boolean r0 = r10 instanceof android.text.Spanned
            if (r0 == 0) goto L9a
            android.text.Spanned r10 = (android.text.Spanned) r10
            if (r10 == 0) goto L9a
            float r0 = r15.getX()
            int r12 = (int) r0
            int r0 = r14.getTotalPaddingLeft()
            int r12 = r12 - r0
            int r0 = r14.getScrollX()
            int r12 = r12 + r0
            float r0 = r15.getY()
            int r1 = (int) r0
            int r0 = r14.getTotalPaddingTop()
            int r1 = r1 - r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r14)
            int r1 = r1 + r0
            android.text.Layout r11 = r14.getLayout()
            if (r11 == 0) goto L9a
            int r9 = r11.getLineForVertical(r1)     // Catch: java.lang.Exception -> L68
            float r0 = r11.getLineWidth(r9)     // Catch: java.lang.Exception -> L68
            float r1 = (float) r12     // Catch: java.lang.Exception -> L68
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L9a
            int r13 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L68
            r0 = 28
            if (r13 < r0) goto L63
            java.lang.CharSequence r0 = r11.getText()     // Catch: java.lang.Exception -> L68
            boolean r0 = r0 instanceof android.text.PrecomputedText     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L63
            int r9 = r14.LJIL(r12, r9, r11)     // Catch: java.lang.Exception -> L68
            goto L74
        L63:
            int r9 = r11.getOffsetForHorizontal(r9, r1)     // Catch: java.lang.Exception -> L68
            goto L74
        L68:
            r1 = move-exception
            java.lang.String r0 = "gpre6spav2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)
            goto L9a
        L6f:
            boolean r0 = super.onTouchEvent(r15)
            goto Lc1
        L74:
            float r0 = r11.getPrimaryHorizontal(r9)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L7e
            int r9 = r9 + (-1)
        L7e:
            java.lang.Object[] r5 = r10.getSpans(r9, r9, r5)
            android.text.style.ClickableSpan[] r5 = (android.text.style.ClickableSpan[]) r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r0 = r5.length
            if (r0 == 0) goto L9a
            r1 = r5[r7]
            int r0 = r10.getSpanStart(r1)
            if (r9 < r0) goto L9a
            int r0 = r10.getSpanEnd(r1)
            if (r9 > r0) goto L9a
            r8 = r5[r7]
        L9a:
            X.1EqY r8 = (X.C2298071EqY) r8
            if (r8 == 0) goto L6f
            com.ss.android.ugc.aweme.model.TextExtraStruct r0 = r8.c
            if (r0 == 0) goto L6f
            int r1 = r0.getType()
            r0 = 18
            if (r1 != r0) goto L6f
            if (r15 == 0) goto L6f
            int r0 = r15.getAction()
            if (r0 != r6) goto L6f
            r14.setEnabled(r7)
            boolean r0 = super.onTouchEvent(r15)
            r14.setEnabled(r6)
            if (r8 == 0) goto Lc1
            r8.onClick(r14)
        Lc1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Le4
            boolean r5 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ldd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ldd
            if (r0 == 0) goto Le3
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ldd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ldd
            if (r0 == 0) goto Le3
            defpackage.v2.LIZJ(r5, r15, r14)     // Catch: java.lang.Exception -> Ldd
            return r5
        Ldd:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_view_CommentTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)
        Le3:
            return r5
        Le4:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.CommentTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public CommentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = true;
        this.n = true;
        this.o = true;
        this.p = true;
        init();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.com119", "omea", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof IllegalArgumentException) {
                super.onMeasure(i, i2);
            } else {
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        InterfaceC1041020d5V interfaceC1041020d5V;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        super.scrollTo(i, i2);
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0 && (interfaceC1041020d5V = this.r) != null) {
            interfaceC1041020d5V.onChange(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list, ITextExtraStructFilter filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Companion companion = Companion;
        CharSequence text = getText();
        InterfaceC2298091Eqa customSpanBuilder = getCustomSpanBuilder();
        boolean z = this.n;
        companion.getClass();
        CharSequence charSequenceLIZ = Companion.LIZ(text, list, filter, customSpanBuilder, z, this);
        if (charSequenceLIZ instanceof SpannableString) {
            SpannableString spannableString = (SpannableString) charSequenceLIZ;
            this.j = spannableString;
            setText(spannableString);
        }
    }

    public CommentTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = true;
        this.n = true;
        this.o = true;
        this.p = true;
        init();
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:146:0x029d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.CharSequence LIZ(java.lang.CharSequence r16, java.util.List r17, com.ss.android.ugc.aweme.view.CommentTextView.ITextExtraStructFilter r18, X.InterfaceC2298091Eqa r19, boolean r20, android.widget.TextView r21) {
            /*
                Method dump skipped, instructions count: 752
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.CommentTextView.Companion.LIZ(java.lang.CharSequence, java.util.List, com.ss.android.ugc.aweme.view.CommentTextView$ITextExtraStructFilter, X.1Eqa, boolean, android.widget.TextView):java.lang.CharSequence");
        }

        public final CharSequence setTextExtraList4Optimize(CharSequence text, List<? extends TextExtraStruct> list, ITextExtraStructFilter iTextExtraStructFilter, final int i, final float f, final boolean z, final boolean z2, TextView textView) {
            Intrinsics.checkNotNullParameter(text, "text");
            return LIZ(text, list, iTextExtraStructFilter, new InterfaceC2298091Eqa(f, z, i, z2) { // from class: X.1Eqb
                public final int LIZ;
                public final float LIZIZ;
                public final boolean LIZJ;
                public final boolean LIZLLL;

                @Override // X.InterfaceC2298091Eqa
                public final int LIZIZ() {
                    return 0;
                }

                @Override // X.InterfaceC2298091Eqa
                public final C2298071EqY LIZJ(TextExtraStruct textExtraStruct) {
                    return null;
                }

                @Override // X.InterfaceC2298091Eqa
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC2298091Eqa
                public final float LJII() {
                    return 0.0f;
                }

                @Override // X.InterfaceC2298091Eqa
                public final InterfaceC1042280d7X LJIIIIZZ() {
                    return null;
                }

                @Override // X.InterfaceC2298091Eqa
                public final C2298071EqY LJIIIZ(TextExtraStruct textExtraStruct, InterfaceC1041170d5k interfaceC1041170d5k) {
                    return null;
                }

                @Override // X.InterfaceC2298091Eqa
                public final int LJIIJ() {
                    return 0;
                }

                @Override // X.InterfaceC2298091Eqa
                public final boolean LIZ() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC2298091Eqa
                public final boolean LJFF() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC2298091Eqa
                public final StyleSpan LJIIJJI() {
                    return new StyleSpan(this.LIZ);
                }

                @Override // X.InterfaceC2298091Eqa
                public final AbsoluteSizeSpan LJ() {
                    return new AbsoluteSizeSpan((int) this.LIZIZ);
                }

                @Override // X.InterfaceC2298091Eqa
                public final AbsoluteSizeSpan LJI(int i2) {
                    return new AbsoluteSizeSpan(i2);
                }

                {
                    this.LIZ = i;
                    this.LIZIZ = f;
                    this.LIZJ = z;
                    this.LIZLLL = z2;
                }
            }, true, textView);
        }
    }
}
