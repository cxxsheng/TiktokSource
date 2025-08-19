package com.bytedance.bdlocation.permission.request;

import android.app.Fragment;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.permission.request.Permissions;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* loaded from: classes5.dex */
public class PermissionFragment extends Fragment {
    public Permissions.Callback mCallback;

    /* renamed from: com_bytedance_bdlocation_permission_request_PermissionFragment_-1457126103_android_app_Fragment_onRequestPermissionsResult_super, reason: not valid java name */
    public static void m353x47234b4a(Fragment fragment, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102612, fragment)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102612, fragment, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(-1457126103);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102612, "android/app/Fragment", "onRequestPermissionsResult", fragment, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        com_bytedance_bdlocation_permission_request_PermissionFragment_fork_by_sceneContext_onCreate(bundle);
        SceneContextTracker.pop(zPush);
    }

    public void com_bytedance_bdlocation_permission_request_PermissionFragment_fork_by_sceneContext_onCreate(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(this, getArguments().getStringArray("permissions"), 1);
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        m353x47234b4a(this, i, strArr, iArr);
        Permissions.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onRequestPermissionResult(strArr, iArr);
        }
        getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
    }
}
