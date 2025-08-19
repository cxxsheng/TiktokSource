package com.ss.android.ugc.aweme.homepage.api.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class InterestGroupNumberDisplaySettings {

    @SerializedName("number_dot_display_times")
    public int numberDotDisplayTimes;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.numberDotDisplayTimes)};
    }

    public final InterestGroupNumberDisplaySettings copy(int i) {
        return new InterestGroupNumberDisplaySettings(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterestGroupNumberDisplaySettings) {
            return CheckNpe.checkEqual(((InterestGroupNumberDisplaySettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InterestGroupNumberDisplaySettings:%s", getObjects());
    }

    public final int getNumberDotDisplayTimes() {
        return this.numberDotDisplayTimes;
    }

    public InterestGroupNumberDisplaySettings() {
        this(-1);
    }

    public final void setNumberDotDisplayTimes(int i) {
        this.numberDotDisplayTimes = i;
    }

    public InterestGroupNumberDisplaySettings(int i) {
        this.numberDotDisplayTimes = i;
    }
}
