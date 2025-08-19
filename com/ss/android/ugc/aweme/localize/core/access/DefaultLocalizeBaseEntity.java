package com.ss.android.ugc.aweme.localize.core.access;

import X.InterfaceC377530EkO;

/* loaded from: classes54.dex */
public final class DefaultLocalizeBaseEntity implements InterfaceC377530EkO {
    public int deleted;
    public long modifyTime;
    public long syncTime;

    @Override // X.InterfaceC377530EkO
    public void deserialize() {
    }

    @Override // X.InterfaceC377530EkO
    public String getPrimaryKey() {
        return "";
    }

    @Override // X.InterfaceC377530EkO
    public void serialize() {
    }

    public String toString() {
        return "";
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
