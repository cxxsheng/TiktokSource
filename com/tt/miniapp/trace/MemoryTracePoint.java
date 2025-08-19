package com.tt.miniapp.trace;

/* loaded from: classes48.dex */
public class MemoryTracePoint {
    public String mDesc;
    public long mUsedMemory;

    public MemoryTracePoint() {
    }

    public String getDesc() {
        return this.mDesc;
    }

    public long getUsedMemory() {
        return this.mUsedMemory;
    }

    public void setDesc(String str) {
        this.mDesc = str;
    }

    public void setUsedMemory(long j) {
        this.mUsedMemory = j;
    }

    public MemoryTracePoint(String str) {
        this.mDesc = str;
    }
}
