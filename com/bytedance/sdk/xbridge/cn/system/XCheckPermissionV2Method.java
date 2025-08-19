package com.bytedance.sdk.xbridge.cn.system;

import X.AbstractC1123220fE5;
import X.C1518080pUx;
import X.C1518140pV3;
import X.InterfaceC1151900fyL;
import X.InterfaceC1518410pVU;
import android.app.Activity;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public final class XCheckPermissionV2Method extends AbstractC1123220fE5 {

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
        CONTACTS(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CONTACTS")),
        UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

        public static final C1518140pV3 Companion = new Object() { // from class: X.0pV3
        };
        public final List<String> permission;

        public final List<String> getPermission() {
            return this.permission;
        }

        Permission(List list) {
            this.permission = list;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        Permission permissionValueOf;
        boolean zLJIIIIZZ;
        boolean zLJIIIZ;
        InterfaceC1518410pVU params = (InterfaceC1518410pVU) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String permission = params.getPermission();
        Permission.Companion.getClass();
        if (permission != null) {
            try {
                String upperCase = permission.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                permissionValueOf = Permission.valueOf(upperCase);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.xch2", "gpebna", "java/lang/Exception", ProfileManager.VERSION);
                permissionValueOf = Permission.UNKNOWN;
            }
        } else {
            permissionValueOf = Permission.UNKNOWN;
        }
        if (permissionValueOf == Permission.UNKNOWN) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "Illegal permission", null, 4, null);
            return;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        String str = "permitted";
        boolean zAreNotificationsEnabled = false;
        if (permissionValueOf == Permission.NOTIFICATION) {
            try {
                zAreNotificationsEnabled = NotificationManagerCompat.from(ownerActivity).areNotificationsEnabled();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.sys3.xch1", "hnot2pe", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
            InterfaceC1151900fyL interfaceC1151900fyL = (InterfaceC1151900fyL) xBaseModelCreateXModel;
            if (!zAreNotificationsEnabled) {
                str = "undetermined";
            }
            interfaceC1151900fyL.setStatus(str);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            return;
        }
        if (permissionValueOf != Permission.LOCATION && permissionValueOf != Permission.FINE_LOCATION) {
            if (permissionValueOf == Permission.PHOTOALBUM) {
                String accessLevel = params.getAccessLevel();
                String str2 = "readWrite";
                if (accessLevel == null) {
                    accessLevel = "readWrite";
                }
                boolean zLJIILJJIL = C1518080pUx.LJIILJJIL(ownerActivity, accessLevel);
                String accessLevel2 = params.getAccessLevel();
                if (accessLevel2 != null) {
                    str2 = accessLevel2;
                }
                boolean zLJIILL = C1518080pUx.LJIILL(ownerActivity, str2);
                if (zLJIILJJIL) {
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                    ((InterfaceC1151900fyL) xBaseModelCreateXModel2).setStatus("permitted");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                    return;
                } else if (zLJIILL) {
                    XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                    ((InterfaceC1151900fyL) xBaseModelCreateXModel3).setStatus("denied");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel3, null, 2, null);
                    return;
                } else {
                    XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                    ((InterfaceC1151900fyL) xBaseModelCreateXModel4).setStatus("undetermined");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel4, null, 2, null);
                    return;
                }
            }
            List<String> permission2 = permissionValueOf.getPermission();
            if (permission2.size() == 1) {
                String str3 = (String) CollectionsKt___CollectionsKt.first((List) permission2);
                if (str3 != null && ContextCompat.checkSelfPermission(ownerActivity, str3) != -1) {
                    zAreNotificationsEnabled = true;
                }
            } else {
                for (String str4 : permission2) {
                    if (str4 != null && ContextCompat.checkSelfPermission(ownerActivity, str4) == -1) {
                        break;
                    }
                }
                zAreNotificationsEnabled = true;
            }
            boolean zLJIIL = C1518080pUx.LJIIL(ownerActivity, permission2);
            if (zAreNotificationsEnabled) {
                XBaseModel xBaseModelCreateXModel5 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                ((InterfaceC1151900fyL) xBaseModelCreateXModel5).setStatus("permitted");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel5, null, 2, null);
                return;
            } else if (zLJIIL) {
                XBaseModel xBaseModelCreateXModel6 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                ((InterfaceC1151900fyL) xBaseModelCreateXModel6).setStatus("denied");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel6, null, 2, null);
                return;
            } else {
                XBaseModel xBaseModelCreateXModel7 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
                ((InterfaceC1151900fyL) xBaseModelCreateXModel7).setStatus("undetermined");
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel7, null, 2, null);
                return;
            }
        }
        if (permissionValueOf == Permission.FINE_LOCATION) {
            zAreNotificationsEnabled = true;
        }
        if (!C1518080pUx.LJIIJ(ownerActivity)) {
            XBaseModel xBaseModelCreateXModel8 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
            ((InterfaceC1151900fyL) xBaseModelCreateXModel8).setStatus("denied");
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel8, null, 2, null);
            return;
        }
        if (zAreNotificationsEnabled) {
            zLJIIIIZZ = C1518080pUx.LJII(ownerActivity);
            zLJIIIZ = C1518080pUx.LJIILIIL(ownerActivity, C1518080pUx.LIZ());
        } else {
            zLJIIIIZZ = C1518080pUx.LJIIIIZZ(ownerActivity);
            zLJIIIZ = C1518080pUx.LJIIIZ(ownerActivity);
        }
        XBaseModel xBaseModelCreateXModel9 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1151900fyL.class));
        InterfaceC1151900fyL interfaceC1151900fyL2 = (InterfaceC1151900fyL) xBaseModelCreateXModel9;
        if (!zLJIIIIZZ) {
            if (!zLJIIIZ) {
                str = "undetermined";
            } else {
                str = "denied";
            }
        }
        interfaceC1151900fyL2.setStatus(str);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel9, null, 2, null);
    }
}
