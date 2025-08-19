package com.bytedance.gamecenter.base.multicdn;

import X.C19533711Ns;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class GMultiCDNDownloadOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(27));

    public static boolean LIZJ(String str) {
        GDownloadMultiCDNConfig gDownloadMultiCDNConfig;
        List<GDownloadMultiCDNHostConfig> cdnHostList;
        Lazy lazy = LIZ;
        if (lazy.getValue() == null || (gDownloadMultiCDNConfig = (GDownloadMultiCDNConfig) lazy.getValue()) == null || (cdnHostList = gDownloadMultiCDNConfig.getCdnHostList()) == null || cdnHostList.isEmpty() || str == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty() && str != null && str.length() != 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) it.next(), (CharSequence) str, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LIZ(String str, List list) {
        GDownloadMultiCDNConfig gDownloadMultiCDNConfig;
        List<GDownloadMultiCDNHostConfig> cdnHostList;
        boolean z;
        boolean z2;
        if (LIZJ(str) && (gDownloadMultiCDNConfig = (GDownloadMultiCDNConfig) LIZ.getValue()) != null && (cdnHostList = gDownloadMultiCDNConfig.getCdnHostList()) != null) {
            for (GDownloadMultiCDNHostConfig gDownloadMultiCDNHostConfig : cdnHostList) {
                List<String> supCDNList = gDownloadMultiCDNHostConfig.getSupCDNList();
                if (supCDNList != null && !supCDNList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return;
                }
                String str2 = supCDNList.get(0);
                if (str2.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && !LIZLLL(str2, list)) {
                    if (C19533711Ns.LIZJ() == 2) {
                        ((ArrayList) list).clear();
                    }
                    Intrinsics.checkNotNull(str);
                    String host = Uri.parse(str).getHost();
                    if (host != null) {
                        if (host.length() != 0 && Intrinsics.areEqual(host, gDownloadMultiCDNHostConfig.getMainHost())) {
                            if (host.length() > 0 && Intrinsics.areEqual(host, gDownloadMultiCDNHostConfig.getMainHost())) {
                                String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, host, str2, false, 4, (Object) null);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("configHost:");
                                sb.append(str2);
                                sb.append(" backupUrl:");
                                sb.append(strReplace$default);
                                StringBuilderCache.release(sb);
                                ((ArrayList) list).add(strReplace$default);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("download_url host != config host, host:");
                            sb2.append(host);
                            sb2.append(", download_url_host");
                            sb2.append(gDownloadMultiCDNHostConfig.getMainHost());
                            sb2.append(" return ");
                            StringBuilderCache.release(sb2);
                        }
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("已经配置了该cdn: ");
                    sb3.append(LIZ.getValue());
                    sb3.append(" return ");
                    StringBuilderCache.release(sb3);
                    return;
                }
            }
        }
    }

    public static void LIZIZ(String str, List list) {
        GDownloadMultiCDNConfig gDownloadMultiCDNConfig;
        List<GDownloadMultiCDNHostConfig> cdnHostList;
        boolean z;
        if (LIZJ(str) && (gDownloadMultiCDNConfig = (GDownloadMultiCDNConfig) LIZ.getValue()) != null && (cdnHostList = gDownloadMultiCDNConfig.getCdnHostList()) != null) {
            for (GDownloadMultiCDNHostConfig gDownloadMultiCDNHostConfig : cdnHostList) {
                List<String> supCDNList = gDownloadMultiCDNHostConfig.getSupCDNList();
                if (supCDNList != null && !supCDNList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return;
                }
                Intrinsics.checkNotNull(str);
                String host = Uri.parse(str).getHost();
                if (host != null) {
                    if (host.length() != 0 && Intrinsics.areEqual(host, gDownloadMultiCDNHostConfig.getMainHost())) {
                        for (String str2 : supCDNList) {
                            if (str2.length() > 0 && !LIZLLL(str2, list)) {
                                String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, host, str2, false, 4, (Object) null);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("cdn:");
                                sb.append(str2);
                                sb.append(" backupUrl:");
                                sb.append(strReplace$default);
                                StringBuilderCache.release(sb);
                                ((ArrayList) list).add(strReplace$default);
                            }
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download_url host != config host, host:");
                        sb2.append(host);
                        sb2.append(", download_url_host");
                        sb2.append(gDownloadMultiCDNHostConfig.getMainHost());
                        sb2.append(" return ");
                        StringBuilderCache.release(sb2);
                    }
                }
            }
        }
    }
}
