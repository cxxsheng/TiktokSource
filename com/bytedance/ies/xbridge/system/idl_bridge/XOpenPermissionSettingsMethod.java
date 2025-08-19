package com.bytedance.ies.xbridge.system.idl_bridge;

import X.AbstractC1493980os5;
import X.C1518180pV7;
import X.C1518190pV8;
import X.C1518210pVA;
import X.InterfaceC1517870pUc;
import X.InterfaceC1518200pV9;
import X.InterfaceC1518450pVY;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public final class XOpenPermissionSettingsMethod extends AbstractC1493980os5 {
    public CompletionBlock<InterfaceC1517870pUc> d;
    public Permission e;
    public Lifecycle.Event f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 221));

    public enum Permission {
        CAMERA(CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA")),
        MICROPHONE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO")),
        PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
        VIBRATE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE")),
        READ_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR")),
        WRITE_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR")),
        CALENDAR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"})),
        NOTIFICATION(CollectionsKt__CollectionsJVMKt.listOf("")),
        LOCATION(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})),
        UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

        public static final C1518210pVA Companion = new Object() { // from class: X.0pVA
        };
        public final List<String> permission;

        public final List<String> getPermission() {
            return this.permission;
        }

        Permission(List list) {
            this.permission = list;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cc A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(android.content.Context r10) {
        /*
            r9 = this;
            com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod$Permission r0 = r9.e
            r3 = -1
            if (r0 != 0) goto Lc2
            r1 = -1
        L6:
            java.lang.String r6 = "c.b.ie.xb.sys3.idl2.xop10"
            java.lang.String r5 = "1"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r4 = "undetermined"
            r8 = 0
            r7 = 1
            if (r1 == r7) goto Lb7
            r0 = 2
            if (r1 == r0) goto L61
            com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod$Permission r1 = r9.e
            com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod$Permission r0 = com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod.Permission.PHOTOALBUM
            if (r1 != r0) goto L5a
            java.util.List r2 = X.C0HJS.LIZ(r10)
        L1f:
            if (r2 == 0) goto L40
            int r0 = r2.size()
            if (r0 != r7) goto L41
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L36
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r10, r0)
            if (r0 == r3) goto L36
        L35:
            r8 = 1
        L36:
            boolean r0 = r9.LIZLLL(r10, r2)
            if (r8 != 0) goto Lcc
            if (r0 == 0) goto L40
        L3e:
            java.lang.String r4 = "denied"
        L40:
            return r4
        L41:
            java.util.Iterator r1 = r2.iterator()
        L45:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L45
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r10, r0)
            if (r0 != r3) goto L45
            goto L36
        L5a:
            if (r1 == 0) goto L40
            java.util.List r2 = r1.getPermission()
            goto L1f
        L61:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L7e
            java.lang.String r0 = "location"
            java.lang.Object r1 = r10.getSystemService(r0)
            boolean r0 = r1 instanceof android.location.LocationManager
            if (r0 == 0) goto L7b
            android.location.LocationManager r1 = (android.location.LocationManager) r1
            if (r1 == 0) goto L7b
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled(r1)
            if (r0 != 0) goto L95
        L7b:
            java.lang.String r4 = "restricted"
            return r4
        L7e:
            android.content.ContentResolver r1 = r10.getContentResolver()     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = "location_mode"
            int r0 = android.provider.Settings.Secure.getInt(r1, r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto L7b
            goto L95
        L8b:
            r1 = move-exception
            java.lang.String r0 = "isloc1serena2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L7b
        L95:
            java.lang.String r2 = "android.permission.ACCESS_COARSE_LOCATION"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r10, r2)
            java.lang.String r1 = "android.permission.ACCESS_FINE_LOCATION"
            if (r0 == r3) goto La6
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r10, r1)
            if (r0 == r3) goto La6
            r8 = 1
        La6:
            java.lang.String[] r0 = new java.lang.String[]{r2, r1}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r0 = r9.LIZLLL(r10, r0)
            if (r8 != 0) goto Lcc
            if (r0 == 0) goto L40
            goto L3e
        Lb7:
            androidx.core.app.NotificationManagerCompat r0 = androidx.core.app.NotificationManagerCompat.from(r10)     // Catch: java.lang.Exception -> Lcf
            boolean r0 = r0.areNotificationsEnabled()     // Catch: java.lang.Exception -> Lcf
            if (r0 == 0) goto L40
            goto Lcc
        Lc2:
            int[] r1 = X.C1518170pV6.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            goto L6
        Lcc:
            java.lang.String r4 = "permitted"
            return r4
        Lcf:
            r1 = move-exception
            java.lang.String r0 = "chnot2pe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod.LIZJ(android.content.Context):java.lang.String");
    }

    public final boolean LIZLLL(Context context, List<String> list) {
        Activity activity;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        for (String str : list) {
            if (str != null && !ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Permission permissionValueOf;
        Intent intentLIZLLL;
        Intent intentLIZLLL2;
        Intent intentLIZJ;
        ComponentActivity componentActivity;
        InterfaceC1518450pVY params = (InterfaceC1518450pVY) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String permission = params.getPermission();
        Permission.Companion.getClass();
        if (permission != null) {
            try {
                String upperCase = permission.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                permissionValueOf = Permission.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xb.sys3.idl2.xop3", "gpebna", "java/lang/Exception", ProfileManager.VERSION);
                permissionValueOf = Permission.UNKNOWN;
            }
        } else {
            permissionValueOf = Permission.UNKNOWN;
        }
        if (permissionValueOf == Permission.UNKNOWN) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Illegal permission", null, 4, null);
            return;
        }
        this.e = permissionValueOf;
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String strLIZJ = LIZJ(context);
        if (Intrinsics.areEqual(strLIZJ, "permitted")) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1517870pUc.class));
            ((InterfaceC1517870pUc) xBaseModelCreateXModel).setStatus(strLIZJ);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        this.d = callback;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().addObserver((LifecycleObserver) this.g.getValue());
        }
        if (permissionValueOf == Permission.LOCATION && Intrinsics.areEqual(strLIZJ, "restricted")) {
            Map<String, InterfaceC1518200pV9> map = C1518190pV8.LIZ;
            String brand = Build.MANUFACTURER;
            Map<String, InterfaceC1518200pV9> map2 = C1518190pV8.LIZ;
            Intrinsics.checkNotNullExpressionValue(brand, "brand");
            String lowerCase = brand.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            InterfaceC1518200pV9 interfaceC1518200pV9 = map2.get(lowerCase);
            if (interfaceC1518200pV9 == null || (intentLIZJ = interfaceC1518200pV9.LIZJ(context)) == null) {
                intentLIZJ = new C1518180pV7().LIZJ(context);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZJ);
            return;
        }
        if (permissionValueOf == Permission.NOTIFICATION) {
            Map<String, InterfaceC1518200pV9> map3 = C1518190pV8.LIZ;
            String brand2 = Build.MANUFACTURER;
            Map<String, InterfaceC1518200pV9> map4 = C1518190pV8.LIZ;
            Intrinsics.checkNotNullExpressionValue(brand2, "brand");
            String lowerCase2 = brand2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            InterfaceC1518200pV9 interfaceC1518200pV92 = map4.get(lowerCase2);
            if (interfaceC1518200pV92 == null || (intentLIZLLL2 = interfaceC1518200pV92.LIZIZ(context)) == null) {
                intentLIZLLL2 = C1518180pV7.LIZLLL(context);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZLLL2);
            return;
        }
        Map<String, InterfaceC1518200pV9> map5 = C1518190pV8.LIZ;
        String brand3 = Build.MANUFACTURER;
        Map<String, InterfaceC1518200pV9> map6 = C1518190pV8.LIZ;
        Intrinsics.checkNotNullExpressionValue(brand3, "brand");
        String lowerCase3 = brand3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        InterfaceC1518200pV9 interfaceC1518200pV93 = map6.get(lowerCase3);
        if (interfaceC1518200pV93 == null || (intentLIZLLL = interfaceC1518200pV93.LIZ(context)) == null) {
            intentLIZLLL = C1518180pV7.LIZLLL(context);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentLIZLLL);
    }
}
