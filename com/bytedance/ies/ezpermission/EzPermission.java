package com.bytedance.ies.ezpermission;

import X.C1I27;
import X.C443480HKl;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.global.EzPermissionGlobalConfig;
import com.bytedance.ies.ezpermission.core.permissions.PermissionTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EzPermission {
    public static volatile EzPermissionGlobalConfig globalConfig;
    public static final EzPermission INSTANCE = new EzPermission();
    public static AtomicInteger globalConfigLock = new AtomicInteger(0);

    public final EzPermissionGlobalConfig getGlobalConfig() {
        if (globalConfigLock.get() < 2 && globalConfig == null) {
            C443480HKl c443480HKl = C443480HKl.LIZ;
            AtomicInteger atomicInteger = globalConfigLock;
            AFLambdaS350S0000000_52 aFLambdaS350S0000000_52 = AFLambdaS350S0000000_52.get$arr$(189);
            c443480HKl.getClass();
            C443480HKl.LIZ(atomicInteger, aFLambdaS350S0000000_52);
        }
        return globalConfig;
    }

    public final void setGlobalConfig(EzPermissionGlobalConfig ezPermissionGlobalConfig) {
        globalConfig = ezPermissionGlobalConfig;
    }

    @JvmStatic
    public static final void init(EzPermissionGlobalConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        globalConfig = config;
    }

    @JvmStatic
    public static final EzPermissionRequestBuilder with(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new EzPermissionRequestBuilder(fragment, (Cert) null);
    }

    @JvmStatic
    public static final EzPermissionRequestBuilder with(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new EzPermissionRequestBuilder(activity, (Cert) null);
    }

    @JvmStatic
    public static final EzPermissionRequestBuilder with(Fragment fragment, Cert cert) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cert, "cert");
        return new EzPermissionRequestBuilder(fragment, cert);
    }

    @JvmStatic
    public static final boolean isGranted(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return PermissionTransformer.LIZ(permission).LIZLLL(context);
    }

    @JvmStatic
    public static final EzPermissionRequestBuilder with(Activity activity, Cert cert) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        return new EzPermissionRequestBuilder(activity, cert);
    }

    @JvmStatic
    public static final boolean isAllGranted(Context context, String... permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        ArrayList arrayList = new ArrayList(permissions.length);
        for (String str : permissions) {
            arrayList.add(PermissionTransformer.LIZ(str));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C1I27) it.next()).LIZLLL(context)) {
                return false;
            }
        }
        return true;
    }
}
