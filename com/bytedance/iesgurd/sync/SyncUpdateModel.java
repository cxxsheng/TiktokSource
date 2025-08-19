package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SyncUpdateModel {

    @SerializedName("config")
    public final Map<String, SyncChannelModel> config;

    private Object[] getObjects() {
        return new Object[]{this.config};
    }

    public final SyncUpdateModel copy(Map<String, SyncChannelModel> map) {
        return new SyncUpdateModel(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncUpdateModel) {
            return CheckNpe.checkEqual(((SyncUpdateModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncUpdateModel:%s", getObjects());
    }

    public final Map<String, SyncChannelModel> getConfig() {
        return this.config;
    }

    public SyncUpdateModel(Map<String, SyncChannelModel> map) {
        this.config = map;
    }
}
