package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes21.dex */
public final class FrequencyExtra {
    public Set<FrequencyLog> frequencyLogs;
    public Set<String> frequencyNames;

    private Object[] getObjects() {
        return new Object[]{this.frequencyNames, this.frequencyLogs};
    }

    public final FrequencyExtra copy(Set<String> set, Set<FrequencyLog> set2) {
        return new FrequencyExtra(set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrequencyExtra) {
            return CheckNpe.checkEqual(((FrequencyExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrequencyExtra:%s,%s", getObjects());
    }

    public final Set<FrequencyLog> getFrequencyLogs() {
        return this.frequencyLogs;
    }

    public final Set<String> getFrequencyNames() {
        return this.frequencyNames;
    }

    public FrequencyExtra() {
        this(new LinkedHashSet(), new LinkedHashSet());
    }

    public final void setFrequencyLogs(Set<FrequencyLog> set) {
        this.frequencyLogs = set;
    }

    public final void setFrequencyNames(Set<String> set) {
        this.frequencyNames = set;
    }

    public FrequencyExtra(Set<String> set, Set<FrequencyLog> set2) {
        this.frequencyNames = set;
        this.frequencyLogs = set2;
    }
}
