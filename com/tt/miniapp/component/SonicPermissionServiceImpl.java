package com.tt.miniapp.component;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.permission.PermissionType;
import com.bytedance.sonic.permission.SonicDeviceType;
import com.bytedance.sonic.permission.SonicPermissionService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.canvas.AbsCameraInPage;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPermissionServiceImpl extends SonicPermissionService {
    public final BdpAppContext appContext;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PermissionType.values().length];
            try {
                iArr[PermissionType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.SonicPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[PermissionType.RECORD_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.SonicPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SonicDeviceType.values().length];
            try {
                iArr2[SonicDeviceType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.SonicPermissionServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public SonicPermissionServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    private final boolean isCameraInUse(int i) {
        Integer numPageID;
        if (i < 1) {
            DebugUtil.logOrThrow("SonicPermissionServiceImpl", "Not set page id before check camera in use.");
        }
        if (!((NativeComponentService) this.appContext.getService(NativeComponentService.class)).getComponentsByName(i, "camera").isEmpty()) {
            return true;
        }
        Iterator<AbsCameraInPage> it = ((CanvasRendererService) this.appContext.getService(CanvasRendererService.class)).getCanvasRender(null).getAllCamera().iterator();
        while (it.hasNext()) {
            AbsCameraInPage next = it.next();
            if (next.pageID() != null && (numPageID = next.pageID()) != null && numPageID.intValue() == i) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public boolean requestGranted(List<? extends PermissionType> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Iterator<T> it = permissions.iterator();
        while (it.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((PermissionType) it.next()).ordinal()];
            if (i != 1) {
                if (i == 2 && !((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(this.appContext.getApplicationContext(), "android.permission.RECORD_AUDIO")) {
                    return false;
                }
            } else if (!((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(this.appContext.getApplicationContext(), "android.permission.CAMERA")) {
                return false;
            }
        }
        return true;
    }

    private final void requestBdpPermission(List<BdpPermission> list, final Function1<? super Boolean, Unit> function1) {
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(list, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.component.SonicPermissionServiceImpl.requestBdpPermission.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(Boolean.FALSE);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(Boolean.FALSE);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Iterator<AppPermissionResult.ResultEntity> it = result.authResult.iterator();
                while (it.hasNext()) {
                    if (!it.next().isGranted()) {
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                }
                function1.invoke(Boolean.TRUE);
            }
        }, "bpea-miniapp_SonicCameraImpl_permission");
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public boolean isDevicesOccupied(int i, List<? extends SonicDeviceType> devices) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        Iterator<T> it = devices.iterator();
        while (it.hasNext()) {
            if (WhenMappings.$EnumSwitchMapping$1[((SonicDeviceType) it.next()).ordinal()] == 1 && isCameraInUse(i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sonic.permission.SonicPermissionService
    public void requestPermission(List<? extends PermissionType> permissions, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = permissions.iterator();
        while (it.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((PermissionType) it.next()).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    arrayList.add(MiniAppPermissions.RECORD_AUDIO);
                }
            } else {
                arrayList.add(MiniAppPermissions.CAMERA);
            }
        }
        requestBdpPermission(arrayList, callback);
    }
}
