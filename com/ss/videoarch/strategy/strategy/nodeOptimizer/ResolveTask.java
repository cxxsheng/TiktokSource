package com.ss.videoarch.strategy.strategy.nodeOptimizer;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class ResolveTask {
    public static Pattern IP_PATTERN;
    public final String host;
    public int mIpMode = 2;

    public static String com_ss_videoarch_strategy_strategy_nodeOptimizer_ResolveTask_403111385_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(403111385);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public List<String> doLocalResolveTask() {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(this.host);
            ArrayList arrayList = new ArrayList();
            if (allByName != null && allByName.length > 0) {
                boolean z = false;
                boolean z2 = false;
                for (InetAddress inetAddress : allByName) {
                    arrayList.add(com_ss_videoarch_strategy_strategy_nodeOptimizer_ResolveTask_403111385_java_net_InetAddress_getHostAddress(inetAddress));
                    if (!z && (inetAddress instanceof Inet6Address)) {
                        z = true;
                    }
                    if (!z2 && (inetAddress instanceof Inet4Address)) {
                        z2 = true;
                    }
                }
                if (z && !z2) {
                    this.mIpMode = 1;
                    return arrayList;
                }
                if (!z && z2) {
                    this.mIpMode = 0;
                }
            }
            return arrayList;
        } catch (UnknownHostException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.ResolveTask", "doLocalResolveTask", "java/net/UnknownHostException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public ResolveTask(String str) {
        this.host = str;
    }

    public static boolean isNumericAddress(String str) {
        try {
            if (IP_PATTERN == null) {
                IP_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
            }
            if (TextUtils.isEmpty(str) || str.length() < 7 || str.length() > 15) {
                return false;
            }
            if (!IP_PATTERN.matcher(str).matches()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.ResolveTask", "isNumericAddress", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
