package com.bytedance.locallife.tempo2.view.text;

import X.C0XNL;
import X.C1872930yjI;
import X.C1877700yqz;
import X.InterfaceC1871460ygv;
import X.InterfaceC1872950yjK;
import X.InterfaceC838550WoE;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.locallife.tempo2.view.css.FontManager;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public class TempoTextViewV2 extends ViewGroup implements InterfaceC1871460ygv {
    public CharSequence a;
    public final String b;
    public float c;
    public boolean d;
    public float e;
    public final C1877700yqz f;
    public int g;
    public boolean h;
    public final GestureDetector i;
    public boolean j;

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "android.widget.TextView";
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    public final void measureChildren(int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // X.InterfaceC1871460ygv
    public CharSequence getText() {
        return this.a;
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871460ygv
    public int getMeasureHeight() {
        return getMeasuredHeight();
    }

    @Override // X.InterfaceC1871460ygv
    public int getMeasureWidth() {
        return getMeasuredWidth();
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    private final Typeface getTypeface() {
        return this.f.LJI.getTypeface();
    }

    @Override // android.view.View
    public int getBaseline() {
        Layout layoutLIZ = this.f.LIZ();
        if (layoutLIZ != null) {
            return layoutLIZ.getLineBaseline(0) + getVerticalOffset();
        }
        return super.getBaseline();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription != null && !StringsKt__StringsKt.isBlank(contentDescription)) {
            Intrinsics.checkNotNullExpressionValue(contentDescription, "{\n            contentDescription\n        }");
            return contentDescription;
        }
        return getTextForAccessibility();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        LIZLLL(false);
        if (!isLayoutRequested()) {
            super.requestLayout();
            if (getChildCount() > 0) {
                this.f.LIZIZ();
            }
        }
        invalidate();
    }

    private final CharSequence getTextForAccessibility() {
        CharSequence charSequence = this.a;
        if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                return charSequence.subSequence(0, i);
            }
            return charSequence;
        }
        return "";
    }

    public final void LIZIZ() {
        float f;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (this.d) {
            f = this.c * this.e;
        } else {
            f = this.c;
        }
        C1877700yqz c1877700yqz = this.f;
        float fApplyDimension = TypedValue.applyDimension(1, f, displayMetrics);
        c1877700yqz.LIZJ();
        c1877700yqz.LJI.setTextSize(fApplyDimension);
        c1877700yqz.LIZIZ();
        requestLayout();
    }

    private final int getVerticalOffset() {
        String str = this.b;
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - paddingTop) - getPaddingBottom();
        C1877700yqz c1877700yqz = this.f;
        int i = c1877700yqz.LIZJ;
        Layout layoutLIZ = c1877700yqz.LIZ();
        int height = 0;
        if (layoutLIZ != null) {
            if (this.f.LIZIZ != TextUtils.TruncateAt.END && i < layoutLIZ.getLineCount()) {
                height = layoutLIZ.getLineBottom(i - 1);
            } else {
                height = layoutLIZ.getHeight();
            }
        }
        if (height >= measuredHeight) {
            height = measuredHeight;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != -46581362) {
                if (iHashCode == 1742952711 && str.equals("flex-end")) {
                    return (paddingTop + measuredHeight) - height;
                }
                return paddingTop;
            }
            str.equals("flex-start");
            return paddingTop;
        }
        if (!str.equals("center")) {
            return paddingTop;
        }
        return paddingTop + ((measuredHeight - height) / 2);
    }

    public final void LIZLLL(boolean z) {
        C1872930yjI.LJIIJ(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    @Override // X.InterfaceC1871460ygv
    public void setHasClickSpan(boolean z) {
        this.h = z;
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    @Override // X.InterfaceC1871460ygv
    public final void LJIILJJIL(boolean z) {
        this.d = z;
        LIZIZ();
    }

    public final void setExceptionListener(Function2<? super String, ? super Throwable, Unit> function2) {
        this.f.LJIILIIL = function2;
    }

    @Override // X.InterfaceC1871460ygv
    public void setFontScale(float f) {
        this.e = f;
        LIZIZ();
    }

    @Override // X.InterfaceC1871460ygv
    public void setFontSize(float f) {
        this.c = f;
        LIZIZ();
    }

    @Override // X.InterfaceC1871460ygv
    public void setShaderDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        this.f.LJIIL = interfaceC1872950yjK;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872930yjI.LJIIIIZZ(this, c, new ALambdaS921S0100000_37(this, 290));
    }

    @Override // X.InterfaceC1871460ygv
    public void setMaxLines(int i) {
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LIZJ = i;
        c1877700yqz.LJIIJ = null;
        requestLayout();
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        List<CharSequence> text;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (!TextUtils.isEmpty(this.a) && accessibilityEvent != null && (text = accessibilityEvent.getText()) != null) {
            text.add(getTextForAccessibility());
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getEventType() == 4096) {
            return;
        }
        super.sendAccessibilityEventUnchecked(event);
    }

    @Override // X.InterfaceC1871460ygv
    public void setText(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            charSequence = new SpannableString(charSequence);
        }
        this.a = charSequence;
        C1877700yqz c1877700yqz = this.f;
        if (charSequence == null) {
            charSequence = "";
        }
        c1877700yqz.getClass();
        c1877700yqz.LIZ = charSequence;
        c1877700yqz.LIZIZ();
        requestLayout();
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextColor(int i) {
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LIZJ();
        c1877700yqz.LJI.setColor(i);
        c1877700yqz.LJIIJ = null;
        invalidate();
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextOverFlow(String str) {
        TextUtils.TruncateAt truncateAt;
        if (Intrinsics.areEqual(str, "ellipsis")) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = null;
        }
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LIZIZ = truncateAt;
        c1877700yqz.LJIIJ = null;
        requestLayout();
    }

    @Override // X.InterfaceC1871460ygv
    public void setTypeface(Typeface typeface) {
        if (!Intrinsics.areEqual(getTypeface(), typeface)) {
            C1877700yqz c1877700yqz = this.f;
            c1877700yqz.LJI.setTypeface(typeface);
            c1877700yqz.LJIIJ = null;
            requestLayout();
        }
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextDecoration(String str) {
        int i;
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LIZJ();
        if (Intrinsics.areEqual(str, "line-through")) {
            i = 16;
        } else if (Intrinsics.areEqual(str, "underline")) {
            i = 8;
        } else {
            i = 0;
        }
        c1877700yqz.LJI.setFlags(i);
        c1877700yqz.LIZIZ();
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoTextViewV2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "center";
        this.c = 16.0f;
        this.d = true;
        this.e = 1.0f;
        C1877700yqz c1877700yqz = new C1877700yqz();
        float f = getResources().getDisplayMetrics().density;
        c1877700yqz.LIZJ();
        c1877700yqz.LJI.density = f;
        c1877700yqz.LIZIZ();
        this.f = c1877700yqz;
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0yr0
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Spannable spannable;
                Intrinsics.checkNotNullParameter(e, "e");
                TempoTextViewV2 tempoTextViewV2 = this.a;
                CharSequence charSequence = tempoTextViewV2.a;
                if (charSequence instanceof Spannable) {
                    spannable = (Spannable) charSequence;
                } else {
                    spannable = null;
                }
                if (tempoTextViewV2.LIZJ(e, spannable) != null) {
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (Build.VERSION.SDK_INT >= 24) {
                    this.a.performLongClick(e.getX(), e.getY());
                } else {
                    this.a.performLongClick();
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Spannable spannable;
                Intrinsics.checkNotNullParameter(e, "e");
                TempoTextViewV2 tempoTextViewV2 = this.a;
                CharSequence charSequence = tempoTextViewV2.a;
                if (charSequence instanceof Spannable) {
                    spannable = (Spannable) charSequence;
                } else {
                    spannable = null;
                }
                ClickableSpan clickableSpanLIZJ = tempoTextViewV2.LIZJ(e, spannable);
                if (clickableSpanLIZJ != null) {
                    clickableSpanLIZJ.onClick(this.a);
                    return true;
                }
                if (this.a.hasOnClickListeners()) {
                    this.a.performClick();
                    return true;
                }
                return false;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TempoTextViewV2_<init>");
        this.i = new GestureDetector(context, simpleOnGestureListener, transmitHandler);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (getImportantForAutofill() == 0) {
                setImportantForAutofill(1);
            }
            if (i >= 30 && getImportantForContentCapture() == 0) {
                setImportantForContentCapture(1);
            }
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setTextColor(ViewCompat.MEASURED_STATE_MASK);
        setFontSize(this.c);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence textForAccessibility = getTextForAccessibility();
        if (!TextUtils.isEmpty(textForAccessibility) && accessibilityNodeInfo != null) {
            accessibilityNodeInfo.setText(textForAccessibility);
            accessibilityNodeInfo.addAction(256);
            accessibilityNodeInfo.addAction(512);
            accessibilityNodeInfo.setMovementGranularities(31);
            accessibilityNodeInfo.addAction(131072);
        }
        if (this.f.LIZJ != 1) {
            if (accessibilityNodeInfo != null) {
                accessibilityNodeInfo.setMultiLine(true);
            } else {
                return;
            }
        }
        if (accessibilityNodeInfo != null) {
            if ((accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable()) && this.h) {
                if (!hasOnClickListeners()) {
                    accessibilityNodeInfo.setClickable(false);
                    accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                }
                if (Build.VERSION.SDK_INT >= 30 && !hasOnLongClickListeners()) {
                    accessibilityNodeInfo.setLongClickable(false);
                    accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            if (this.h && motionEvent != null) {
                zOnTouchEvent = this.i.onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.tex.TempoTextViewV2", "com_bytedance_locallife_tempo2_view_text_TempoTextViewV2__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            if (!this.j) {
                this.f.LIZLLL("onTouchEventFail", th);
                this.j = true;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.tex.TempoTextViewV2", "com_bytedance_locallife_tempo2_view_text_TempoTextViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    @Override // X.InterfaceC1871460ygv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setFontWeight(java.lang.String r7) {
        /*
            r6 = this;
            X.0yqz r4 = r6.f
            r4.LIZJ()
            java.lang.String r0 = "normal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r5 = 0
            if (r0 == 0) goto L1e
            android.graphics.Typeface r1 = android.graphics.Typeface.defaultFromStyle(r5)
        L12:
            android.text.TextPaint r0 = r4.LJI
            r0.setTypeface(r1)
            r4.LIZIZ()
            r6.requestLayout()
            return
        L1e:
            java.lang.String r0 = "bold"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r3 = 1
            if (r0 == 0) goto L2c
            android.graphics.Typeface r1 = android.graphics.Typeface.defaultFromStyle(r3)
            goto L12
        L2c:
            if (r7 == 0) goto L63
            java.lang.Integer r2 = kotlin.text.StringsKt.toIntOrNull(r7)
            if (r2 == 0) goto L63
            int r0 = r2.intValue()
            int r1 = r0 / 100
            if (r3 > r1) goto L56
            r0 = 10
            if (r1 >= r0) goto L56
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L56
            androidx.collection.RenamedLruCache<java.lang.String, com.bytedance.locallife.tempo2.tree.ProtoTree> r0 = X.C1869840yeJ.LJFF
            int r1 = r2.intValue()
            com.bytedance.locallife.tempo2.view.text.TempoTextLayoutBuilder$setFontWeight$typeface$1 r0 = new com.bytedance.locallife.tempo2.view.text.TempoTextLayoutBuilder$setFontWeight$typeface$1
            r0.<init>()
            android.graphics.Typeface r1 = X.C1870590yfW.LIZ(r1, r0)
            goto L12
        L56:
            int r1 = r2.intValue()
            r0 = 600(0x258, float:8.41E-43)
            if (r1 < r0) goto L63
            android.graphics.Typeface r1 = android.graphics.Typeface.defaultFromStyle(r3)
            goto L12
        L63:
            android.graphics.Typeface r1 = android.graphics.Typeface.defaultFromStyle(r5)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.text.TempoTextViewV2.setFontWeight(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    @Override // X.InterfaceC1871460ygv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextAlign(java.lang.String r4) {
        /*
            r3 = this;
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            if (r4 == 0) goto L48
            int r1 = r4.hashCode()
            r0 = -1364013995(0xffffffffaeb2cc55, float:-8.1307995E-11)
            if (r1 == r0) goto L3d
            r0 = 3317767(0x32a007, float:4.649182E-39)
            if (r1 == r0) goto L34
            r0 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r1 != r0) goto L21
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
        L21:
            X.0yqz r1 = r3.f
            r1.getClass()
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.LIZLLL = r2
            r0 = 0
            r1.LJIIJ = r0
            r3.invalidate()
            return
        L34:
            java.lang.String r0 = "left"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
            goto L21
        L3d:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L21
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L21
        L48:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.text.TempoTextViewV2.setTextAlign(java.lang.String):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C1872930yjI.LJIIIZ(this, i, i2, new ALambdaS974S0100000_37(this, 26));
    }

    @Override // X.InterfaceC1871460ygv
    public final void LJIILL(String str, LogMonitor logMonitor) {
        this.g++;
        if (str != null && str.length() != 0) {
            FontManager fontManager = FontManager.LIZ;
            Context context = getContext();
            final int i = this.g;
            FontManager.LIZ(context, str, logMonitor, new InterfaceC838550WoE(i) { // from class: X.0yr1
                public final int LIZ;

                @Override // X.InterfaceC838550WoE
                public final void fail() {
                }

                @Override // X.InterfaceC838550WoE
                public final void LIZ(Typeface typeface) {
                    Intrinsics.checkNotNullParameter(typeface, "typeface");
                    int i2 = this.LIZ;
                    TempoTextViewV2 tempoTextViewV2 = this.LIZIZ;
                    if (i2 != tempoTextViewV2.g) {
                        return;
                    }
                    tempoTextViewV2.setTypeface(typeface);
                }

                {
                    this.LIZ = i;
                }
            });
            return;
        }
        setTypeface(null);
    }

    public final ClickableSpan LIZJ(MotionEvent motionEvent, Spannable spannable) {
        if (spannable == null) {
            return null;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int paddingLeft = x - getPaddingLeft();
        int paddingTop = y - getPaddingTop();
        int scrollX = paddingLeft + getScrollX();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = paddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        Layout layout = this.f.LJIIJ;
        if (layout == null) {
            return null;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX);
        Object[] link = spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        Intrinsics.checkNotNullExpressionValue(link, "link");
        return (ClickableSpan) ArraysKt___ArraysKt.getOrNull(link, 0);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LJ = i;
        c1877700yqz.LJFF = i3;
        c1877700yqz.LJIIIZ = null;
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        C1877700yqz c1877700yqz = this.f;
        c1877700yqz.LJ = i;
        c1877700yqz.LJFF = i3;
        c1877700yqz.LJIIIZ = null;
    }
}
