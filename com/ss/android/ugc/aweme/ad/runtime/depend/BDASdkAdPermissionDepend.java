package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C0KY8;
import X.C538520KxT;
import android.app.Activity;
import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class BDASdkAdPermissionDepend extends C538520KxT {
    @Override // X.C538520KxT, com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend
    public final boolean hasPermissions(Context context, List<String> permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        String[] strArr = (String[]) permissions.toArray(new String[0]);
        return EzPermission.isAllGranted(context, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // X.C538520KxT, com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend
    public final boolean requestPermission(Activity activity, List<String> permissions, final C0KY8 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-commercialize_depend_runtime_PermissionDependImpl"));
        ezPermissionRequestBuilderWith.permissions(permissions);
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KY7
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                callback.onResult(z, grantedList, deniedList);
            }
        });
        return true;
    }
}
