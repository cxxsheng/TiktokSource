package com.bytedance.apm6.consumer.slardar.weedout;

/* loaded from: classes21.dex */
public class WeedOutItem {
    public long afterSize;
    public long beforeSize;
    public String name;

    public long getAfterSize() {
        return this.afterSize;
    }

    public long getBeforeSize() {
        return this.beforeSize;
    }

    public String getName() {
        return this.name;
    }

    public void setAfterSize(long j) {
        this.afterSize = j;
    }

    public void setBeforeSize(long j) {
        this.beforeSize = j;
    }

    public void setName(String str) {
        this.name = str;
    }
}
