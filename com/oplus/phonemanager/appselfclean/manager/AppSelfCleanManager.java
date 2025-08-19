package com.oplus.phonemanager.appselfclean.manager;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.oplus.phonemanager.appselfclean.aidl.IAppSelfCleanCallback;
import com.oplus.phonemanager.appselfclean.policy.SelfScanListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppSelfCleanManager {
    public final Context LIZ;
    public final String LIZIZ;
    public Class<?> LIZJ;
    public Object LIZLLL;
    public IAppSelfCleanCallback LJ;
    public ServiceCallback LJFF;
    public final AppSelfCleanManager$selfScanListener$1 LJI;
    public final AppSelfCleanManager$appSelfCleanBinder$1 LJII;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final Class<?> LIZ() {
        Class<?> cls = this.LIZJ;
        if (cls != null) {
            return cls;
        }
        String str = this.LIZIZ;
        if (str != null) {
            try {
                this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return this.LIZJ;
    }

    public final Object LIZIZ() throws NoSuchMethodException, SecurityException {
        Object obj = this.LIZLLL;
        if (obj != null) {
            return obj;
        }
        Class<?> clsLIZ = LIZ();
        if (clsLIZ != null) {
            try {
                Constructor<?> declaredConstructor = clsLIZ.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                this.LIZLLL = declaredConstructor.newInstance(new Object[0]);
            } catch (Exception unused) {
            }
        }
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        Boolean bool;
        Class<?> clsLIZ = LIZ();
        boolean zAreEqual = false;
        if (clsLIZ != null) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ.getMethod("isSupport", new Class[0]), LIZIZ(), new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                    bool = (Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                } else {
                    bool = null;
                }
                zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                return zAreEqual;
            } catch (Exception unused) {
            }
        }
        return zAreEqual;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.phonemanager.appselfclean.manager.AppSelfCleanManager$selfScanListener$1] */
    public AppSelfCleanManager(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJI = new SelfScanListener() { // from class: com.oplus.phonemanager.appselfclean.manager.AppSelfCleanManager$selfScanListener$1
            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onSafeCleanUpCancel() {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onSafeCleanUpCancel();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onSafeCleanUpStart() {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onSafeCleanUpStart();
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onSafeCleanUpFinish(long j) {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onSafeCleanUpFinish(j);
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onScanCancel(int i) {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onScanCancel(i);
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onScanStart(int i) {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onScanStart(i);
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onScanFinish(int i, long j) {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onScanFinish(i, j);
                }
            }

            @Override // com.oplus.phonemanager.appselfclean.policy.SelfScanListener
            public final void onScanProgress(String str, long j, int i) {
                IAppSelfCleanCallback iAppSelfCleanCallback = this.LIZ.LJ;
                if (iAppSelfCleanCallback != null) {
                    iAppSelfCleanCallback.onScanProgress(str, j, i);
                }
            }
        };
        this.LJII = new AppSelfCleanManager$appSelfCleanBinder$1(this);
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo, "context.packageManager.g…T_META_DATA\n            )");
            Bundle bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData;
            if (bundle != null) {
                string = bundle.getString("app.self.clean");
            } else {
                string = null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            string = "";
        }
        this.LIZIZ = string;
    }

    public final void LIZLLL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "verifyfail"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason));
        Class<?> clsLIZ = LIZ();
        if (clsLIZ != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsLIZ.getMethod("onEvent", Map.class), LIZIZ(), new Object[]{mapMapOf});
            } catch (Throwable unused) {
            }
        }
    }
}
