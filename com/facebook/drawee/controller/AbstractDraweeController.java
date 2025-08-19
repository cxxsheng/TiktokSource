package com.facebook.drawee.controller;

import X.C1141340fhJ;
import X.C1883840z0t;
import X.C1884800z2R;
import X.C1884810z2S;
import X.C1884850z2W;
import X.C1885020z2n;
import X.C2399681Iq3;
import X.C672190QIc;
import X.C787800UoZ;
import X.InterfaceC1884860z2X;
import X.InterfaceC1885680z3r;
import X.InterfaceC876020YIb;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.components.DraweeEventTracker;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.interfaces.SettableDraweeHierarchy;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public abstract class AbstractDraweeController<T, INFO> implements DraweeController, DeferredReleaser.Releasable, InterfaceC876020YIb, InterfaceC1885680z3r {
    public static final Class<?> TAG = AbstractDraweeController.class;
    public Object mCallerContext;
    public String mContentDescription;
    public ControllerListener<INFO> mControllerListener;
    public Drawable mControllerOverlay;
    public InterfaceC1884860z2X mControllerViewportVisibilityListener;
    public DataSource<T> mDataSource;
    public final DeferredReleaser mDeferredReleaser;
    public Drawable mDrawable;
    public T mFetchedImage;
    public C1884800z2R mGestureDetector;
    public boolean mHasFetchFailed;
    public String mId;
    public ImageRequest mImageRequest;
    public boolean mIsAttached;
    public boolean mIsRequestSubmitted;
    public boolean mIsVisibleInViewportHint;
    public boolean mRetainImageOnFailure;
    public boolean mRetainPreviousImageOnFailure;
    public C1884850z2W mRetryManager;
    public SettableDraweeHierarchy mSettableDraweeHierarchy;
    public C1141340fhJ mSizeDeterminer;
    public final Executor mUiThreadImmediateExecutor;
    public boolean isEnableHeaderBlurhash = true;
    public final DraweeEventTracker mEventTracker = DraweeEventTracker.newInstance();
    public boolean mJustConstructed = true;

    public abstract Drawable createDrawable(T t2);

    public T getCachedImage() {
        return null;
    }

    public abstract DataSource<T> getDataSource();

    public abstract INFO getImageInfo(T t2);

    public void onImageLoadedFromCacheImmediately(String str, T t2) {
    }

    public abstract void releaseDrawable(Drawable drawable);

    public abstract void releaseImage(T t2);

    public Object getCallerContext() {
        return this.mCallerContext;
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public String getContentDescription() {
        return this.mContentDescription;
    }

    public Drawable getControllerOverlay() {
        return this.mControllerOverlay;
    }

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    public C1884800z2R getGestureDetector() {
        return this.mGestureDetector;
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public DraweeHierarchy getHierarchy() {
        return this.mSettableDraweeHierarchy;
    }

    public String getId() {
        return this.mId;
    }

    public ImageRequest getImageRequest() {
        return this.mImageRequest;
    }

    public boolean isAttached() {
        return this.mIsAttached;
    }

    public boolean isEnableHeaderBlurhash() {
        return this.isEnableHeaderBlurhash;
    }

    public boolean isFetchFailed() {
        return this.mHasFetchFailed;
    }

    public boolean shouldHandleGesture() {
        return shouldRetryOnTap();
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public Animatable getAnimatable() {
        Object obj = this.mDrawable;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    public ControllerListener<INFO> getControllerListener() {
        ControllerListener<INFO> controllerListener = this.mControllerListener;
        if (controllerListener == null) {
            return BaseControllerListener.getNoOpListener();
        }
        return controllerListener;
    }

    public C1884850z2W getRetryManager() {
        if (this.mRetryManager == null) {
            this.mRetryManager = new C1884850z2W();
        }
        return this.mRetryManager;
    }

    private boolean shouldRetryOnTap() {
        C1884850z2W c1884850z2W;
        if (!this.mHasFetchFailed || (c1884850z2W = this.mRetryManager) == null || !c1884850z2W.LIZ || c1884850z2W.LIZJ >= c1884850z2W.LIZIZ) {
            return false;
        }
        return true;
    }

    public Uri getMainUri() {
        if (getImageRequest() != null) {
            return getImageRequest().getSourceUri();
        }
        return null;
    }

    @Override // X.InterfaceC876020YIb
    public boolean onClick() {
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.mId);
        }
        if (shouldRetryOnTap()) {
            this.mRetryManager.LIZJ++;
            this.mSettableDraweeHierarchy.reset();
            submitRequest();
            return true;
        }
        return false;
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public void onDetach() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeController#onDetach");
        }
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.mId);
        }
        this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_DETACH_CONTROLLER);
        this.mIsAttached = false;
        this.mDeferredReleaser.scheduleDeferredRelease(this);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
    public void release() {
        this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_RELEASE_CONTROLLER);
        C1884850z2W c1884850z2W = this.mRetryManager;
        if (c1884850z2W != null) {
            c1884850z2W.LIZJ = 0;
        }
        C1884800z2R c1884800z2R = this.mGestureDetector;
        if (c1884800z2R != null) {
            c1884800z2R.LIZJ = false;
            c1884800z2R.LIZLLL = false;
        }
        SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
        if (settableDraweeHierarchy != null) {
            settableDraweeHierarchy.reset();
        }
        releaseFetch();
    }

    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("isAttached", this.mIsAttached);
        stringHelper.add("isRequestSubmitted", this.mIsRequestSubmitted);
        stringHelper.add("hasFetchFailed", this.mHasFetchFailed);
        stringHelper.add("fetchedImage", getImageHash(this.mFetchedImage));
        stringHelper.add("events", this.mEventTracker.toString());
        return stringHelper.toString();
    }

    private void releaseFetch() {
        boolean z = this.mIsRequestSubmitted;
        this.mIsRequestSubmitted = false;
        this.mHasFetchFailed = false;
        DataSource<T> dataSource = this.mDataSource;
        if (dataSource != null) {
            dataSource.close();
            this.mDataSource = null;
        }
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            releaseDrawable(drawable);
        }
        if (this.mContentDescription != null) {
            this.mContentDescription = null;
        }
        this.mDrawable = null;
        T t2 = this.mFetchedImage;
        if (t2 != null) {
            logMessageAndImage(BuildConfig.BUILD_TYPE, t2);
            releaseImage(this.mFetchedImage);
            this.mFetchedImage = null;
        }
        if (z) {
            ControllerListener<INFO> controllerListener = getControllerListener();
            if (controllerListener instanceof BaseControllerListener) {
                ((BaseControllerListener) controllerListener).onRelease(this.mId, getImageRequest());
            }
            controllerListener.onRelease(this.mId);
        }
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public void onAttach() {
        String str;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeController#onAttach");
        }
        if (FLog.isLoggable(2)) {
            Class<?> cls = TAG;
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.mId;
            if (this.mIsRequestSubmitted) {
                str = "request already submitted";
            } else {
                str = "request needs submit";
            }
            FLog.v(cls, "controller %x %s: onAttach: %s", numValueOf, str2, str);
        }
        this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_ATTACH_CONTROLLER);
        Preconditions.checkNotNull(this.mSettableDraweeHierarchy);
        this.mDeferredReleaser.cancelDeferredRelease(this);
        this.mIsAttached = true;
        if (!this.mIsRequestSubmitted) {
            submitRequest();
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public void submitRequest() {
        ImageRequest imageRequest;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeController#submitRequest");
        }
        T cachedImage = getCachedImage();
        boolean zIsThumbImageCache = isThumbImageCache(cachedImage);
        if (cachedImage != null && !zIsThumbImageCache) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("AbstractDraweeController#submitRequest->cache");
            }
            this.mDataSource = null;
            this.mIsRequestSubmitted = true;
            this.mHasFetchFailed = false;
            this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_SUBMIT_CACHE_HIT);
            getControllerListener().onSubmit(this.mId, this.mCallerContext);
            onImageLoadedFromCacheImmediately(this.mId, cachedImage);
            onNewResultInternal(this.mId, this.mDataSource, cachedImage, 1.0f, true, true, true);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
                return;
            }
            return;
        }
        this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_DATASOURCE_SUBMIT);
        getControllerListener().onSubmit(this.mId, this.mCallerContext);
        this.mSettableDraweeHierarchy.setProgress(0.0f, true);
        this.mIsRequestSubmitted = true;
        this.mHasFetchFailed = false;
        this.mDataSource = getDataSource();
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.mId, Integer.valueOf(System.identityHashCode(this.mDataSource)));
        }
        final String str = this.mId;
        final boolean zHasResult = this.mDataSource.hasResult();
        BaseDataSubscriber<T> baseDataSubscriber = new BaseDataSubscriber<T>() { // from class: X.0z2Q
            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<T> dataSource) {
                C787800UoZ.removeListener(this.LIZJ.getMainUri());
            }

            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public final void onProgressUpdate(DataSource<T> dataSource) {
                boolean zIsFinished = dataSource.isFinished();
                this.LIZJ.onProgressUpdateInternal(str, dataSource, dataSource.getProgress(), zIsFinished);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<T> dataSource) {
                C787800UoZ.removeListener(this.LIZJ.getMainUri());
                this.LIZJ.onFailureInternal(str, dataSource, dataSource.getFailureCause(), true);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<T> dataSource) {
                boolean zHasResult2;
                boolean zIsFinished = dataSource.isFinished();
                boolean zHasMultipleResults = dataSource.hasMultipleResults();
                float progress = dataSource.getProgress();
                T result = dataSource.getResult();
                if (result != null) {
                    C787800UoZ.removeListener(this.LIZJ.getMainUri());
                    AbstractDraweeController abstractDraweeController = this.LIZJ;
                    String str2 = str;
                    if (ImagePipelineConfig.isWasImmediate()) {
                        zHasResult2 = dataSource.hasResult();
                    } else {
                        zHasResult2 = zHasResult;
                    }
                    abstractDraweeController.onNewResultInternal(str2, dataSource, result, progress, zIsFinished, zHasResult2, zHasMultipleResults);
                    return;
                }
                if (!zIsFinished) {
                    return;
                }
                C787800UoZ.removeListener(this.LIZJ.getMainUri());
                this.LIZJ.onFailureInternal(str, dataSource, new NullPointerException(), true);
            }
        };
        if (this.mImageRequest == null) {
            DataSource<T> dataSource = this.mDataSource;
            if (dataSource instanceof C1885020z2n) {
                Supplier<DataSource<T>> supplierLJFF = ((C1885020z2n) dataSource).LJFF();
                if (supplierLJFF instanceof AbstractDraweeControllerBuilder.c) {
                    Object objLIZ = ((AbstractDraweeControllerBuilder.c) supplierLJFF).LIZ();
                    if (this.mImageRequest == null && objLIZ != null) {
                        ImageRequest imageRequest2 = (ImageRequest) objLIZ;
                        this.mImageRequest = imageRequest2;
                        imageRequest2.setSizeDeterminer(this.mSizeDeterminer);
                    }
                }
            }
        }
        this.mDataSource.subscribe(baseDataSubscriber, this.mUiThreadImmediateExecutor);
        if ((C787800UoZ.isEnableBlurHash() || ((imageRequest = this.mImageRequest) != null && imageRequest.isUseSingleHeaderBlurhash())) && getMainUri() != null) {
            C787800UoZ.putListener(getMainUri(), new WeakReference(this));
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public void setContentDescription(String str) {
        this.mContentDescription = str;
    }

    public void setControllerViewportVisibilityListener(InterfaceC1884860z2X interfaceC1884860z2X) {
        this.mControllerViewportVisibilityListener = interfaceC1884860z2X;
    }

    public void setEnableHeaderBlurhash(boolean z) {
        this.isEnableHeaderBlurhash = z;
    }

    public void setImageRequest(ImageRequest imageRequest) {
        this.mImageRequest = imageRequest;
    }

    public void setRetainImageOnFailure(boolean z) {
        this.mRetainImageOnFailure = z;
    }

    public void setRetainPreviousImageOnFailure(boolean z) {
        this.mRetainPreviousImageOnFailure = z;
    }

    public void setSizeDeterminer(C1141340fhJ c1141340fhJ) {
        this.mSizeDeterminer = c1141340fhJ;
    }

    public int getImageHash(T t2) {
        return System.identityHashCode(t2);
    }

    public void setGestureDetector(C1884800z2R c1884800z2R) {
        this.mGestureDetector = c1884800z2R;
        if (c1884800z2R != null) {
            c1884800z2R.LIZ = this;
        }
    }

    public String getImageClass(T t2) {
        if (t2 != null) {
            return t2.getClass().getSimpleName();
        }
        return "<null>";
    }

    public void setControllerOverlay(Drawable drawable) {
        this.mControllerOverlay = drawable;
        SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
        if (settableDraweeHierarchy != null) {
            settableDraweeHierarchy.setControllerOverlay(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isThumbImageCache(T t2) {
        CloseableReference closeableReference;
        CloseableImage closeableImage;
        if ((t2 instanceof CloseableReference) && (closeableReference = (CloseableReference) t2) != null && (closeableReference.get() instanceof CloseableImage) && (closeableImage = (CloseableImage) closeableReference.get()) != null) {
            return closeableImage.isThumbCache();
        }
        return false;
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public void onViewportVisibilityHint(boolean z) {
        InterfaceC1884860z2X interfaceC1884860z2X = this.mControllerViewportVisibilityListener;
        if (interfaceC1884860z2X != null) {
            if (z) {
                if (!this.mIsVisibleInViewportHint) {
                    interfaceC1884860z2X.LIZ();
                }
            } else if (this.mIsVisibleInViewportHint) {
                interfaceC1884860z2X.LIZIZ();
            }
        }
        this.mIsVisibleInViewportHint = z;
    }

    public void removeControllerListener(ControllerListener<? super INFO> controllerListener) {
        Preconditions.checkNotNull(controllerListener);
        ControllerListener<INFO> controllerListener2 = this.mControllerListener;
        if (controllerListener2 instanceof C1883840z0t) {
            ((ForwardingControllerListener) controllerListener2).removeListener(controllerListener);
        } else if (controllerListener2 == controllerListener) {
            this.mControllerListener = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addControllerListener(ControllerListener<? super INFO> controllerListener) {
        Preconditions.checkNotNull(controllerListener);
        ControllerListener<INFO> controllerListener2 = this.mControllerListener;
        if (controllerListener2 instanceof C1883840z0t) {
            ((ForwardingControllerListener) controllerListener2).addListener(controllerListener);
            return;
        }
        if (controllerListener2 != null) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("AbstractDraweeController#createInternal");
            }
            ForwardingControllerListener<INFO> forwardingControllerListener = new ForwardingControllerListener<INFO>() { // from class: X.0z0t
                public static final /* synthetic */ int LIZ = 0;
            };
            forwardingControllerListener.addListener(controllerListener2);
            forwardingControllerListener.addListener(controllerListener);
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            this.mControllerListener = forwardingControllerListener;
            return;
        }
        this.mControllerListener = controllerListener;
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public void setHierarchy(DraweeHierarchy draweeHierarchy) {
        DraweeEventTracker.Event event;
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.mId, draweeHierarchy);
        }
        DraweeEventTracker draweeEventTracker = this.mEventTracker;
        if (draweeHierarchy != null) {
            event = DraweeEventTracker.Event.ON_SET_HIERARCHY;
        } else {
            event = DraweeEventTracker.Event.ON_CLEAR_HIERARCHY;
        }
        draweeEventTracker.recordEvent(event);
        if (this.mIsRequestSubmitted) {
            this.mDeferredReleaser.cancelDeferredRelease(this);
            release();
        }
        SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
        if (settableDraweeHierarchy != null) {
            settableDraweeHierarchy.setControllerOverlay(null);
            this.mSettableDraweeHierarchy = null;
        }
        if (draweeHierarchy != null) {
            Preconditions.checkArgument(draweeHierarchy instanceof SettableDraweeHierarchy);
            SettableDraweeHierarchy settableDraweeHierarchy2 = (SettableDraweeHierarchy) draweeHierarchy;
            this.mSettableDraweeHierarchy = settableDraweeHierarchy2;
            settableDraweeHierarchy2.setControllerOverlay(this.mControllerOverlay);
        }
    }

    @Override // com.facebook.drawee.interfaces.DraweeController
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC876020YIb interfaceC876020YIb;
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.mId, motionEvent);
        }
        C1884800z2R c1884800z2R = this.mGestureDetector;
        if (c1884800z2R == null) {
            return false;
        }
        if (!c1884800z2R.LIZJ && !shouldHandleGesture()) {
            return false;
        }
        C1884800z2R c1884800z2R2 = this.mGestureDetector;
        c1884800z2R2.getClass();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        c1884800z2R2.LIZJ = false;
                        c1884800z2R2.LIZLLL = false;
                    }
                } else if (Math.abs(motionEvent.getX() - c1884800z2R2.LJFF) > c1884800z2R2.LIZIZ || Math.abs(motionEvent.getY() - c1884800z2R2.LJI) > c1884800z2R2.LIZIZ) {
                    c1884800z2R2.LIZLLL = false;
                    return true;
                }
                return true;
            }
            c1884800z2R2.LIZJ = false;
            if (Math.abs(motionEvent.getX() - c1884800z2R2.LJFF) > c1884800z2R2.LIZIZ || Math.abs(motionEvent.getY() - c1884800z2R2.LJI) > c1884800z2R2.LIZIZ) {
                c1884800z2R2.LIZLLL = false;
            }
            if (c1884800z2R2.LIZLLL && motionEvent.getEventTime() - c1884800z2R2.LJ <= ViewConfiguration.getLongPressTimeout() && (interfaceC876020YIb = c1884800z2R2.LIZ) != null) {
                interfaceC876020YIb.onClick();
            }
            c1884800z2R2.LIZLLL = false;
            return true;
        }
        c1884800z2R2.LIZJ = true;
        c1884800z2R2.LIZLLL = true;
        c1884800z2R2.LJ = motionEvent.getEventTime();
        c1884800z2R2.LJFF = motionEvent.getX();
        c1884800z2R2.LJI = motionEvent.getY();
        return true;
    }

    public void initialize(String str, Object obj) {
        init(str, obj);
        this.mJustConstructed = false;
    }

    private boolean isExpectedDataSource(String str, DataSource<T> dataSource) {
        if (dataSource == null && this.mDataSource == null) {
            return true;
        }
        if (str.equals(this.mId) && dataSource == this.mDataSource && this.mIsRequestSubmitted) {
            return true;
        }
        return false;
    }

    private void logMessageAndFailure(String str, Throwable th) {
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.mId, str, th);
        }
    }

    private void logMessageAndImage(String str, T t2) {
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.mId, str, getImageClass(t2), Integer.valueOf(getImageHash(t2)));
        }
    }

    @Override // X.InterfaceC1885680z3r
    public long onBlurHashReady(String str, C1884810z2S c1884810z2S) {
        int width;
        float punch;
        boolean z;
        if (!this.isEnableHeaderBlurhash) {
            return 0L;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        C672190QIc c672190QIc = new C672190QIc();
        int height = 50;
        if (c1884810z2S == null) {
            width = 50;
        } else {
            width = c1884810z2S.getWidth();
            height = c1884810z2S.getHeight();
        }
        if (c1884810z2S == null) {
            punch = 1.0f;
        } else {
            punch = c1884810z2S.getPunch();
        }
        if (c1884810z2S != null && !c1884810z2S.isUseCache()) {
            z = false;
        } else {
            z = true;
        }
        Bitmap bitmapDecode = c672190QIc.decode(str, width, height, punch, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbstractDraweeController, onBlurHashReady2: currentThread is = ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", decode blurhash cost time is ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        FLog.d("blurhash", StringBuilderCache.release(sb));
        if (bitmapDecode != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapDecode);
            if (getHierarchy() instanceof GenericDraweeHierarchy) {
                ((GenericDraweeHierarchy) getHierarchy()).setPlaceholderImage(bitmapDrawable, ScalingUtils.ScaleType.FIT_XY);
            }
        }
        return SystemClock.uptimeMillis() - jUptimeMillis;
    }

    private synchronized void init(String str, Object obj) {
        DeferredReleaser deferredReleaser;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeController#init");
        }
        this.mEventTracker.recordEvent(DraweeEventTracker.Event.ON_INIT_CONTROLLER);
        if (!this.mJustConstructed && (deferredReleaser = this.mDeferredReleaser) != null) {
            deferredReleaser.cancelDeferredRelease(this);
        }
        this.mIsAttached = false;
        this.mIsVisibleInViewportHint = false;
        releaseFetch();
        this.mRetainImageOnFailure = false;
        C1884850z2W c1884850z2W = this.mRetryManager;
        if (c1884850z2W != null) {
            c1884850z2W.LIZ = false;
            c1884850z2W.LIZIZ = 4;
            c1884850z2W.LIZJ = 0;
        }
        C1884800z2R c1884800z2R = this.mGestureDetector;
        if (c1884800z2R != null) {
            c1884800z2R.LIZ = null;
            c1884800z2R.LIZJ = false;
            c1884800z2R.LIZLLL = false;
            c1884800z2R.LIZ = this;
        }
        ControllerListener<INFO> controllerListener = this.mControllerListener;
        if (controllerListener instanceof C1883840z0t) {
            ((C1883840z0t) controllerListener).clearListeners();
        } else {
            this.mControllerListener = null;
        }
        this.mControllerViewportVisibilityListener = null;
        SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
        if (settableDraweeHierarchy != null) {
            if (!this.mRetainPreviousImageOnFailure) {
                settableDraweeHierarchy.reset();
            }
            this.mSettableDraweeHierarchy.setControllerOverlay(null);
            this.mSettableDraweeHierarchy = null;
        }
        this.mControllerOverlay = null;
        if (FLog.isLoggable(2)) {
            FLog.v(TAG, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.mId, str);
        }
        this.mId = str;
        this.mCallerContext = obj;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public void initialize(String str, Object obj, ImageRequest imageRequest) {
        this.mImageRequest = imageRequest;
        init(str, obj);
        this.mJustConstructed = false;
    }

    public AbstractDraweeController(DeferredReleaser deferredReleaser, Executor executor, String str, Object obj) {
        this.mDeferredReleaser = deferredReleaser;
        this.mUiThreadImmediateExecutor = executor;
        init(str, obj);
    }

    public void onProgressUpdateInternal(String str, DataSource<T> dataSource, float f, boolean z) {
        if (!isExpectedDataSource(str, dataSource)) {
            logMessageAndFailure("ignore_old_datasource @ onProgress", null);
            dataSource.close();
        } else if (!z) {
            this.mSettableDraweeHierarchy.setProgress(f, false);
        }
    }

    public void onFailureInternal(String str, DataSource<T> dataSource, Throwable th, boolean z) {
        DraweeEventTracker.Event event;
        Drawable drawable;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeController#onFailureInternal");
        }
        if (!isExpectedDataSource(str, dataSource)) {
            logMessageAndFailure("ignore_old_datasource @ onFailure", th);
            dataSource.close();
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
                return;
            }
            return;
        }
        DraweeEventTracker draweeEventTracker = this.mEventTracker;
        if (z) {
            event = DraweeEventTracker.Event.ON_DATASOURCE_FAILURE;
        } else {
            event = DraweeEventTracker.Event.ON_DATASOURCE_FAILURE_INT;
        }
        draweeEventTracker.recordEvent(event);
        if (z) {
            logMessageAndFailure("final_failed @ onFailure", th);
            this.mDataSource = null;
            this.mHasFetchFailed = true;
            if (this.mRetainImageOnFailure && (drawable = this.mDrawable) != null) {
                this.mSettableDraweeHierarchy.setImage(drawable, 1.0f, true);
            } else if (shouldRetryOnTap()) {
                this.mSettableDraweeHierarchy.setRetry(th);
            } else {
                this.mSettableDraweeHierarchy.setFailure(th);
            }
            ControllerListener<INFO> controllerListener = getControllerListener();
            if (controllerListener instanceof BaseControllerListener) {
                ((BaseControllerListener) controllerListener).onFailure(this.mId, getImageRequest(), th);
            }
            controllerListener.onFailure(this.mId, th);
        } else {
            logMessageAndFailure("intermediate_failed @ onFailure", th);
            getControllerListener().onIntermediateImageFailed(this.mId, th);
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public void onNewResultInternal(String str, DataSource<T> dataSource, T t2, float f, boolean z, boolean z2, boolean z3) {
        DraweeEventTracker.Event event;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("AbstractDraweeController#onNewResultInternal");
            }
            if (!isExpectedDataSource(str, dataSource)) {
                logMessageAndImage("ignore_old_datasource @ onNewResult", t2);
                releaseImage(t2);
                dataSource.close();
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                    return;
                }
                return;
            }
            DraweeEventTracker draweeEventTracker = this.mEventTracker;
            if (z) {
                event = DraweeEventTracker.Event.ON_DATASOURCE_RESULT;
            } else {
                event = DraweeEventTracker.Event.ON_DATASOURCE_RESULT_INT;
            }
            draweeEventTracker.recordEvent(event);
            try {
                Drawable drawableCreateDrawable = createDrawable(t2);
                T t3 = this.mFetchedImage;
                Drawable drawable = this.mDrawable;
                this.mFetchedImage = t2;
                this.mDrawable = drawableCreateDrawable;
                HashMap map = new HashMap();
                map.put("drawableWidth", Integer.valueOf(drawableCreateDrawable.getIntrinsicWidth()));
                map.put("drawableHeight", Integer.valueOf(drawableCreateDrawable.getIntrinsicHeight()));
                map.put("scene_tag", this.mCallerContext);
                try {
                    if (z) {
                        logMessageAndImage("set_final_result @ onNewResult", t2);
                        this.mDataSource = null;
                        this.mSettableDraweeHierarchy.setImage(drawableCreateDrawable, 1.0f, z2);
                        ControllerListener<INFO> controllerListener = getControllerListener();
                        if (controllerListener instanceof BaseControllerListener) {
                            ((BaseControllerListener) controllerListener).onFinalImageSet(str, getImageInfo(t2), getAnimatable(), getImageRequest(), map);
                        }
                        controllerListener.onFinalImageSet(str, getImageInfo(t2), getAnimatable());
                    } else if (z3) {
                        logMessageAndImage("set_temporary_result @ onNewResult", t2);
                        this.mSettableDraweeHierarchy.setImage(drawableCreateDrawable, 1.0f, z2);
                        getControllerListener().onFinalImageSet(str, getImageInfo(t2), getAnimatable());
                    } else {
                        logMessageAndImage("set_intermediate_result @ onNewResult", t2);
                        this.mSettableDraweeHierarchy.setImage(drawableCreateDrawable, f, z2);
                        getControllerListener().onIntermediateImageSet(str, getImageInfo(t2));
                        if (getControllerListener() instanceof BaseControllerListener) {
                            ((BaseControllerListener) getControllerListener()).onIntermediateImageSet(str, getImageInfo(t2), getAnimatable());
                        }
                    }
                    if (C2399681Iq3.isTracing()) {
                        C2399681Iq3.endSection();
                    }
                } finally {
                    if (drawable != null && drawable != drawableCreateDrawable) {
                        releaseDrawable(drawable);
                    }
                    if (t3 != null && t3 != t2) {
                        logMessageAndImage("release_previous_result @ onNewResult", t3);
                        releaseImage(t3);
                    }
                }
            } catch (Exception e) {
                logMessageAndImage("drawable_failed @ onNewResult", t2);
                releaseImage(t2);
                onFailureInternal(str, dataSource, e, z);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
            }
        } catch (Throwable th) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            throw th;
        }
    }
}
