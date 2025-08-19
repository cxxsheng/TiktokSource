package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class CheckConfig implements Serializable {

    @SerializedName("add_abs_path")
    public final boolean addAbsPath;

    @SerializedName("is_check")
    public final boolean isCheck;

    @SerializedName("use_checked_path")
    public final boolean useCheckedPath;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.isCheck), Boolean.valueOf(this.addAbsPath), Boolean.valueOf(this.useCheckedPath)};
    }

    public final CheckConfig copy(boolean z, boolean z2, boolean z3) {
        return new CheckConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckConfig) {
            return CheckNpe.checkEqual(((CheckConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CheckConfig:%s,%s,%s", LIZ());
    }

    public final boolean getAddAbsPath() {
        return this.addAbsPath;
    }

    public final boolean getUseCheckedPath() {
        return this.useCheckedPath;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public CheckConfig() {
        this(false, false, false);
    }

    public CheckConfig(boolean z, boolean z2, boolean z3) {
        this.isCheck = z;
        this.addAbsPath = z2;
        this.useCheckedPath = z3;
    }
}
