package com.ixigua.create.publish.video.coverpick.view;

import X.C0XNL;
import X.C1770200w3b;
import X.C2317371Fga;
import X.C548600LWt;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.create.publish.video.coverpick.other.VideoFrameCache;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes6.dex */
public class CoverVideoFrameView extends View {
    public int a;
    public int b;
    public float c;
    public int d;
    public boolean e;
    public int f;
    public final int g;
    public long h;
    public int i;
    public int j;
    public final RectF k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public C1770200w3b f8209m;
    public VideoFrameCache n;
    public Bitmap o;
    public String p;
    public final Paint q;

    public final VideoFrameCache getCache() {
        return this.n;
    }

    public final int getFrameDuration() {
        return this.d;
    }

    public final boolean getInterceptDrawDivide() {
        return this.e;
    }

    public final float getPxMs() {
        return this.c;
    }

    public final int getThumbHeight() {
        return this.b;
    }

    public final int getThumbWidth() {
        return this.a;
    }

    public final void setCache(VideoFrameCache videoFrameCache) {
        this.n = videoFrameCache;
    }

    public final void setFrameDuration(int i) {
        this.d = i;
    }

    public final void setInterceptDrawDivide(boolean z) {
        this.e = z;
    }

    public final void setPxMs(float f) {
        this.c = f;
    }

    public final void setThumbHeight(int i) {
        this.b = i;
    }

    public final void setThumbWidth(int i) {
        this.a = i;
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.view.CoverVideoFrameView.onDraw(android.graphics.Canvas):void");
    }

    public CoverVideoFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i = C548600LWt.LIZ;
        this.a = i;
        this.b = C548600LWt.LIZIZ;
        this.c = i / 1000;
        this.d = 1000;
        this.f = i;
        int screenWidth = UIUtils.getScreenWidth(C2317371Fga.LIZ);
        this.g = screenWidth;
        this.i = -screenWidth;
        this.j = screenWidth;
        this.k = new RectF();
        this.l = new Rect();
        this.p = "";
        Paint paint = new Paint();
        this.q = paint;
        UIUtils.dip2Px(C2317371Fga.LIZ, 6.0f);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C2317371Fga.LIZ, R.color.__res_0x7f0608fe));
        paint.setStrokeWidth(UIUtils.dip2Px(C2317371Fga.LIZ, 4.0f));
    }
}
