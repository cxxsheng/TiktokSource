package com.ss.android.ugc.aweme.lancet;

import X.C1883800z0p;
import X.C1885250z3A;
import X.C1885260z3B;
import X.C198900iu;
import X.C2272091Dpk;
import X.C335901By;
import X.C337601Cp;
import X.C978530bSi;
import android.app.Activity;
import android.app.Application;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.util.DoubleReflector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.AbstractDataSource;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.FrescoInvalidateOptAB;
import com.ss.android.ugc.aweme.ab.ImageCacheActivityWhiteList;
import com.ss.android.ugc.aweme.ab.ImageOptAB;
import com.ss.android.ugc.aweme.ab.ImageQueueOptAB;
import com.ss.android.ugc.aweme.ab.ImageQueueThresholdAB;
import com.ss.android.ugc.aweme.ab.ImageQueueWatchDogGap;
import com.ss.android.ugc.aweme.ab.image.AnimCallBackAB;
import com.ss.android.ugc.aweme.ab.image.FrescoDetachOpt;
import com.ss.android.ugc.aweme.ab.image.ProgressUpdateOptAB;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes32.dex */
public class FrescoLancet {
    public static final Set<Integer> HASH_SET;
    public static Field mPendingReleasablesField = null;
    public static Field mVisibilityAggregatedField = null;
    public static volatile boolean replaceSet = false;
    public static Field sDiskCacheEnabledField = null;
    public static long sFrameDelay = 0;
    public static boolean sIsPostCommitRunnableFailed = false;
    public static Field sMemoryCacheEnabledField = null;
    public static final int sQueueSizeThreshold;
    public static volatile String sTopActivityName = "";
    public static final int sWatchDogTimeGap;
    public static boolean sIsDebug = false;
    public static final Thread sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static final ConcurrentLinkedQueue<Runnable> sMainQueue = new ConcurrentLinkedQueue<>();
    public static volatile AtomicBoolean sConsuming = new AtomicBoolean(false);
    public static volatile AtomicBoolean sHasAddRunnable = new AtomicBoolean(false);
    public static volatile AtomicBoolean sHasWatchDogMsg = new AtomicBoolean(false);

    public static class InvalidateRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public Drawable drawable;

        @Override // java.lang.Runnable
        public void run() {
            this.drawable.invalidateSelf();
        }

        public InvalidateRunnable(Drawable drawable) {
            this.drawable = drawable;
        }
    }

    public static void observeActivityLifecycle() {
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ss.android.ugc.aweme.lancet.FrescoLancet.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                FrescoLancet.sTopActivityName = activity.getClass().getSimpleName();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                FrescoLancet.sTopActivityName = activity.getClass().getSimpleName();
            }
        });
    }

    public void clearMemoryCaches() {
        boolean z = C337601Cp.LIZ;
        if (C337601Cp.LIZ) {
            Fresco.getImagePipeline().clearBitmapMemoryCaches();
        } else {
            Origin.callVoid();
        }
    }

    public static class ConsumeRunnable implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            Field field = FrescoLancet.sDiskCacheEnabledField;
            FrescoLancet.sConsuming.set(true);
            FrescoLancet.sHasAddRunnable.set(false);
            while (true) {
                Runnable runnablePoll = FrescoLancet.sMainQueue.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                } else {
                    FrescoLancet.sConsuming.set(false);
                    FrescoLancet.sHasWatchDogMsg.set(false);
                    return;
                }
            }
        }
    }

    public static void ensureOnUiThread() {
        Activity topActivity;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (C198900iu.LIZ && (topActivity = ActivityStack.getTopActivity()) != null) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            if (ISearchService.Companion.LIZ(companion).LJLLJ(topActivity)) {
                return;
            }
        }
        Origin.callVoid();
    }

    public static void initPendingReleasablesField() {
        try {
            Field declaredField = DeferredReleaser.class.getDeclaredField("mPendingReleasables");
            mPendingReleasablesField = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            Field field = mPendingReleasablesField;
            declaredField2.setInt(field, field.getModifiers() & (-17));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fre4", "inpen1rel8fie", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FrescoLancet", "static initializer:", th);
        }
    }

    public void close() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (ImageOptAB.LIZIZ()) {
            HASH_SET.remove(Integer.valueOf(This.get().hashCode()));
        }
        Origin.callVoid();
    }

    public void notifyProgressUpdate() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
        } else if (!((Boolean) ProgressUpdateOptAB.LIZIZ.getValue()).booleanValue() || C335901By.LIZ.contains(sTopActivityName)) {
            Origin.callVoid();
        }
    }

    public void parseMetaData() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (ImageOptAB.LIZIZ()) {
            Integer numValueOf = Integer.valueOf(This.get().hashCode());
            Set<Integer> set = HASH_SET;
            if (!set.contains(numValueOf)) {
                Origin.callVoid();
                set.add(numValueOf);
                return;
            }
            return;
        }
        Origin.callVoid();
    }

    public static class WrappedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public Animatable animatable;
        public final Map extra;
        public String id;
        public Object imageInfo;
        public final ImageRequest imageRequest;
        public final boolean isFromOverload;
        public ArrayList<ControllerListener> mListeners;

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = new ArrayList(this.mListeners);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                    if (controllerListener != null) {
                        if (this.isFromOverload) {
                            if (controllerListener instanceof C1883800z0p) {
                                ((C1883800z0p) controllerListener).onFinalImageSet(this.id, this.imageInfo, this.animatable, this.imageRequest, this.extra);
                            }
                        } else {
                            controllerListener.onFinalImageSet(this.id, this.imageInfo, this.animatable);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre29", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }

        public WrappedRunnable(ArrayList<ControllerListener> arrayList, String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map, boolean z) {
            this.mListeners = arrayList;
            this.id = str;
            this.imageInfo = obj;
            this.animatable = animatable;
            this.imageRequest = imageRequest;
            this.extra = map;
            this.isFromOverload = z;
        }
    }

    static {
        Lazy lazy = ImageQueueThresholdAB.LIZ;
        sQueueSizeThreshold = ((Number) ImageQueueThresholdAB.LIZ.getValue()).intValue();
        Lazy lazy2 = ImageQueueWatchDogGap.LIZ;
        sWatchDogTimeGap = ((Number) ImageQueueWatchDogGap.LIZ.getValue()).intValue();
        replaceSet = false;
        initCacheField();
        initPendingReleasablesField();
        observeActivityLifecycle();
        HASH_SET = new HashSet();
        sIsPostCommitRunnableFailed = false;
        sFrameDelay = 10L;
    }

    public static void initCacheField() {
        try {
            Field declaredField = ImageRequest.class.getDeclaredField("mIsDiskCacheEnabled");
            sDiskCacheEnabledField = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            Field field = sDiskCacheEnabledField;
            declaredField2.setInt(field, field.getModifiers() & (-17));
            Field declaredField3 = ImageRequest.class.getDeclaredField("mIsMemoryCacheEnabled");
            sMemoryCacheEnabledField = declaredField3;
            declaredField3.setAccessible(true);
            Field field2 = sMemoryCacheEnabledField;
            declaredField2.setInt(field2, field2.getModifiers() & (-17));
            Field field3 = DoubleReflector.getField(ImageView.class, "sCompatDrawableVisibilityDispatch");
            mVisibilityAggregatedField = field3;
            field3.setAccessible(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fre4", "incafie", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("FrescoLancet", "static initializer initCacheField error ", th);
        }
    }

    public boolean isImageRequestDiskCacheEnabled() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (((ImageRequestBuilder) This.get()).getCustomCacheName() != null) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (C1885260z3B.LIZ) {
            String[] strArr = ImageCacheActivityWhiteList.LIZ;
            if (ImageCacheActivityWhiteList.LIZ(sTopActivityName)) {
                return false;
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public boolean isMemoryCacheEnabled() {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (((ImageRequestBuilder) This.get()).getCustomCacheName() != null) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (C1885260z3B.LIZIZ) {
            String[] strArr = ImageCacheActivityWhiteList.LIZ;
            if (ImageCacheActivityWhiteList.LIZ(sTopActivityName)) {
                return false;
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public static long subtractFrameDelay(long j) {
        long j2 = sFrameDelay;
        if (j <= j2) {
            return 0L;
        }
        return j - j2;
    }

    public void execute(Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (!((Boolean) ImageQueueOptAB.LIZ.getValue()).booleanValue()) {
            Origin.callVoid();
            return;
        }
        if (ThreadMethodProxy.currentThread() == sMainThread) {
            runnable.run();
            return;
        }
        ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = sMainQueue;
        concurrentLinkedQueue.add(runnable);
        if (sConsuming.get() || sHasAddRunnable.get()) {
            return;
        }
        if (sHasWatchDogMsg.get()) {
            if (concurrentLinkedQueue.size() < sQueueSizeThreshold) {
                return;
            }
            sHasAddRunnable.set(true);
            ThreadUtils.runOnUiThread(new ConsumeRunnable());
            return;
        }
        sHasWatchDogMsg.set(true);
        ThreadUtils.LIZJ(sWatchDogTimeGap, new ConsumeRunnable());
    }

    public void invalidateDrawable(Drawable drawable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            Origin.callVoid();
            return;
        }
        if (((Boolean) FrescoInvalidateOptAB.LIZIZ.getValue()).booleanValue() && !sIsPostCommitRunnableFailed) {
            if (!C2272091Dpk.LIZIZ(Choreographer.getInstance(), new InvalidateRunnable((Drawable) This.get()))) {
                sIsPostCommitRunnableFailed = true;
                Origin.callVoid();
                return;
            }
            return;
        }
        Origin.callVoid();
    }

    public void onVisibilityAggregated(boolean z) throws IllegalAccessException, IllegalArgumentException {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (((Number) FrescoDetachOpt.LIZ.getValue()).intValue() == 1 && !z) {
            try {
                Field field = mVisibilityAggregatedField;
                if (field != null) {
                    field.setBoolean(This.get(), true);
                }
                Origin.callVoid();
                Field field2 = mVisibilityAggregatedField;
                if (field2 != null) {
                    field2.setBoolean(This.get(), false);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre4", "ovis1agg", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        Origin.callVoid();
    }

    public void scheduleDeferredRelease(DeferredReleaser.Releasable releasable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (C198900iu.LIZ && !replaceSet) {
            synchronized (this) {
                if (!replaceSet) {
                    replaceSet = true;
                    try {
                        mPendingReleasablesField.set(This.get(), new CopyOnWriteArraySet());
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.fre4", "sch3def2rel", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        ALog.e("FrescoLancet", "scheduleDeferredRelease init: ", e);
                    }
                }
            }
        }
        Origin.callVoid();
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (AnimCallBackAB.LIZ()) {
            Origin.callVoid();
            return;
        }
        if (C1885250z3A.LIZ((View) This.get(), drawable) && runnable != null) {
            if (AnimCallBackAB.LIZIZ()) {
                if (sIsPostCommitRunnableFailed) {
                    Origin.callVoid();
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

    public synchronized void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
        } else if (!ImageOptAB.LIZ()) {
            Origin.callVoid();
        } else {
            UiThreadImmediateExecutorService.getInstance().execute(new WrappedRunnable((ArrayList) This.getField("mListeners"), str, obj, animatable, null, null, false));
        }
    }

    public DataSource<Void> prefetchToDiskCache(ImageRequest imageRequest, Object obj, Priority priority) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return (DataSource) Origin.call();
        }
        boolean z = C1885260z3B.LIZ;
        if (C1885260z3B.LIZ) {
            try {
                sDiskCacheEnabledField.setBoolean(imageRequest, true);
                sMemoryCacheEnabledField.setBoolean(imageRequest, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.fre4", "pre3tdis3ca", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("FrescoLancet", "prefetchToDiskCache error", th);
            }
        }
        return (DataSource) Origin.call();
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        if (AnimCallBackAB.LIZ()) {
            Origin.callVoid();
            return;
        }
        if (C1885250z3A.LIZ((View) This.get(), drawable) && runnable != null) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (AnimCallBackAB.LIZIZ()) {
                if (sIsPostCommitRunnableFailed) {
                    Origin.callVoid();
                    return;
                } else {
                    if (C2272091Dpk.LIZJ(Choreographer.getInstance(), runnable, subtractFrameDelay(jUptimeMillis))) {
                        return;
                    }
                    Ensure.ensureNotReachHere("postCommitRunnableDelay failed");
                    sIsPostCommitRunnableFailed = true;
                    Origin.callVoid();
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

    public void notifyDataSubscriber(DataSubscriber dataSubscriber, Executor executor, boolean z, boolean z2) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
            return;
        }
        AbstractDataSource abstractDataSource = (AbstractDataSource) This.get();
        if (ImageOptAB.LIZ() && !(dataSubscriber instanceof BaseBitmapDataSubscriber)) {
            if (z) {
                dataSubscriber.onFailure(abstractDataSource);
                return;
            } else if (z2) {
                dataSubscriber.onCancellation(abstractDataSource);
                return;
            } else {
                dataSubscriber.onNewResult(abstractDataSource);
                return;
            }
        }
        Origin.callVoid();
    }

    public void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            Origin.callVoid();
        } else if (!ImageOptAB.LIZ()) {
            Origin.callVoid();
        } else {
            UiThreadImmediateExecutorService.getInstance().execute(new WrappedRunnable((ArrayList) This.getField("mListeners"), str, obj, animatable, imageRequest, map, true));
        }
    }
}
