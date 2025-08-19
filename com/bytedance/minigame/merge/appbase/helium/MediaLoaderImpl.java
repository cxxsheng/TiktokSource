package com.bytedance.minigame.merge.appbase.helium;

import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.MediaLoaderListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes4.dex */
public class MediaLoaderImpl {
    public final BdpAppContext mAppContext;

    public MediaLoaderImpl(BdpAppContext bdpAppContext) {
        this.mAppContext = bdpAppContext;
    }

    private void requestPermission(final BdpPermission bdpPermission, final MediaLoaderListener.Responder responder) {
        AuthorizationService authorizationService = (AuthorizationService) this.mAppContext.getService(AuthorizationService.class);
        final AuthorizeManager authorizeManager = authorizationService.getAuthorizeManager();
        final AuthorizeEventManager authorizeEventManager = authorizationService.getAuthorizeEventManager();
        final boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(bdpPermission);
        ArrayList arrayList = new ArrayList();
        arrayList.add(bdpPermission);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, null), new AppAuthorizeCallback() { // from class: com.bytedance.minigame.merge.appbase.helium.MediaLoaderImpl.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                if (!zHasRequestedBefore) {
                    authorizeEventManager.reportAppPermissionAuthDeny(bdpPermission.getPermissionId());
                }
                responder.onResponse(false);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                if (!zHasRequestedBefore) {
                    authorizeEventManager.reportAppPermissionAuthDeny(bdpPermission.getPermissionId());
                }
                responder.onResponse(false);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(bdpPermission.getPermissionScope());
                authorizeManager.requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.helium.MediaLoaderImpl.1.1
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onGranted() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (!zHasRequestedBefore) {
                            authorizeEventManager.reportAppPermissionSuccess(bdpPermission.getPermissionId());
                        }
                        try {
                            responder.onResponse(true);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.helium.MediaLoaderImpl$1$1", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("initMediaRequestCallback(");
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            sb.append(bdpPermission.getPermissionName(MediaLoaderImpl.this.mAppContext.getApplicationContext()));
                            sb.append("):");
                            sb.append(e);
                            AppBrandLogger.e("AppAuthorizeCallback", StringBuilderCache.release(sb));
                        }
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onDenied(List<PermitResult> list) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (!zHasRequestedBefore) {
                            authorizeEventManager.reportAppPermissionSystemAuthDeny(bdpPermission.getPermissionId());
                        }
                        responder.onResponse(false);
                    }
                });
            }
        });
    }

    public void onRequest(boolean z, boolean z2, MediaLoaderListener.Responder responder) {
        if (z) {
            requestPermission(MiniGamePermissions.RECORD_AUDIO, responder);
        } else {
            if (!z2) {
                return;
            }
            requestPermission(MiniGamePermissions.CAMERA, responder);
        }
    }
}
