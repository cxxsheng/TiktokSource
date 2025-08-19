package com.bytedance.bdp.appbase.cpapi.contextservice.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsApiPreHandler {
    public static final Companion Companion = new Companion();
    public final IApiRuntime apiRuntime;
    public final BdpAppContext context;
    public AbsApiPreHandler mNextHandler;

    public static final class Companion {
    }

    public abstract ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler absApiHandler);

    public final class BlockHandleApiInfo {
        public final ApiInvokeInfo LIZ;
        public final AbsApiHandler LIZIZ;

        public final AbsApiHandler getMApiHandler() {
            return this.LIZIZ;
        }

        public final ApiInvokeInfo getMApiInvokeInfo() {
            return this.LIZ;
        }

        public BlockHandleApiInfo(AbsApiPreHandler absApiPreHandler, ApiInvokeInfo mApiInvokeInfo, AbsApiHandler mApiHandler) {
            Intrinsics.checkNotNullParameter(mApiInvokeInfo, "mApiInvokeInfo");
            Intrinsics.checkNotNullParameter(mApiHandler, "mApiHandler");
            this.LIZ = mApiInvokeInfo;
            this.LIZIZ = mApiHandler;
            if (mApiHandler.getApiInfoEntity().syncCall) {
                BdpLogger.logOrThrow("AbsApiPreHandler", "only async Api can be block");
            }
        }
    }

    public final IApiRuntime getApiRuntime() {
        return this.apiRuntime;
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public AbsApiPreHandler(IApiRuntime apiRuntime) {
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.apiRuntime = apiRuntime;
        this.context = apiRuntime.getAppContext();
    }

    public final synchronized void addApiPreHandlerAtLast(AbsApiPreHandler absApiPreHandler) {
        AbsApiPreHandler absApiPreHandler2 = this.mNextHandler;
        if (absApiPreHandler2 == null) {
            this.mNextHandler = absApiPreHandler;
            return;
        }
        while (true) {
            if (absApiPreHandler2.mNextHandler != null) {
                absApiPreHandler2 = absApiPreHandler2.mNextHandler;
                if (absApiPreHandler2 == null) {
                    break;
                }
            } else if (absApiPreHandler2 != null) {
                absApiPreHandler2.mNextHandler = absApiPreHandler;
            }
        }
    }

    public final ApiInvokeResult continuePreHandleApi(BlockHandleApiInfo blockHandleApiInfo) {
        ApiInvokeResult apiInvokeResultTriggerPreHandleApi;
        Intrinsics.checkNotNullParameter(blockHandleApiInfo, "blockHandleApiInfo");
        AbsApiPreHandler absApiPreHandler = this.mNextHandler;
        if (absApiPreHandler != null && (apiInvokeResultTriggerPreHandleApi = absApiPreHandler.triggerPreHandleApi(blockHandleApiInfo.getMApiInvokeInfo(), blockHandleApiInfo.getMApiHandler())) != null) {
            return apiInvokeResultTriggerPreHandleApi;
        }
        return blockHandleApiInfo.getMApiHandler().handleApiInvoke(blockHandleApiInfo.getMApiInvokeInfo());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsApiPreHandler(IApiRuntime apiRuntime, AbsApiPreHandler absApiPreHandler) {
        this(apiRuntime);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.mNextHandler = absApiPreHandler;
    }

    public final ApiInvokeResult triggerPreHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        for (AbsApiPreHandler absApiPreHandler = this; absApiPreHandler != null; absApiPreHandler = absApiPreHandler.mNextHandler) {
            ApiInvokeResult apiInvokeResultPreHandleApi = absApiPreHandler.preHandleApi(apiInvokeInfo, apiHandler);
            if (apiInvokeResultPreHandleApi != null) {
                return apiInvokeResultPreHandleApi;
            }
        }
        return null;
    }
}
