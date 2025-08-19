package com.bytedance.bdp.bdpbase.util;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class NetUtil {
    public static volatile long LIZ;
    public static volatile boolean LIZIZ;

    public static String LIZ(NetworkInfo networkInfo) {
        if (HeliosOptimize.shouldSkip(102026, networkInfo)) {
            return networkInfo.getExtraInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102026, networkInfo, objArr)) {
            return networkInfo.getExtraInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1541661539);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String extraInfo2 = networkInfo.getExtraInfo();
        heliosApiHook.postInvoke(102026, "android/net/NetworkInfo", "getExtraInfo", networkInfo, objArr, extraInfo2, extraInfo, true);
        return extraInfo2;
    }

    public static String getNetGeneration(Context context) {
        return "unknown";
    }

    public static boolean isNetworkAvailableCached(Context context) {
        if (LIZ != 0 && System.currentTimeMillis() - LIZ <= 500) {
            return LIZIZ;
        }
        return isNetworkAvailable(context);
    }

    public static String removeTrailingSlash(String str) {
        if (!TextUtils.isEmpty(str) && str.endsWith("/")) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    public static String getNewNetType(Context context) {
        String netGeneration = "unknown";
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                int type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                if (type != 0) {
                    if (type != 1) {
                        return "unknown";
                    }
                    return "wifi";
                }
                netGeneration = getNetGeneration(context);
                return netGeneration;
            }
            return "none";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.net58", "gnenet1ty", "java/lang/Exception", ProfileManager.VERSION);
            return netGeneration;
        }
    }

    public static boolean isConnect(Context context) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.net58", "iscon9", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final String getNetType(Context context) {
        String strLIZ = null;
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                String typeName = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getTypeName();
                if ("MOBILE".equalsIgnoreCase(typeName)) {
                    strLIZ = LIZ(networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo);
                    if (strLIZ == null) {
                        new StringBuilder();
                        strLIZ = O.C(typeName, "#[]");
                    }
                } else {
                    strLIZ = typeName;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.net58", "getNetType", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public static boolean isNetworkAvailable(Context context) {
        boolean z = true;
        if (context == null) {
            return true;
        }
        boolean z2 = false;
        try {
            NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
            if (allNetworkInfo != null) {
                for (NetworkInfo networkInfo : allNetworkInfo) {
                    if (networkInfo.isAvailable() && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        break;
                    }
                }
                z = false;
                z2 = z;
            } else {
                z = false;
                z2 = z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.net58", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZIZ = z2;
        LIZ = System.currentTimeMillis();
        return z2;
    }

    public static boolean checkInBlackPath(Uri uri, List<String> list) {
        String path;
        if (uri == null || list == null || list.isEmpty() || (path = uri.getPath()) == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && path.contains(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002d A[EDGE_INSN: B:44:0x002d->B:10:0x002d BREAK  A[LOOP:0: B:15:0x0034->B:57:0x0034], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkProtocol(java.lang.String r14, java.util.List<java.lang.String> r15) {
        /*
            r13 = 0
            r9 = r14
            if (r9 == 0) goto L2d
            if (r15 == 0) goto L2d
            int r0 = r9.length()
            int r11 = skipLeadingAsciiWhitespace(r9, r13, r0)
            int r0 = r9.length()
            int r8 = skipTrailingAsciiWhitespace(r9, r11, r0)
            int r1 = r8 - r11
            r0 = 2
            r10 = 1
            r7 = -1
            if (r1 < r0) goto L2d
            char r0 = r9.charAt(r11)
            r6 = 90
            r5 = 122(0x7a, float:1.71E-43)
            r4 = 65
            r3 = 97
            if (r0 < r3) goto L2e
            if (r0 <= r5) goto L33
        L2d:
            return r13
        L2e:
            if (r0 < r4) goto L2d
            if (r0 <= r6) goto L33
            return r13
        L33:
            r2 = r11
        L34:
            int r2 = r2 + 1
            if (r2 >= r8) goto L2d
            char r1 = r9.charAt(r2)
            if (r1 < r3) goto L41
            if (r1 <= r5) goto L34
            return r13
        L41:
            if (r1 < r4) goto L46
            if (r1 <= r6) goto L34
            return r13
        L46:
            r0 = 48
            if (r1 < r0) goto L7f
            r0 = 57
            if (r1 <= r0) goto L34
        L4e:
            r0 = 58
            if (r1 != r0) goto L2d
            if (r2 == r7) goto L2d
            java.util.Iterator r2 = r15.iterator()
        L58:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r2.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = ":"
            r1.append(r0)
            java.lang.String r12 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r14 = r12.length()
            boolean r0 = r9.regionMatches(r10, r11, r12, r13, r14)
            if (r0 == 0) goto L58
            return r10
        L7f:
            r0 = 43
            if (r1 == r0) goto L34
            r0 = 45
            if (r1 == r0) goto L34
            r0 = 46
            if (r1 != r0) goto L4e
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.NetUtil.checkProtocol(java.lang.String, java.util.List):boolean");
    }

    public static int skipLeadingAsciiWhitespace(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int skipTrailingAsciiWhitespace(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3 + 1;
            }
        }
        return i;
    }

    public static boolean checkDomain(Uri uri, List<String> list, boolean z) {
        String host;
        if (uri == null || list == null || list.isEmpty() || (host = uri.getHost()) == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                if (z) {
                    if (TextUtils.equals(host, next)) {
                        return true;
                    }
                } else {
                    if (TextUtils.equals(host, next)) {
                        return true;
                    }
                    if (!next.startsWith(".")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(".");
                        sb.append(next);
                        next = StringBuilderCache.release(sb);
                    }
                    if (host.endsWith(next)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean checkDomain(String str, List<String> list, boolean z) {
        String host;
        if (str == null || list == null || list.isEmpty() || (host = Uri.parse(str).getHost()) == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                if (z) {
                    if (TextUtils.equals(host, next)) {
                        return true;
                    }
                } else {
                    if (TextUtils.equals(host, next)) {
                        return true;
                    }
                    if (!next.startsWith(".")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(".");
                        sb.append(next);
                        next = StringBuilderCache.release(sb);
                    }
                    if (host.endsWith(next)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
