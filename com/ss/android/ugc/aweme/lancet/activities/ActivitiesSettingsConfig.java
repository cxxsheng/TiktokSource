package com.ss.android.ugc.aweme.lancet.activities;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ActivitiesSettingsConfig {

    @SerializedName("isOpen")
    public final boolean isOpen;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isOpen)};
    }

    public final ActivitiesSettingsConfig copy(boolean z) {
        return new ActivitiesSettingsConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivitiesSettingsConfig) {
            return CheckNpe.checkEqual(((ActivitiesSettingsConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return ActivitiesSettingsConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        if (str.equals("isOpen")) {
            this.isOpen = C02TQ.LIZ(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("ActivitiesSettingsConfig:%s", getObjects());
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public ActivitiesSettingsConfig() {
        this(false);
    }

    public ActivitiesSettingsConfig(boolean z) {
        this.isOpen = z;
    }
}
