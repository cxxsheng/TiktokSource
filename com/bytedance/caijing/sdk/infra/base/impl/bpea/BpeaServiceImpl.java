package com.bytedance.caijing.sdk.infra.base.impl.bpea;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.hardware.Camera;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService;
import com.bytedance.caijing.sdk.infra.base.impl.bpea.EzPermissionUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS149S1200000_20;
import kotlin.jvm.internal.ALambdaS196S1100000_20;
import kotlin.jvm.internal.ALambdaS483S0200000_10;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class BpeaServiceImpl implements BpeaService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final Camera openCamera(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return Camera1Entry.Companion.open(TokenCert.Companion.with(token));
    }

    public static void LIZ(Function0 function0, Function0 function02) {
        try {
            function02.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.bp.bpe2", "saf2cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            function0.invoke();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final int getNetworkType(TelephonyManager telephonyManager, String token) {
        Integer networkType;
        Intrinsics.checkNotNullParameter(token, "token");
        if (telephonyManager != null && (networkType = TelephonyManagerEntry.Companion.getNetworkType(telephonyManager, TokenCert.Companion.with(token))) != null) {
            return networkType.intValue();
        }
        return -1;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final void releaseCamera(Camera camera, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        LIZ(new ALambdaS846S0100000_15(camera, 503), new ALambdaS196S1100000_20(camera, token, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final String alipay(Function0<String> pay, String token) {
        Intrinsics.checkNotNullParameter(pay, "pay");
        Intrinsics.checkNotNullParameter(token, "token");
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AppJumpEntry.checkStartActivityAuth(tokenCertWith, null, new ALambdaS483S0200000_10(objectRef, (Ref.ObjectRef<String>) pay, (Function0<String>) 1));
        return (String) objectRef.element;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final String getNetworkOperatorIfAvailable(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return TelephonyManagerEntry.Companion.getNetworkOperator((TelephonyManager) systemService, tokenCertWith);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final ClipData getPrimaryClip(ClipboardManager clipboardManager, String token) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(token, "token");
        try {
            objInvoke = new ALambdaS196S1100000_20(clipboardManager, token, 3).invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.bp.bpe2", "saf2cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            objInvoke = null;
        }
        return (ClipData) objInvoke;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final String getSimLabelIfAvailable(Context context, String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return TelephonyManagerEntry.Companion.getSimSerialNumber((TelephonyManager) systemService, tokenCertWith);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final Camera openCamera(int i, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return Camera1Entry.Companion.open(i, TokenCert.Companion.with(token));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final void setClipboardText(ClipboardManager clipboardManager, CharSequence charSequence, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (charSequence == null) {
            return;
        }
        LIZ(AFLambdaS318S0000000_20.get$arr$(38), new ALambdaS149S1200000_20(clipboardManager, charSequence, token, 3));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final void setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (clipData == null) {
            return;
        }
        LIZ(AFLambdaS318S0000000_20.get$arr$(39), new ALambdaS136S1200000_7(clipboardManager, clipData, token, 15));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final void wrapStartActivityByBpea(String token, Map<String, ? extends Object> map, Function0<Unit> invoke) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        TokenCert tokenCertWith = TokenCert.Companion.with(token);
        if (map != null) {
            tokenCertWith.attachCustomInfo(map);
        }
        AppJumpEntry.checkStartActivityAuth(tokenCertWith, null, new ALambdaS904S0100000_20(invoke, (Function0<Unit>) 39));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.pm.PackageInfo getPackageInfo(android.content.pm.PackageManager r17, java.lang.String r18, int r19, java.lang.String r20) {
        /*
            r16 = this;
            java.lang.String r0 = "pm"
            r4 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "packageName"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "token"
            r3 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.bpea.entry.api.device.info.PackageManagerEntry$Companion r2 = com.bytedance.bpea.entry.api.device.info.PackageManagerEntry.Companion
            com.bytedance.bpea.cert.token.TokenCert$Companion r0 = com.bytedance.bpea.cert.token.TokenCert.Companion
            com.bytedance.bpea.cert.token.TokenCert r0 = r0.with(r3)
            r3 = r19
            java.util.List r2 = r2.getInstalledPackages(r4, r3, r0)
            r0 = 0
            if (r2 == 0) goto L8a
            java.util.Iterator r6 = r2.iterator()
        L2a:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L88
            java.lang.Object r5 = r6.next()
            r11 = r5
            android.content.pm.PackageInfo r11 = (android.content.pm.PackageInfo) r11
            r4 = 101321(0x18bc9, float:1.41981E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r11)
            if (r2 != 0) goto L96
            r3 = 0
            java.lang.Object[] r12 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r11, r12)
            if (r2 != 0) goto L96
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "Ljava/lang/String;"
            r14.<init>(r3, r2)
            r2 = 386416954(0x1708413a, float:4.40263E-25)
            r14.setHashTokenValue(r2)
            r2 = 1
            r14.psm = r2
            r8 = 101321(0x18bc9, float:1.41981E-40)
            java.lang.String r9 = "android/content/pm/PackageInfo"
            java.lang.String r10 = "packageName"
            java.lang.String r13 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L8b
            java.lang.String r9 = "android/content/pm/PackageInfo"
            java.lang.String r10 = "packageName"
            java.lang.Object r13 = r3.getReturnValue()
            r15 = 0
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r13 = r3.getReturnValue()
        L81:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            if (r2 == 0) goto L2a
            r0 = r5
        L88:
            android.content.pm.PackageInfo r0 = (android.content.pm.PackageInfo) r0
        L8a:
            return r0
        L8b:
            java.lang.String r13 = r11.packageName
            java.lang.String r9 = "android/content/pm/PackageInfo"
            java.lang.String r10 = "packageName"
            r15 = 1
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            goto L81
        L96:
            java.lang.String r13 = r11.packageName
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.bpea.BpeaServiceImpl.getPackageInfo(android.content.pm.PackageManager, java.lang.String, int, java.lang.String):android.content.pm.PackageInfo");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.bpea.BpeaService
    public final void requestEzPermission(Activity activity, String[] permissions, String token, final BpeaService.PermissionCallback callback) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EzPermissionUtils.LIZ.getClass();
        if (!activity.isFinishing() && token.length() != 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder");
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.core.PermissionResultListener");
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ezpermission.EzPermission").getDeclaredMethod("with", Activity.class, Cert.class);
                try {
                    EzPermissionUtils.Companion.LIZ(activity, permissions, TokenCert.Companion.with(token), new InvocationHandler() { // from class: com.bytedance.caijing.sdk.infra.base.impl.bpea.EzPermissionUtils$Companion$requestEzPermission$1
                        @Override // java.lang.reflect.InvocationHandler
                        public final Object invoke(Object obj, Method method, Object[] objArr) {
                            Object obj2 = objArr[0];
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                            Object obj3 = objArr[1];
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List<String> list = (List) obj3;
                            Object obj4 = objArr[2];
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List<String> list2 = (List) obj4;
                            BpeaService.PermissionCallback permissionCallback = callback;
                            if (permissionCallback != null) {
                                permissionCallback.onEzPermissionResult(zBooleanValue, list, list2);
                                return Unit.INSTANCE;
                            }
                            return null;
                        }
                    });
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.bp.ezp1", "reezpe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    callback.onRequestPermissions();
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.bp.ezp1", "haezpe", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                callback.onRequestPermissions();
                return;
            }
        }
        callback.onEzPermissionResult(false, CollectionsKt__CollectionsKt.emptyList(), ArraysKt___ArraysKt.toList(permissions));
    }
}
