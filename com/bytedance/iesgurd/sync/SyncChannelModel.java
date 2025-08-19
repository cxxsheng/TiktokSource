package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SyncChannelModel {

    @SerializedName("target_chs")
    public final List<String> channels;

    private Object[] getObjects() {
        return new Object[]{this.channels};
    }

    public final SyncChannelModel copy(List<String> list) {
        return new SyncChannelModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncChannelModel) {
            return CheckNpe.checkEqual(((SyncChannelModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncChannelModel:%s", getObjects());
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public SyncChannelModel(List<String> list) {
        this.channels = list;
    }
}
