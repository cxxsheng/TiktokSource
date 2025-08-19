package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class FrequencyLog {
    public final Map<String, Integer> apiCallCountMap;
    public final int callCount;
    public final int callThreshold;
    public final String name;

    private Object[] getObjects() {
        return new Object[]{this.name, Integer.valueOf(this.callCount), Integer.valueOf(this.callThreshold), this.apiCallCountMap};
    }

    public final FrequencyLog copy(String str, int i, int i2, Map<String, Integer> map) {
        return new FrequencyLog(str, i, i2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrequencyLog) {
            return CheckNpe.checkEqual(((FrequencyLog) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrequencyLog:%s,%s,%s,%s", getObjects());
    }

    public final Map<String, Integer> getApiCallCountMap() {
        return this.apiCallCountMap;
    }

    public final int getCallCount() {
        return this.callCount;
    }

    public final int getCallThreshold() {
        return this.callThreshold;
    }

    public final String getName() {
        return this.name;
    }

    public FrequencyLog(String str, int i, int i2, Map<String, Integer> map) {
        this.name = str;
        this.callCount = i;
        this.callThreshold = i2;
        this.apiCallCountMap = map;
    }
}
