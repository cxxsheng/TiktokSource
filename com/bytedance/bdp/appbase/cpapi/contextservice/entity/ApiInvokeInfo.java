package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiCallbackExecutor;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IAsyncApiHandleScheduler;
import com.bytedance.bdp.appbase.cpapi.impl.common.helper.ApiCallbackMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiInvokeInfo {
    public final String LIZ;
    public final IApiRuntimeBase LIZIZ;
    public final IApiInvokeParam LIZJ;
    public final IAsyncApiHandleScheduler LIZLLL;
    public final IAsyncApiCallbackExecutor LJ;
    public AsyncApiCallbackListener LJI;
    public volatile int LJII;
    public volatile boolean LJIIIIZZ;
    public volatile long LJIIIZ;
    public long LJIIJ;
    public final String LJFF = "ApiInvokeInfo";
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    public interface AsyncApiCallbackListener {
        void onAsyncApiCallback(ApiCallbackData apiCallbackData);
    }

    public final String getApiName() {
        return this.LIZ;
    }

    public final IApiRuntimeBase getApiRuntime() {
        return this.LIZIZ;
    }

    public final long getBackFgTs() {
        return this.LJIIIZ;
    }

    public final int getInvokeCount() {
        return this.LJII;
    }

    public final long getStartTs() {
        return this.LJIIJ;
    }

    public final boolean isAsync() {
        return this.LJIIIIZZ;
    }

    public final SandboxJsonObject getJsonParams() {
        return this.LIZJ.toJson();
    }

    public static final class Builder {
        public static final Companion Companion = new Companion();
        public final IApiRuntimeBase LIZ;
        public final String LIZIZ;
        public final IApiInvokeParam LIZJ;
        public IAsyncApiHandleScheduler LIZLLL;
        public IAsyncApiCallbackExecutor LJ;

        @JvmStatic
        public static final Builder create(IApiRuntimeBase iApiRuntimeBase, String str, IApiInvokeParam iApiInvokeParam) {
            return Companion.create(iApiRuntimeBase, str, iApiInvokeParam);
        }

        public final ApiInvokeInfo build() {
            return new ApiInvokeInfo(this.LIZIZ, this.LIZ, this.LIZJ, this.LIZLLL, this.LJ, null);
        }

        public final Builder asyncApiConfig(IAsyncApiHandleScheduler asyncApiHandleScheduler, IAsyncApiCallbackExecutor asyncApiCallbackExecutor) {
            Intrinsics.checkNotNullParameter(asyncApiHandleScheduler, "asyncApiHandleScheduler");
            Intrinsics.checkNotNullParameter(asyncApiCallbackExecutor, "asyncApiCallbackExecutor");
            this.LIZLLL = asyncApiHandleScheduler;
            this.LJ = asyncApiCallbackExecutor;
            return this;
        }

        public static final class Companion {
            @JvmStatic
            public final Builder create(IApiRuntimeBase apiRuntime, String apiName, IApiInvokeParam param) {
                Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
                Intrinsics.checkNotNullParameter(apiName, "apiName");
                Intrinsics.checkNotNullParameter(param, "param");
                return new Builder(apiRuntime, apiName, param, null);
            }
        }

        public Builder(IApiRuntimeBase iApiRuntimeBase, String str, IApiInvokeParam iApiInvokeParam, DefaultConstructorMarker defaultConstructorMarker) {
            this.LIZ = iApiRuntimeBase;
            this.LIZIZ = str;
            this.LIZJ = iApiInvokeParam;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (ApiCallbackMonitor.INSTANCE.isNoCallback(this)) {
            String str = this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("noCallback apiName: ");
            sb.append(this.LIZ);
            BdpLogger.e(str, StringBuilderCache.release(sb));
        }
    }

    public final void setAsync(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void setAsyncApiCallbackListener(AsyncApiCallbackListener asyncApiCallbackListener) {
        this.LJI = asyncApiCallbackListener;
    }

    public final void setBackFgTs(long j) {
        this.LJIIIZ = j;
    }

    public final void setInvokeCount(int i) {
        this.LJII = i;
    }

    public final void setStartTs(long j) {
        this.LJIIJ = j;
    }

    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.toJson().getString(key);
    }

    public final boolean triggerAsyncApiCallback(ApiCallbackData apiCallbackData) {
        Intrinsics.checkNotNullParameter(apiCallbackData, "apiCallbackData");
        if (this.LJ == null) {
            return false;
        }
        if (ApiCallbackMonitor.INSTANCE.isMultiInvoke(this)) {
            String str = this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multiInvoke apiName: ");
            sb.append(this.LIZ);
            BdpLogger.e(str, StringBuilderCache.release(sb));
            return false;
        }
        apiCallbackData.setBackFgTs(this.LJIIIZ);
        this.LJ.executeCallback(apiCallbackData);
        AsyncApiCallbackListener asyncApiCallbackListener = this.LJI;
        if (asyncApiCallbackListener != null) {
            asyncApiCallbackListener.onAsyncApiCallback(apiCallbackData);
        }
        return true;
    }

    public final boolean triggerAsyncApiHandle(ApiInfoEntity apiInfoEntity, Runnable runnable) {
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        IAsyncApiHandleScheduler iAsyncApiHandleScheduler = this.LIZLLL;
        if (iAsyncApiHandleScheduler == null) {
            return false;
        }
        iAsyncApiHandleScheduler.scheduleHandle(apiInfoEntity, runnable);
        return true;
    }

    public final Object getParam(String key, Class<?> expectClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(expectClass, "expectClass");
        Object param = this.LIZJ.getParam(key, expectClass);
        if (param != null) {
            if (!Intrinsics.areEqual(param.getClass(), expectClass)) {
                if (param instanceof Number) {
                    if (!Intrinsics.areEqual(expectClass, Integer.class) && !Intrinsics.areEqual(expectClass, Integer.TYPE)) {
                        if (!Intrinsics.areEqual(expectClass, Double.class) && !Intrinsics.areEqual(expectClass, Double.TYPE)) {
                            if (!Intrinsics.areEqual(expectClass, Long.class) && !Intrinsics.areEqual(expectClass, Long.TYPE)) {
                                if (!Intrinsics.areEqual(expectClass, Float.class) && !Intrinsics.areEqual(expectClass, Float.TYPE)) {
                                    if (!Intrinsics.areEqual(expectClass, Short.class) && !Intrinsics.areEqual(expectClass, Short.TYPE)) {
                                        if (Intrinsics.areEqual(expectClass, Byte.class) || Intrinsics.areEqual(expectClass, Byte.TYPE)) {
                                            return Byte.valueOf(((Number) param).byteValue());
                                        }
                                        return param;
                                    }
                                    return Short.valueOf(((Number) param).shortValue());
                                }
                                return Float.valueOf(((Number) param).floatValue());
                            }
                            return Long.valueOf(((Number) param).longValue());
                        }
                        return Double.valueOf(((Number) param).doubleValue());
                    }
                    return Integer.valueOf(((Number) param).intValue());
                }
                if (Intrinsics.areEqual(expectClass, Object.class)) {
                    return param;
                }
                String str = this.LJFF;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append(" invokeParamTypeInvalid key: ");
                sb.append(key);
                sb.append(" param: ");
                sb.append(param);
                sb.append(" param.class: ");
                sb.append(param.getClass());
                sb.append(" expectClass: ");
                sb.append(expectClass);
                BdpLogger.e(str, StringBuilderCache.release(sb));
                return param;
            }
            return param;
        }
        return null;
    }

    public ApiInvokeInfo(String str, IApiRuntimeBase iApiRuntimeBase, IApiInvokeParam iApiInvokeParam, IAsyncApiHandleScheduler iAsyncApiHandleScheduler, IAsyncApiCallbackExecutor iAsyncApiCallbackExecutor, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = str;
        this.LIZIZ = iApiRuntimeBase;
        this.LIZJ = iApiInvokeParam;
        this.LIZLLL = iAsyncApiHandleScheduler;
        this.LJ = iAsyncApiCallbackExecutor;
    }
}
