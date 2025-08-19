package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class IMMsgEncryptedDBConfig {

    @SerializedName("encrypted_enable")
    public boolean encryptedEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.encryptedEnable)};
    }

    public final IMMsgEncryptedDBConfig copy(boolean z) {
        return new IMMsgEncryptedDBConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMMsgEncryptedDBConfig) {
            return CheckNpe.checkEqual(((IMMsgEncryptedDBConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMMsgEncryptedDBConfig:%s", getObjects());
    }

    public final boolean getEncryptedEnable() {
        return this.encryptedEnable;
    }

    public IMMsgEncryptedDBConfig() {
        this(false);
    }

    public final void setEncryptedEnable(boolean z) {
        this.encryptedEnable = z;
    }

    public IMMsgEncryptedDBConfig(boolean z) {
        this.encryptedEnable = z;
    }
}
