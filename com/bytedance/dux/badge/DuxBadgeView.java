package com.bytedance.dux.badge;

import X.C0XNL;
import X.C840100Wqj;
import X.C847820X7p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes14.dex */
public final class DuxBadgeView extends DuxTextView {
    public static final DuxComponent G = DuxComponent.BADGE;
    public int A;
    public int B;
    public boolean C;
    public C840100Wqj D;
    public boolean E;
    public int F;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f7494m;
    public boolean n;
    public int o;
    public float p;
    public int q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7495t;
    public float u;
    public float v;
    public int w;
    public final Rect x;
    public boolean y;
    public int z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBadgeView(Context context) {
        this(context, null, 30);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getBadgeStyle() {
        return this.F;
    }

    public final float getCountTextSize() {
        return this.u;
    }

    public final int getDotSize() {
        return this.s;
    }

    public final int getMode() {
        return this.k;
    }

    public final void hide() {
        setVisibility(8);
    }

    public final void LJIL() {
        int i;
        int i2 = this.k;
        if (i2 != 2 && i2 != 3) {
            i = 0;
        } else {
            i = this.z;
        }
        super.setPadding(i, 0, i, 0);
    }

    public final float getDotSizePx() {
        float fCoerceAtMost;
        DisplayMetrics displayMetrics;
        if (this.C) {
            return this.A;
        }
        int i = this.s;
        if (this.r && this.D != null) {
            fCoerceAtMost = i;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            if (this.y) {
                if (this.i) {
                    fCoerceAtMost = i * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f);
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else if (!this.i) {
                    return TypedValue.applyDimension(2, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
            }
            return TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return TypedValue.applyDimension(1, fCoerceAtMost, displayMetrics);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r5 = this;
            r0 = 0
            r2 = 1
            r5.setTextSize(r2, r0)
            int r1 = r5.k
            r4 = 1066611507(0x3f933333, float:1.15)
            r3 = 2
            if (r1 == r3) goto L85
            r0 = 3
            if (r1 == r0) goto L85
            boolean r0 = r5.C
            if (r0 == 0) goto L28
            int r2 = r5.A
        L16:
            r1 = r2
        L17:
            r5.setMeasuredDimension(r2, r1)
            int r1 = r5.getMeasuredHeight()
            int r0 = r5.l
            if (r0 == r1) goto L27
            r5.l = r1
            r5.LJJII()
        L27:
            return
        L28:
            int r1 = r5.s
            boolean r0 = r5.r
            if (r0 == 0) goto L44
            X.0Wqj r0 = r5.D
            if (r0 == 0) goto L44
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L3b:
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
        L3f:
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L16
        L44:
            boolean r0 = r5.y
            if (r0 == 0) goto L77
            boolean r0 = r5.i
            if (r0 == 0) goto L65
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r4)
            float r1 = r1 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto L3b
        L65:
            boolean r0 = r5.i
            if (r0 != 0) goto L77
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            goto L3f
        L77:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            goto L3f
        L85:
            boolean r0 = r5.C
            if (r0 == 0) goto L94
            int r2 = r5.B
        L8b:
            int r0 = r5.getMeasuredWidth()
            if (r0 < r2) goto L16
            r1 = r2
            r2 = r0
            goto L17
        L94:
            int r1 = r5.f7495t
            boolean r0 = r5.r
            if (r0 == 0) goto Lb0
            X.0Wqj r0 = r5.D
            if (r0 == 0) goto Lb0
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        La7:
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
        Lab:
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L8b
        Lb0:
            boolean r0 = r5.y
            if (r0 == 0) goto Le3
            boolean r0 = r5.i
            if (r0 == 0) goto Ld1
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r4)
            float r1 = r1 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto La7
        Ld1:
            boolean r0 = r5.i
            if (r0 != 0) goto Le3
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            goto Lab
        Le3:
            float r1 = (float) r1
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            goto Lab
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.badge.DuxBadgeView.LJIJJLI():void");
    }

    public final void LJJII() {
        int i = this.F;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    float f = this.l / 2;
                    Drawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
                    DrawableCompat.wrap(shapeDrawable);
                    DrawableCompat.setTint(shapeDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06013f));
                    setBackground(shapeDrawable);
                    return;
                }
                return;
            }
            float f2 = this.l / 2;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float[] fArr = new float[8];
            int i2 = 0;
            do {
                fArr[i2] = f2;
                i2++;
            } while (i2 < 8);
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DrawableCompat.setTint(shapeDrawable2, C847820X7p.LIZJ(R.color.TextPrimary, context));
            float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(f2 - fRoundToInt, 0.0f);
            float[] fArr2 = new float[8];
            int i3 = 0;
            do {
                fArr2[i3] = fCoerceAtLeast;
                i3++;
            } while (i3 < 8);
            ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(fArr2, null, null));
            DrawableCompat.setTint(shapeDrawable3, this.j);
            LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawable2, shapeDrawable3});
            int i4 = (int) fRoundToInt;
            layerDrawable.setLayerInset(1, i4, i4, i4, i4);
            setBackground(layerDrawable);
            return;
        }
        float f3 = this.l / 2;
        Drawable shapeDrawable4 = new ShapeDrawable(new RoundRectShape(new float[]{f3, f3, f3, f3, f3, f3, f3, f3}, null, null));
        DrawableCompat.wrap(shapeDrawable4);
        DrawableCompat.setTint(shapeDrawable4, this.j);
        setBackground(shapeDrawable4);
    }

    public final void setMaxNumberInCount(int i) {
        this.w = i;
    }

    public final void setBadgeColor(int i) {
        this.j = i;
        LJJII();
    }

    public final void setCount(int i) {
        setText(String.valueOf(i));
    }

    public final void setUseDefaultDraw(boolean z) {
        this.n = z;
        invalidate();
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.y = DuxLargeFontHelper.LIZ(G, bool);
    }

    public final void LJJIFFI(int i) {
        setMode(2);
        setCount(i);
        setVisibility(0);
    }

    public final void setBadgeBackground(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setBackground(drawable);
    }

    @Deprecated(message = "尽量遵循dux规范，使用默认值", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public final void setDotSize(int i) {
        this.s = i;
        this.C = false;
        this.r = false;
        LJIJJLI();
    }

    @Deprecated(message = "仅固定场景使用，其他业务慎用", replaceWith = @ReplaceWith(expression = "setDotSize", imports = {}))
    public final void setDotSizePx(int i) {
        this.C = true;
        this.r = false;
        if (this.A != i) {
            this.A = i;
            LJIJJLI();
        }
    }

    public final void setHorizontalPadding(int i) {
        if (this.z != i) {
            this.z = i;
            LJIL();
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
                CatcherTrace.reportThrowable(e, "c.b.du.bad2.dux17", "com_bytedance_dux_badge_DuxBadgeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBadgeStyle(int i) {
        if (this.F != i) {
            this.F = i;
            LJJII();
            int i2 = this.F;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156));
                    return;
                }
                return;
            }
            setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        }
    }

    public final void setMode(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        if (i != 2 && i != 3) {
            this.f7494m = getText();
            setText("");
        } else if (TextUtils.isEmpty(getText()) && !TextUtils.isEmpty(this.f7494m)) {
            CharSequence charSequence = this.f7494m;
            Intrinsics.checkNotNull(charSequence);
            setText(charSequence);
        }
        LJIL();
        LJIJJLI();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.n) {
            super.onDraw(canvas);
            return;
        }
        getPaint().setTextAlign(Paint.Align.LEFT);
        getPaint().setColor(getCurrentTextColor());
        canvas.getClipBounds(this.x);
        int iHeight = this.x.height();
        int iWidth = this.x.width();
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), this.x);
        float fWidth = this.x.width() / 2.0f;
        String string = getText().toString();
        if (this.k == 2 && Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            fWidth = (this.x.width() / 2.0f) + (this.x.width() / 4.0f);
        }
        float f = (iWidth / 2.0f) - fWidth;
        Rect rect = this.x;
        canvas.drawText(string, f - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - this.x.bottom, getPaint());
    }

    @Deprecated(message = "尽量遵循dux规范，使用默认值", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public final void LJJ(float f, int i) {
        this.C = false;
        this.r = false;
        this.f7495t = i;
        this.u = f;
        this.v = f;
        LJIJJLI();
    }

    @Deprecated(message = "仅固定场景使用，其他业务慎用", replaceWith = @ReplaceWith(expression = "setSize", imports = {}))
    public final void LJJI(float f, int i) {
        this.C = true;
        this.r = false;
        if (this.B == i && f == this.u && f == this.v) {
            return;
        }
        this.B = i;
        this.u = f;
        this.v = f;
        setTextSize(1, 0.0f);
        LJIJJLI();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        CharSequence text;
        if (this.E && this.k != 1 && getVisibility() == 0 && (text = getText()) != null && text.length() != 0) {
            super.onMeasure(0, 1073741824);
        } else {
            super.onMeasure(i, i2);
        }
        LJIJJLI();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r5.k != 3) goto L17;
     */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setText(java.lang.CharSequence r6, android.widget.TextView.BufferType r7) throws java.lang.NumberFormatException {
        /*
            r5 = this;
            java.lang.String r0 = "inText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r5.k
            r0 = 2
            java.lang.String r3 = ""
            if (r1 != r0) goto L61
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L61
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L3d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L3d
            int r1 = r2.intValue()     // Catch: java.lang.Exception -> L3d
            int r0 = r5.w     // Catch: java.lang.Exception -> L3d
            if (r1 <= r0) goto L36
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3d
            r1.<init>()     // Catch: java.lang.Exception -> L3d
            int r0 = r5.w     // Catch: java.lang.Exception -> L3d
            r1.append(r0)     // Catch: java.lang.Exception -> L3d
            r0 = 43
            r1.append(r0)     // Catch: java.lang.Exception -> L3d
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L3d
            goto L69
        L36:
            int r0 = r2.intValue()     // Catch: java.lang.Exception -> L3d
            if (r0 >= 0) goto L69
            goto L68
        L3d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.du.bad2.dux17"
            java.lang.String r0 = "sete"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Excepted a int but get "
            r1.<init>(r0)
            java.lang.CharSequence r0 = r5.getText()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            throw r2
        L61:
            r5.f7494m = r6
            int r1 = r5.k
            r0 = 3
            if (r1 == r0) goto L69
        L68:
            r6 = r3
        L69:
            super.setText(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.badge.DuxBadgeView.setText(java.lang.CharSequence, android.widget.TextView$BufferType):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextSize(int r5, float r6) {
        /*
            r4 = this;
            int r2 = r4.k
            r1 = 2
            if (r2 == r1) goto L68
            r0 = 3
            if (r2 == r0) goto L65
            float r2 = r4.u
        La:
            boolean r0 = r4.r
            r3 = 1
            if (r0 == 0) goto L24
            X.0Wqj r0 = r4.D
            if (r0 == 0) goto L24
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L1b:
            float r1 = android.util.TypedValue.applyDimension(r3, r2, r0)
        L1f:
            r0 = 0
            super.setTextSize(r0, r1)
            return
        L24:
            boolean r0 = r4.y
            if (r0 == 0) goto L58
            boolean r0 = r4.i
            if (r0 == 0) goto L47
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r1 = r0.fontScale
            r0 = 1066611507(0x3f933333, float:1.15)
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
            float r2 = r2 * r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            goto L1b
        L47:
            boolean r0 = r4.i
            if (r0 != 0) goto L58
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r1 = android.util.TypedValue.applyDimension(r1, r2, r0)
            goto L1f
        L58:
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r1 = android.util.TypedValue.applyDimension(r3, r2, r0)
            goto L1f
        L65:
            float r2 = r4.v
            goto La
        L68:
            float r2 = r4.u
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.badge.DuxBadgeView.setTextSize(int, float):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxBadgeView(Context context, AttributeSet attributeSet, int i) {
        float fFloatValue;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.i = false;
        this.k = -1;
        this.n = true;
        this.o = 7;
        this.p = 11.0f;
        this.q = 16;
        this.s = 7;
        this.f7495t = 16;
        this.u = 11.0f;
        this.v = 11.0f;
        this.w = 99;
        this.x = new Rect();
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.y = DuxLargeFontHelper.LIZ(G, null);
        this.z = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.A = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.B = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f040182, R.attr.__res_0x7f040183, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040ed8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.j = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156));
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
        }
        this.i = typedArrayObtainStyledAttributes.getBoolean(3, this.i);
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.n = typedArrayObtainStyledAttributes.getBoolean(4, true);
        } else if (this.y) {
            this.n = false;
        }
        C840100Wqj c840100WqjLIZ = C840100Wqj.LJFF.LIZ(this.i);
        if (c840100WqjLIZ != null) {
            this.D = c840100WqjLIZ;
            Intrinsics.checkNotNull(c840100WqjLIZ);
            Integer numLIZIZ = c840100WqjLIZ.LIZIZ();
            this.o = numLIZIZ != null ? numLIZIZ.intValue() : 7;
            Integer numLIZLLL = c840100WqjLIZ.LIZLLL();
            this.q = numLIZLLL != null ? numLIZLLL.intValue() : 16;
            Float fLJ = c840100WqjLIZ.LJ();
            if (fLJ != null) {
                fFloatValue = fLJ.floatValue();
            } else {
                fFloatValue = 11.0f;
            }
            this.p = fFloatValue;
            Float fLIZJ = c840100WqjLIZ.LIZJ();
            float fFloatValue2 = fLIZJ != null ? fLIZJ.floatValue() : 11.0f;
            this.s = this.o;
            this.u = fFloatValue2;
            this.v = this.p;
            this.f7495t = this.q;
            this.r = true;
        }
        setMode(typedArrayObtainStyledAttributes.getInt(2, 1));
        typedArrayObtainStyledAttributes.recycle();
        setTextSize(1, 0.0f);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        setGravity(17);
        setClickable(false);
        setIncludeFontPadding(false);
        setLines(1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        LJIL();
    }
}
