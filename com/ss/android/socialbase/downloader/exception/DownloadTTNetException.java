package com.ss.android.socialbase.downloader.exception;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadTTNetException extends BaseException {
    public String remoteIp;

    public String getRemoteIp() {
        return this.remoteIp;
    }

    public String getRequestLog() {
        return getExtraInfo();
    }

    public void parseRemoteIp() {
        String str = this.remoteIp;
        if ((str == null || "0:".equals(str)) && !TextUtils.isEmpty(getRequestLog())) {
            try {
                String strOptString = JSONObjectProtectorUtils.getJSONObject(new JSONObject(getRequestLog()), "socket").optString("remote");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.remoteIp = DownloadUtils.parseTTNetIp(strOptString);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.exc8.DownloadTTNetException", "parseRemoteIp", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public DownloadTTNetException setRemoteIp(String str) {
        this.remoteIp = str;
        return this;
    }

    public DownloadTTNetException setRequestLog(String str) {
        setExtraInfo(str);
        return this;
    }

    public DownloadTTNetException(int i, Throwable th) {
        super(i, th);
    }

    public DownloadTTNetException(int i, String str) {
        super(i, str);
    }
}
