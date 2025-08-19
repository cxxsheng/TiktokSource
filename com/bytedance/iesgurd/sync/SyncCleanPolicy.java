package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SyncCleanPolicy {

    @SerializedName("c")
    public final String channel;

    @SerializedName("clean_type")
    public final int cleanType;

    @SerializedName("version")
    public final List<Long> versions;

    private Object[] getObjects() {
        return new Object[]{this.channel, Integer.valueOf(this.cleanType), this.versions};
    }

    public final SyncCleanPolicy copy(String str, int i, List<Long> list) {
        return new SyncCleanPolicy(str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncCleanPolicy) {
            return CheckNpe.checkEqual(((SyncCleanPolicy) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncCleanPolicy:%s,%s,%s", getObjects());
    }

    public final String getChannel() {
        return this.channel;
    }

    public final int getCleanType() {
        return this.cleanType;
    }

    public final List<Long> getVersions() {
        return this.versions;
    }

    public SyncCleanPolicy(String str, int i, List<Long> list) {
        this.channel = str;
        this.cleanType = i;
        this.versions = list;
    }
}
