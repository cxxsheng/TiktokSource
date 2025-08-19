package com.ss.android.ugc.aweme.im.picker.rips.list.index;

import X.C2192008bb;
import X.InterfaceC2191808bZ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class IndexView extends View {
    public int a;
    public int b;
    public InterfaceC2191808bZ c;
    public final List<C2192008bb> d;
    public int e;
    public int f;
    public int g;
    public int h;
    public TextView i;
    public final Paint j;
    public final Paint k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f10646m;

    private final int getSuggestedMinWidth() {
        Iterator it = ((ArrayList) this.d).iterator();
        String str = "";
        while (it.hasNext()) {
            C2192008bb c2192008bb = (C2192008bb) it.next();
            if (str.length() < c2192008bb.LIZIZ.length()) {
                str = c2192008bb.LIZIZ;
            }
        }
        return (int) (this.k.measureText(str) + 0.5d);
    }

    public final void setIndexLetterTv(TextView textView) {
        this.i = textView;
    }

    public final void setOnIndexTouchListener(InterfaceC2191808bZ interfaceC2191808bZ) {
        this.c = interfaceC2191808bZ;
    }

    public final void setCurrentIndex(int i) {
        this.a = i;
        invalidate();
    }

    public final void setIndexList(List<C2192008bb> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(list);
        requestLayout();
    }

    public final void setCurrentIndex(String str) {
        int size = this.d.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (TextUtils.equals(str, ((C2192008bb) ((ArrayList) this.d).get(i)).LIZIZ)) {
                this.a = i;
                break;
            }
            i++;
        }
        invalidate();
    }

    public final void setRecycleViewPos(int i) {
        int size = this.d.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((C2192008bb) ((ArrayList) this.d).get(i3)).LIZJ;
            if (i < i2) {
                if (this.a != i3) {
                    this.a = i3;
                    invalidate();
                    return;
                }
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (((ArrayList) this.d).isEmpty()) {
            return;
        }
        this.g = this.e;
        int size = ((ArrayList) this.d).size();
        int i = 0;
        while (i < size) {
            C2192008bb c2192008bb = (C2192008bb) ((ArrayList) this.d).get(i);
            c2192008bb.getClass();
            this.h = (this.f - 0) / ((ArrayList) this.d).size();
            Paint paint = this.k;
            String str = c2192008bb.LIZIZ;
            paint.getTextBounds(str, 0, str.length(), this.f10646m);
            float f = this.g / 2.0f;
            int i2 = i + 1;
            float fHeight = (0 + (this.h * i2)) - (this.f10646m.height() / 2.0f);
            if (this.a == i) {
                canvas.drawText(c2192008bb.LIZIZ, f, fHeight, this.k);
            } else {
                canvas.drawText(c2192008bb.LIZIZ, f, fHeight, this.j);
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.list.index.IndexView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.b = -1;
        this.d = new ArrayList();
        Paint paint = new Paint(1);
        this.k = paint;
        paint.setTextSize(UIUtils.dip2Px(context, 11.0f));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        Paint paint2 = new Paint(1);
        this.j = paint2;
        paint2.setTextSize(UIUtils.dip2Px(context, 11.0f));
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060187));
        float fDip2Px = UIUtils.dip2Px(context, 2.0f);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        this.l = (int) (UIUtils.dip2Px(context, 16.0f) + fDip2Px);
        new Rect(0, 0, iDip2Px, iDip2Px);
        this.f10646m = new Rect();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int suggestedMinWidth = getSuggestedMinWidth();
            if (mode == Integer.MIN_VALUE) {
                size = (int) Math.min(suggestedMinWidth, size);
            } else {
                size = suggestedMinWidth;
            }
        }
        this.e = size;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            Paint paint = this.k;
            Intrinsics.checkNotNull(paint);
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            int size3 = (int) (((ArrayList) this.d).size() * (fontMetrics.bottom - fontMetrics.top) * 1.2f);
            if (mode2 == Integer.MIN_VALUE) {
                size2 = (int) Math.min(size3, size2);
            } else {
                size2 = size3;
            }
        }
        this.f = size2;
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
