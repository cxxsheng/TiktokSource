package com.bytedance.android.shopping.anchorv4.voavhs.detailimages;

import X.C0DVR;
import X.C0DVT;
import X.C0DVV;
import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.detailimages.LargeImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LargeImageView extends View {
    public BitmapRegionDecoder a;
    public int b;
    public int c;
    public volatile Rect d;
    public final Matrix e;
    public float f;
    public final BitmapFactory.Options g;
    public C0DVV h;
    public C0DVR i;

    public final C0DVR getMDetector() {
        return this.i;
    }

    public final void setLargeImageMoveListener(C0DVV largeImageMoveListener) {
        Intrinsics.checkNotNullParameter(largeImageMoveListener, "largeImageMoveListener");
        this.h = largeImageMoveListener;
    }

    public final void setMDetector(C0DVR c0dvr) {
        Intrinsics.checkNotNullParameter(c0dvr, "<set-?>");
        this.i = c0dvr;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmapDecodeRegion;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        BitmapRegionDecoder bitmapRegionDecoder = this.a;
        if (bitmapRegionDecoder != null && (bitmapDecodeRegion = bitmapRegionDecoder.decodeRegion(this.d, this.g)) != null) {
            canvas.drawBitmap(bitmapDecodeRegion, this.e, null);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.det11.lar3", "com_bytedance_android_shopping_anchorv4_voavhs_detailimages_LargeImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6 A[Catch: Exception -> 0x00cd, TryCatch #1 {Exception -> 0x00cd, blocks: (B:44:0x00c1, B:46:0x00c6, B:47:0x00c9), top: B:52:0x00c1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setInputStream(java.io.InputStream r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.detailimages.LargeImageView.setInputStream(java.io.InputStream):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0DVS] */
    public LargeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new Rect();
        this.e = new Matrix();
        this.f = 1.0f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        this.g = options;
        setClickable(true);
        this.i = new C0DVR(new C0DVT() { // from class: X.0DVS
            @Override // X.C0DVT
            public final void LIZJ(C0DVR detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // X.C0DVT
            public final void LIZIZ(C0DVR detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                C0DVV c0dvv = this.LIZ.h;
                if (c0dvv != null) {
                    c0dvv.onMoveEnd();
                }
            }

            @Override // X.C0DVT
            public final void LIZ(C0DVR detector) {
                int height;
                int i;
                int height2;
                int width;
                int i2;
                int width2;
                Intrinsics.checkNotNullParameter(detector, "detector");
                PointF pointF = detector.LJFF;
                int i3 = (int) pointF.x;
                int i4 = (int) pointF.y;
                LargeImageView largeImageView = this.LIZ;
                if (largeImageView.c > largeImageView.getWidth()) {
                    this.LIZ.d.offset(-i3, 0);
                    LargeImageView largeImageView2 = this.LIZ;
                    if (largeImageView2.d.right > largeImageView2.c) {
                        largeImageView2.d.right = largeImageView2.c;
                        Rect rect = largeImageView2.d;
                        if (largeImageView2.f == 0.0f) {
                            i2 = largeImageView2.c;
                            width2 = largeImageView2.getWidth();
                        } else {
                            i2 = largeImageView2.c;
                            width2 = (int) (largeImageView2.getWidth() / largeImageView2.f);
                        }
                        rect.left = i2 - width2;
                    }
                    if (largeImageView2.d.left < 0) {
                        largeImageView2.d.left = 0;
                        Rect rect2 = largeImageView2.d;
                        if (largeImageView2.f == 0.0f) {
                            width = largeImageView2.getWidth();
                        } else {
                            width = (int) (largeImageView2.getWidth() / largeImageView2.f);
                        }
                        rect2.right = width;
                    }
                    this.LIZ.invalidate();
                }
                LargeImageView largeImageView3 = this.LIZ;
                if (largeImageView3.b > largeImageView3.getHeight()) {
                    this.LIZ.d.offset(0, -i4);
                    LargeImageView largeImageView4 = this.LIZ;
                    if (largeImageView4.d.bottom > largeImageView4.b) {
                        largeImageView4.d.bottom = largeImageView4.b;
                        Rect rect3 = largeImageView4.d;
                        if (largeImageView4.f == 0.0f) {
                            i = largeImageView4.b;
                            height2 = largeImageView4.getHeight();
                        } else {
                            i = largeImageView4.b;
                            height2 = (int) (largeImageView4.getHeight() / largeImageView4.f);
                        }
                        rect3.top = i - height2;
                    }
                    if (largeImageView4.d.top < 0) {
                        largeImageView4.d.top = 0;
                        Rect rect4 = largeImageView4.d;
                        if (largeImageView4.f == 0.0f) {
                            height = largeImageView4.getHeight();
                        } else {
                            height = (int) (largeImageView4.getHeight() / largeImageView4.f);
                        }
                        rect4.bottom = height;
                    }
                    this.LIZ.invalidate();
                }
                C0DVV c0dvv = this.LIZ.h;
                if (c0dvv != null) {
                    c0dvv.LIZ();
                }
            }
        });
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.d.left = 0;
        this.d.top = 0;
        Rect rect = this.d;
        if (this.f == 0.0f) {
            i3 = this.d.left;
        } else {
            i3 = this.d.left;
            measuredWidth = (int) (measuredWidth / this.f);
        }
        rect.right = i3 + measuredWidth;
        Rect rect2 = this.d;
        if (this.f == 0.0f) {
            i4 = this.d.top;
        } else {
            i4 = this.d.top;
            measuredHeight = (int) (measuredHeight / this.f);
        }
        rect2.bottom = i4 + measuredHeight;
    }
}
