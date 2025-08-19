package com.ss.android.ugc.aweme.search.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.view.SearchImageView;
import defpackage.v2;

/* loaded from: classes15.dex */
public class SearchImageView extends SmartImageView {
    public Paint a;
    public Path b;
    public RectF c;
    public int d;
    public boolean e;
    public final float f;
    public final int g;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        setImageDisplayListener(new ImageDisplayListener() { // from class: X.0YS4
            public boolean LIZIZ;

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                SearchImageView searchImageView = this.LIZJ;
                this.LIZIZ = searchImageView.e;
                searchImageView.setDrawOutline(false);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZIZ) {
                    this.LIZJ.setDrawOutline(true);
                }
            }
        });
        super.onAttachedToWindow();
    }

    public final void LJI() {
        this.c = new RectF();
        this.b = new Path();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.a.setColor(this.g);
        this.a.setStrokeWidth(this.f);
    }

    public final void LJIIL(Canvas canvas) {
        super.draw(canvas);
    }

    public void setDrawOutline(boolean z) {
        this.e = z;
        invalidate();
    }

    public void setRadius(float f) {
        this.d = (int) UIUtils.dip2Px(getContext(), f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.b.reset();
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.b;
        RectF rectF = this.c;
        int i = this.d;
        path.addRoundRect(rectF, i, i, Path.Direction.CW);
        canvas.clipPath(this.b);
        super.draw(canvas);
        if (this.e) {
            RectF rectF2 = this.c;
            int i2 = this.d;
            canvas.drawRoundRect(rectF2, i2, i2, this.a);
        }
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.SearchImageView", "com_ss_android_ugc_aweme_search_view_SearchImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchImageView(Context context) {
        super(context);
        this.d = (int) UIUtils.dip2Px(getContext(), 2.0f);
        this.e = true;
        this.f = UIUtils.dip2Px(getContext(), 0.5f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600f2);
        LJI();
    }

    public SearchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = (int) UIUtils.dip2Px(getContext(), 2.0f);
        this.e = true;
        this.f = UIUtils.dip2Px(getContext(), 0.5f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600f2);
        LJI();
    }
}
