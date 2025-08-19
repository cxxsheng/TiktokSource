package com.facebook.drawee.controller;

import X.C1884110z1K;
import X.C1884800z2R;
import X.C1885010z2m;
import X.C1889150z9S;
import X.C2399681Iq3;
import X.InterfaceC1884860z2X;
import X.InterfaceC1885390z3O;
import android.content.Context;
import android.graphics.drawable.Animatable;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes32.dex */
public abstract class AbstractDraweeControllerBuilder<BUILDER extends AbstractDraweeControllerBuilder<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> implements SimpleDraweeControllerBuilder {
    public boolean mAutoPlayAnimations;
    public final Set<ControllerListener> mBoundControllerListeners;
    public Object mCallerContext;
    public String mContentDescription;
    public final Context mContext;
    public ControllerListener<? super INFO> mControllerListener;
    public InterfaceC1884860z2X mControllerViewportVisibilityListener;
    public Supplier<DataSource<IMAGE>> mDataSourceSupplier;
    public InterfaceC1885390z3O mDraweePlaceHolderConfig;
    public boolean mEnableHeaderBlurhash = true;
    public Set<ControllerListener> mGlobalControllerListeners;
    public REQUEST mImageRequest;
    public boolean mKeepFirstAvailableRequest;
    public REQUEST mLowResImageRequest;
    public REQUEST[] mMultiImageRequests;
    public DraweeController mOldController;
    public boolean mRetainImageOnFailure;
    public boolean mRetainPreviousImageOnFailure;
    public boolean mTapToRetryEnabled;
    public boolean mTryCacheOnlyFirst;
    public static final ControllerListener<Object> sAutoPlayAnimationsListener = new BaseControllerListener<Object>() { // from class: X.0z0h
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener
        public final void onIntermediateImageSet(String str, Object obj, Animatable animatable) {
            super.onIntermediateImageSet(str, obj, animatable);
            if (animatable != null && !animatable.isRunning()) {
                animatable.start();
            }
        }
    };
    public static final NullPointerException NO_REQUEST_EXCEPTION = new NullPointerException("No image request was specified!");
    public static final AtomicLong sIdCounter = new AtomicLong();

    public enum CacheLevel {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    public abstract class c<D> implements Supplier<DataSource<IMAGE>> {
        public abstract REQUEST LIZ();
    }

    public abstract DataSource<IMAGE> getDataSourceForRequest(DraweeController draweeController, String str, REQUEST request, Object obj, CacheLevel cacheLevel);

    public final BUILDER getThis() {
        return this;
    }

    public abstract AbstractDraweeController obtainController();

    public abstract BUILDER transMultiImageRequestsToImageRequest(REQUEST[] requestArr, boolean z);

    public boolean getAutoPlayAnimations() {
        return this.mAutoPlayAnimations;
    }

    public Object getCallerContext() {
        return this.mCallerContext;
    }

    public String getContentDescription() {
        return this.mContentDescription;
    }

    public Context getContext() {
        return this.mContext;
    }

    public ControllerListener<? super INFO> getControllerListener() {
        return this.mControllerListener;
    }

    public InterfaceC1884860z2X getControllerViewportVisibilityListener() {
        return this.mControllerViewportVisibilityListener;
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplier() {
        return this.mDataSourceSupplier;
    }

    public InterfaceC1885390z3O getDraweePlaceHolderConfig() {
        return this.mDraweePlaceHolderConfig;
    }

    public boolean getEnableHeaderBlurhash() {
        return this.mEnableHeaderBlurhash;
    }

    public REQUEST[] getFirstAvailableImageRequests() {
        return this.mMultiImageRequests;
    }

    public REQUEST getImageRequest() {
        return this.mImageRequest;
    }

    public REQUEST getLowResImageRequest() {
        return this.mLowResImageRequest;
    }

    public DraweeController getOldController() {
        return this.mOldController;
    }

    public boolean getRetainImageOnFailure() {
        return this.mRetainImageOnFailure;
    }

    public boolean getRetainPreviousImageOnFailure() {
        return this.mRetainPreviousImageOnFailure;
    }

    public boolean getTapToRetryEnabled() {
        return this.mTapToRetryEnabled;
    }

    public boolean isKeepFirstAvailableRequest() {
        return this.mKeepFirstAvailableRequest;
    }

    public BUILDER reset() {
        init();
        getThis();
        return this;
    }

    public static String generateUniqueControllerId() {
        return String.valueOf(sIdCounter.getAndIncrement());
    }

    private void init() {
        this.mCallerContext = null;
        this.mImageRequest = null;
        this.mLowResImageRequest = null;
        this.mMultiImageRequests = null;
        this.mTryCacheOnlyFirst = true;
        this.mControllerListener = null;
        this.mControllerViewportVisibilityListener = null;
        this.mTapToRetryEnabled = false;
        this.mAutoPlayAnimations = false;
        this.mOldController = null;
        this.mContentDescription = null;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public AbstractDraweeController build() {
        REQUEST[] requestArr;
        REQUEST request;
        validate();
        if (this.mImageRequest == null && this.mMultiImageRequests == null && (request = this.mLowResImageRequest) != null) {
            this.mImageRequest = request;
            this.mLowResImageRequest = null;
        }
        if (C1889150z9S.isMultiUrlCacheOpt() && this.mImageRequest == null && (requestArr = this.mMultiImageRequests) != null && requestArr.length > 0) {
            this.mImageRequest = requestArr[0];
        }
        return buildController();
    }

    public AbstractDraweeController buildController() {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("AbstractDraweeControllerBuilder#buildController");
        }
        AbstractDraweeController abstractDraweeControllerObtainController = obtainController();
        abstractDraweeControllerObtainController.setRetainImageOnFailure(getRetainImageOnFailure());
        abstractDraweeControllerObtainController.setContentDescription(getContentDescription());
        abstractDraweeControllerObtainController.setControllerViewportVisibilityListener(getControllerViewportVisibilityListener());
        maybeBuildAndSetRetryManager(abstractDraweeControllerObtainController);
        maybeAttachListeners(abstractDraweeControllerObtainController);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        abstractDraweeControllerObtainController.setEnableHeaderBlurhash(this.mEnableHeaderBlurhash);
        return abstractDraweeControllerObtainController;
    }

    public void validate() {
        boolean z;
        boolean z2 = false;
        if (this.mMultiImageRequests != null && this.mImageRequest != null) {
            z = false;
        } else {
            z = true;
        }
        Preconditions.checkState(z, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.mDataSourceSupplier == null || (this.mMultiImageRequests == null && this.mImageRequest == null && this.mLowResImageRequest == null)) {
            z2 = true;
        }
        Preconditions.checkState(z2, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    public void setGlobalControllerListeners(Set<ControllerListener> set) {
        this.mGlobalControllerListeners = set;
    }

    public BUILDER setAutoPlayAnimations(boolean z) {
        this.mAutoPlayAnimations = z;
        getThis();
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public /* bridge */ /* synthetic */ SimpleDraweeControllerBuilder setCallerContext(Object obj) {
        setCallerContext(obj);
        return this;
    }

    public BUILDER setContentDescription(String str) {
        this.mContentDescription = str;
        getThis();
        return this;
    }

    public BUILDER setControllerListener(ControllerListener<? super INFO> controllerListener) {
        this.mControllerListener = controllerListener;
        getThis();
        return this;
    }

    public BUILDER setControllerViewportVisibilityListener(InterfaceC1884860z2X interfaceC1884860z2X) {
        this.mControllerViewportVisibilityListener = interfaceC1884860z2X;
        getThis();
        return this;
    }

    public BUILDER setDataSourceSupplier(Supplier<DataSource<IMAGE>> supplier) {
        this.mDataSourceSupplier = supplier;
        getThis();
        return this;
    }

    public BUILDER setDraweePlaceHolderConfig(InterfaceC1885390z3O interfaceC1885390z3O) {
        this.mDraweePlaceHolderConfig = interfaceC1885390z3O;
        getThis();
        return this;
    }

    public BUILDER setEnableHeaderBlurhash(boolean z) {
        this.mEnableHeaderBlurhash = z;
        getThis();
        return this;
    }

    public BUILDER setFirstAvailableImageRequests(REQUEST[] requestArr) {
        setFirstAvailableImageRequests(requestArr, true);
        return this;
    }

    public BUILDER setImageRequest(REQUEST request) {
        this.mImageRequest = request;
        getThis();
        return this;
    }

    public BUILDER setKeepFirstAvailableRequest(boolean z) {
        this.mKeepFirstAvailableRequest = z;
        getThis();
        return this;
    }

    public BUILDER setLowResImageRequest(REQUEST request) {
        this.mLowResImageRequest = request;
        getThis();
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public /* bridge */ /* synthetic */ SimpleDraweeControllerBuilder setOldController(DraweeController draweeController) {
        setOldController(draweeController);
        return this;
    }

    public BUILDER setRetainImageOnFailure(boolean z) {
        this.mRetainImageOnFailure = z;
        getThis();
        return this;
    }

    public BUILDER setRetainPreviousImageOnFailure(boolean z) {
        this.mRetainPreviousImageOnFailure = z;
        getThis();
        return this;
    }

    public BUILDER setTapToRetryEnabled(boolean z) {
        this.mTapToRetryEnabled = z;
        getThis();
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public BUILDER setCallerContext(Object obj) {
        this.mCallerContext = obj;
        getThis();
        return this;
    }

    @Override // com.facebook.drawee.interfaces.SimpleDraweeControllerBuilder
    public BUILDER setOldController(DraweeController draweeController) {
        this.mOldController = draweeController;
        getThis();
        return this;
    }

    public void maybeBuildAndSetGestureDetector(AbstractDraweeController abstractDraweeController) {
        if (abstractDraweeController.getGestureDetector() == null) {
            abstractDraweeController.setGestureDetector(new C1884800z2R(this.mContext));
        }
    }

    public void maybeBuildAndSetRetryManager(AbstractDraweeController abstractDraweeController) {
        if (!this.mTapToRetryEnabled) {
            return;
        }
        abstractDraweeController.getRetryManager().LIZ = this.mTapToRetryEnabled;
        maybeBuildAndSetGestureDetector(abstractDraweeController);
    }

    public void maybeAttachListeners(AbstractDraweeController abstractDraweeController) {
        Set<ControllerListener> set = this.mBoundControllerListeners;
        if (set != null) {
            Iterator<ControllerListener> it = set.iterator();
            while (it.hasNext()) {
                abstractDraweeController.addControllerListener(it.next());
            }
        }
        ControllerListener<? super INFO> controllerListener = this.mControllerListener;
        if (controllerListener != null) {
            abstractDraweeController.addControllerListener(controllerListener);
        }
        Set<ControllerListener> set2 = this.mGlobalControllerListeners;
        if (set2 != null && set2.size() != 0) {
            Iterator<ControllerListener> it2 = this.mGlobalControllerListeners.iterator();
            while (it2.hasNext()) {
                abstractDraweeController.addControllerListener(it2.next());
            }
        }
        if (this.mAutoPlayAnimations) {
            abstractDraweeController.addControllerListener(sAutoPlayAnimationsListener);
        }
    }

    public AbstractDraweeControllerBuilder(Context context, Set<ControllerListener> set) {
        this.mContext = context;
        this.mBoundControllerListeners = set;
        init();
    }

    public BUILDER setImageRequests(REQUEST[] requestArr, boolean z) {
        this.mMultiImageRequests = requestArr;
        this.mTryCacheOnlyFirst = z;
        getThis();
        return this;
    }

    public Supplier<DataSource<IMAGE>> obtainDataSourceSupplier(DraweeController draweeController, String str) {
        Supplier<DataSource<IMAGE>> firstAvailableDataSourceSupplier;
        Supplier<DataSource<IMAGE>> supplier = this.mDataSourceSupplier;
        if (supplier != null) {
            return supplier;
        }
        REQUEST request = this.mImageRequest;
        if (request != null) {
            firstAvailableDataSourceSupplier = getDataSourceSupplierForRequest(draweeController, str, request);
        } else {
            REQUEST[] requestArr = this.mMultiImageRequests;
            if (requestArr != null) {
                firstAvailableDataSourceSupplier = getFirstAvailableDataSourceSupplier(draweeController, str, requestArr, this.mTryCacheOnlyFirst);
            }
            return new C1884110z1K(NO_REQUEST_EXCEPTION);
        }
        if (firstAvailableDataSourceSupplier != null) {
            if (this.mLowResImageRequest != null) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(firstAvailableDataSourceSupplier);
                arrayList.add(getDataSourceSupplierForRequest(draweeController, str, this.mLowResImageRequest));
                return new C1885010z2m(arrayList);
            }
            return firstAvailableDataSourceSupplier;
        }
        return new C1884110z1K(NO_REQUEST_EXCEPTION);
    }

    public BUILDER setFirstAvailableImageRequests(REQUEST[] requestArr, boolean z) {
        boolean z2;
        if (requestArr != null && requestArr.length <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        Preconditions.checkArgument(z2, "No requests specified!");
        if (ImagePipelineConfig.useSingleImageRequest && !this.mKeepFirstAvailableRequest && requestArr != null && requestArr.length > 0) {
            transMultiImageRequestsToImageRequest(requestArr, z);
            return this;
        }
        this.mMultiImageRequests = requestArr;
        this.mTryCacheOnlyFirst = z;
        getThis();
        return this;
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplierForRequest(DraweeController draweeController, String str, REQUEST request) {
        return getDataSourceSupplierForRequest(draweeController, str, request, CacheLevel.FULL_FETCH);
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplierForRequest(final DraweeController draweeController, final String str, final REQUEST request, final CacheLevel cacheLevel) {
        final Object callerContext = getCallerContext();
        return new AbstractDraweeControllerBuilder<BUILDER, REQUEST, IMAGE, INFO>.c<DataSource<IMAGE>>() { // from class: X.0z2O
            /* JADX WARN: Type inference failed for: r0v0, types: [REQUEST, java.lang.Object] */
            @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder.c
            public final REQUEST LIZ() {
                return request;
            }

            public final String toString() {
                Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
                stringHelper.add("request", request.toString());
                return stringHelper.toString();
            }

            @Override // com.facebook.common.internal.Supplier
            public final Object get() {
                ControllerListener controllerListener;
                DraweeController draweeController2 = draweeController;
                if ((draweeController2 instanceof AbstractDraweeController) && (controllerListener = ((AbstractDraweeController) draweeController2).getControllerListener()) != null && (controllerListener instanceof BaseControllerListener)) {
                    ((BaseControllerListener) controllerListener).onControllerStart((ImageRequest) this.LJFF.getImageRequest(), System.currentTimeMillis());
                }
                return this.LJFF.getDataSourceForRequest(draweeController, str, request, callerContext, cacheLevel);
            }
        };
    }

    public Supplier<DataSource<IMAGE>> getFirstAvailableDataSourceSupplier(DraweeController draweeController, String str, REQUEST[] requestArr, boolean z) {
        ArrayList arrayList = new ArrayList(requestArr.length * 2);
        if (z) {
            if (C1889150z9S.isMultiUrlCacheOpt()) {
                arrayList.add(getDataSourceSupplierForRequest(draweeController, str, requestArr[0], CacheLevel.BITMAP_MEMORY_CACHE));
            } else {
                for (REQUEST request : requestArr) {
                    arrayList.add(getDataSourceSupplierForRequest(draweeController, str, request, CacheLevel.BITMAP_MEMORY_CACHE));
                }
            }
        }
        for (REQUEST request2 : requestArr) {
            arrayList.add(getDataSourceSupplierForRequest(draweeController, str, request2));
        }
        return FirstAvailableDataSourceSupplier.create(arrayList);
    }
}
