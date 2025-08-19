package com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler;

import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.PermissionInfoEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppPermissionPreHandler extends AbsApiPreHandler {
    public final String TAG;

    public interface PermissionRequestListener {
        void onGranted();
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppPermissionPreHandler(IApiRuntime apiRuntime, AbsApiPreHandler absApiPreHandler) {
        super(apiRuntime, absApiPreHandler);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.TAG = "AppPermissionPreHandler";
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        if (!(apiHandler instanceof AbsAsyncApiHandler)) {
            return null;
        }
        PermissionInfoEntity permissionInfo = apiHandler.getApiInfoEntity().getPermissionInfo();
        if (permissionInfo.getDependAppPermissions() == null && permissionInfo.getDependSystemPermissions() == null) {
            return null;
        }
        requestPermission(apiInvokeInfo, (AbsAsyncApiHandler) apiHandler, permissionInfo.getDependAppPermissions(), permissionInfo.getDependSystemPermissions());
        return ApiInvokeResult.ASYNC_HANDLE;
    }

    private final void requestPermission(final ApiInvokeInfo apiInvokeInfo, final AbsAsyncApiHandler absAsyncApiHandler, final int[] iArr, final String[] strArr) {
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.requestPermission.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final AppPermissionPreHandler appPermissionPreHandler = AppPermissionPreHandler.this;
                    final AbsAsyncApiHandler absAsyncApiHandler2 = absAsyncApiHandler;
                    int[] iArr2 = iArr;
                    String[] strArr2 = strArr;
                    final ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                    appPermissionPreHandler.requestPermissionInner(absAsyncApiHandler2, iArr2, strArr2, new PermissionRequestListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.requestPermission.1.1
                        @Override // com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.PermissionRequestListener
                        public void onGranted() {
                            AppPermissionPreHandler appPermissionPreHandler2 = appPermissionPreHandler;
                            appPermissionPreHandler2.continuePreHandleApi(new AbsApiPreHandler.BlockHandleApiInfo(appPermissionPreHandler2, apiInvokeInfo2, absAsyncApiHandler2));
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.app.cp.im.com.prehandler.AppPermissionPreHandler$requestPermission$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    absAsyncApiHandler.callbackNativeException(th);
                }
            }
        });
    }

    public final void requestPermissionInner(final AbsAsyncApiHandler absAsyncApiHandler, int[] iArr, final String[] strArr, final PermissionRequestListener permissionRequestListener) {
        AuthorizationService authorizationService = (AuthorizationService) getContext().getService(AuthorizationService.class);
        final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        if (iArr == null) {
            if (strArr != null) {
                authorizeManager.requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game"), new LinkedHashSet(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length))), new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.requestPermissionInner.1
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onGranted() {
                        permissionRequestListener.onGranted();
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onDenied(List<PermitResult> permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        absAsyncApiHandler.callbackSystemAuthDeny();
                    }
                });
                return;
            } else {
                permissionRequestListener.onGranted();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            BdpPermission permissionById = authorizeManager.getPermissionById(i);
            if (permissionById != null) {
                arrayList.add(permissionById);
            }
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(absAsyncApiHandler.getApiName());
        builder.setAutoSystemAuth(false);
        final AppPermissionRequest appPermissionRequest = new AppPermissionRequest(arrayList, builder.build());
        new AppPermissionSerialRequester(getContext(), appPermissionRequest, true, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.any.game.inner")).request(new AppPermissionSerialRequester.SerialAuthCallback() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.requestPermissionInner.3
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                absAsyncApiHandler.callbackAuthDeny();
                AppPermissionResult data = result.getData();
                if (data != null) {
                    AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                    for (AppPermissionResult.ResultEntity resultEntity : data.authResult) {
                        if (resultEntity.appAuthResult.isFirstAuth) {
                            authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                        }
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                if (!list.isEmpty()) {
                    AppPermissionResult.ResultEntity resultEntity = list.get(list.size() - 1);
                    if (resultEntity.appAuthResult.isGranted && !resultEntity.isGranted()) {
                        absAsyncApiHandler.callbackSystemAuthDeny();
                    } else {
                        absAsyncApiHandler.callbackAuthDeny();
                    }
                } else {
                    BdpLogger.logOrThrow(this.getTAG(), "authorize result is null");
                    absAsyncApiHandler.callbackInternalError("authorize result is null");
                }
                AuthorizeEventManager authorizeEventManager2 = authorizeEventManager;
                for (AppPermissionResult.ResultEntity resultEntity2 : list) {
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity2.appAuthResult;
                    if (appAuthResult.isFirstAuth) {
                        if (appAuthResult.isGranted && !resultEntity2.isGranted()) {
                            authorizeEventManager2.reportAppPermissionSystemAuthDeny(resultEntity2.permission.getPermissionId());
                        } else {
                            authorizeEventManager2.reportAppPermissionAuthDeny(resultEntity2.permission.getPermissionId());
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
            @Override // com.bytedance.bdp.appbase.auth.contextservice.AppPermissionSerialRequester.SerialAuthCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onGranted(final com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
                    r6.<init>()
                    java.util.List<com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$ResultEntity> r0 = r8.authResult
                    java.util.Iterator r1 = r0.iterator()
                L10:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L28
                    java.lang.Object r0 = r1.next()
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$ResultEntity r0 = (com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult.ResultEntity) r0
                    com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = r0.permission
                    java.lang.String[] r0 = r0.getSystemPermission()
                    if (r0 == 0) goto L10
                    kotlin.collections.CollectionsKt.addAll(r6, r0)
                    goto L10
                L28:
                    java.lang.String[] r0 = r3
                    if (r0 == 0) goto L2f
                    kotlin.collections.CollectionsKt.addAll(r6, r0)
                L2f:
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest r0 = r4
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest$RequestExtra r0 = r0.extra
                    r2 = 0
                    if (r0 == 0) goto L9e
                    java.lang.String r1 = r0.apiName
                L38:
                    java.lang.String r0 = "saveImageToPhotosAlbum"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L50
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest r0 = r4
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest$RequestExtra r0 = r0.extra
                    if (r0 == 0) goto L48
                    java.lang.String r2 = r0.apiName
                L48:
                    java.lang.String r0 = "saveVideoToPhotosAlbum"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L5b
                L50:
                    int r1 = android.os.Build.VERSION.SDK_INT
                    r0 = 33
                    if (r1 >= r0) goto L8a
                    java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
                    r6.remove(r0)
                L5b:
                    boolean r0 = r6.isEmpty()
                    if (r0 == 0) goto La1
                    com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler$PermissionRequestListener r0 = r5
                    r0.onGranted()
                    java.util.List<com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$ResultEntity> r0 = r8.authResult
                    com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager r3 = r2
                    java.util.Iterator r2 = r0.iterator()
                L6e:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto La0
                    java.lang.Object r1 = r2.next()
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$ResultEntity r1 = (com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult.ResultEntity) r1
                    com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$AppAuthResult r0 = r1.appAuthResult
                    boolean r0 = r0.isFirstAuth
                    if (r0 == 0) goto L6e
                    com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = r1.permission
                    int r0 = r0.getPermissionId()
                    r3.reportAppPermissionSuccess(r0)
                    goto L6e
                L8a:
                    r0 = 34
                    if (r1 < r0) goto L93
                    java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
                    r6.remove(r0)
                L93:
                    java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
                    r6.remove(r0)
                    java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
                    r6.remove(r0)
                    goto L5b
                L9e:
                    r1 = r2
                    goto L38
                La0:
                    return
                La1:
                    com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager r5 = r6
                    com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil r1 = com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil.INSTANCE
                    java.lang.String r0 = "pe.any.game"
                    java.lang.String r4 = r1.getPermitToken(r0)
                    com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler$requestPermissionInner$3$onGranted$4 r3 = new com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler$requestPermissionInner$3$onGranted$4
                    com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler$PermissionRequestListener r2 = r5
                    com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager r1 = r2
                    com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler r0 = r1
                    r3.<init>()
                    r5.requestSystemPermission(r4, r6, r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.AppPermissionPreHandler.AnonymousClass3.onGranted(com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult):void");
            }
        });
    }
}
