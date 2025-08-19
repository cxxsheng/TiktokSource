package com.tt.miniapp.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes35.dex */
public class ToolUtils {
    public static String sCustomUA;
    public static String sSystemUA;

    /* renamed from: com_tt_miniapp_util_ToolUtils_-1339463945_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m1069x401303f7(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1339463945);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static String getSystemUA() {
        String property;
        if (!TextUtils.isEmpty(sSystemUA)) {
            return sSystemUA;
        }
        try {
            property = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.ToolUtils", "getSystemUA", "java/lang/Exception", ProfileManager.VERSION);
            property = System.getProperty("http.agent");
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = property.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = property.charAt(i);
            if (cCharAt > 31 && cCharAt < 127) {
                stringBuffer.append(cCharAt);
            } else {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        String string = stringBuffer.toString();
        sSystemUA = string;
        return string;
    }

    public static byte[] base64StrToBytes(String str) {
        return Base64.decode(str, 0);
    }

    public static String bytesToBase64Str(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static String bytesToHexStr(byte[] bArr) {
        return HexUtils.encodeHex(bArr);
    }

    public static byte[] hexStrToBytes(String str) {
        return HexUtils.decodeHex(str);
    }

    public static boolean isGGL(String str) {
        return TextUtils.equals(str, "tt8c3dfa801305686d");
    }

    public static byte[] readBytes(String str) {
        return readBytes(str, 0, UserPublishActiveness.INVALID_VALUE);
    }

    public static Bitmap decodeByteArray(byte[] bArr) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.ToolUtils", "decodeByteArray", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return null;
        }
    }

    public static boolean hasPermissionQueryAllPackages(Context context) {
        if (Build.VERSION.SDK_INT >= 30 && ContextCompat.checkSelfPermission(context, "android.permission.QUERY_ALL_PACKAGES") != 0) {
            return false;
        }
        return true;
    }

    public static void clearWebView(WebView webView) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, webView);
        }
        try {
            webView.stopLoading();
            webView.destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.ToolUtils", "clearWebView", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ToolUtils", "clearWebView", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getCharSet(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L7
            return r2
        L7:
            r2.getClass()
            int r0 = r2.hashCode()
            java.lang.String r1 = "latin1"
            switch(r0) {
                case -1388966911: goto L39;
                case -1109877331: goto L32;
                case -119555963: goto L26;
                case 3584301: goto L1d;
                case 111113226: goto L14;
                default: goto L13;
            }
        L13:
            return r2
        L14:
            java.lang.String r0 = "ucs-2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L1d:
            java.lang.String r0 = "ucs2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L26:
            java.lang.String r0 = "utf16le"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L2f:
            java.lang.String r0 = "UTF-16LE"
            return r0
        L32:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L42
            return r2
        L39:
            java.lang.String r0 = "binary"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L42
            return r2
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.ToolUtils.getCharSet(java.lang.String):java.lang.String");
    }

    public static String getCustomUA(IBaseBundleVersionInfo iBaseBundleVersionInfo) {
        if (!TextUtils.isEmpty(sCustomUA)) {
            return sCustomUA;
        }
        String uaName = BdpAppInfoUtil.getInstance().getUaName();
        String pluginVersion = BdpAppInfoUtil.getInstance().getPluginVersion();
        String externalVersionStr = iBaseBundleVersionInfo.getExternalVersionStr();
        if (TextUtils.isEmpty(externalVersionStr)) {
            externalVersionStr = "1.0.0";
        }
        StringBuilder sb = new StringBuilder(getSystemUA());
        if (!TextUtils.isEmpty(uaName)) {
            sb.append(" ");
            sb.append(uaName);
            sb.append("/");
        }
        sb.append(DevicesUtil.getVersion(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()));
        sb.append(" ToutiaoMicroApp/");
        sb.append(externalVersionStr);
        if (!TextUtils.isEmpty(pluginVersion)) {
            sb.append(" PluginVersion/");
            sb.append(pluginVersion);
        }
        String string = sb.toString();
        sCustomUA = string;
        return string;
    }

    public static long byte2Kb(long j, boolean z) {
        double d = j / 1024.0d;
        if (z) {
            return (long) Math.ceil(d);
        }
        return (long) d;
    }

    public static String readString(String str, String str2) {
        return decodeByteArrayToString(readBytes(str), str2);
    }

    public static boolean isInstalledApp(Context context, Intent intent) {
        PackageManager packageManager;
        List listM1069x401303f7;
        if (intent == null || (packageManager = context.getPackageManager()) == null || (listM1069x401303f7 = m1069x401303f7(packageManager, intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)) == null || listM1069x401303f7.size() <= 0) {
            return false;
        }
        return true;
    }

    public static int getAppInstallStateOverR(Context context, String str) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.QUERY_ALL_PACKAGES") != 0 && context.getApplicationInfo().targetSdkVersion >= 30) {
            if (isAppInstalled(context, str)) {
                return 1;
            }
            return 3;
        }
        if (isAppInstalled(context, str)) {
            return 1;
        }
        return 2;
    }

    public static ApplicationInfo getSpecifyApplicationInfo(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128);
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.ToolUtils", "getSpecifyApplicationInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            BdpLogger.e("ToolUtils", "package not found", e);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.uti.ToolUtils", "getSpecifyApplicationInfo", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ToolUtils", "catch throwable", th);
            return null;
        }
    }

    public static boolean isAppInstalled(Context context, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.uti.ToolUtils", "isappins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ToolUtils", "Not installed");
            }
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ToolUtils", "Installed");
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String decodeByteArrayToString(byte[] r3, java.lang.String r4) {
        /*
            int r2 = r4.hashCode()     // Catch: java.lang.Exception -> L3d
            r0 = -1396204209(0xffffffffacc79d4f, float:-5.673385E-12)
            r1 = 1
            if (r2 == r0) goto L18
            r0 = 103195(0x1931b, float:1.44607E-40)
            if (r2 != r0) goto L22
            java.lang.String r0 = "hex"
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L22
            goto L24
        L18:
            java.lang.String r0 = "base64"
            boolean r0 = r4.equals(r0)     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L22
            r0 = 0
            goto L25
        L22:
            r0 = -1
            goto L25
        L24:
            r0 = 1
        L25:
            if (r0 == 0) goto L38
            if (r0 == r1) goto L33
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L3d
            java.lang.String r0 = getCharSet(r4)     // Catch: java.lang.Exception -> L3d
            r1.<init>(r3, r0)     // Catch: java.lang.Exception -> L3d
            return r1
        L33:
            java.lang.String r1 = bytesToHexStr(r3)     // Catch: java.lang.Exception -> L3d
            return r1
        L38:
            java.lang.String r1 = bytesToBase64Str(r3)     // Catch: java.lang.Exception -> L3d
            return r1
        L3d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.uti.ToolUtils"
            java.lang.String r0 = "decodeByteArrayToString"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.bdp.appbase.base.log.BdpLogger.printStacktrace(r4)
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.ToolUtils.decodeByteArrayToString(byte[], java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] getBytes(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            int r2 = r7.hashCode()     // Catch: java.lang.Exception -> L40
            r0 = -1396204209(0xffffffffacc79d4f, float:-5.673385E-12)
            r1 = 1
            if (r2 == r0) goto L1c
            r0 = 103195(0x1931b, float:1.44607E-40)
            if (r2 != r0) goto L26
            java.lang.String r0 = "hex"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L26
            goto L28
        L1c:
            java.lang.String r0 = "base64"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L26
            r0 = 0
            goto L29
        L26:
            r0 = -1
            goto L29
        L28:
            r0 = 1
        L29:
            if (r0 == 0) goto L3b
            if (r0 == r1) goto L36
            java.lang.String r0 = getCharSet(r7)     // Catch: java.lang.Exception -> L40
            byte[] r0 = r6.getBytes(r0)     // Catch: java.lang.Exception -> L40
            return r0
        L36:
            byte[] r0 = hexStrToBytes(r6)     // Catch: java.lang.Exception -> L40
            return r0
        L3b:
            byte[] r0 = base64StrToBytes(r6)     // Catch: java.lang.Exception -> L40
            return r0
        L40:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.uti.ToolUtils"
            java.lang.String r0 = "gbyt1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.bdp.appbase.base.log.BdpLogger.printStacktrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.ToolUtils.getBytes(java.lang.String, java.lang.String):byte[]");
    }

    public static boolean writeBytes(String str, byte[] bArr, boolean z) throws IOException {
        if (bArr == null) {
            return false;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(str, z);
        DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
        dataOutputStream.write(bArr, 0, bArr.length);
        dataOutputStream.close();
        fileOutputStream.close();
        return true;
    }

    public static int getAppInstallStateCompat(Context context, String str, Boolean bool) {
        if (bool == null) {
            if (TextUtils.isEmpty(str)) {
                return 2;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                return getAppInstallStateOverR(context, str);
            }
            if (isAppInstalled(context, str)) {
                return 1;
            }
            return 2;
        }
        if (bool.booleanValue()) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0035: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:50593845), block:B:17:0x0035 */
    public static byte[] readBytes(String str, int i, int i2) throws Throwable {
        FileInputStream fileInputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    fileInputStream.skip(i);
                    int iMin = Math.min(i2, fileInputStream.available());
                    byte[] bArr = new byte[iMin];
                    fileInputStream.read(bArr, 0, iMin);
                    IOUtils.close(fileInputStream);
                    return bArr;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.tt.m.uti.ToolUtils", "reabyt1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                    IOUtils.close(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.close(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(closeable2);
            throw th;
        }
    }
}
