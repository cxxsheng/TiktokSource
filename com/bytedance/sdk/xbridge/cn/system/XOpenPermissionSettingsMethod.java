package com.bytedance.sdk.xbridge.cn.system;

import X.AbstractC1496470ow6;
import X.C1518080pUx;
import X.C1518090pUy;
import X.C1518100pUz;
import X.C1518110pV0;
import X.C1518150pV4;
import X.InterfaceC1517890pUe;
import X.InterfaceC1518130pV2;
import X.InterfaceC1518420pVV;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ComponentActivity;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.system.XOpenPermissionSettingsMethod;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public final class XOpenPermissionSettingsMethod extends AbstractC1496470ow6 {
    public CompletionBlock<InterfaceC1517890pUe> d;
    public Permission e;
    public String f;
    public Lifecycle.Event g;

    public enum Permission {
        CAMERA(CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA")),
        MICROPHONE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO")),
        PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
        VIBRATE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE")),
        READ_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR")),
        WRITE_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR")),
        CALENDAR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"})),
        NOTIFICATION(CollectionsKt__CollectionsJVMKt.listOf("")),
        LOCATION(C1518080pUx.LIZ()),
        FINE_LOCATION(C1518080pUx.LIZ()),
        UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

        public static final C1518150pV4 Companion = new Object() { // from class: X.0pV4
        };
        public final List<String> permission;

        public final List<String> getPermission() {
            return this.permission;
        }

        Permission(List list) {
            this.permission = list;
        }
    }

    public final String LIZ(Context context) {
        int i;
        boolean zLJIIIIZZ;
        boolean zLJIIIZ;
        List<String> permission;
        boolean z;
        Permission permission2 = this.e;
        if (permission2 == null) {
            i = -1;
        } else {
            i = C1518100pUz.LIZ[permission2.ordinal()];
        }
        boolean z2 = false;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    Permission permission3 = this.e;
                    if (permission3 == null || (permission = permission3.getPermission()) == null) {
                        return "undetermined";
                    }
                    if (permission.size() == 1) {
                        String str = (String) CollectionsKt___CollectionsKt.first((List) permission);
                        if (str != null && ContextCompat.checkSelfPermission(context, str) != -1) {
                            z = true;
                        } else {
                            z = false;
                            break;
                        }
                    } else {
                        for (String str2 : permission) {
                            if (str2 != null && ContextCompat.checkSelfPermission(context, str2) == -1) {
                                z = false;
                                break;
                            }
                        }
                        z = true;
                    }
                    Activity activity = (Activity) context;
                    Iterator<T> it = permission.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str3 = (String) it.next();
                        if (str3 != null && !ActivityCompat.shouldShowRequestPermissionRationale(activity, str3)) {
                            z2 = true;
                            break;
                        }
                    }
                    if (!z) {
                        if (!z2) {
                            return "undetermined";
                        }
                    } else {
                        return "permitted";
                    }
                } else {
                    String str4 = this.f;
                    if (str4 == null) {
                        str4 = "readWrite";
                    }
                    boolean zLJIILJJIL = C1518080pUx.LJIILJJIL(context, str4);
                    boolean zLJIILL = C1518080pUx.LJIILL(context, str4);
                    if (!zLJIILJJIL) {
                        if (!zLJIILL) {
                            return "undetermined";
                        }
                    } else {
                        return "permitted";
                    }
                }
            } else {
                if (this.e == Permission.FINE_LOCATION) {
                    z2 = true;
                }
                if (!C1518080pUx.LJIIJ(context)) {
                    return "restricted";
                }
                if (z2) {
                    zLJIIIIZZ = C1518080pUx.LJII(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    zLJIIIZ = C1518080pUx.LJIILIIL(context, C1518080pUx.LIZ());
                } else {
                    zLJIIIIZZ = C1518080pUx.LJIIIIZZ(context);
                    zLJIIIZ = C1518080pUx.LJIIIZ(context);
                }
                if (!zLJIIIIZZ) {
                    if (!zLJIIIZ) {
                        return "undetermined";
                    }
                } else {
                    return "permitted";
                }
            }
            return "denied";
        }
        try {
            if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                return "undetermined";
            }
            return "permitted";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.xop10", "chnot2pe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "undetermined";
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Permission permissionValueOf;
        Intent intentLIZJ;
        Intent intentLIZLLL;
        Intent intentLIZIZ;
        ComponentActivity componentActivity;
        InterfaceC1518420pVV params = (InterfaceC1518420pVV) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GenericLifecycleObserver genericLifecycleObserver = new GenericLifecycleObserver() { // from class: X.0pUg
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                ComponentActivity componentActivity2;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                XOpenPermissionSettingsMethod xOpenPermissionSettingsMethod = this.a;
                IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                Lifecycle.Event event2 = Lifecycle.Event.ON_RESUME;
                if (event != event2 && event != Lifecycle.Event.ON_PAUSE) {
                    return;
                }
                if (xOpenPermissionSettingsMethod.g == Lifecycle.Event.ON_PAUSE && event == event2) {
                    xOpenPermissionSettingsMethod.g = null;
                    Activity ownerActivity = iBDXBridgeContext.getOwnerActivity();
                    if (ownerActivity == null) {
                        CompletionBlock<InterfaceC1517890pUe> completionBlock = xOpenPermissionSettingsMethod.d;
                        if (completionBlock != null) {
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "Context not provided in host", null, 4, null);
                            return;
                        }
                        return;
                    }
                    if ((ownerActivity instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) ownerActivity) != null) {
                        componentActivity2.getLifecycle().removeObserver(this);
                    }
                    String strLIZ = xOpenPermissionSettingsMethod.LIZ(ownerActivity);
                    CompletionBlock<InterfaceC1517890pUe> completionBlock2 = xOpenPermissionSettingsMethod.d;
                    if (completionBlock2 != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1517890pUe.class));
                        InterfaceC1517890pUe interfaceC1517890pUe = (InterfaceC1517890pUe) xBaseModelCreateXModel;
                        if (Intrinsics.areEqual(strLIZ, "restricted")) {
                            strLIZ = "denied";
                        }
                        interfaceC1517890pUe.setStatus(strLIZ);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                    xOpenPermissionSettingsMethod.d = null;
                    return;
                }
                xOpenPermissionSettingsMethod.g = event;
            }
        };
        String permission = params.getPermission();
        Permission.Companion.getClass();
        if (permission != null) {
            try {
                String upperCase = permission.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                permissionValueOf = Permission.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.xop3", "gpebna", "java/lang/Exception", ProfileManager.VERSION);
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
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        this.f = params.getAccessLevel();
        String strLIZ = LIZ(ownerActivity);
        if (Intrinsics.areEqual(strLIZ, "permitted")) {
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1517890pUe.class));
            ((InterfaceC1517890pUe) xBaseModelCreateXModel).setStatus(strLIZ);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        this.d = callback;
        if ((ownerActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) ownerActivity) != null) {
            componentActivity.getLifecycle().addObserver(genericLifecycleObserver);
        }
        if ((permissionValueOf == Permission.LOCATION || permissionValueOf == Permission.FINE_LOCATION) && Intrinsics.areEqual(strLIZ, "restricted")) {
            Map<String, InterfaceC1518130pV2> map = C1518110pV0.LIZ;
            String brand = Build.MANUFACTURER;
            Map<String, InterfaceC1518130pV2> map2 = C1518110pV0.LIZ;
            Intrinsics.checkNotNullExpressionValue(brand, "brand");
            String lowerCase = brand.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            InterfaceC1518130pV2 interfaceC1518130pV2 = map2.get(lowerCase);
            if (interfaceC1518130pV2 == null || (intentLIZJ = interfaceC1518130pV2.LIZJ(ownerActivity)) == null) {
                intentLIZJ = new C1518090pUy().LIZJ(ownerActivity);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intentLIZJ);
            return;
        }
        if (permissionValueOf == Permission.NOTIFICATION) {
            Map<String, InterfaceC1518130pV2> map3 = C1518110pV0.LIZ;
            String brand2 = Build.MANUFACTURER;
            Map<String, InterfaceC1518130pV2> map4 = C1518110pV0.LIZ;
            Intrinsics.checkNotNullExpressionValue(brand2, "brand");
            String lowerCase2 = brand2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            InterfaceC1518130pV2 interfaceC1518130pV22 = map4.get(lowerCase2);
            if (interfaceC1518130pV22 == null || (intentLIZIZ = interfaceC1518130pV22.LIZIZ(ownerActivity)) == null) {
                intentLIZIZ = new C1518090pUy().LIZIZ(ownerActivity);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intentLIZIZ);
            return;
        }
        Map<String, InterfaceC1518130pV2> map5 = C1518110pV0.LIZ;
        String brand3 = Build.MANUFACTURER;
        Map<String, InterfaceC1518130pV2> map6 = C1518110pV0.LIZ;
        Intrinsics.checkNotNullExpressionValue(brand3, "brand");
        String lowerCase3 = brand3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        InterfaceC1518130pV2 interfaceC1518130pV23 = map6.get(lowerCase3);
        if (interfaceC1518130pV23 == null || (intentLIZLLL = interfaceC1518130pV23.LIZ(ownerActivity)) == null) {
            intentLIZLLL = C1518090pUy.LIZLLL(ownerActivity);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intentLIZLLL);
    }
}
