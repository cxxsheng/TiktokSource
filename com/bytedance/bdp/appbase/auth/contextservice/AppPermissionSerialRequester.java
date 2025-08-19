package com.bytedance.bdp.appbase.auth.contextservice;

import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AppPermissionSerialRequester {
    public final String BPEAToken;
    public final LinkedList<BdpPermission> LIZ;
    public final List<AppPermissionResult> LIZIZ;
    public final Object LIZJ;
    public final boolean abortWhenPermissionDenied;
    public final BdpAppContext appContext;
    public final AppPermissionRequest bdpPermissionRequest;
    public boolean mAuthDenied;
    public SerialAuthCallback mCallback;

    public static abstract class SerialAuthCallback {
        public abstract void onDenied(AppPermissionResult appPermissionResult);

        public abstract void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult);

        public abstract void onGranted(AppPermissionResult appPermissionResult);
    }

    public final void recursionRequest() {
        BdpPermission bdpPermissionPollFirst;
        synchronized (this.LIZJ) {
            bdpPermissionPollFirst = this.LIZ.pollFirst();
        }
        if (bdpPermissionPollFirst == null) {
            SerialAuthCallback serialAuthCallback = null;
            if (this.mAuthDenied) {
                SerialAuthCallback serialAuthCallback2 = this.mCallback;
                if (serialAuthCallback2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCallback");
                } else {
                    serialAuthCallback = serialAuthCallback2;
                }
                serialAuthCallback.onDenied(wrapAndGetResult());
                return;
            }
            SerialAuthCallback serialAuthCallback3 = this.mCallback;
            if (serialAuthCallback3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCallback");
            } else {
                serialAuthCallback = serialAuthCallback3;
            }
            serialAuthCallback.onGranted(wrapAndGetResult());
            return;
        }
        ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermissionPollFirst), this.bdpPermissionRequest.extra), new AppAuthorizeCallback() { // from class: X.0wNv
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.cacheResult(result);
                this.LIZ.recursionRequest();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                AppPermissionSerialRequester.SerialAuthCallback serialAuthCallback4 = this.LIZ.mCallback;
                if (serialAuthCallback4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCallback");
                    serialAuthCallback4 = null;
                }
                serialAuthCallback4.onFail(result);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                AppPermissionSerialRequester appPermissionSerialRequester = this.LIZ;
                appPermissionSerialRequester.mAuthDenied = true;
                appPermissionSerialRequester.cacheResult(result);
                AppPermissionSerialRequester appPermissionSerialRequester2 = this.LIZ;
                if (appPermissionSerialRequester2.abortWhenPermissionDenied) {
                    AppPermissionSerialRequester.SerialAuthCallback serialAuthCallback4 = appPermissionSerialRequester2.mCallback;
                    if (serialAuthCallback4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCallback");
                        serialAuthCallback4 = null;
                    }
                    serialAuthCallback4.onDenied(this.LIZ.wrapAndGetResult());
                    return;
                }
                appPermissionSerialRequester2.recursionRequest();
            }
        }, this.BPEAToken);
    }

    public final AppPermissionResult wrapAndGetResult() {
        AppPermissionResult appPermissionResult;
        synchronized (this.LIZJ) {
            ArrayList arrayList = new ArrayList();
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            for (AppPermissionResult appPermissionResult2 : this.LIZIZ) {
                arrayList.addAll(appPermissionResult2.authResult);
                SandboxJsonObject sandboxJsonObject2 = appPermissionResult2.extraData;
                if (sandboxJsonObject2 != null) {
                    Iterator<String> itKeys = sandboxJsonObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        sandboxJsonObject.put(next, sandboxJsonObject2.get(next));
                    }
                }
            }
            appPermissionResult = new AppPermissionResult(arrayList, sandboxJsonObject);
        }
        return appPermissionResult;
    }

    public final void cacheResult(AppPermissionResult appPermissionResult) {
        synchronized (this.LIZJ) {
            ((ArrayList) this.LIZIZ).add(appPermissionResult);
        }
    }

    public final void request(SerialAuthCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
        if (this.LIZ.size() == 0) {
            callback.onGranted(new AppPermissionResult(CollectionsKt__CollectionsKt.emptyList(), null));
        } else {
            recursionRequest();
        }
    }

    public AppPermissionSerialRequester(BdpAppContext appContext, AppPermissionRequest bdpPermissionRequest, boolean z, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(bdpPermissionRequest, "bdpPermissionRequest");
        this.appContext = appContext;
        this.bdpPermissionRequest = bdpPermissionRequest;
        this.abortWhenPermissionDenied = z;
        this.BPEAToken = str;
        LinkedList<BdpPermission> linkedList = new LinkedList<>();
        this.LIZ = linkedList;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new Object();
        linkedList.addAll(bdpPermissionRequest.needAuthPermissions);
    }
}
