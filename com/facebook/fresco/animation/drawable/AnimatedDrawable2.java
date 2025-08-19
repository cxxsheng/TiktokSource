package com.facebook.fresco.animation.drawable;

import X.C1238870iEc;
import X.C1239430iFW;
import X.C1890960zCN;
import X.C1890980zCP;
import X.InterfaceC1331420kdt;
import X.InterfaceC1877650yqu;
import X.InterfaceC1890070zAw;
import X.InterfaceC1890990zCQ;
import X.InterfaceC1891030zCU;
import X.RunnableC1239410iFU;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.logging.FLog;
import com.facebook.drawee.drawable.DrawableProperties;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* loaded from: classes32.dex */
public class AnimatedDrawable2 extends Drawable implements Animatable, InterfaceC1331420kdt {
    public static InterfaceC1877650yqu sFrameSchedulerFactory;
    public AnimationBackend mAnimationBackend;
    public volatile AnimationListener mAnimationListener;
    public Object mDecodeContext;
    public int mDecodeStatus;
    public volatile InterfaceC1891030zCU mDrawListener;
    public DrawableProperties mDrawableProperties;
    public int mDroppedFrames;
    public long mExpectedRenderTimeMs;
    public InterfaceC1890070zAw mFrameCache;
    public InterfaceC1890990zCQ mFrameScheduler;
    public long mFrameSchedulingDelayMs;
    public long mFrameSchedulingOffsetMs;
    public boolean mHasChangeLoopCount;
    public ImageFormat mImageFormat;
    public final Runnable mInvalidateRunnable;
    public volatile boolean mIsRunning;
    public int mLastDrawnFrameNumber;
    public long mLastFrameAnimationTimeMs;
    public int mLoopCount;
    public volatile boolean mPaused;
    public int mPausedLastDrawnFrameNumber;
    public long mPausedLastFrameAnimationTimeMsDifference;
    public long mPausedStartTimeMsDifference;
    public long mStartTimeMs;
    public static final Class<?> TAG = AnimatedDrawable2.class;
    public static final AnimationListener NO_OP_LISTENER = new BaseAnimationListener();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        com_facebook_fresco_animation_drawable_AnimatedDrawable2_com_bytedance_ies_ugc_kita_webp_KitaWebp_start(this);
    }

    public long getDroppedFrames() {
        return this.mDroppedFrames;
    }

    public AnimationBackend getAnimationBackend() {
        return this.mAnimationBackend;
    }

    public InterfaceC1890070zAw getBitmapFrameCache() {
        return this.mFrameCache;
    }

    public long getStartTimeMs() {
        return this.mStartTimeMs;
    }

    public boolean isPaused() {
        return this.mPaused;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mIsRunning;
    }

    public AnimatedDrawable2() {
        this(null, null);
    }

    private long now() {
        return SystemClock.uptimeMillis();
    }

    @Override // X.InterfaceC1331420kdt
    public void dropCaches() {
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend != null) {
            animationBackend.clear();
        }
    }

    public int getFrameCount() {
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend == null) {
            return 0;
        }
        return animationBackend.getFrameCount();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend == null) {
            return super.getIntrinsicHeight();
        }
        return animationBackend.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend == null) {
            return super.getIntrinsicWidth();
        }
        return animationBackend.getIntrinsicWidth();
    }

    public boolean isInfiniteAnimation() {
        InterfaceC1890990zCQ interfaceC1890990zCQ = this.mFrameScheduler;
        if (interfaceC1890990zCQ != null && interfaceC1890990zCQ.LIZLLL()) {
            return true;
        }
        return false;
    }

    private void onFrameDropped() {
        this.mDroppedFrames++;
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "Dropped a frame. Count: %s", Integer.valueOf(this.mDroppedFrames));
        }
    }

    public int getLoopCount() {
        if (this.mHasChangeLoopCount) {
            return this.mLoopCount;
        }
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend == null) {
            return 0;
        }
        return animationBackend.getLoopCount();
    }

    public long getLoopDurationMs() {
        if (this.mAnimationBackend == null) {
            return 0L;
        }
        InterfaceC1890990zCQ interfaceC1890990zCQ = this.mFrameScheduler;
        if (interfaceC1890990zCQ != null) {
            return interfaceC1890990zCQ.LJFF();
        }
        int frameDurationMs = 0;
        for (int i = 0; i < this.mAnimationBackend.getFrameCount(); i++) {
            frameDurationMs += this.mAnimationBackend.getFrameDurationMs(i);
        }
        return frameDurationMs;
    }

    public void pause() {
        if (!this.mPaused && this.mIsRunning) {
            this.mIsRunning = false;
            long jNow = now();
            this.mPausedStartTimeMsDifference = jNow - this.mStartTimeMs;
            this.mPausedLastFrameAnimationTimeMsDifference = jNow - this.mLastFrameAnimationTimeMs;
            this.mPausedLastDrawnFrameNumber = this.mLastDrawnFrameNumber;
            this.mPaused = true;
            unscheduleSelf(this.mInvalidateRunnable);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (!this.mIsRunning) {
            return;
        }
        this.mIsRunning = false;
        this.mStartTimeMs = 0L;
        this.mExpectedRenderTimeMs = 0L;
        this.mLastFrameAnimationTimeMs = -1L;
        this.mLastDrawnFrameNumber = -1;
        this.mPaused = false;
        InterfaceC1890990zCQ interfaceC1890990zCQ = this.mFrameScheduler;
        if (interfaceC1890990zCQ instanceof C1890980zCP) {
            ((C1890980zCP) interfaceC1890990zCQ).LJI = true;
        }
        unscheduleSelf(this.mInvalidateRunnable);
        this.mAnimationListener.onAnimationStop(this);
    }

    public void com_facebook_fresco_animation_drawable_AnimatedDrawable2__start$___twin___() {
        AnimationBackend animationBackend;
        if ((!this.mIsRunning || this.mPaused) && (animationBackend = this.mAnimationBackend) != null && animationBackend.getFrameCount() > 1) {
            this.mIsRunning = true;
            long jNow = now();
            this.mStartTimeMs = jNow;
            this.mExpectedRenderTimeMs = jNow;
            this.mLastFrameAnimationTimeMs = -1L;
            this.mLastDrawnFrameNumber = -1;
            if (this.mPaused) {
                long jNow2 = now();
                long j = jNow2 - this.mPausedStartTimeMsDifference;
                this.mStartTimeMs = j;
                this.mExpectedRenderTimeMs = j;
                this.mLastFrameAnimationTimeMs = jNow2 - this.mPausedLastFrameAnimationTimeMsDifference;
                this.mLastDrawnFrameNumber = this.mPausedLastDrawnFrameNumber;
                this.mPaused = false;
            }
            invalidateSelf();
            this.mAnimationListener.onAnimationStart(this);
        }
    }

    public static void setFrameSchedulerFactory(InterfaceC1877650yqu interfaceC1877650yqu) {
        sFrameSchedulerFactory = interfaceC1877650yqu;
    }

    public void setDrawListener(InterfaceC1891030zCU interfaceC1891030zCU) {
        this.mDrawListener = interfaceC1891030zCU;
    }

    public void setFrameSchedulingDelayMs(long j) {
        this.mFrameSchedulingDelayMs = j;
    }

    public void setFrameSchedulingOffsetMs(long j) {
        this.mFrameSchedulingOffsetMs = j;
    }

    public void setAnimationListener(AnimationListener animationListener) {
        if (animationListener == null) {
            animationListener = NO_OP_LISTENER;
        }
        this.mAnimationListener = animationListener;
    }

    public void setLoopCount(int i) {
        this.mLoopCount = i;
        this.mHasChangeLoopCount = true;
    }

    private void scheduleNextFrame(long j) {
        long j2 = this.mStartTimeMs + j;
        this.mExpectedRenderTimeMs = j2;
        scheduleSelf(this.mInvalidateRunnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend != null) {
            animationBackend.setBounds(rect);
        }
    }

    public void setPrivateFrameScheduler(InterfaceC1890990zCQ interfaceC1890990zCQ) {
        if (!DefaultImageFormats.isHeifFormatAnimated(this.mImageFormat) && interfaceC1890990zCQ != null) {
            this.mFrameScheduler = interfaceC1890990zCQ;
        }
    }

    public void jumpToFrame(int i) {
        InterfaceC1890990zCQ interfaceC1890990zCQ;
        if (this.mAnimationBackend != null && (interfaceC1890990zCQ = this.mFrameScheduler) != null) {
            this.mLastFrameAnimationTimeMs = interfaceC1890990zCQ.LIZIZ(i);
            long jNow = now() - this.mLastFrameAnimationTimeMs;
            this.mStartTimeMs = jNow;
            this.mExpectedRenderTimeMs = jNow;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.mIsRunning) {
            return false;
        }
        long j = i;
        if (this.mLastFrameAnimationTimeMs == j) {
            return false;
        }
        this.mLastFrameAnimationTimeMs = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.mDrawableProperties == null) {
            this.mDrawableProperties = new DrawableProperties();
        }
        this.mDrawableProperties.setAlpha(i);
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend != null) {
            animationBackend.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.mDrawableProperties == null) {
            this.mDrawableProperties = new DrawableProperties();
        }
        this.mDrawableProperties.setColorFilter(colorFilter);
        AnimationBackend animationBackend = this.mAnimationBackend;
        if (animationBackend != null) {
            animationBackend.setColorFilter(colorFilter);
        }
    }

    public void setPrivateFrameSchedulerFactory(InterfaceC1877650yqu interfaceC1877650yqu) {
        InterfaceC1890990zCQ interfaceC1890990zCQNewPrivateFrameScheduler;
        if (!DefaultImageFormats.isHeifFormatAnimated(this.mImageFormat) && (interfaceC1890990zCQNewPrivateFrameScheduler = newPrivateFrameScheduler(this.mAnimationBackend, this.mDecodeContext, this.mDecodeStatus, this.mImageFormat, interfaceC1877650yqu)) != null) {
            this.mFrameScheduler = interfaceC1890990zCQNewPrivateFrameScheduler;
        }
    }

    public static void com_facebook_fresco_animation_drawable_AnimatedDrawable2_com_bytedance_ies_ugc_kita_webp_KitaWebp_start(AnimatedDrawable2 animatedDrawable2) throws IllegalAccessException, IllegalArgumentException {
        C1238870iEc.LIZ();
        Field field = C1238870iEc.LIZJ;
        if (field != null && animatedDrawable2 != null) {
            try {
                final Runnable runnable = (Runnable) field.get(animatedDrawable2);
                if (runnable != null && !(runnable instanceof RunnableC1239410iFU)) {
                    C1238870iEc.LIZ();
                    Field field2 = C1238870iEc.LIZJ;
                    if (field2 != null) {
                        final C1239430iFW c1239430iFW = new C1239430iFW(animatedDrawable2);
                        field2.set(animatedDrawable2, new Runnable(c1239430iFW, runnable) { // from class: X.0iFU
                            public CallbackRunnable _d_p;
                            public final InterfaceC1239420iFV a;
                            public final Runnable b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Runnable runnable2;
                                InterfaceC1239420iFV interfaceC1239420iFV = this.a;
                                if (interfaceC1239420iFV != null) {
                                    C1239430iFW c1239430iFW2 = (C1239430iFW) interfaceC1239420iFV;
                                    c1239430iFW2.getClass();
                                    if (C662402bT.LIZ.booleanValue()) {
                                        long j = C1238870iEc.LIZIZ;
                                        long j2 = C662102bQ.LIZIZ;
                                        if (j == j2) {
                                            C662102bQ.LIZJ = true;
                                        }
                                        C1238870iEc.LIZIZ = j2;
                                        if (!C662102bQ.LIZJ) {
                                            try {
                                                ArrayMap<Integer, WeakReference<Runnable>> arrayMap = C1238870iEc.LIZ;
                                                if (!arrayMap.containsKey(Integer.valueOf(c1239430iFW2.LIZ.hashCode())) || (runnable2 = arrayMap.get(Integer.valueOf(c1239430iFW2.LIZ.hashCode())).get()) == null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, Integer.valueOf(c1239430iFW2.LIZ.hashCode()), new WeakReference(C1238870iEc.LIZJ.get(c1239430iFW2.LIZ)));
                                                    runnable2 = arrayMap.get(Integer.valueOf(c1239430iFW2.LIZ.hashCode())).get();
                                                }
                                                ((Drawable) c1239430iFW2.LIZ).scheduleSelf(runnable2, SystemClock.uptimeMillis() + 16);
                                                return;
                                            } catch (IllegalAccessException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.webp.HookWebp$1", "oru", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                            }
                                        }
                                    }
                                }
                                Runnable runnable3 = this.b;
                                if (runnable3 != null) {
                                    runnable3.run();
                                }
                            }

                            {
                                this.a = c1239430iFW;
                                this.b = runnable;
                            }
                        });
                    }
                }
            } catch (Exception unused) {
            }
        }
        animatedDrawable2.com_facebook_fresco_animation_drawable_AnimatedDrawable2__start$___twin___();
    }

    public void setAnimationBackend(AnimationBackend animationBackend) {
        this.mAnimationBackend = animationBackend;
        if (animationBackend != null) {
            this.mFrameScheduler = new C1890960zCN(animationBackend, 0);
            animationBackend.setBounds(getBounds());
            DrawableProperties drawableProperties = this.mDrawableProperties;
            if (drawableProperties != null) {
                drawableProperties.applyTo(this);
            }
        }
        this.mFrameScheduler = createSchedulerForBackendAndDelayMethod(this.mAnimationBackend, null, 0, this.mImageFormat);
        stop();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        long jMax;
        long jLIZ;
        if (this.mAnimationBackend != null && this.mFrameScheduler != null) {
            long jNow = now();
            if (this.mIsRunning) {
                jMax = (jNow - this.mStartTimeMs) + this.mFrameSchedulingOffsetMs;
            } else {
                jMax = Math.max(this.mLastFrameAnimationTimeMs, 0L);
            }
            int iLIZJ = this.mFrameScheduler.LIZJ(jMax, this.mLastFrameAnimationTimeMs);
            if (iLIZJ == -1) {
                iLIZJ = this.mAnimationBackend.getFrameCount() - 1;
                this.mAnimationListener.onAnimationStop(this);
                this.mIsRunning = false;
            } else if (iLIZJ == 0 && this.mLastDrawnFrameNumber != -1 && jNow >= this.mExpectedRenderTimeMs) {
                this.mAnimationListener.onAnimationRepeat(this);
            }
            if (this.mAnimationBackend.drawFrame(this, canvas, iLIZJ)) {
                this.mAnimationListener.onAnimationFrame(this, iLIZJ);
                this.mLastDrawnFrameNumber = iLIZJ;
            } else {
                onFrameDropped();
            }
            long jNow2 = now();
            if (this.mIsRunning) {
                this.mFrameScheduler.setStartTime(this.mStartTimeMs);
                jLIZ = this.mFrameScheduler.LIZ(jNow2 - this.mStartTimeMs);
                if (jLIZ != -1) {
                    scheduleNextFrame(this.mFrameSchedulingDelayMs + jLIZ);
                } else {
                    this.mAnimationListener.onAnimationStop(this);
                    this.mIsRunning = false;
                }
            } else {
                jLIZ = -1;
            }
            InterfaceC1891030zCU interfaceC1891030zCU = this.mDrawListener;
            if (interfaceC1891030zCU != null) {
                interfaceC1891030zCU.LIZ(this.mIsRunning, jNow, jNow2, jLIZ);
            }
            this.mLastFrameAnimationTimeMs = jMax;
        }
    }

    public AnimatedDrawable2(AnimationBackend animationBackend, Object obj) {
        this.mLoopCount = -1000;
        this.mImageFormat = ImageFormat.UNKNOWN;
        this.mFrameSchedulingDelayMs = 8L;
        this.mAnimationListener = NO_OP_LISTENER;
        this.mInvalidateRunnable = new Runnable() { // from class: X.0zCO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimatedDrawable2 animatedDrawable2 = this.a;
                animatedDrawable2.unscheduleSelf(animatedDrawable2.mInvalidateRunnable);
                this.a.invalidateSelf();
            }
        };
        this.mAnimationBackend = animationBackend;
        this.mFrameScheduler = createSchedulerForBackendAndDelayMethod(animationBackend, obj, 0, this.mImageFormat);
        this.mDecodeContext = obj;
    }

    public void updateDrawable(AnimationBackend animationBackend, Object obj, int i) {
        this.mAnimationBackend = animationBackend;
        if (this.mFrameScheduler != null) {
            InterfaceC1890990zCQ interfaceC1890990zCQCreateSchedulerForBackendAndDelayMethod = createSchedulerForBackendAndDelayMethod(animationBackend, obj, i, this.mImageFormat);
            InterfaceC1890990zCQ interfaceC1890990zCQLJ = this.mFrameScheduler.LJ(interfaceC1890990zCQCreateSchedulerForBackendAndDelayMethod);
            if (interfaceC1890990zCQLJ != null) {
                interfaceC1890990zCQCreateSchedulerForBackendAndDelayMethod = interfaceC1890990zCQLJ;
            }
            this.mFrameScheduler = interfaceC1890990zCQCreateSchedulerForBackendAndDelayMethod;
        }
    }

    public static InterfaceC1890990zCQ createSchedulerForBackendAndDelayMethod(AnimationBackend animationBackend, Object obj, int i, ImageFormat imageFormat) {
        InterfaceC1890990zCQ interfaceC1890990zCQLIZ;
        if (animationBackend == null) {
            return null;
        }
        if (DefaultImageFormats.isHeifFormatAnimated(imageFormat) && !ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled() && !ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled()) {
            return new C1890980zCP(animationBackend, i);
        }
        InterfaceC1877650yqu interfaceC1877650yqu = sFrameSchedulerFactory;
        if (interfaceC1877650yqu != null && (interfaceC1890990zCQLIZ = interfaceC1877650yqu.LIZ(animationBackend, obj, i, imageFormat)) != null) {
            return interfaceC1890990zCQLIZ;
        }
        if (DefaultImageFormats.isHeifFormatAnimated(imageFormat) && (ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled() || ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled())) {
            return new C1890980zCP(animationBackend, i);
        }
        return new C1890960zCN(animationBackend, i);
    }

    private InterfaceC1890990zCQ newPrivateFrameScheduler(AnimationBackend animationBackend, Object obj, int i, ImageFormat imageFormat, InterfaceC1877650yqu interfaceC1877650yqu) {
        if (animationBackend == null || interfaceC1877650yqu == null) {
            return null;
        }
        return interfaceC1877650yqu.LIZ(animationBackend, obj, i, imageFormat);
    }

    public AnimatedDrawable2(AnimationBackend animationBackend, Object obj, InterfaceC1890070zAw interfaceC1890070zAw, int i, ImageFormat imageFormat) {
        this.mLoopCount = -1000;
        this.mImageFormat = ImageFormat.UNKNOWN;
        this.mFrameSchedulingDelayMs = 8L;
        this.mAnimationListener = NO_OP_LISTENER;
        this.mInvalidateRunnable = new Runnable() { // from class: X.0zCO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimatedDrawable2 animatedDrawable2 = this.a;
                animatedDrawable2.unscheduleSelf(animatedDrawable2.mInvalidateRunnable);
                this.a.invalidateSelf();
            }
        };
        this.mAnimationBackend = animationBackend;
        this.mImageFormat = imageFormat;
        this.mFrameScheduler = createSchedulerForBackendAndDelayMethod(animationBackend, obj, i, imageFormat);
        this.mFrameCache = interfaceC1890070zAw;
        this.mDecodeStatus = i;
        this.mDecodeContext = obj;
    }
}
