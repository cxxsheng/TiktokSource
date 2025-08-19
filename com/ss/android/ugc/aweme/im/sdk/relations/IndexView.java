package com.ss.android.ugc.aweme.im.sdk.relations;

import X.InterfaceC398140FcX;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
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

/* loaded from: classes54.dex */
public class IndexView extends View {
    public int A;
    public int a;
    public InterfaceC398140FcX b;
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
    public Paint f10793m;
    public int n;
    public int o;
    public float p;
    public Bitmap q;
    public Bitmap r;
    public Bitmap s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f10794t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Bitmap x;
    public Rect y;
    public Rect z;

    private int getSuggestedMinWidth() {
        Iterator it = ((ArrayList) this.c).iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str.length() < str2.length()) {
                str = str2;
            }
        }
        return (int) (this.f10793m.measureText(str) + 0.5d);
    }

    public void setIndexLetterTv(TextView textView) {
        this.k = textView;
    }

    public void setOnLetterTouchListener(InterfaceC398140FcX interfaceC398140FcX) {
        this.b = interfaceC398140FcX;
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.IndexView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        List<String> list = this.c;
        if (list != null && ((ArrayList) list).size() != 0) {
            this.i = this.g;
            this.A = 0;
            for (int i = 0; i < ((ArrayList) this.c).size(); i++) {
                if (!((String) ((ArrayList) this.c).get(i)).equals("active") && !((String) ((ArrayList) this.c).get(i)).equals("inRoom") && !((String) ((ArrayList) this.c).get(i)).equals("inChatGroup") && !((String) ((ArrayList) this.c).get(i)).equals("live_admin")) {
                    if (((String) ((ArrayList) this.c).get(i)).equals("recommend_fans")) {
                        this.A++;
                        Rect rect = this.y;
                        int i2 = this.o * i;
                        int i3 = this.n;
                        rect.set(0, i2, i3, i3);
                        if (this.a == i) {
                            if (this.u == null) {
                                this.u = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_icon_recommend_fans_touched)).getBitmap();
                            }
                            canvas.drawBitmap(this.u, (Rect) null, this.y, this.f10793m);
                        } else {
                            if (this.v == null) {
                                this.v = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_icon_recommend_fans_un_touched)).getBitmap();
                            }
                            canvas.drawBitmap(this.v, (Rect) null, this.y, this.f10793m);
                        }
                    } else if (((String) ((ArrayList) this.c).get(i)).equals("recent")) {
                        this.A++;
                        Rect rect2 = this.y;
                        int i4 = this.o;
                        int i5 = this.n;
                        rect2.set(0, i4 * i, i5, (i4 * i) + i5);
                        if (this.a == i) {
                            canvas.drawBitmap(this.r, (Rect) null, this.y, this.f10793m);
                        } else {
                            canvas.drawBitmap(this.q, (Rect) null, this.y, this.f10793m);
                        }
                    } else if (((String) ((ArrayList) this.c).get(i)).equals("Friend")) {
                        this.A++;
                        Rect rect3 = this.y;
                        int i6 = this.o;
                        int i7 = this.n;
                        rect3.set(0, i6 * i, i7, (i6 * i) + i7);
                        if (this.a == i) {
                            canvas.drawBitmap(this.f10794t, (Rect) null, this.y, this.f10793m);
                        } else {
                            canvas.drawBitmap(this.s, (Rect) null, this.y, this.f10793m);
                        }
                    } else if (((String) ((ArrayList) this.c).get(i)).equals("relevant")) {
                        this.A++;
                        Rect rect4 = this.y;
                        int i8 = this.o * i;
                        int i9 = this.n;
                        rect4.set(0, i8, i9, i9);
                        if (this.a == i) {
                            if (this.x == null) {
                                this.x = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_ic_relevant_touched)).getBitmap();
                            }
                            canvas.drawBitmap(this.x, (Rect) null, this.y, this.f10793m);
                        } else {
                            if (this.w == null) {
                                this.w = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_ic_relevant_untouched)).getBitmap();
                            }
                            canvas.drawBitmap(this.w, (Rect) null, this.y, this.f10793m);
                        }
                    } else {
                        this.j = (this.h - (this.o * this.A)) / (((ArrayList) this.c).size() - this.A);
                        this.f10793m.getTextBounds((String) ((ArrayList) this.c).get(i), 0, ((String) ((ArrayList) this.c).get(i)).length(), this.z);
                        float f = this.i / 2.0f;
                        int i10 = this.o;
                        int i11 = this.A;
                        float fHeight = ((i10 * i11) + (this.j * ((i + 1) - i11))) - (this.z.height() / 2.0f);
                        if (this.a == i) {
                            canvas.drawText((String) ((ArrayList) this.c).get(i), f, fHeight, this.f10793m);
                        } else {
                            canvas.drawText((String) ((ArrayList) this.c).get(i), f, fHeight, this.l);
                        }
                    }
                }
            }
        }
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
            Paint.FontMetrics fontMetrics = this.f10793m.getFontMetrics();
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
        this.A = 0;
        this.e = context.getResources();
        Paint paint = new Paint(1);
        this.f10793m = paint;
        paint.setTextSize(UIUtils.dip2Px(context, 11.0f));
        this.f10793m.setTextAlign(Paint.Align.CENTER);
        this.f10793m.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e, R.color.TextPrimary));
        Paint paint2 = new Paint(1);
        this.l = paint2;
        paint2.setTextSize(UIUtils.dip2Px(context, 11.0f));
        this.l.setTextAlign(Paint.Align.CENTER);
        this.l.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e, R.color.__res_0x7f060187));
        ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_icon_search_touched)).getBitmap();
        this.q = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_icon_recent_untouched)).getBitmap();
        this.r = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_index_icon_recent_touched)).getBitmap();
        this.s = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_relation_index_friend_untouched)).getBitmap();
        this.f10794t = ((BitmapDrawable) this.e.getDrawable(R.drawable.im_relation_index_friend)).getBitmap();
        this.p = UIUtils.dip2Px(context, 2.0f);
        this.n = (int) UIUtils.dip2Px(context, 16.0f);
        this.o = (int) (UIUtils.dip2Px(context, 16.0f) + this.p);
        int i = this.n;
        this.y = new Rect(0, 0, i, i);
        this.z = new Rect();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
