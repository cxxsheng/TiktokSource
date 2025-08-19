package com.lynx.tasm.ui.image;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.controller.ForwardingControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.interfaces.SettableDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequest;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public abstract class LynxAbstractDraweeController<T, INFO> implements DeferredReleaser.Releasable {
    public Object mCallerContext;
    public String mContentDescription;
    public ControllerListener<INFO> mControllerListener;
    public volatile DataSource<T> mDataSource;
    public final AsyncDeferredReleaser mDeferredReleaser;
    public Drawable mDrawable;
    public T mFetchedImage;
    public volatile boolean mHasFetchFailed;
    public String mId;
    public ImageRequest mImageRequest;
    public volatile boolean mIsAttached;
    public volatile boolean mIsRequestSubmitted;
    public boolean mJustConstructed = true;
    public String mRequestUrl;
    public boolean mRetainImageOnFailure;
    public boolean mRetainPreviousImageOnFailure;
    public SettableDraweeHierarchy mSettableDraweeHierarchy;
    public WeakReference<FlattenUIImage> mUI;
    public final Executor mUiThreadImmediateExecutor;

    public abstract Drawable createDrawable(T t2);

    public abstract DataSource<T> getDataSource();

    public abstract INFO getImageInfo(T t2);

    public boolean isSameImageRequest(DraweeController draweeController) {
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onViewportVisibilityHint(boolean z) {
    }

    public abstract void releaseDrawable(Drawable drawable);

    public abstract void releaseImage(T t2);

    public Object getCallerContext() {
        return this.mCallerContext;
    }

    public String getContentDescription() {
        return this.mContentDescription;
    }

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

    public boolean isFetchFailed() {
        return this.mHasFetchFailed;
    }

    @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
    public void release() {
        releaseFetch();
    }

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

    public void onAttach() {
        this.mDeferredReleaser.cancelDeferredRelease(this);
        this.mIsAttached = true;
        if (!this.mIsRequestSubmitted) {
            submitRequest();
        }
    }

    public void onDetach() {
        this.mIsAttached = false;
        this.mDeferredReleaser.scheduleDeferredRelease(this);
    }

    public void closeResource() {
        Drawable drawable = this.mDrawable;
        if (drawable != null) {
            releaseDrawable(drawable);
        }
        this.mDrawable = null;
        T t2 = this.mFetchedImage;
        if (t2 != null) {
            releaseImage(t2);
            this.mFetchedImage = null;
        }
    }

    private void releaseFetch() {
        boolean z = this.mIsRequestSubmitted;
        this.mIsRequestSubmitted = false;
        this.mHasFetchFailed = false;
        final DataSource<T> dataSource = this.mDataSource;
        this.mDataSource = null;
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.ui.image.LynxAbstractDraweeController.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DataSource dataSource2 = dataSource;
                if (dataSource2 != null) {
                    dataSource2.close();
                }
                LynxAbstractDraweeController.this.closeResource();
            }
        });
        if (this.mContentDescription != null) {
            this.mContentDescription = null;
        }
        if (z) {
            getControllerListener().onRelease(this.mId);
        }
    }

    public String toString() {
        Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
        stringHelper.add("isAttached", this.mIsAttached);
        stringHelper.add("isRequestSubmitted", this.mIsRequestSubmitted);
        stringHelper.add("hasFetchFailed", this.mHasFetchFailed);
        stringHelper.add("fetchedImage", getImageHash(this.mFetchedImage));
        return stringHelper.toString();
    }

    public void submitRequest() {
        getControllerListener().onSubmit(this.mId, this.mCallerContext);
        this.mIsRequestSubmitted = true;
        this.mHasFetchFailed = false;
        DataSource<T> dataSource = getDataSource();
        this.mDataSource = dataSource;
        final String str = this.mId;
        if (dataSource != null) {
            final boolean zHasResult = dataSource.hasResult();
            dataSource.subscribe(new BaseDataSubscriber<T>() { // from class: com.lynx.tasm.ui.image.LynxAbstractDraweeController.2
                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onFailureImpl(DataSource<T> dataSource2) {
                    LynxAbstractDraweeController.this.onFailureInternal(str, dataSource2, dataSource2.getFailureCause(), true);
                }

                @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                public void onProgressUpdate(DataSource<T> dataSource2) {
                    boolean zIsFinished = dataSource2.isFinished();
                    LynxAbstractDraweeController.this.onProgressUpdateInternal(str, dataSource2, dataSource2.getProgress(), zIsFinished);
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onNewResultImpl(DataSource<T> dataSource2) {
                    boolean zIsFinished = dataSource2.isFinished();
                    float progress = dataSource2.getProgress();
                    T result = dataSource2.getResult();
                    if (result != null) {
                        LynxAbstractDraweeController.this.onNewResultInternal(str, dataSource2, result, progress, zIsFinished, zHasResult);
                    } else {
                        if (!zIsFinished) {
                            return;
                        }
                        LynxAbstractDraweeController.this.onFailureInternal(str, dataSource2, new NullPointerException(), true);
                    }
                }
            }, this.mUiThreadImmediateExecutor);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request after dataSource release url= ");
            sb.append(this.mRequestUrl);
            LLog.i("LynxImage", StringBuilderCache.release(sb));
        }
    }

    public void setContentDescription(String str) {
        this.mContentDescription = str;
    }

    public void setImageRequest(ImageRequest imageRequest) {
        this.mImageRequest = imageRequest;
    }

    public void setRequestUrl(String str) {
        this.mRequestUrl = str;
    }

    public void setRetainImageOnFailure(boolean z) {
        this.mRetainImageOnFailure = z;
    }

    public void setRetainPreviousImageOnFailure(boolean z) {
        this.mRetainPreviousImageOnFailure = z;
    }

    public void setUI(WeakReference<FlattenUIImage> weakReference) {
        this.mUI = weakReference;
    }

    public int getImageHash(T t2) {
        return System.identityHashCode(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addControllerListener(ControllerListener<? super INFO> controllerListener) {
        ControllerListener<INFO> controllerListener2 = this.mControllerListener;
        if (controllerListener2 instanceof InternalForwardingListener) {
            ((ForwardingControllerListener) controllerListener2).addListener(controllerListener);
        } else if (controllerListener2 != null) {
            this.mControllerListener = InternalForwardingListener.createInternal(controllerListener2, controllerListener);
        } else {
            this.mControllerListener = controllerListener;
        }
    }

    public void removeControllerListener(ControllerListener<? super INFO> controllerListener) {
        ControllerListener<INFO> controllerListener2 = this.mControllerListener;
        if (controllerListener2 instanceof InternalForwardingListener) {
            ((ForwardingControllerListener) controllerListener2).removeListener(controllerListener);
        } else if (controllerListener2 == controllerListener) {
            this.mControllerListener = null;
        }
    }

    public void setHierarchy(DraweeHierarchy draweeHierarchy) {
        if (this.mIsRequestSubmitted) {
            this.mDeferredReleaser.cancelDeferredRelease(this);
            release();
        }
        if (this.mSettableDraweeHierarchy != null) {
            this.mSettableDraweeHierarchy = null;
        }
        if (draweeHierarchy != null) {
            Preconditions.checkArgument(draweeHierarchy instanceof SettableDraweeHierarchy);
            this.mSettableDraweeHierarchy = (SettableDraweeHierarchy) draweeHierarchy;
        }
    }

    public void initialize(String str, Object obj) {
        init(str, obj);
        this.mJustConstructed = false;
    }

    public static class InternalForwardingListener<INFO> extends ForwardingControllerListener<INFO> {
        public static <INFO> InternalForwardingListener<INFO> createInternal(ControllerListener<? super INFO> controllerListener, ControllerListener<? super INFO> controllerListener2) {
            InternalForwardingListener<INFO> internalForwardingListener = new InternalForwardingListener<>();
            internalForwardingListener.addListener(controllerListener);
            internalForwardingListener.addListener(controllerListener2);
            return internalForwardingListener;
        }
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

    private void init(String str, Object obj) {
        AsyncDeferredReleaser asyncDeferredReleaser;
        if (!this.mJustConstructed && (asyncDeferredReleaser = this.mDeferredReleaser) != null) {
            asyncDeferredReleaser.cancelDeferredRelease(this);
        }
        this.mIsAttached = false;
        releaseFetch();
        this.mRetainImageOnFailure = false;
        this.mControllerListener = null;
        if (this.mSettableDraweeHierarchy != null) {
            this.mSettableDraweeHierarchy = null;
        }
        this.mId = str;
        this.mCallerContext = obj;
    }

    private boolean checkCurrentUrlValidate(DataSource<T> dataSource, T t2) {
        FlattenUIImage flattenUIImage;
        WeakReference<FlattenUIImage> weakReference = this.mUI;
        if (weakReference != null && (flattenUIImage = weakReference.get()) != null && !TextUtils.equals(flattenUIImage.getSource(), this.mRequestUrl)) {
            if (t2 != null) {
                releaseImage(t2);
            }
            if (dataSource != null) {
                dataSource.close();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image check failed curUrl = ");
            sb.append(flattenUIImage.getSource());
            sb.append(" preUrl = ");
            sb.append(this.mRequestUrl);
            LLog.i("LynxImage", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    public void initialize(String str, Object obj, ImageRequest imageRequest) {
        this.mImageRequest = imageRequest;
        init(str, obj);
        this.mJustConstructed = false;
    }

    public LynxAbstractDraweeController(AsyncDeferredReleaser asyncDeferredReleaser, Executor executor, String str, Object obj) {
        this.mDeferredReleaser = asyncDeferredReleaser;
        this.mUiThreadImmediateExecutor = executor;
        init(str, obj);
    }

    public void onProgressUpdateInternal(String str, DataSource<T> dataSource, float f, boolean z) {
        SettableDraweeHierarchy settableDraweeHierarchy;
        if (!isExpectedDataSource(str, dataSource)) {
            dataSource.close();
        } else if (!z && (settableDraweeHierarchy = this.mSettableDraweeHierarchy) != null) {
            settableDraweeHierarchy.setProgress(f, false);
        }
    }

    public void onFailureInternal(String str, DataSource<T> dataSource, Throwable th, boolean z) {
        Drawable drawable;
        if (!isExpectedDataSource(str, dataSource)) {
            dataSource.close();
            return;
        }
        if (!checkCurrentUrlValidate(dataSource, null)) {
            return;
        }
        if (z) {
            this.mDataSource = null;
            this.mHasFetchFailed = true;
            SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
            if (settableDraweeHierarchy != null) {
                if (this.mRetainImageOnFailure && (drawable = this.mDrawable) != null) {
                    settableDraweeHierarchy.setImage(drawable, 1.0f, true);
                } else {
                    settableDraweeHierarchy.setFailure(th);
                }
            }
            getControllerListener().onFailure(this.mId, th);
            return;
        }
        getControllerListener().onIntermediateImageFailed(this.mId, th);
    }

    public void onNewResultInternal(String str, DataSource<T> dataSource, T t2, float f, boolean z, boolean z2) {
        if (!isExpectedDataSource(str, dataSource)) {
            releaseImage(t2);
            dataSource.close();
            return;
        }
        if (!checkCurrentUrlValidate(dataSource, t2)) {
            return;
        }
        try {
            Drawable drawableCreateDrawable = createDrawable(t2);
            T t3 = this.mFetchedImage;
            Drawable drawable = this.mDrawable;
            this.mFetchedImage = t2;
            this.mDrawable = drawableCreateDrawable;
            try {
                if (z) {
                    this.mDataSource = null;
                    SettableDraweeHierarchy settableDraweeHierarchy = this.mSettableDraweeHierarchy;
                    if (settableDraweeHierarchy != null) {
                        settableDraweeHierarchy.setImage(drawableCreateDrawable, 1.0f, z2);
                    }
                    getControllerListener().onFinalImageSet(str, getImageInfo(t2), getAnimatable());
                } else {
                    SettableDraweeHierarchy settableDraweeHierarchy2 = this.mSettableDraweeHierarchy;
                    if (settableDraweeHierarchy2 != null) {
                        settableDraweeHierarchy2.setImage(drawableCreateDrawable, f, z2);
                    }
                    getControllerListener().onIntermediateImageSet(str, getImageInfo(t2));
                }
            } finally {
                if (drawable != null && drawable != drawableCreateDrawable) {
                    releaseDrawable(drawable);
                }
                if (t3 != null && t3 != t2) {
                    releaseImage(t3);
                }
            }
        } catch (Exception e) {
            releaseImage(t2);
            onFailureInternal(str, dataSource, e, z);
        }
    }
}
