package com.ss.android.ugc.aweme.lancet;

import X.AbstractC392601Xt;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.ext.fast.KevaMultiProcessFast;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("package_manager_get_application_info_opt")
/* loaded from: classes14.dex */
public final class PackageManagerLancetOpt2 extends AbstractC392601Xt {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;
    public static String mPackageName;
    public static final PackageManagerLancetOpt2 INSTANCE = new PackageManagerLancetOpt2();
    public static ConcurrentHashMap<String, ApplicationInfo> store = new ConcurrentHashMap<>();

    @Group("开启Obj存储")
    public static final int ENABLE_OBJ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "package_manager_get_application_info_opt";
    }

    public final ConcurrentHashMap<String, ApplicationInfo> getStore() {
        return store;
    }

    @JvmStatic
    public static final boolean isKevaInited() {
        return KevaMultiProcessFast.enable();
    }

    private final boolean isEnable() {
        if (isKevaInited() && getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "package_manager_get_application_info_opt", 31744, 0));
    }

    public final void setStore(ConcurrentHashMap<String, ApplicationInfo> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        store = concurrentHashMap;
    }

    @JvmStatic
    public static final void store(String str, ApplicationInfo applicationInfo) {
        if (str != null && str.length() != 0 && applicationInfo != null) {
            PackageManagerLancetOpt2 packageManagerLancetOpt2 = INSTANCE;
            if (packageManagerLancetOpt2.isEnable() && packageManagerLancetOpt2.getValue().intValue() == ENABLE_OBJ) {
                store.put(str, applicationInfo);
            }
        }
    }

    @JvmStatic
    public static final ApplicationInfo get(String str, String str2) {
        String packageName = mPackageName;
        if (packageName == null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (applicationContext != null && (packageName = applicationContext.getPackageName()) != null) {
                mPackageName = packageName;
            } else {
                packageName = null;
            }
        }
        if (!Intrinsics.areEqual(str, packageName) || str2 == null || str2.length() == 0) {
            return null;
        }
        PackageManagerLancetOpt2 packageManagerLancetOpt2 = INSTANCE;
        if (!packageManagerLancetOpt2.isEnable() || packageManagerLancetOpt2.getValue().intValue() != ENABLE_OBJ) {
            return null;
        }
        return store.get(str2);
    }
}
