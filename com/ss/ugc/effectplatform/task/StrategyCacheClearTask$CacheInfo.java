package com.ss.ugc.effectplatform.task;

import X.C435601fz;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StrategyCacheClearTask$CacheInfo implements Serializable {
    public static final C435601fz Companion = new Object() { // from class: X.01fz
    };
    public final String key;
    public final String last_time;

    private Object[] getObjects() {
        return new Object[]{this.key, this.last_time};
    }

    public final StrategyCacheClearTask$CacheInfo copy(String key, String last_time) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(last_time, "last_time");
        return new StrategyCacheClearTask$CacheInfo(key, last_time);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrategyCacheClearTask$CacheInfo) {
            return CheckNpe.checkEqual(((StrategyCacheClearTask$CacheInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StrategyCacheClearTask$CacheInfo:%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLast_time() {
        return this.last_time;
    }

    public StrategyCacheClearTask$CacheInfo(String key, String last_time) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(last_time, "last_time");
        this.key = key;
        this.last_time = last_time;
    }
}
