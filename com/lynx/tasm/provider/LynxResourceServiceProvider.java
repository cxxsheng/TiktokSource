package com.lynx.tasm.provider;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import com.lynx.tasm.service.LynxResourceServiceCallback;
import com.lynx.tasm.service.LynxResourceServiceRequestParams;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes26.dex */
public class LynxResourceServiceProvider<T> extends LynxResourceFetcher<T> {
    public static volatile ILynxResourceService resourceService;
    public static volatile boolean sInitialized;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:262144) com.lynx.tasm.provider.LynxResourceServiceProvider.class) */
    public static synchronized boolean ensureLynxService() {
        boolean z;
        synchronized (LynxResourceServiceProvider.class) {
            z = true;
            if (!sInitialized) {
                resourceService = (ILynxResourceService) LynxServiceCenter.inst().getService(ILynxResourceService.class);
                sInitialized = true;
            }
            if (resourceService != null) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.lynx.tasm.provider.LynxResourceFetcher
    public LynxResourceResponse<ILynxResourceResponseDataInfo> requestSync(LynxResourceRequest<T> lynxResourceRequest) {
        LynxResourceServiceRequestParams lynxResourceServiceRequestParams;
        if (TextUtils.isEmpty(lynxResourceRequest.getUrl())) {
            return LynxResourceResponse.failed(30301, new Throwable("The url in LynxResourceRequest is empty."));
        }
        if (resourceService == null) {
            return LynxResourceResponse.failed(30301, new Throwable("Lynx resource service init failed"));
        }
        if (lynxResourceRequest.getLynxResourceServiceRequestParams() != null) {
            lynxResourceServiceRequestParams = lynxResourceRequest.getLynxResourceServiceRequestParams();
        } else {
            lynxResourceServiceRequestParams = new LynxResourceServiceRequestParams();
        }
        ILynxResourceServiceResponse iLynxResourceServiceResponseFetchResourceSync = resourceService.fetchResourceSync(lynxResourceRequest.getUrl(), lynxResourceServiceRequestParams);
        if (iLynxResourceServiceResponseFetchResourceSync == null) {
            LynxResourceResponse<ILynxResourceResponseDataInfo> lynxResourceResponseFailed = LynxResourceResponse.failed(30301, new Throwable("Lynx resource service response is null"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Lynx resource service request failed, the url is ");
            sb.append(lynxResourceRequest.getUrl());
            sb.append(", the error code is ");
            sb.append(30301);
            sb.append(", and the error message is Lynx resource service response is null.");
            LLog.e("LynxResourceServiceProvider", StringBuilderCache.release(sb));
            return lynxResourceResponseFailed;
        }
        if (iLynxResourceServiceResponseFetchResourceSync.isSucceed().booleanValue()) {
            LynxResourceResponse<ILynxResourceResponseDataInfo> lynxResourceResponseSuccess = LynxResourceResponse.success(iLynxResourceServiceResponseFetchResourceSync);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Lynx resource service fetchResourceSync successful, the url is");
            sb2.append(lynxResourceRequest.getUrl());
            LLog.i("LynxResourceServiceProvider", StringBuilderCache.release(sb2));
            return lynxResourceResponseSuccess;
        }
        if (iLynxResourceServiceResponseFetchResourceSync.getErrorCode().intValue() == -1) {
            LynxResourceResponse<ILynxResourceResponseDataInfo> lynxResourceResponseFailed2 = LynxResourceResponse.failed(30301, new Throwable(iLynxResourceServiceResponseFetchResourceSync.getErrorInfoString()));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Lynx resource service request failed, the url is ");
            sb3.append(lynxResourceRequest.getUrl());
            sb3.append(", the error code is ");
            sb3.append(30301);
            sb3.append(", and the error message is ");
            sb3.append(iLynxResourceServiceResponseFetchResourceSync.getErrorInfoString());
            LLog.e("LynxResourceServiceProvider", StringBuilderCache.release(sb3));
            return lynxResourceResponseFailed2;
        }
        LynxResourceResponse<ILynxResourceResponseDataInfo> lynxResourceResponseFailed3 = LynxResourceResponse.failed(30301, new Throwable(iLynxResourceServiceResponseFetchResourceSync.getErrorInfoString()));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Lynx resource service request failed, the url is ");
        sb4.append(lynxResourceRequest.getUrl());
        sb4.append(", the error code is ");
        sb4.append(30301);
        sb4.append(", and the error message is ");
        sb4.append(iLynxResourceServiceResponseFetchResourceSync.getErrorInfoString());
        LLog.e("LynxResourceServiceProvider", StringBuilderCache.release(sb4));
        return lynxResourceResponseFailed3;
    }

    @Override // com.lynx.tasm.provider.LynxResourceFetcher
    public ILynxResourceRequestOperation request(final LynxResourceRequest<T> lynxResourceRequest, final LynxResourceCallback<ILynxResourceResponseDataInfo> lynxResourceCallback) {
        LynxResourceServiceRequestParams lynxResourceServiceRequestParams;
        if (TextUtils.isEmpty(lynxResourceRequest.getUrl())) {
            callbackWithError(lynxResourceCallback, "null", 30301, "The url in LynxResourceRequest is empty.");
            return null;
        }
        if (!ensureLynxService()) {
            callbackWithError(lynxResourceCallback, lynxResourceRequest.getUrl(), 30301, "Lynx resource service init failed");
            return null;
        }
        if (lynxResourceRequest.getLynxResourceServiceRequestParams() != null) {
            lynxResourceServiceRequestParams = lynxResourceRequest.getLynxResourceServiceRequestParams();
        } else {
            lynxResourceServiceRequestParams = new LynxResourceServiceRequestParams();
        }
        return resourceService.fetchResourceAsync(lynxResourceRequest.getUrl(), lynxResourceServiceRequestParams, new LynxResourceServiceCallback() { // from class: com.lynx.tasm.provider.LynxResourceServiceProvider.1
            @Override // com.lynx.tasm.service.LynxResourceServiceCallback
            public void onResponse(ILynxResourceServiceResponse iLynxResourceServiceResponse) {
                String errorInfoString;
                if (iLynxResourceServiceResponse != null && iLynxResourceServiceResponse.isSucceed().booleanValue()) {
                    lynxResourceCallback.onResponse(LynxResourceResponse.success(iLynxResourceServiceResponse));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Lynx resource service fetchResourceAsync successful, the url is");
                    sb.append(lynxResourceRequest.getUrl());
                    LLog.i("LynxResourceServiceProvider", StringBuilderCache.release(sb));
                    return;
                }
                LynxResourceServiceProvider lynxResourceServiceProvider = LynxResourceServiceProvider.this;
                LynxResourceCallback<ILynxResourceResponseDataInfo> lynxResourceCallback2 = lynxResourceCallback;
                String url = lynxResourceRequest.getUrl();
                if (iLynxResourceServiceResponse == null) {
                    errorInfoString = "Lynx resource service response is null";
                } else {
                    errorInfoString = iLynxResourceServiceResponse.getErrorInfoString();
                }
                lynxResourceServiceProvider.callbackWithError(lynxResourceCallback2, url, 30301, errorInfoString);
            }
        });
    }

    public void callbackWithError(LynxResourceCallback<ILynxResourceResponseDataInfo> lynxResourceCallback, String str, int i, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lynx resource service request failed, the url is ");
        sb.append(str);
        sb.append(", the error code is ");
        sb.append(i);
        sb.append(", and the error message is ");
        sb.append(str2);
        LLog.e("LynxResourceServiceProvider", StringBuilderCache.release(sb));
        lynxResourceCallback.onResponse(LynxResourceResponse.failed(i, new Throwable(str2)));
    }
}
