package com.ss.android.ugc.aweme.search.vision.background.image;

import X.C1199050hCO;
import X.InterfaceC1200100hE5;
import X.InterfaceC1200780hFB;
import X.InterfaceC1200790hFC;
import X.InterfaceC1200800hFD;
import X.ViewOnTouchListenerC1200740hF7;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchPhotoDraweeView extends SimpleDraweeView {
    public C1199050hCO a;
    public ViewOnTouchListenerC1200740hF7 b;

    public InterfaceC1200780hFB getOnPhotoTapListener() {
        return null;
    }

    public InterfaceC1200800hFD getOnViewTapListener() {
        return null;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
    }

    public void setOnPhotoTapListener(InterfaceC1200780hFB interfaceC1200780hFB) {
    }

    public void setOnScaleChangeListener(InterfaceC1200790hFC interfaceC1200790hFC) {
    }

    public void setOnViewTapListener(InterfaceC1200800hFD interfaceC1200800hFD) {
    }

    public final ViewOnTouchListenerC1200740hF7 getAttacher() {
        return this.b;
    }

    public final C1199050hCO getMBottomPanelViewModel() {
        return this.a;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public float getMaximumScale() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            return viewOnTouchListenerC1200740hF7.g;
        }
        return 0.0f;
    }

    public float getMediumScale() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            return viewOnTouchListenerC1200740hF7.f;
        }
        return 0.0f;
    }

    public float getMinimumScale() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            return viewOnTouchListenerC1200740hF7.e;
        }
        return 0.0f;
    }

    public float getScale() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            return viewOnTouchListenerC1200740hF7.d;
        }
        return 0.0f;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 == null || viewOnTouchListenerC1200740hF7.LJII() == null) {
            this.b = new ViewOnTouchListenerC1200740hF7(this);
        }
        super.onAttachedToWindow();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.l = z;
        }
    }

    public final void setCanDrag(boolean z) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.v = z;
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.s = onLongClickListener;
        }
    }

    public final void setOnViewDragListener(InterfaceC1200100hE5 interfaceC1200100hE5) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.f3057t = interfaceC1200100hE5;
        }
    }

    public final void setMBottomPanelViewModel(C1199050hCO c1199050hCO) {
        this.a = c1199050hCO;
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            viewOnTouchListenerC1200740hF7.r = c1199050hCO;
        }
    }

    public void setMaximumScale(float f) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            ViewOnTouchListenerC1200740hF7.LJFF(viewOnTouchListenerC1200740hF7.e, viewOnTouchListenerC1200740hF7.f, f);
            viewOnTouchListenerC1200740hF7.g = f;
        }
    }

    public void setMediumScale(float f) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            ViewOnTouchListenerC1200740hF7.LJFF(viewOnTouchListenerC1200740hF7.e, f, viewOnTouchListenerC1200740hF7.g);
            viewOnTouchListenerC1200740hF7.f = f;
        }
    }

    public void setMinimumScale(float f) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            ViewOnTouchListenerC1200740hF7.LJFF(f, viewOnTouchListenerC1200740hF7.f, viewOnTouchListenerC1200740hF7.g);
            viewOnTouchListenerC1200740hF7.e = f;
        }
    }

    public void setZoomTransitionDuration(long j) {
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            if (j < 0) {
                j = 200;
            }
            viewOnTouchListenerC1200740hF7.h = j;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null) {
            canvas.concat(viewOnTouchListenerC1200740hF7.n);
        }
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void setScale(float f) {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII;
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 != null && (draweeViewLJII = viewOnTouchListenerC1200740hF7.LJII()) != null) {
            float right = draweeViewLJII.getRight() / 2;
            float bottom = draweeViewLJII.getBottom() / 2;
            if (viewOnTouchListenerC1200740hF7.LJII() != null && f >= viewOnTouchListenerC1200740hF7.e && f <= viewOnTouchListenerC1200740hF7.g) {
                viewOnTouchListenerC1200740hF7.n.setScale(f, f, right, bottom);
                viewOnTouchListenerC1200740hF7.LIZIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0hCO r2 = r6.a
            r3 = 0
            if (r2 == 0) goto L26
            int r1 = r2.a
            r0 = 3
            if (r1 == r0) goto L14
            int r1 = r2.a
            r0 = 4
            if (r1 != r0) goto L26
        L14:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L70
            boolean r5 = r0.booleanValue()
            goto L51
        L26:
            int r0 = r7.getAction()
            if (r0 != 0) goto L4c
            X.0hCO r2 = r6.a
            if (r2 == 0) goto L4c
            int r1 = r2.a
            r0 = 5
            if (r1 != r0) goto L4c
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.Yk1(r1, r7)
            if (r0 == 0) goto L4c
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L1b
        L4c:
            boolean r3 = super.onTouchEvent(r7)
            goto L1b
        L51:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L63
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L6f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L63
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L6f
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L63
            return r5
        L63:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.vis.bac2.ima.SearchPhotoDraweeView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_search_vision_background_image_SearchPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6f:
            return r5
        L70:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.background.image.SearchPhotoDraweeView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SearchPhotoDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewOnTouchListenerC1200740hF7 viewOnTouchListenerC1200740hF7 = this.b;
        if (viewOnTouchListenerC1200740hF7 == null || viewOnTouchListenerC1200740hF7.LJII() == null) {
            this.b = new ViewOnTouchListenerC1200740hF7(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update(int r11, int r12) {
        /*
            r10 = this;
            X.0hF7 r5 = r10.b
            if (r5 == 0) goto Ld
            r5.p = r11
            r5.o = r12
            r0 = -1
            if (r11 != r0) goto Le
            if (r12 != r0) goto Le
        Ld:
            return
        Le:
            com.facebook.drawee.view.DraweeView r2 = r5.LJII()
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L77
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r4 = r0.getDisplayMetrics()
            android.content.Context r0 = com.ss.android.common.applog.GlobalContext.getContext()
            int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
            float r1 = (float) r0
            float r1 = r1 * r3
            int r0 = r5.o
            float r0 = (float) r0
            float r1 = r1 / r0
            int r0 = r5.p
            float r0 = (float) r0
            float r1 = r1 * r0
            int r1 = (int) r1
            int r0 = r4.widthPixels
            if (r1 >= r0) goto L77
            float r6 = (float) r0
            float r6 = r6 * r3
            float r0 = (float) r1
            float r6 = r6 / r0
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto L67
            r5.LJ()
            android.graphics.Matrix r0 = r5.n
            android.graphics.RectF r1 = r5.LJI(r0)
            if (r1 == 0) goto L67
            float r3 = r3 * r6
            r5.e = r3
            r0 = 1071644672(0x3fe00000, float:1.75)
            float r0 = r0 * r6
            r5.f = r0
            r0 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 * r6
            r5.g = r0
            X.0hF8 r4 = new X.0hF8
            float r8 = r1.centerX()
            r9 = 0
            r7 = r6
            r4.<init>(r5, r6, r7, r8, r9)
            t.TimonTransmit.android_view_View_post(r2, r4)
        L67:
            android.graphics.Matrix r0 = r5.n
            r0.reset()
            r5.LJ()
            if (r2 == 0) goto L74
            r2.invalidate()
        L74:
            r5.d = r6
            return
        L77:
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.background.image.SearchPhotoDraweeView.update(int, int):void");
    }
}
