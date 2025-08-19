package com.facebook.drawee.view;

import X.C0XNL;
import X.C1141340fhJ;
import X.C1885250z3A;
import X.C2272091Dpk;
import X.C2399681Iq3;
import X.C978530bSi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.crash.Ensure;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Objects;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.AspectRatioMeasure;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.ab.image.AnimCallBackAB;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes32.dex */
public class DraweeView<DH extends DraweeHierarchy> extends ImageView {
    public static boolean sGlobalLegacyVisibilityHandlingEnabled;
    public float mAspectRatio;
    public DraweeHolder<DH> mDraweeHolder;
    public boolean mInitialised;
    public LazySizeAttach mLazySizeAttach;
    public boolean mLegacyVisibilityHandlingEnabled;
    public final AspectRatioMeasure.Spec mMeasureSpec;
    public C1141340fhJ mSizeDeterminer;

    public void com_facebook_drawee_view_DraweeView__scheduleDrawable$___twin___(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    public void com_facebook_drawee_view_DraweeView__unscheduleDrawable$___twin___(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_simpleDraweeViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_facebook_drawee_view_DraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_scheduleDrawable(this, drawable, runnable, j);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_unscheduleDrawable(this, drawable, runnable);
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    public void onAttach() {
        doAttach();
    }

    public void onDetach() {
        doDetach();
    }

    public void doAttach() {
        this.mDraweeHolder.onAttach();
    }

    public void doDetach() {
        this.mDraweeHolder.onDetach();
    }

    public DraweeController getController() {
        return this.mDraweeHolder.getController();
    }

    public DH getHierarchy() {
        return (DH) this.mDraweeHolder.getHierarchy();
    }

    public Drawable getTopLevelDrawable() {
        return this.mDraweeHolder.getTopLevelDrawable();
    }

    public boolean hasHierarchy() {
        return this.mDraweeHolder.hasHierarchy();
    }

    public boolean hasLazySizeAttached() {
        if (this.mLazySizeAttach != null) {
            return true;
        }
        return false;
    }

    public void cancelLazySizeAttach() {
        LazySizeAttach lazySizeAttach = this.mLazySizeAttach;
        if (lazySizeAttach != null) {
            this.mSizeDeterminer.removeCallback(lazySizeAttach);
            this.mLazySizeAttach = null;
        }
    }

    public void com_facebook_drawee_view_DraweeView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
        maybeOverrideVisibilityHandling();
        this.mSizeDeterminer.clearCallbacksAndListener();
        onDetach();
    }

    public boolean hasController() {
        if (this.mDraweeHolder.getController() != null) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        maybeOverrideVisibilityHandling();
        onAttach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        maybeOverrideVisibilityHandling();
        onAttach();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        maybeOverrideVisibilityHandling();
        onDetach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeOverrideVisibilityHandling() {
        Drawable drawable;
        boolean z;
        if (this.mLegacyVisibilityHandlingEnabled && (drawable = getDrawable()) != null) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public String toString() {
        String string;
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        DraweeHolder<DH> draweeHolder = this.mDraweeHolder;
        if (draweeHolder != null) {
            string = draweeHolder.toString();
        } else {
            string = "<no holder set>";
        }
        stringHelper.add("holder", string);
        return stringHelper.toString();
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        sGlobalLegacyVisibilityHandlingEnabled = z;
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.mLegacyVisibilityHandlingEnabled = z;
    }

    public static void com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_simpleDraweeViewOnDetachedFromWindow(DraweeView draweeView) {
        draweeView.com_facebook_drawee_view_DraweeView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(draweeView);
    }

    public boolean com_facebook_drawee_view_DraweeView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mDraweeHolder.onTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        if (f == this.mAspectRatio) {
            return;
        }
        this.mAspectRatio = f;
        requestLayout();
    }

    public void setHierarchy(DH dh) {
        this.mDraweeHolder.setHierarchy(dh);
        super.setImageDrawable(this.mDraweeHolder.getTopLevelDrawable());
    }

    public void setLazySizeAttach(LazySizeAttach lazySizeAttach) {
        if (this.mLazySizeAttach != null) {
            cancelLazySizeAttach();
        }
        this.mLazySizeAttach = lazySizeAttach;
        this.mSizeDeterminer.getSize(lazySizeAttach);
    }

    public void controllerAttachSizeDeterminer(DraweeController draweeController) {
        if (draweeController instanceof AbstractDraweeController) {
            AbstractDraweeController abstractDraweeController = (AbstractDraweeController) draweeController;
            ImageRequest imageRequest = abstractDraweeController.getImageRequest();
            if (imageRequest != null) {
                imageRequest.setSizeDeterminer(this.mSizeDeterminer);
            } else {
                abstractDraweeController.setSizeDeterminer(this.mSizeDeterminer);
            }
        }
    }

    public void setController(DraweeController draweeController) {
        cancelLazySizeAttach();
        controllerAttachSizeDeterminer(draweeController);
        this.mDraweeHolder.setController(draweeController);
        super.setImageDrawable(this.mDraweeHolder.getTopLevelDrawable());
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        init(getContext());
        cancelLazySizeAttach();
        this.mDraweeHolder.setController(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        init(getContext());
        cancelLazySizeAttach();
        this.mDraweeHolder.setController(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        init(getContext());
        cancelLazySizeAttach();
        this.mDraweeHolder.setController(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        init(getContext());
        cancelLazySizeAttach();
        this.mDraweeHolder.setController(null);
        super.setImageURI(uri);
    }

    public DraweeView(Context context) {
        super(context);
        this.mMeasureSpec = new AspectRatioMeasure.Spec();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        init(context);
    }

    private void init(Context context) {
        boolean zIsTracing;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DraweeView#init");
            }
            if (this.mInitialised) {
                if (zIsTracing) {
                    return;
                } else {
                    return;
                }
            }
            boolean z = true;
            this.mInitialised = true;
            this.mDraweeHolder = DraweeHolder.create(null, context);
            this.mSizeDeterminer = new C1141340fhJ(this);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                    return;
                }
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!sGlobalLegacyVisibilityHandlingEnabled || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.mLegacyVisibilityHandlingEnabled = z;
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(final View view, final int i) {
        UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z3C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*android.widget.ImageView*/.onVisibilityChanged(view, i);
                this.c.maybeOverrideVisibilityHandling();
            }
        });
    }

    public DraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMeasureSpec = new AspectRatioMeasure.Spec();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        init(context);
    }

    public static boolean com_facebook_drawee_view_DraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DraweeView draweeView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(draweeView.com_facebook_drawee_view_DraweeView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, draweeView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        AspectRatioMeasure.Spec spec = this.mMeasureSpec;
        spec.width = i;
        spec.height = i2;
        AspectRatioMeasure.updateMeasureSpec(spec, this.mAspectRatio, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        AspectRatioMeasure.Spec spec2 = this.mMeasureSpec;
        super.onMeasure(spec2.width, spec2.height);
    }

    public DraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMeasureSpec = new AspectRatioMeasure.Spec();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        init(context);
    }

    public static void com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_unscheduleDrawable(DraweeView draweeView, Drawable drawable, Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            draweeView.com_facebook_drawee_view_DraweeView__unscheduleDrawable$___twin___(drawable, runnable);
            return;
        }
        if (AnimCallBackAB.LIZ()) {
            draweeView.com_facebook_drawee_view_DraweeView__unscheduleDrawable$___twin___(drawable, runnable);
            return;
        }
        if (C1885250z3A.LIZ(draweeView, drawable) && runnable != null) {
            if (AnimCallBackAB.LIZIZ()) {
                if (FrescoLancet.sIsPostCommitRunnableFailed) {
                    draweeView.com_facebook_drawee_view_DraweeView__unscheduleDrawable$___twin___(drawable, runnable);
                    return;
                } else {
                    C2272091Dpk.LIZLLL(Choreographer.getInstance(), runnable);
                    return;
                }
            }
            if (!AnimCallBackAB.LIZJ()) {
                return;
            }
            C978530bSi.LIZ.getClass();
            QmiHandler.removeCallbacks2(C978530bSi.LIZIZ, runnable);
        }
    }

    public static void com_facebook_drawee_view_DraweeView_com_ss_android_ugc_aweme_lancet_FrescoLancet_scheduleDrawable(DraweeView draweeView, Drawable drawable, Runnable runnable, long j) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            draweeView.com_facebook_drawee_view_DraweeView__scheduleDrawable$___twin___(drawable, runnable, j);
            return;
        }
        if (AnimCallBackAB.LIZ()) {
            draweeView.com_facebook_drawee_view_DraweeView__scheduleDrawable$___twin___(drawable, runnable, j);
            return;
        }
        if (C1885250z3A.LIZ(draweeView, drawable) && runnable != null) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (AnimCallBackAB.LIZIZ()) {
                if (FrescoLancet.sIsPostCommitRunnableFailed) {
                    draweeView.com_facebook_drawee_view_DraweeView__scheduleDrawable$___twin___(drawable, runnable, j);
                    return;
                } else {
                    if (C2272091Dpk.LIZJ(Choreographer.getInstance(), runnable, FrescoLancet.subtractFrameDelay(jUptimeMillis))) {
                        return;
                    }
                    Ensure.ensureNotReachHere("postCommitRunnableDelay failed");
                    FrescoLancet.sIsPostCommitRunnableFailed = true;
                    draweeView.com_facebook_drawee_view_DraweeView__scheduleDrawable$___twin___(drawable, runnable, j);
                    return;
                }
            }
            if (!AnimCallBackAB.LIZJ()) {
                return;
            }
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.postDelayed(runnable, jUptimeMillis);
        }
    }

    public DraweeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMeasureSpec = new AspectRatioMeasure.Spec();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        init(context);
    }
}
