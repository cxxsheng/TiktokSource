package com.bytedance.bdp.live.livecontainer.sonicgame;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthResult;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpInteractHostMethodService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SonicMethodManager {
    public static final SonicMethodManager INSTANCE = new SonicMethodManager();
    public static final BdpInteractHostMethodService LIZ = (BdpInteractHostMethodService) BdpManager.getInst().getService(BdpInteractHostMethodService.class);

    public final void getAuthSetting(String str, SettingCallback settingCallback) {
        BdpInteractHostMethodService bdpInteractHostMethodService = LIZ;
        if (bdpInteractHostMethodService != null) {
            bdpInteractHostMethodService.getSetting(str, new ALambdaS914S0100000_30(settingCallback, 1179));
        }
    }

    public final void openAuthSetting(String str, SettingCallback settingCallback) {
        BdpInteractHostMethodService bdpInteractHostMethodService = LIZ;
        if (bdpInteractHostMethodService != null) {
            bdpInteractHostMethodService.openSetting(str, new ALambdaS914S0100000_30(settingCallback, 1180));
        }
    }

    public final boolean startAuthorize(String str, List<String> list, JSONObject jSONObject, final AuthCallback authCallback) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            for (BdpPermission bdpPermission : MiniAppPermissions.allPermissions()) {
                if (Intrinsics.areEqual(obj, bdpPermission.getPermissionScope()) && Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_INFO)) {
                    arrayList.add(bdpPermission);
                }
            }
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setExtraData(new SandboxJsonObject(jSONObject));
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        BdpInteractHostMethodService bdpInteractHostMethodService = LIZ;
        if (bdpInteractHostMethodService != null) {
            return bdpInteractHostMethodService.startAuthorize(str, new AppPermissionRequest(arrayList, requestExtraBuild), new AppAuthorizeCallback() { // from class: X.0wf9
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                    AuthCallback authCallback2 = authCallback;
                    String errMsg = extendDataFetchResult.getErrMsg();
                    if (errMsg == null) {
                        errMsg = "internal auth error";
                    }
                    authCallback2.onFail(errMsg);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onDenied(AppPermissionResult appPermissionResult) {
                    String str2;
                    try {
                        AppPermissionResult.ResultEntity resultEntity = appPermissionResult.authResult.get(0);
                        if (!resultEntity.appAuthResult.isGranted) {
                            str2 = "userDeny";
                        } else {
                            str2 = "sysDeny";
                        }
                        ArrayList arrayList2 = new ArrayList();
                        boolean z = resultEntity.appAuthResult.isFirstAuth;
                        String permissionScope = resultEntity.permission.getPermissionScope();
                        if (permissionScope == null) {
                            permissionScope = "";
                        }
                        arrayList2.add(new AuthResult(z, str2, permissionScope));
                        authCallback.onDeny(arrayList2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.son1.SonicMethodManager$startAuthorize$2", "onDenied", "java/lang/Exception", ProfileManager.VERSION);
                        authCallback.onFail("internal auth error");
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onGranted(AppPermissionResult appPermissionResult) {
                    String str2;
                    ArrayList arrayList2 = new ArrayList();
                    for (AppPermissionResult.ResultEntity resultEntity : appPermissionResult.authResult) {
                        try {
                            if (resultEntity.isGranted()) {
                                str2 = "ok";
                            } else if (!resultEntity.appAuthResult.isGranted) {
                                str2 = "userDeny";
                            } else {
                                str2 = "sysDeny";
                            }
                            boolean z = resultEntity.appAuthResult.isFirstAuth;
                            String permissionScope = resultEntity.permission.getPermissionScope();
                            if (permissionScope == null) {
                                permissionScope = "";
                            }
                            arrayList2.add(new AuthResult(z, str2, permissionScope));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.son1.SonicMethodManager$startAuthorize$2", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    authCallback.onSuccess(arrayList2);
                }
            });
        }
        return false;
    }

    public final void screenshot(String str, int i, int i2, Function1<? super Bitmap, Unit> function1, Function1<? super Throwable, Unit> function12) {
        BdpInteractHostMethodService bdpInteractHostMethodService = LIZ;
        if (bdpInteractHostMethodService == null) {
            function12.invoke(new IllegalStateException("BdpInteractHostMethodService is null"));
        } else {
            bdpInteractHostMethodService.screenshot(str, i, i2, function1, function12);
        }
    }
}
