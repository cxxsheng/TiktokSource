package com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MediaSelector {
    public static final MediaSelector LIZ = new MediaSelector();

    public interface IOnPermissionRequest {
        void LIZ(List<BdpPermissionResult> list);

        void LIZIZ();
    }

    public static void LIZ(Activity activity, String str, final IOnPermissionRequest iOnPermissionRequest) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(str);
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(activity, linkedHashSet, new PermissionRequestAction() { // from class: com.ss.android.ugc.aweme.miniapp.webviewpage.independent.media.MediaSelector$requestSystemPermission$1
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                MediaSelector.IOnPermissionRequest iOnPermissionRequest2 = iOnPermissionRequest;
                if (iOnPermissionRequest2 != null) {
                    iOnPermissionRequest2.LIZIZ();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                MediaSelector.IOnPermissionRequest iOnPermissionRequest2 = iOnPermissionRequest;
                if (iOnPermissionRequest2 != null) {
                    iOnPermissionRequest2.LIZ(permissions);
                }
            }
        }, "bpea-miniapp_ChooseMediaMenu_permission");
    }
}
