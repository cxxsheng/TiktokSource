package com.ss.android.ugc.aweme.following.group.view;

import X.C1111104Gc;
import X.InterfaceC10914048n;
import android.content.Context;
import android.content.res.Resources;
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

/* loaded from: classes12.dex */
public class IndexView extends View {
    public int a;
    public InterfaceC10914048n b;
    public final List<String> c;
    public final List<Integer> d;
    public Resources e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public TextView k;
    public Paint l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f10217m;
    public int n;
    public int o;
    public float p;
    public Rect q;

    private int getSuggestedMinWidth() {
        Iterator it = ((ArrayList) this.c).iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str.length() < str2.length()) {
                str = str2;
            }
        }
        return (int) (this.f10217m.measureText(str) + 0.5d);
    }

    public void setIndexLetterTv(TextView textView) {
        this.k = textView;
    }

    public void setOnLetterTouchListener(InterfaceC10914048n interfaceC10914048n) {
        this.b = interfaceC10914048n;
    }

    public void setCurrentIndex(int i) {
        this.a = i;
        invalidate();
    }

    public void setIndexLetters(List<String> list) {
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
        requestLayout();
    }

    public void setCurrentIndex(String str) {
        int i = 0;
        while (true) {
            if (i >= ((ArrayList) this.c).size()) {
                break;
            }
            if (TextUtils.equals(str, (CharSequence) ((ArrayList) this.c).get(i))) {
                this.a = i;
                break;
            }
            i++;
        }
        invalidate();
    }

    public void setRecycleViewPos(int i) {
        int iIntValue = 0;
        for (int i2 = 0; i2 < ((ArrayList) this.d).size(); i2++) {
            iIntValue += ((Integer) ((ArrayList) this.d).get(i2)).intValue();
            if (i < iIntValue) {
                if (this.a != i2) {
                    this.a = i2;
                    invalidate();
                    return;
                }
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List<String> list = this.c;
        if (list != null && ((ArrayList) list).size() != 0) {
            this.i = this.g;
            int i = 0;
            while (i < ((ArrayList) this.c).size()) {
                this.j = (this.h - 0) / ((ArrayList) this.c).size();
                this.f10217m.getTextBounds((String) ((ArrayList) this.c).get(i), 0, ((String) ((ArrayList) this.c).get(i)).length(), this.q);
                float f = this.i / 2.0f;
                int i2 = i + 1;
                float fHeight = (0 + (this.j * i2)) - (this.q.height() / 2.0f);
                if (this.a == i) {
                    canvas.drawText((String) ((ArrayList) this.c).get(i), f, fHeight, this.f10217m);
                } else {
                    canvas.drawText((String) ((ArrayList) this.c).get(i), f, fHeight, this.l);
                }
                i = i2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.group.view.IndexView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(List<String> list, List<Integer> list2) {
        ((ArrayList) this.c).clear();
        ((ArrayList) this.d).clear();
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i)) && i != 0) {
                List<Integer> list3 = this.d;
                ArrayList arrayList = (ArrayList) list3;
                arrayList.set(((ArrayList) list3).size() - 1, Integer.valueOf(((Integer) ((ArrayList) this.d).get(((ArrayList) r2).size() - 1)).intValue() + list2.get(i).intValue()));
            } else {
                ((ArrayList) this.c).add(list.get(i));
                ((ArrayList) this.d).add(list2.get(i));
                str = list.get(i);
            }
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int suggestedMinWidth = getSuggestedMinWidth();
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(suggestedMinWidth, size);
            } else {
                size = suggestedMinWidth;
            }
        }
        this.g = size;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            Paint.FontMetrics fontMetrics = this.f10217m.getFontMetrics();
            int size3 = (int) (((ArrayList) this.c).size() * (fontMetrics.bottom - fontMetrics.top) * 1.2f);
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(size3, size2);
            } else {
                size2 = size3;
            }
        }
        this.h = size2;
        setMeasuredDimension(size, size2);
    }

    public IndexView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = -1;
        this.e = context.getResources();
        Paint paint = new Paint(1);
        this.f10217m = paint;
        paint.setTextSize(C1111104Gc.LIZIZ(11));
        this.f10217m.setTextAlign(Paint.Align.CENTER);
        this.f10217m.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e, R.color.TextPrimary));
        Paint paint2 = new Paint(1);
        this.l = paint2;
        paint2.setTextSize(C1111104Gc.LIZIZ(11));
        this.l.setTextAlign(Paint.Align.CENTER);
        this.l.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e, R.color.__res_0x7f060187));
        this.p = UIUtils.dip2Px(context, 2.0f);
        this.n = (int) UIUtils.dip2Px(context, 16.0f);
        this.o = (int) (UIUtils.dip2Px(context, 16.0f) + this.p);
        int i = this.n;
        new Rect(0, 0, i, i);
        this.q = new Rect();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
