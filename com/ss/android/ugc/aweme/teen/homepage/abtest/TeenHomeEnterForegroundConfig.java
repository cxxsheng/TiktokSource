package com.ss.android.ugc.aweme.teen.homepage.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class TeenHomeEnterForegroundConfig {

    @SerializedName("duration_minutes")
    public final double durationMinutes;

    @SerializedName("enable")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Double.valueOf(this.durationMinutes)};
    }

    public final TeenHomeEnterForegroundConfig copy(boolean z, double d) {
        return new TeenHomeEnterForegroundConfig(z, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenHomeEnterForegroundConfig) {
            return CheckNpe.checkEqual(((TeenHomeEnterForegroundConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TeenHomeEnterForegroundConfig:%s,%s", getObjects());
    }

    public final double getDurationMinutes() {
        return this.durationMinutes;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public TeenHomeEnterForegroundConfig() {
        this(false, 0.0d);
    }

    public TeenHomeEnterForegroundConfig(boolean z, double d) {
        this.enable = z;
        this.durationMinutes = d;
    }
}
