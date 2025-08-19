package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.ipc.HonorApiAvailability$PackageStates;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class b {
    public static String a(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static byte[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("0x");
                int i2 = i * 2;
                sb.append(new String(new byte[]{bytes[i2]}, StandardCharsets.UTF_8));
                byte bByteValue = (byte) (Byte.decode(StringBuilderCache.release(sb)).byteValue() << 4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("0x");
                sb2.append(new String(new byte[]{bytes[i2 + 1]}, StandardCharsets.UTF_8));
                bArr[i] = (byte) (bByteValue ^ Byte.decode(StringBuilderCache.release(sb2)).byteValue());
            }
        } catch (NumberFormatException e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("hex string 2 byte array exception : ");
            sb3.append(e.getMessage());
            StringBuilderCache.release(sb3);
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, int i) {
        if (bArr == null) {
            return bArr;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i < 0) {
                bArr[i2] = (byte) (bArr[i2] << (-i));
            } else {
                bArr[i2] = (byte) (bArr[i2] >> i);
            }
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr != null) {
            int length = bArr.length;
            if (bArr2.length != length) {
                return null;
            }
            bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
        }
        return bArr3;
    }

    public static String com_hihonor_push_sdk_b_894669147_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(894669147);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static <TResult> a1 a(Callable<TResult> callable) {
        ExecutorService executorService = o0.c.b;
        n0 n0Var = new n0();
        try {
            executorService.execute(new z0(n0Var, callable));
        } catch (Exception e) {
            n0Var.a(e);
        }
        return n0Var.a;
    }

    public static void a(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    public static <TResult> TResult a(a1 a1Var) {
        boolean z;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            synchronized (a1Var.a) {
                z = a1Var.b;
            }
            if (!z) {
                y0 y0Var = new y0();
                o0 o0Var = o0.c;
                a1Var.a(new x0(o0Var.a, y0Var));
                a1Var.a(new v0(o0Var.a, y0Var));
                a1Var.a(new r0(o0Var.a, y0Var));
                y0Var.a.await();
            }
            if (a1Var.e()) {
                return (TResult) a1Var.c();
            }
            throw new ExecutionException(a1Var.b());
        }
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    public static ApiException a(Exception exc) {
        if (exc.getCause() instanceof ApiException) {
            return (ApiException) exc.getCause();
        }
        if (exc instanceof ApiException) {
            return (ApiException) exc;
        }
        return new ApiException(-1, exc.getMessage());
    }

    public static RequestHeader a() throws ApiException {
        String strReplace;
        Context contextA = l.e.a();
        String strValueOf = null;
        try {
            Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(contextA.getPackageManager(), contextA.getPackageName(), 128).metaData.get("com.hihonor.push.app_id");
            if (obj != null) {
                strValueOf = String.valueOf(obj);
            }
        } catch (PackageManager.NameNotFoundException e) {
            c.a("ConfigUtils", "getPushAppId", e);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPushAppId Parameter is ");
            sb.append(strValueOf);
            StringBuilderCache.release(sb);
            String strA = a(contextA, contextA.getPackageName());
            if (!TextUtils.isEmpty(strA)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkPushCertFingerprint Parameter is ");
                sb2.append(strA);
                StringBuilderCache.release(sb2);
                RequestHeader requestHeader = new RequestHeader();
                requestHeader.setPackageName(contextA.getPackageName());
                requestHeader.setAppId(strValueOf);
                requestHeader.setCertificateFingerprint(strA);
                d dVar = d.b;
                requestHeader.setPushToken(dVar.b(contextA));
                synchronized (dVar) {
                    dVar.a(contextA);
                    SharedPreferences sharedPreferences = d.a.a;
                    if (sharedPreferences != null) {
                        strReplace = sharedPreferences.getString("key_aaid", "");
                    } else {
                        strReplace = "";
                    }
                    if (TextUtils.isEmpty(strReplace)) {
                        strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getRandomUUID UUID =");
                        sb3.append(strReplace);
                        StringBuilderCache.release(sb3);
                        d.a.a("key_aaid", strReplace);
                    }
                }
                requestHeader.setAAID(strReplace);
                requestHeader.setSdkVersion(70061303);
                return requestHeader;
            }
            c.a("checkPushConfig Parameter is missing.");
            throw HonorPushErrorEnum.ERROR_CERT_FINGERPRINT_EMPTY.toApiException();
        }
        c.a("checkPushConfig Parameter is missing");
        throw HonorPushErrorEnum.ERROR_NO_APPID.toApiException();
    }

    public static void a(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (Exception e) {
            c.a("DeflateUtil", "close", e);
        }
    }

    public static int b(Context context) {
        HonorApiAvailability$PackageStates honorApiAvailability$PackageStates;
        if (context != null) {
            RemoteServiceBean remoteServiceBeanA = a(context);
            String packageName = remoteServiceBeanA.getPackageName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("service package name is ");
            sb.append(packageName);
            StringBuilderCache.release(sb);
            if (TextUtils.isEmpty(packageName)) {
                honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
            } else {
                try {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), packageName, 0).enabled) {
                        honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.ENABLED;
                    } else {
                        honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.DISABLED;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
                }
            }
            if (HonorApiAvailability$PackageStates.NOT_INSTALLED.equals(honorApiAvailability$PackageStates)) {
                return 8002008;
            }
            if (HonorApiAvailability$PackageStates.DISABLED.equals(honorApiAvailability$PackageStates)) {
                return 8002007;
            }
            if (TextUtils.equals(packageName, "android") && !TextUtils.isEmpty(remoteServiceBeanA.getPackageSignature())) {
                return HonorPushErrorEnum.SUCCESS.statusCode;
            }
            return 8002006;
        }
        throw new NullPointerException("context must not be null.");
    }

    public static RemoteServiceBean a(Context context) {
        RemoteServiceBean remoteServiceBean = new RemoteServiceBean();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("android", "com.hihonor.android.pushagentproxy.HiPushService"));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                String strCom_hihonor_push_sdk_b_894669147_android_content_pm_ApplicationInfo_packageName = com_hihonor_push_sdk_b_894669147_android_content_pm_ApplicationInfo_packageName(next.serviceInfo.applicationInfo);
                String strA = a(context, strCom_hihonor_push_sdk_b_894669147_android_content_pm_ApplicationInfo_packageName);
                remoteServiceBean.setPackageName(strCom_hihonor_push_sdk_b_894669147_android_content_pm_ApplicationInfo_packageName);
                remoteServiceBean.setPackageServiceName(next.serviceInfo.name);
                remoteServiceBean.setPackageSignature(strA);
            }
        }
        return remoteServiceBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004f -> B:17:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r11, java.lang.String r12) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getCertFingerprint pkgName="
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = "isOnlyOne="
            r1.append(r0)
            r10 = 1
            r1.append(r10)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            android.content.pm.PackageManager r3 = r11.getPackageManager()
            r0 = 0
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            r1 = 30
            if (r2 < r1) goto L44
            r1 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r3, r12, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            if (r1 == 0) goto L4f
            android.content.pm.SigningInfo r2 = r1.signingInfo     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            if (r2 == 0) goto L4f
            boolean r1 = r2.hasMultipleSigners()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            if (r1 == 0) goto L3f
            android.content.pm.Signature[] r11 = r2.getApkContentsSigners()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            goto L50
        L3f:
            android.content.pm.Signature[] r11 = r2.getSigningCertificateHistory()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            goto L50
        L44:
            r1 = 64
            android.content.pm.PackageInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r3, r12, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            if (r1 == 0) goto L4f
            android.content.pm.Signature[] r11 = r1.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4f
            goto L50
        L4f:
            r11 = r0
        L50:
            r8 = 0
            if (r11 == 0) goto L9d
            int r1 = r11.length
            if (r1 <= 0) goto L9d
            int r7 = r11.length
            r6 = 0
        L58:
            if (r6 >= r7) goto L9d
            r1 = r11[r6]
            byte[] r2 = r1.toByteArray()
            java.lang.String r1 = "SHA256"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.security.NoSuchAlgorithmException -> L97
            byte[] r12 = r1.digest(r2)     // Catch: java.security.NoSuchAlgorithmException -> L97
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.security.NoSuchAlgorithmException -> L97
            r5.<init>()     // Catch: java.security.NoSuchAlgorithmException -> L97
            int r4 = r12.length     // Catch: java.security.NoSuchAlgorithmException -> L97
            r3 = 0
        L71:
            if (r3 >= r4) goto L92
            r1 = r12[r3]     // Catch: java.security.NoSuchAlgorithmException -> L97
            r1 = r1 & 255(0xff, float:3.57E-43)
            java.lang.String r2 = java.lang.Integer.toHexString(r1)     // Catch: java.security.NoSuchAlgorithmException -> L97
            java.util.Locale r1 = java.util.Locale.ENGLISH     // Catch: java.security.NoSuchAlgorithmException -> L97
            java.lang.String r2 = r2.toUpperCase(r1)     // Catch: java.security.NoSuchAlgorithmException -> L97
            int r1 = r2.length()     // Catch: java.security.NoSuchAlgorithmException -> L97
            if (r1 != r10) goto L8c
            java.lang.String r1 = "0"
            r5.append(r1)     // Catch: java.security.NoSuchAlgorithmException -> L97
        L8c:
            r5.append(r2)     // Catch: java.security.NoSuchAlgorithmException -> L97
            int r3 = r3 + 1
            goto L71
        L92:
            java.lang.String r1 = r5.toString()     // Catch: java.security.NoSuchAlgorithmException -> L97
            goto L98
        L97:
            r1 = r0
        L98:
            if (r1 == 0) goto Laa
            r9.add(r1)
        L9d:
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto La9
            java.lang.Object r0 = r9.get(r8)
            java.lang.String r0 = (java.lang.String) r0
        La9:
            return r0
        Laa:
            int r6 = r6 + 1
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.push.sdk.b.a(android.content.Context, java.lang.String):java.lang.String");
    }
}
