package com.bytedance.framwork.core.sdklib.apm6;

import O.O;
import X.C777480UVb;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class LogReportController {
    public static final long[] RETRY_INTERVALS = {120000, com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 600000, 1800000, 3600000};
    public final ConcurrentHashMap<String, Boolean> encryptMap;
    public volatile boolean isEncrypt;
    public List<String> reportUrlList;

    public static class InnerHolder {
        public static LogReportController instance = new LogReportController();
    }

    public long getMaxRetryCount() {
        return 5L;
    }

    public static LogReportController getInstance() {
        return InnerHolder.instance;
    }

    public boolean isEncrypt() {
        return this.isEncrypt;
    }

    public LogReportController() {
        this.encryptMap = new ConcurrentHashMap<>();
        this.isEncrypt = true;
    }

    public List<String> getReportList() {
        if (ListUtils.LIZIZ(this.reportUrlList)) {
            return C777480UVb.LIZ;
        }
        return this.reportUrlList;
    }

    public long getRetryInterval(int i) {
        int i2 = i - 1;
        if (i2 < 0) {
            return 0L;
        }
        long[] jArr = RETRY_INTERVALS;
        if (i2 >= jArr.length) {
            return jArr[jArr.length - 1];
        }
        return jArr[i2];
    }

    public static List<String> convertReportUrl(List<String> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                URL url = new URL(it.next());
                new StringBuilder();
                String strC = O.C("https://", url.getHost());
                new StringBuilder();
                linkedList.add(O.C(strC, "/monitor/collect/batch/"));
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogReportController", "convertReportUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return linkedList;
    }

    public void setReportUrlList(String str, List<String> list) {
        if (!ListUtils.LIZIZ(list) && ListUtils.LIZIZ(this.reportUrlList)) {
            this.reportUrlList = convertReportUrl(list);
        }
    }

    public void setEncrypt(String str, boolean z) {
        boolean z2;
        this.encryptMap.put(str, Boolean.valueOf(z));
        Iterator<Boolean> it = this.encryptMap.values().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().booleanValue()) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        this.isEncrypt = z2;
    }
}
