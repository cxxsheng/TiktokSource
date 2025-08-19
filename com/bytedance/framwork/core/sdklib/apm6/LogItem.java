package com.bytedance.framwork.core.sdklib.apm6;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LogItem {
    public long aid;
    public byte[] data;
    public long headerId;

    public long getAid() {
        return this.aid;
    }

    public byte[] getData() {
        return this.data;
    }

    public long getHeaderId() {
        return this.headerId;
    }

    public String toString() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(new String(this.data)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.LogItem", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public LogItem(byte[] bArr, long j, long j2) {
        this.data = bArr;
        this.headerId = j2;
        this.aid = j;
    }
}
