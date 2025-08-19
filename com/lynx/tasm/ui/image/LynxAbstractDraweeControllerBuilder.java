package com.lynx.tasm.ui.image;

import X.C1884110z1K;
import X.C1885010z2m;
import android.content.Context;
import android.graphics.drawable.Animatable;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Supplier;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes32.dex */
public abstract class LynxAbstractDraweeControllerBuilder<BUILDER extends LynxAbstractDraweeControllerBuilder<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> {
    public boolean mAutoPlayAnimations;
    public Object mCallerContext;
    public String mContentDescription;
    public final Context mContext;
    public ControllerListener<? super INFO> mControllerListener;
    public Supplier<DataSource<IMAGE>> mDataSourceSupplier;
    public boolean mEnableAsyncCallback;
    public REQUEST mImageRequest;
    public REQUEST mLowResImageRequest;
    public LynxAbstractDraweeController mOldController;
    public boolean mRetainImageOnFailure;
    public boolean mRetainPreviousImageOnFailure;
    public static final ControllerListener<Object> sAutoPlayAnimationsListener = new BaseControllerListener<Object>() { // from class: com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder.1
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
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

    public abstract DataSource<IMAGE> getDataSourceForRequest(LynxAbstractDraweeController lynxAbstractDraweeController, String str, REQUEST request, Object obj, CacheLevel cacheLevel);

    public final BUILDER getThis() {
        return this;
    }

    public abstract LynxAbstractDraweeController obtainController();

    public boolean getAutoPlayAnimations() {
        return this.mAutoPlayAnimations;
    }

    public Object getCallerContext() {
        return this.mCallerContext;
    }

    public Context getContext() {
        return this.mContext;
    }

    public ControllerListener<? super INFO> getControllerListener() {
        return this.mControllerListener;
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplier() {
        return this.mDataSourceSupplier;
    }

    public REQUEST getImageRequest() {
        return this.mImageRequest;
    }

    public REQUEST getLowResImageRequest() {
        return this.mLowResImageRequest;
    }

    public LynxAbstractDraweeController getOldController() {
        return this.mOldController;
    }

    public boolean getRetainImageOnFailure() {
        return this.mRetainImageOnFailure;
    }

    public BUILDER reset() {
        init();
        getThis();
        return this;
    }

    public static String generateUniqueControllerId() {
        return String.valueOf(sIdCounter.getAndIncrement());
    }

    public LynxAbstractDraweeController buildController() {
        LynxAbstractDraweeController lynxAbstractDraweeControllerObtainController = obtainController();
        lynxAbstractDraweeControllerObtainController.setRetainImageOnFailure(getRetainImageOnFailure());
        maybeAttachListeners(lynxAbstractDraweeControllerObtainController);
        return lynxAbstractDraweeControllerObtainController;
    }

    private void init() {
        this.mCallerContext = null;
        this.mImageRequest = null;
        this.mLowResImageRequest = null;
        this.mControllerListener = null;
        this.mAutoPlayAnimations = false;
        this.mOldController = null;
        this.mContentDescription = null;
    }

    public LynxAbstractDraweeController build() {
        REQUEST request;
        if (this.mImageRequest == null && (request = this.mLowResImageRequest) != null) {
            this.mImageRequest = request;
            this.mLowResImageRequest = null;
        }
        return buildController();
    }

    public BUILDER setAutoPlayAnimations(boolean z) {
        this.mAutoPlayAnimations = z;
        getThis();
        return this;
    }

    public BUILDER setCallerContext(Object obj) {
        this.mCallerContext = obj;
        getThis();
        return this;
    }

    public BUILDER setControllerListener(ControllerListener<? super INFO> controllerListener) {
        this.mControllerListener = controllerListener;
        getThis();
        return this;
    }

    public BUILDER setDataSourceSupplier(Supplier<DataSource<IMAGE>> supplier) {
        this.mDataSourceSupplier = supplier;
        getThis();
        return this;
    }

    public BUILDER setEnableAsyncCallback(boolean z) {
        this.mEnableAsyncCallback = z;
        getThis();
        return this;
    }

    public BUILDER setImageRequest(REQUEST request) {
        this.mImageRequest = request;
        getThis();
        return this;
    }

    public BUILDER setLowResImageRequest(REQUEST request) {
        this.mLowResImageRequest = request;
        getThis();
        return this;
    }

    public BUILDER setOldController(LynxAbstractDraweeController lynxAbstractDraweeController) {
        this.mOldController = lynxAbstractDraweeController;
        getThis();
        return this;
    }

    public BUILDER setRetainImageOnFailure(boolean z) {
        this.mRetainImageOnFailure = z;
        getThis();
        return this;
    }

    public LynxAbstractDraweeControllerBuilder(Context context) {
        this.mContext = context;
        init();
    }

    public void maybeAttachListeners(LynxAbstractDraweeController lynxAbstractDraweeController) {
        ControllerListener<? super INFO> controllerListener = this.mControllerListener;
        if (controllerListener != null) {
            lynxAbstractDraweeController.addControllerListener(controllerListener);
        }
        if (this.mAutoPlayAnimations) {
            lynxAbstractDraweeController.addControllerListener(sAutoPlayAnimationsListener);
        }
    }

    public Supplier<DataSource<IMAGE>> obtainDataSourceSupplier(LynxAbstractDraweeController lynxAbstractDraweeController, String str) {
        Supplier<DataSource<IMAGE>> dataSourceSupplierForRequest;
        Supplier<DataSource<IMAGE>> supplier = this.mDataSourceSupplier;
        if (supplier != null) {
            return supplier;
        }
        REQUEST request = this.mImageRequest;
        if (request != null && (dataSourceSupplierForRequest = getDataSourceSupplierForRequest(lynxAbstractDraweeController, str, request)) != null) {
            if (this.mLowResImageRequest != null) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(dataSourceSupplierForRequest);
                arrayList.add(getDataSourceSupplierForRequest(lynxAbstractDraweeController, str, this.mLowResImageRequest));
                return new C1885010z2m(arrayList);
            }
            return dataSourceSupplierForRequest;
        }
        return new C1884110z1K(NO_REQUEST_EXCEPTION);
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplierForRequest(LynxAbstractDraweeController lynxAbstractDraweeController, String str, REQUEST request) {
        return getDataSourceSupplierForRequest(lynxAbstractDraweeController, str, request, CacheLevel.FULL_FETCH);
    }

    public Supplier<DataSource<IMAGE>> getDataSourceSupplierForRequest(final LynxAbstractDraweeController lynxAbstractDraweeController, final String str, final REQUEST request, final CacheLevel cacheLevel) {
        final Object callerContext = getCallerContext();
        return new Supplier<DataSource<IMAGE>>() { // from class: com.lynx.tasm.ui.image.LynxAbstractDraweeControllerBuilder.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.common.internal.Supplier
            public DataSource<IMAGE> get() {
                return LynxAbstractDraweeControllerBuilder.this.getDataSourceForRequest(lynxAbstractDraweeController, str, request, callerContext, cacheLevel);
            }

            public String toString() {
                Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
                stringHelper.add("request", request.toString());
                return stringHelper.toString();
            }
        };
    }
}
