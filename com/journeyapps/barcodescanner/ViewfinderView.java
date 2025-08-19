package com.journeyapps.barcodescanner;

import X.C0XNL;
import X.C1775120wBX;
import X.InterfaceC1775190wBe;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.ViewfinderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class ViewfinderView extends View {
    public static final int[] k = {0, 64, 128, 192, 255, 192, 128, 64};
    public final Paint a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public List<ResultPoint> f;
    public List<ResultPoint> g;
    public C1775120wBX h;
    public Rect i;
    public Rect j;

    public void setCameraPreview(C1775120wBX c1775120wBX) {
        this.h = c1775120wBX;
        ((ArrayList) c1775120wBX.j).add(new InterfaceC1775190wBe() { // from class: X.0Wgk
            @Override // X.InterfaceC1775190wBe
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZJ(Exception exc) {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1775190wBe
            public final void LIZ() {
                ViewfinderView viewfinderView = this.LIZ;
                C1775120wBX c1775120wBX2 = viewfinderView.h;
                if (c1775120wBX2 != null) {
                    Rect framingRect = c1775120wBX2.getFramingRect();
                    Rect previewFramingRect = viewfinderView.h.getPreviewFramingRect();
                    if (framingRect != null && previewFramingRect != null) {
                        viewfinderView.i = framingRect;
                        viewfinderView.j = previewFramingRect;
                    }
                }
                this.LIZ.invalidate();
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        C1775120wBX c1775120wBX = this.h;
        if (c1775120wBX != null) {
            Rect framingRect = c1775120wBX.getFramingRect();
            Rect previewFramingRect = this.h.getPreviewFramingRect();
            if (framingRect != null && previewFramingRect != null) {
                this.i = framingRect;
                this.j = previewFramingRect;
            }
        }
        Rect rect2 = this.i;
        if (rect2 != null && (rect = this.j) != null) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            this.a.setColor(this.b);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, rect2.top, this.a);
            canvas.drawRect(0.0f, rect2.top, rect2.left, rect2.bottom + 1, this.a);
            canvas.drawRect(rect2.right + 1, rect2.top, f, rect2.bottom + 1, this.a);
            canvas.drawRect(0.0f, rect2.bottom + 1, f, height, this.a);
            this.a.setColor(this.c);
            this.a.setAlpha(k[this.e]);
            this.e = (this.e + 1) % 8;
            int iHeight = (rect2.height() / 2) + rect2.top;
            canvas.drawRect(rect2.left + 2, iHeight - 1, rect2.right - 1, iHeight + 2, this.a);
            float fWidth = rect2.width() / rect.width();
            float fHeight = rect2.height() / rect.height();
            List<ResultPoint> list = this.f;
            List<ResultPoint> list2 = this.g;
            int i = rect2.left;
            int i2 = rect2.top;
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.isEmpty()) {
                this.g = null;
            } else {
                this.f = new ArrayList(5);
                this.g = arrayList;
                this.a.setAlpha(BalanceExecutionNormalLow.ID);
                this.a.setColor(this.d);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ResultPoint resultPoint = (ResultPoint) it.next();
                    canvas.drawCircle(((int) (resultPoint.getX() * fWidth)) + i, ((int) (resultPoint.getY() * fHeight)) + i2, 6.0f, this.a);
                }
            }
            if (list2 != null) {
                this.a.setAlpha(80);
                this.a.setColor(this.d);
                for (ResultPoint resultPoint2 : list2) {
                    canvas.drawCircle(((int) (resultPoint2.getX() * fWidth)) + i, ((int) (resultPoint2.getY() * fHeight)) + i2, 3.0f, this.a);
                }
            }
            postInvalidateDelayed(80L, rect2.left - 6, rect2.top - 6, rect2.right + 6, rect2.bottom + 6);
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f8e, R.attr.__res_0x7f040f90, R.attr.__res_0x7f040f93, R.attr.__res_0x7f040f94});
        this.b = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06256f));
        typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06256b));
        this.c = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06256e));
        this.d = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06256a));
        typedArrayObtainStyledAttributes.recycle();
        this.e = 0;
        this.f = new ArrayList(5);
        this.g = null;
    }
}
