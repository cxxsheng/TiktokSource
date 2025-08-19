package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C0XNL;
import X.C324190CgY;
import X.C324230Cgc;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class InlineLongTitleComponentView extends AppCompatTextView {
    public static final RenamedLruCache<String, C324230Cgc> d;
    public static final RenamedLruCache<String, C324230Cgc> e;
    public boolean a;
    public boolean b;
    public float c;

    public final float getLineSpace() {
        return this.c;
    }

    public final boolean getResizeBitmap() {
        return this.a;
    }

    public final boolean getResizeToLineHeight() {
        return this.b;
    }

    static {
        new Object() { // from class: X.0CQz
        };
        d = new RenamedLruCache<>(10);
        e = new RenamedLruCache<>(5);
    }

    public final void setLineSpace(float f) {
        this.c = f;
    }

    public final void setResizeBitmap(boolean z) {
        this.a = z;
    }

    public final void setResizeToLineHeight(boolean z) {
        this.b = z;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.vo.bas45.InlineLongTitleComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_baseinfo_InlineLongTitleComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f6  */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.InlineLongTitleComponentView$buildPicturesTextSpanByECUrlImage$6] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(com.bytedance.android.shopping.anchorv4.dto.components.LongTitleComponent r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.InlineLongTitleComponentView.LJIJJ(com.bytedance.android.shopping.anchorv4.dto.components.LongTitleComponent):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineLongTitleComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.c = C357840Dtj.LIZIZ(4);
        setIncludeFontPadding(false);
        setFirstBaselineToTopHeight(0);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LJIJJLI(List list, boolean z) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (z) {
                obj = d.get(obj2);
            } else {
                obj = e.get(obj2);
            }
            if (obj != null) {
                arrayList.add(obj);
            } else {
                return new ArrayList();
            }
        }
        return arrayList;
    }

    public final void LJIL(List<C324230Cgc> list, int i, List<C324230Cgc> list2, int i2, TextElement textElement, TextView textView) {
        float f;
        final int i3;
        final DefaultConstructorMarker defaultConstructorMarker;
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        Object obj;
        int iLIZIZ;
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2;
        Object obj2;
        int iLIZIZ2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator<T> it = list.iterator();
        final int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 1.0f;
            i3 = 2;
            defaultConstructorMarker = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C324230Cgc c324230Cgc = (C324230Cgc) next;
            if (this.a && c324230Cgc.LIZ != null) {
                Integer numValueOf = Integer.valueOf(getLineHeight());
                if (numValueOf.intValue() > 0 && this.b) {
                    iLIZIZ2 = numValueOf.intValue();
                } else {
                    iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc.LIZJ));
                }
                int height = (int) (((iLIZIZ2 * 1.0f) / c324230Cgc.LIZ.getHeight()) * c324230Cgc.LIZ.getWidth());
                if (iLIZIZ2 >= 0 && height >= 0) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(c324230Cgc.LIZ, height, iLIZIZ2, true);
                    Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = c324230Cgc.LIZ;
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = c324230Cgc.LIZ;
            }
            SpannableString spannableString = new SpannableString(" ");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 != null) {
                final Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                obj2 = new ImageSpan(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2) { // from class: X.08b5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, "bitmap");
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Rect bounds = getDrawable().getBounds();
                        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                        if (fontMetricsInt != null) {
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            int i9 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                            int i10 = (bounds.bottom - bounds.top) / 2;
                            int i11 = i9 / 4;
                            int i12 = i10 - i11;
                            int i13 = -(i10 + i11);
                            fontMetricsInt.ascent = i13;
                            fontMetricsInt.top = i13;
                            fontMetricsInt.bottom = i12;
                            fontMetricsInt.descent = i12;
                        }
                        return bounds.right;
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f2, int i9, int i10, int i11, Paint paint) {
                        int i12;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Drawable drawable = getDrawable();
                        canvas.save();
                        int i13 = i11 - drawable.getBounds().bottom;
                        if (((ImageSpan) this).mVerticalAlignment == 1) {
                            i12 = i13 - paint.getFontMetricsInt().descent;
                        } else {
                            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                            i12 = ((((fontMetricsInt.descent + i10) + i10) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
                        }
                        canvas.translate(f2, i12);
                        drawable.draw(canvas);
                        canvas.restore();
                    }
                };
            } else {
                final int iLIZIZ3 = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc.LIZIZ));
                final int iLIZIZ4 = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc.LIZJ));
                obj2 = new ReplacementSpan(iLIZIZ3, iLIZIZ4) { // from class: X.04BR
                    public final int a;
                    public final int b;
                    public final Paint c;

                    {
                        this.a = iLIZIZ3;
                        this.b = iLIZIZ4;
                        Paint paint = new Paint();
                        paint.setColor(0);
                        paint.setStyle(Paint.Style.FILL);
                        this.c = paint;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Rect rect = new Rect(0, 0, this.a, this.b);
                        if (fontMetricsInt != null) {
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            int i9 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                            int i10 = (rect.bottom - rect.top) / 2;
                            int i11 = i9 / 4;
                            int i12 = i10 - i11;
                            int i13 = -(i10 + i11);
                            fontMetricsInt.ascent = i13;
                            fontMetricsInt.top = i13;
                            fontMetricsInt.bottom = i12;
                            fontMetricsInt.descent = i12;
                        }
                        return rect.right;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f2, int i9, int i10, int i11, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        canvas.drawRect(f2, i9, f2 + this.a, i11, this.c);
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, obj2, 0, 1, 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            if (i > 0) {
                SpannableString spannableString2 = new SpannableString(" ");
                final int iLIZIZ5 = C357840Dtj.LIZIZ(Integer.valueOf(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ReplacementSpan(iLIZIZ5, i4, i3, defaultConstructorMarker) { // from class: com.bytedance.commerce.base.richtext.PriceFormatter$SpaceSpan
                    public final Paint a;
                    public final int b;

                    {
                        i = (i3 & 2) != 0 ? 0 : i4;
                        this.b = iLIZIZ5;
                        Paint paint = new Paint();
                        this.a = paint;
                        paint.setColor(i);
                        paint.setStyle(Paint.Style.FILL);
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
                        return this.b;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i7, int i8, float f2, int i9, int i10, int i11, Paint paint) {
                        canvas.drawRect(f2, i9, f2 + this.b, i11, this.a);
                    }
                }, 0, 1, 17);
                spannableStringBuilder.append((CharSequence) spannableString2);
            }
            i5 = i6;
        }
        if (textElement != null) {
            spannableStringBuilder.append((CharSequence) C324190CgY.LIZ(textElement));
        }
        int i7 = 0;
        for (Object obj3 : list2) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C324230Cgc c324230Cgc2 = (C324230Cgc) obj3;
            if (this.a && c324230Cgc2.LIZ != null) {
                Integer numValueOf2 = Integer.valueOf(getLineHeight());
                if (numValueOf2.intValue() > 0 && this.b) {
                    iLIZIZ = numValueOf2.intValue();
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc2.LIZJ));
                }
                int height2 = (int) (((iLIZIZ * f) / c324230Cgc2.LIZ.getHeight()) * c324230Cgc2.LIZ.getWidth());
                if (iLIZIZ >= 0 && height2 >= 0) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(c324230Cgc2.LIZ, height2, iLIZIZ, true);
                    Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = c324230Cgc2.LIZ;
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = c324230Cgc2.LIZ;
            }
            if (i2 > 0) {
                SpannableString spannableString3 = new SpannableString(" ");
                final int iLIZIZ6 = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, new ReplacementSpan(iLIZIZ6, i4, i3, defaultConstructorMarker) { // from class: com.bytedance.commerce.base.richtext.PriceFormatter$SpaceSpan
                    public final Paint a;
                    public final int b;

                    {
                        i = (i3 & 2) != 0 ? 0 : i4;
                        this.b = iLIZIZ6;
                        Paint paint = new Paint();
                        this.a = paint;
                        paint.setColor(i);
                        paint.setStyle(Paint.Style.FILL);
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i72, int i82, Paint.FontMetricsInt fontMetricsInt) {
                        return this.b;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i72, int i82, float f2, int i9, int i10, int i11, Paint paint) {
                        canvas.drawRect(f2, i9, f2 + this.b, i11, this.a);
                    }
                }, 0, 1, 17);
                spannableStringBuilder.append((CharSequence) spannableString3);
            }
            SpannableString spannableString4 = new SpannableString(" ");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap != null) {
                final Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                obj = new ImageSpan(context2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap) { // from class: X.08b5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "bitmap");
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i72, int i82, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Rect bounds = getDrawable().getBounds();
                        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                        if (fontMetricsInt != null) {
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            int i9 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                            int i10 = (bounds.bottom - bounds.top) / 2;
                            int i11 = i9 / 4;
                            int i12 = i10 - i11;
                            int i13 = -(i10 + i11);
                            fontMetricsInt.ascent = i13;
                            fontMetricsInt.top = i13;
                            fontMetricsInt.bottom = i12;
                            fontMetricsInt.descent = i12;
                        }
                        return bounds.right;
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i72, int i82, float f2, int i9, int i10, int i11, Paint paint) {
                        int i12;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Drawable drawable = getDrawable();
                        canvas.save();
                        int i13 = i11 - drawable.getBounds().bottom;
                        if (((ImageSpan) this).mVerticalAlignment == 1) {
                            i12 = i13 - paint.getFontMetricsInt().descent;
                        } else {
                            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                            i12 = ((((fontMetricsInt.descent + i10) + i10) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
                        }
                        canvas.translate(f2, i12);
                        drawable.draw(canvas);
                        canvas.restore();
                    }
                };
            } else {
                final int iLIZIZ7 = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc2.LIZIZ));
                final int iLIZIZ8 = C357840Dtj.LIZIZ(Integer.valueOf(c324230Cgc2.LIZJ));
                obj = new ReplacementSpan(iLIZIZ7, iLIZIZ8) { // from class: X.04BR
                    public final int a;
                    public final int b;
                    public final Paint c;

                    {
                        this.a = iLIZIZ7;
                        this.b = iLIZIZ8;
                        Paint paint = new Paint();
                        paint.setColor(0);
                        paint.setStyle(Paint.Style.FILL);
                        this.c = paint;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i72, int i82, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Rect rect = new Rect(0, 0, this.a, this.b);
                        if (fontMetricsInt != null) {
                            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                            int i9 = fontMetricsInt2.bottom - fontMetricsInt2.top;
                            int i10 = (rect.bottom - rect.top) / 2;
                            int i11 = i9 / 4;
                            int i12 = i10 - i11;
                            int i13 = -(i10 + i11);
                            fontMetricsInt.ascent = i13;
                            fontMetricsInt.top = i13;
                            fontMetricsInt.bottom = i12;
                            fontMetricsInt.descent = i12;
                        }
                        return rect.right;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i72, int i82, float f2, int i9, int i10, int i11, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        canvas.drawRect(f2, i9, f2 + this.a, i11, this.c);
                    }
                };
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString4, obj, 0, 1, 17);
            spannableStringBuilder.append((CharSequence) spannableString4);
            i7 = i8;
            f = 1.0f;
        }
        textView.setText(spannableStringBuilder);
    }
}
