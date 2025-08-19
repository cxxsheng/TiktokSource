package com.ss.android.ugc.aweme.setting.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class ShareMode {

    @SerializedName("mode")
    public int mode;

    @SerializedName("scenario")
    public int scenario;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.scenario), Integer.valueOf(this.mode)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareMode) {
            return CheckNpe.checkEqual(((ShareMode) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareMode:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.mode;
    }

    public final int LIZJ() {
        return this.scenario;
    }

    public ShareMode() {
        this(0, 0);
    }

    public ShareMode(int i, int i2) {
        this.scenario = i;
        this.mode = i2;
    }
}
