package com.ss.android.ugc.aweme.localize.tabledefine;

import X.InterfaceC377530EkO;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes54.dex */
public abstract class LocalizeRelationBaseEntity implements InterfaceC377530EkO {

    @SerializedName("deleted")
    public int deleted;

    @SerializedName("modify_time")
    public long modifyTime;

    @SerializedName("sync_time")
    public long syncTime;

    @Override // X.InterfaceC377530EkO
    public void deserialize() {
    }

    @Override // X.InterfaceC377530EkO
    public abstract /* synthetic */ String getPrimaryKey();

    @Override // X.InterfaceC377530EkO
    public void serialize() {
    }

    @Override // X.InterfaceC377530EkO
    public int getDeleted() {
        return this.deleted;
    }

    @Override // X.InterfaceC377530EkO
    public long getModifyTime() {
        return this.modifyTime;
    }

    public long getSyncTime() {
        return this.syncTime;
    }

    public String toString() {
        return getPrimaryKey();
    }

    @Override // X.InterfaceC377530EkO
    public void setDeleted(int i) {
        this.deleted = i;
    }

    @Override // X.InterfaceC377530EkO
    public void setModifyTime(long j) {
        this.modifyTime = j;
    }

    @Override // X.InterfaceC377530EkO
    public void setSyncTime(long j) {
        this.syncTime = j;
    }
}
