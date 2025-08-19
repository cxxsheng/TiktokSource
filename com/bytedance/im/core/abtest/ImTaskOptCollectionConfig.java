package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImTaskOptCollectionConfig {

    @SerializedName("init_opt")
    public boolean initOpt;

    @SerializedName("open")
    public boolean open;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.open), Boolean.valueOf(this.initOpt)};
    }

    public final ImTaskOptCollectionConfig copy(boolean z, boolean z2) {
        return new ImTaskOptCollectionConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImTaskOptCollectionConfig) {
            return CheckNpe.checkEqual(((ImTaskOptCollectionConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImTaskOptCollectionConfig:%s,%s", getObjects());
    }

    public final boolean getInitOpt() {
        return this.initOpt;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public ImTaskOptCollectionConfig() {
        this(false, false);
    }

    public final void setInitOpt(boolean z) {
        this.initOpt = z;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public ImTaskOptCollectionConfig(boolean z, boolean z2) {
        this.open = z;
        this.initOpt = z2;
    }
}
