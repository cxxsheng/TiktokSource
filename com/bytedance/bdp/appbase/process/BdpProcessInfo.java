package com.bytedance.bdp.appbase.process;

/* loaded from: classes13.dex */
public class BdpProcessInfo {
    public final String LIZ;

    public static class ProcessType {
    }

    public String getProcessIdentity() {
        return this.LIZ;
    }

    public BdpProcessInfo(String str) {
        this.LIZ = "";
        this.LIZ = str;
    }
}
