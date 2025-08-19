package com.bytedance.minigame.merge.appbase.media;

import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import java.util.List;

/* loaded from: classes30.dex */
public interface BdpChooseImageCallback {

    /* renamed from: com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback$-CC, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class CC {
        public static void $default$onDenied(BdpChooseImageCallback bdpChooseImageCallback, AppPermissionResult appPermissionResult) {
        }

        public static void $default$onDenied(BdpChooseImageCallback bdpChooseImageCallback, List list) {
        }

        public static void $default$onGranted(BdpChooseImageCallback bdpChooseImageCallback) {
        }

        public static void $default$onGranted(BdpChooseImageCallback bdpChooseImageCallback, AppPermissionResult appPermissionResult) {
        }
    }

    void onCancel();

    void onDenied(AppPermissionResult appPermissionResult);

    void onDenied(List<PermitResult> list);

    void onFail(String str);

    void onGranted();

    void onGranted(AppPermissionResult appPermissionResult);

    void onSuccess(List<BdpMediaEntity> list);
}
