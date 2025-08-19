package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SyncCleanModel {

    @SerializedName("specified_clean")
    public final List<SyncCleanPolicy> specifiedClean;

    private Object[] getObjects() {
        return new Object[]{this.specifiedClean};
    }

    public final SyncCleanModel copy(List<SyncCleanPolicy> list) {
        return new SyncCleanModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncCleanModel) {
            return CheckNpe.checkEqual(((SyncCleanModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncCleanModel:%s", getObjects());
    }

    public final List<SyncCleanPolicy> getSpecifiedClean() {
        return this.specifiedClean;
    }

    public SyncCleanModel(List<SyncCleanPolicy> list) {
        this.specifiedClean = list;
    }
}
