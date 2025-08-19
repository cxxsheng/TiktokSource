package com.bytedance.apm6.consumer.slardar.persistent;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LogItem {
    public byte[] data;

    public byte[] getData() {
        return this.data;
    }

    public String toString() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(new String(this.data)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.persistent.LogItem", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public LogItem(byte[] bArr) {
        this.data = bArr;
    }
}
