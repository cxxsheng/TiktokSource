package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0T28;
import X.C0T36;
import X.C0XNL;
import X.C1371380lgL;
import X.C2187508as;
import X.C675000QSx;
import X.C734370Ska;
import X.C734650Sl2;
import X.C744300T1l;
import X.C764090TrQ;
import X.InterfaceC699930RQu;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextUnderlineIndexRange;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class TextStickerEditText extends C764090TrQ {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Paint i;
    public TextPaint j;
    public Path k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public FillMode f9677m;
    public int n;
    public int o;
    public int p;
    public final int q;
    public boolean r;
    public FillMode s;

    /* renamed from: t, reason: collision with root package name */
    public int f9678t;
    public List<InteractTextStructWrap> u;
    public boolean v;
    public float w;
    public float x;
    public String y;
    public C0T28 z;

    public TextStickerEditText() {
        throw null;
    }

    public int getScene() {
        return 0;
    }

    public enum FillMode {
        MODE_TEXT_NONE(-1),
        MODE_TEXT_COLOR(1),
        MODE_TEXT_BG_COLOR(2),
        MODE_TEXT_ALPHA_BG_COLOR(3),
        MODE_TEXT_STROKE_COLOR(4),
        MODE_TEXT_RECTANGLE_BG_COLOR(5);


        @SerializedName("flag")
        public final int flag;

        public int getFlag() {
            return this.flag;
        }

        public static FillMode getFillMode(int i) {
            if (i != -1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return MODE_TEXT_COLOR;
                            }
                            return MODE_TEXT_RECTANGLE_BG_COLOR;
                        }
                        return MODE_TEXT_STROKE_COLOR;
                    }
                    return MODE_TEXT_ALPHA_BG_COLOR;
                }
                return MODE_TEXT_BG_COLOR;
            }
            return MODE_TEXT_NONE;
        }

        FillMode(int i) {
            this.flag = i;
        }
    }

    public int getAlign() {
        return this.n;
    }

    public int getBgColor() {
        return this.f9678t;
    }

    public int getEditFontSize() {
        return this.p;
    }

    public String getFontType() {
        return this.y;
    }

    public List<InteractTextStructWrap> getTextStructWrapList() {
        return this.u;
    }

    public int getBgColorMode() {
        return this.s.getFlag();
    }

    public void LJII() {
        this.d = (int) (this.c * (this.p / 28.0f));
    }

    public void LJFF() {
        if (this.f9677m == FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
            setLineSpacing(this.e + this.f + this.q, getLineSpacingMultiplier());
        } else {
            setLineSpacing(this.e + this.f, getLineSpacingMultiplier());
        }
    }

    public void LJI() {
        int i = this.g;
        int i2 = this.b;
        this.e = (i2 / 2) + i;
        this.f = i + (i2 / 2);
        setPadding(getPaddingLeft(), this.f, getPaddingRight(), this.e);
        LJFF();
    }

    public void setFontTypeChangedListener(C0T28 c0t28) {
        this.z = c0t28;
    }

    public void setTextStructWrapList(List<InteractTextStructWrap> list) {
        this.u = list;
    }

    private void setMode(FillMode fillMode) {
        this.f9677m = fillMode;
        LJFF();
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        if (i > 0) {
            super.setMaxWidth(i);
        }
    }

    private void setMaskBlurColor(int i) {
        setTextColor(-1);
        setShadowLayer(12.0f, 0.0f, 0.0f, i);
    }

    public static int LIZIZ(int i) {
        return Color.argb(153, (16711680 & i) >> 16, (65280 & i) >> 8, i & 255);
    }

    public void setAligin(int i) {
        this.n = i;
        if (i == 1) {
            setGravity(19);
        } else if (i == 2) {
            setGravity(17);
        } else {
            if (i != 3) {
                return;
            }
            setGravity(21);
        }
    }

    @Override // X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.tex24", "com_ss_android_ugc_aweme_editSticker_text_view_TextStickerEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setFontSize(int i) {
        float f = i;
        float f2 = f / 28.0f;
        this.h = (int) (UIUtils.dip2Px(getContext(), 8.0f) * f2);
        this.g = (int) (UIUtils.dip2Px(getContext(), 3.0f) * f2);
        this.o = (int) (UIUtils.dip2Px(getContext(), 5.0f) * f2);
        LJI();
        setTextSize(f);
        this.p = i;
        LJII();
    }

    public void LIZ(Context context) {
        this.h = (int) UIUtils.dip2Px(context, 8.0f);
        this.g = (int) UIUtils.dip2Px(context, 3.0f);
        this.o = (int) UIUtils.dip2Px(context, 5.0f);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = UIUtils.dip2Px(context, 4.0f);
        Paint paint = new Paint();
        this.i = paint;
        paint.setColor(this.l);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setAntiAlias(true);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.i.setPathEffect(new CornerPathEffect(this.o));
        this.k = new Path();
        setLayerType(1, null);
        LJI();
        addTextChangedListener(new TextWatcher() { // from class: X.0T1m
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
                Pair pair;
                Object next;
                String strRelease;
                TextStickerEditText textStickerEditText = this.a;
                if (textStickerEditText.v) {
                    textStickerEditText.v = false;
                    return;
                }
                int i4 = i3 - i2;
                if (i4 < 0) {
                    List<InteractTextStructWrap> list = textStickerEditText.u;
                    String string = charSequence.toString();
                    if (list != null && string != null && i >= 0 && i < string.length()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                InteractTextStructWrap interactTextStructWrap = (InteractTextStructWrap) next;
                                if (i > interactTextStructWrap.getRange().getStart() && i < interactTextStructWrap.getRange().getEnd()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        InteractTextStructWrap interactTextStructWrap2 = (InteractTextStructWrap) next;
                        if (interactTextStructWrap2 != null && interactTextStructWrap2.getRange().isValid(string.length())) {
                            if (interactTextStructWrap2.getRange().getStart() == 0 && interactTextStructWrap2.getRange().getEnd() == string.length()) {
                                strRelease = "";
                            } else if (interactTextStructWrap2.getRange().getStart() == 0) {
                                strRelease = string.substring(interactTextStructWrap2.getRange().getEnd(), string.length());
                                Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                            } else if (interactTextStructWrap2.getRange().getEnd() == string.length()) {
                                strRelease = string.substring(0, interactTextStructWrap2.getRange().getStart());
                                Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                String strSubstring = string.substring(0, interactTextStructWrap2.getRange().getStart());
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                sb.append(strSubstring);
                                String strSubstring2 = string.substring(interactTextStructWrap2.getRange().getEnd(), string.length());
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                sb.append(strSubstring2);
                                strRelease = StringBuilderCache.release(sb);
                            }
                            if (list.remove(interactTextStructWrap2)) {
                                int end = interactTextStructWrap2.getRange().getEnd() - interactTextStructWrap2.getRange().getStart();
                                for (InteractTextStructWrap interactTextStructWrap3 : list) {
                                    if (interactTextStructWrap3.getRange().getStart() >= interactTextStructWrap2.getRange().getEnd()) {
                                        TextStickerTextUnderlineIndexRange range = interactTextStructWrap3.getRange();
                                        range.setStart(range.getStart() - end);
                                        TextStickerTextUnderlineIndexRange range2 = interactTextStructWrap3.getRange();
                                        range2.setEnd(range2.getEnd() - end);
                                    }
                                }
                            }
                            pair = new Pair(strRelease, Integer.valueOf(interactTextStructWrap2.getRange().getStart()));
                        } else {
                            pair = new Pair(null, 0);
                        }
                    } else {
                        pair = new Pair(null, 0);
                    }
                    if (pair.getFirst() != null) {
                        this.a.LJ(((Integer) pair.getSecond()).intValue(), (String) pair.getFirst());
                        return;
                    }
                    C744300T1l.LJIJI(i, i4, this.a.u);
                    return;
                }
                C744300T1l.LJIJI(i, i4, textStickerEditText.u);
            }
        });
    }

    public void setFontType(String str) {
        boolean zLIZIZ;
        C0T36.LJIIIIZZ().getClass();
        Pair pairLJFF = C0T36.LJFF(str);
        if (pairLJFF == null) {
            C0T36.LJIIIIZZ().getClass();
            pairLJFF = new Pair(Typeface.DEFAULT_BOLD, null);
            str = "default";
        }
        Typeface typeface = (Typeface) pairLJFF.getFirst();
        if (getTypeface() != typeface) {
            setTypeface(typeface);
            if (this.j.getTypeface() != typeface) {
                this.j.setTypeface(typeface);
            }
        }
        C1371380lgL c1371380lgL = (C1371380lgL) pairLJFF.getSecond();
        if (c1371380lgL == null) {
            this.b = (int) UIUtils.dip2Px(getContext(), 0.0f);
            this.c = (int) UIUtils.dip2Px(getContext(), 0.0f);
            zLIZIZ = false;
        } else {
            zLIZIZ = c1371380lgL.LIZIZ();
            this.b = (int) UIUtils.dip2Px(getContext(), c1371380lgL.LJII);
            this.c = (int) UIUtils.dip2Px(getContext(), c1371380lgL.LJIIIIZZ);
        }
        if (this.r != zLIZIZ) {
            this.r = zLIZIZ;
            LIZJ(this.f9678t, this.s);
        }
        LJI();
        LJII();
        this.y = str;
        if (c1371380lgL != null) {
            try {
                new File(c1371380lgL.LJIIJJI).setLastModified(System.currentTimeMillis());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.tex.v.tex24", "sefonty", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C0T28 c0t28 = this.z;
        if (c0t28 != null) {
            c0t28.LIZ(this.y);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int measuredWidth;
        boolean z;
        int iMin;
        int i;
        FillMode fillMode = this.f9677m;
        if (fillMode != FillMode.MODE_TEXT_COLOR && fillMode != FillMode.MODE_TEXT_STROKE_COLOR && !TextUtils.isEmpty(getText().toString()) && !this.r) {
            this.i.setColor(this.l);
            if (this.f9677m == FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                this.i.setPathEffect(null);
            } else {
                this.i.setPathEffect(new CornerPathEffect(this.o));
            }
            int lineCount = getLineCount();
            String[] strArr = new String[lineCount];
            int[] iArr = new int[lineCount];
            if (!TextUtils.isEmpty(getText())) {
                Layout layout = getLayout();
                String string = getText().toString();
                int i2 = 0;
                int i3 = 0;
                while (i3 < getLineCount()) {
                    int lineEnd = layout.getLineEnd(i3);
                    String strSubstring = string.substring(i2, lineEnd);
                    try {
                        if (strSubstring.endsWith("\n")) {
                            strArr[i3] = strSubstring.substring(0, strSubstring.length() - 1);
                        } else {
                            strArr[i3] = strSubstring;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.tex24", "gtestr2", "java/lang/Exception", ProfileManager.VERSION);
                        strArr[i3] = strSubstring;
                    }
                    if (getLineCount() == 1) {
                        getLineBounds(0, new Rect());
                        iArr[0] = (getMeasuredHeight() / 2) + (((int) ((r0.bottom - r0.top) - (layout.getSpacingAdd() * layout.getSpacingMultiplier()))) / 2);
                    } else {
                        iArr[i3] = layout.getLineBottom(i3);
                    }
                    i3++;
                    i2 = lineEnd;
                }
            }
            if (lineCount != 0) {
                RectF[] rectFArr = new RectF[lineCount];
                Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
                int iMax = Math.max((int) (fontMetrics.ascent - fontMetrics.top), 0);
                int iMax2 = Math.max((int) (fontMetrics.bottom - fontMetrics.descent), 0);
                int textSize = ((int) getTextSize()) / 4;
                if (this.n == 1) {
                    measuredWidth = getPaddingLeft();
                } else {
                    measuredWidth = 0;
                }
                if (this.n == 3) {
                    measuredWidth = getMeasuredWidth() - getPaddingRight();
                }
                if (this.n == 2) {
                    measuredWidth = getMeasuredWidth() / 2;
                }
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i4 < lineCount) {
                    int iMeasureText = (int) getPaint().measureText(strArr[i4]);
                    int i8 = iMeasureText / 2;
                    int i9 = this.h;
                    int i10 = (measuredWidth - i8) - i9;
                    int measuredWidth2 = i8 + measuredWidth + i9;
                    int i11 = this.n;
                    if (i11 == 1) {
                        i10 = measuredWidth - i9;
                        measuredWidth2 = measuredWidth + iMeasureText + i9;
                    } else if (i11 == 3) {
                        i10 = (measuredWidth - iMeasureText) - i9;
                        measuredWidth2 = measuredWidth + i9;
                    }
                    if (TextUtils.isEmpty(strArr[i4]) || strArr[i4].trim().length() == 0) {
                        measuredWidth2 = getMeasuredWidth() / 2;
                        int i12 = this.n;
                        if (i12 == 1) {
                            measuredWidth2 = measuredWidth - this.h;
                        } else if (i12 == 3) {
                            measuredWidth2 = this.h + measuredWidth;
                        }
                        i10 = measuredWidth2;
                    }
                    if (Math.abs(iMeasureText - i5) >= textSize || ((i = this.n) != 1 ? i != 3 ? i != 2 || i7 <= 0 : i7 <= 0 : i6 <= 0)) {
                        i6 = measuredWidth2;
                        i7 = i10;
                    }
                    if (i4 < lineCount - 1) {
                        if (this.f9677m == FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                            iMin = iArr[i4] - this.q;
                        } else {
                            iMin = iArr[i4];
                        }
                    } else {
                        iMin = ((iArr[i4] + this.e) + this.f) - iMax2;
                    }
                    if (i4 > 0) {
                        iMax = iArr[i4 - 1];
                    }
                    if (getLineCount() == 1) {
                        Rect rect = new Rect();
                        getLineBounds(0, rect);
                        int i13 = (rect.bottom - rect.top) / 2;
                        iMin = Math.min((getMeasuredHeight() / 2) + i13, getMeasuredHeight() - this.e);
                        iMax = Math.max((getMeasuredHeight() / 2) - i13, this.f);
                    }
                    rectFArr[i4] = new RectF(i7, iMax, i6, iMin);
                    i4++;
                    i5 = iMeasureText;
                }
                this.k.reset();
                Path path = this.k;
                if (this.f9677m == FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                    z = true;
                } else {
                    z = false;
                }
                C744300T1l.LIZ(path, rectFArr, z);
                canvas.drawPath(this.k, this.i);
            }
        }
        TextPaint paint = getPaint();
        if (this.f9677m == FillMode.MODE_TEXT_STROKE_COLOR) {
            Paint.Cap strokeCap = paint.getStrokeCap();
            paint.setStrokeCap(Paint.Cap.ROUND);
            Paint.Join strokeJoin = paint.getStrokeJoin();
            paint.setStrokeJoin(Paint.Join.ROUND);
            Paint.Style style = paint.getStyle();
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            float strokeWidth = paint.getStrokeWidth();
            paint.setStrokeWidth(C675000QSx.LIZ(getTextSize(), getContext()));
            super.onDraw(canvas);
            canvas.drawRect(0.0f, 0.0f, Math.max(getLayout().getWidth(), getWidth()) * 1.5f, Math.max(getLayout().getHeight(), getHeight()) * 1.5f, this.j);
            paint.setStrokeCap(strokeCap);
            paint.setStrokeJoin(strokeJoin);
            paint.setStyle(style);
            paint.setStrokeWidth(strokeWidth);
        }
        paint.baselineShift = this.d;
        super.onDraw(canvas);
    }

    public final void LIZLLL(int i, boolean z) {
        if (z) {
            this.l = LIZIZ(i);
            setTextColor(C734650Sl2.LIZLLL(i));
        } else {
            this.l = i;
            setTextColor(C734650Sl2.LIZLLL(i));
        }
    }

    public TextStickerEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = -1;
        FillMode fillMode = FillMode.MODE_TEXT_COLOR;
        this.f9677m = fillMode;
        this.n = 2;
        this.s = fillMode;
        this.f9678t = -1;
        this.q = (int) UIUtils.dip2Px(context, 6.0f);
        LIZ(context);
        TextPaint textPaint = new TextPaint();
        this.j = textPaint;
        textPaint.set(getPaint());
        this.j.setAntiAlias(true);
        this.j.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.j.setStyle(Paint.Style.FILL);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (getText() != null && i == i2) {
            if (C744300T1l.LJIILIIL(getText().length(), this.u)) {
                for (InteractTextStructWrap interactTextStructWrap : this.u) {
                    if (i > interactTextStructWrap.getRange().getStart() && i < interactTextStructWrap.getRange().getEnd()) {
                        setSelection(Math.min(interactTextStructWrap.getRange().getEnd(), getText().toString().length()));
                        return;
                    }
                }
            }
        }
    }

    public void LIZJ(int i, FillMode fillMode) {
        this.s = fillMode;
        this.f9678t = i;
        if (this.r) {
            setMaskBlurColor(i);
            setMode(FillMode.MODE_TEXT_COLOR);
            return;
        }
        setShadowLayer(0.0f, 0.0f, 0.0f, i);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerEditText setBgColor: font=");
        sb.append(C0T36.LJIIIIZZ().LIZLLL(getScene()));
        sb.append(",mode=");
        sb.append(fillMode);
        sb.append(",color=");
        sb.append(i);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        FillMode fillMode2 = FillMode.MODE_TEXT_COLOR;
        if (fillMode == fillMode2) {
            setMode(fillMode2);
            this.l = i;
            setBackground(null);
            setTextColor(i);
            return;
        }
        FillMode fillMode3 = FillMode.MODE_TEXT_STROKE_COLOR;
        if (fillMode == fillMode3) {
            setMode(fillMode3);
            this.l = i;
            this.j.setColor(C734370Ska.LIZ(i));
            setBackground(null);
            setTextColor(i);
            setShadowLayer(12.0f, 0.0f, 0.0f, 0);
            if (Build.VERSION.SDK_INT < 28) {
                return;
            }
            setFallbackLineSpacing(false);
            return;
        }
        FillMode fillMode4 = FillMode.MODE_TEXT_BG_COLOR;
        if (fillMode == fillMode4) {
            setMode(fillMode4);
            LIZLLL(i, false);
            return;
        }
        FillMode fillMode5 = FillMode.MODE_TEXT_ALPHA_BG_COLOR;
        if (fillMode == fillMode5) {
            setMode(fillMode5);
            LIZLLL(i, true);
            return;
        }
        FillMode fillMode6 = FillMode.MODE_TEXT_RECTANGLE_BG_COLOR;
        if (fillMode != fillMode6) {
            return;
        }
        setMode(fillMode6);
        LIZLLL(i, false);
    }

    public final void LJ(int i, String str) throws Resources.NotFoundException {
        if (str == null) {
            return;
        }
        this.v = true;
        if (!C744300T1l.LJIILIIL(str.length(), this.u)) {
            setText(str);
            setSelection(Math.min(i, getText().toString().length()));
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        final Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f083155);
        this.w = getTextSize() * 0.7f;
        float f = this.w;
        drawable.setBounds(new Rect(0, 0, (int) f, (int) f));
        for (InteractTextStructWrap interactTextStructWrap : this.u) {
            if (interactTextStructWrap.isValid(str.length())) {
                final float f2 = this.x;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2187508as(f2, drawable) { // from class: X.08at
                    public final float c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable);
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        this.c = f2;
                    }

                    @Override // X.C2187508as, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        return (int) (super.getSize(paint, charSequence, i2, i3, fontMetricsInt) + this.c);
                    }
                }, interactTextStructWrap.getRange().getStart() + 1, interactTextStructWrap.getRange().getStart() + 2, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new UnderlineSpan(), interactTextStructWrap.getRange().getStart() + 2, interactTextStructWrap.getRange().getEnd() - 1, 33);
            }
        }
        setText(spannableString);
        setSelection(Math.min(i, getText().toString().length()));
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        float lineSpacingExtra = getLineSpacingExtra();
        float lineSpacingMultiplier = getLineSpacingMultiplier();
        setLineSpacing(0.0f, 1.0f);
        setLineSpacing(lineSpacingExtra, lineSpacingMultiplier);
        if (getLineCount() > 20) {
            LJ(getText().length(), getText().toString().substring(0, r2.length() - 1));
        }
    }
}
