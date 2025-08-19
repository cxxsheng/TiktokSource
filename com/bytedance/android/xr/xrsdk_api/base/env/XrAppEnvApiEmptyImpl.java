package com.bytedance.android.xr.xrsdk_api.base.env;

import android.app.Activity;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrAppEnvApiEmptyImpl implements IXrAppEnvApi {
    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LIZJ(Activity activity) {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJFF(String conversationId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJI(Function0<Unit> onUserLogout, Function0<Unit> onUserLogin, Function0<Unit> onUserSwitched) {
        Intrinsics.checkNotNullParameter(onUserLogout, "onUserLogout");
        Intrinsics.checkNotNullParameter(onUserLogin, "onUserLogin");
        Intrinsics.checkNotNullParameter(onUserSwitched, "onUserSwitched");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJII() {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final Activity LJIIIIZZ() {
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJIIJ() {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJIIJJI(Activity activity, String[] permissions, PermissionRequestCallback permissionRequestCallback, String des) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(permissionRequestCallback, "permissionRequestCallback");
        Intrinsics.checkNotNullParameter(des, "des");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final Class LJIIL() {
        return null;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJIILIIL(Activity activity, String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return false;
    }
}
