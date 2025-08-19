package com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview;

import X.C0XNL;
import X.C1EUH;
import X.C1EUJ;
import X.C1EUK;
import X.InterfaceC1200780hFB;
import X.InterfaceC1200790hFC;
import X.InterfaceC1200800hFD;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes46.dex */
public class PhotoDraweeView extends SimpleDraweeView {
    public C1EUK a;

    public float getMaximumScale() {
        return this.a.f;
    }

    public float getMediumScale() {
        return this.a.e;
    }

    public float getMinimumScale() {
        return this.a.d;
    }

    public InterfaceC1200780hFB getOnPhotoTapListener() {
        this.a.getClass();
        return null;
    }

    public InterfaceC1200800hFD getOnViewTapListener() {
        this.a.getClass();
        return null;
    }

    public float getScale() {
        return this.a.LJIIIIZZ();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        C1EUK c1euk = this.a;
        if (c1euk == null || c1euk.LJII() == null) {
            this.a = new C1EUK(this);
        }
        super.onAttachedToWindow();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        C1EUK c1euk = this.a;
        C1EUH c1euh = c1euk.p;
        if (c1euh != null) {
            c1euh.a.abortAnimation();
            c1euk.p = null;
        }
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.a.j = z;
    }

    public void setHorizontalScroll(boolean z) {
        this.a.f4816t = z;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.a.r = onLongClickListener;
    }

    public void setOnPhotoTapListener(InterfaceC1200780hFB interfaceC1200780hFB) {
        this.a.getClass();
    }

    public void setOnScaleChangeListener(InterfaceC1200790hFC interfaceC1200790hFC) {
        this.a.getClass();
    }

    public void setOnViewTapListener(InterfaceC1200800hFD interfaceC1200800hFD) {
        this.a.getClass();
    }

    public void setMaximumScale(float f) {
        C1EUK c1euk = this.a;
        C1EUK.LJFF(c1euk.d, c1euk.e, f);
        c1euk.f = f;
    }

    public void setMediumScale(float f) {
        C1EUK c1euk = this.a;
        C1EUK.LJFF(c1euk.d, f, c1euk.f);
        c1euk.e = f;
    }

    public void setMinimumScale(float f) {
        C1EUK c1euk = this.a;
        C1EUK.LJFF(f, c1euk.e, c1euk.f);
        c1euk.d = f;
    }

    public void setZoomTransitionDuration(long j) {
        C1EUK c1euk = this.a;
        c1euk.getClass();
        if (j < 0) {
            j = 200;
        }
        c1euk.g = j;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.concat(this.a.f4815m);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        C1EUK c1euk = this.a;
        if (onDoubleTapListener != null) {
            c1euk.i.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            c1euk.i.setOnDoubleTapListener(new C1EUJ(c1euk));
        }
    }

    public void setScale(float f) {
        C1EUK c1euk = this.a;
        if (c1euk.LJII() != null) {
            c1euk.LJIIIZ(f, r1.getRight() / 2, r1.getBottom() / 2, false);
        }
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.pho1.PhotoDraweeView", "com_ss_android_ugc_aweme_im_sdk_widget_photodraweeview_PhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1EUK c1euk = this.a;
        if (c1euk == null || c1euk.LJII() == null) {
            this.a = new C1EUK(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (r0 >= r8) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
    
        if (r0 >= r8) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        r11 = r8 * 1.0f;
        r0 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void update(int r16, int r17) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView.update(int, int):void");
    }
}
