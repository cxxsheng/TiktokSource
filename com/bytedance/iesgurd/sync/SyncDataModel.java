package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SyncDataModel {

    @SerializedName("check_update_info")
    public final SyncUpdateModel checkUpdateInfo;

    @SerializedName("clean_info")
    public final Map<String, SyncCleanModel> cleanInfo;

    private Object[] getObjects() {
        return new Object[]{this.checkUpdateInfo, this.cleanInfo};
    }

    public final SyncDataModel copy(SyncUpdateModel syncUpdateModel, Map<String, SyncCleanModel> map) {
        return new SyncDataModel(syncUpdateModel, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncDataModel) {
            return CheckNpe.checkEqual(((SyncDataModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncDataModel:%s,%s", getObjects());
    }

    public final SyncUpdateModel getCheckUpdateInfo() {
        return this.checkUpdateInfo;
    }

    public final Map<String, SyncCleanModel> getCleanInfo() {
        return this.cleanInfo;
    }

    public SyncDataModel(SyncUpdateModel syncUpdateModel, Map<String, SyncCleanModel> map) {
        this.checkUpdateInfo = syncUpdateModel;
        this.cleanInfo = map;
    }
}
