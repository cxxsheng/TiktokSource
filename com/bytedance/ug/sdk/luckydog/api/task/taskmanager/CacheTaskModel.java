package com.bytedance.ug.sdk.luckydog.api.task.taskmanager;

import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes19.dex */
public final class CacheTaskModel {

    @SerializedName("identifier")
    public final String LIZ;

    @SerializedName("expired_time")
    public final long LIZIZ;

    @SerializedName("action_model")
    public final ActionTaskModel LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheTaskModel) {
            return CheckNpe.checkEqual(((CacheTaskModel) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheTaskModel:%s,%s,%s", LIZLLL());
    }

    public final ActionTaskModel LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public CacheTaskModel(String str, long j, ActionTaskModel actionTaskModel) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = actionTaskModel;
    }
}
