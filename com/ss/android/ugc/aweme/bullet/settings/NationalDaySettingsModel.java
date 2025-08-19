package com.ss.android.ugc.aweme.bullet.settings;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class NationalDaySettingsModel {

    @SerializedName("needClearStorage")
    public boolean needClearStorage;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needClearStorage)};
    }

    public final NationalDaySettingsModel copy(boolean z) {
        return new NationalDaySettingsModel(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NationalDaySettingsModel) {
            return CheckNpe.checkEqual(((NationalDaySettingsModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return NationalDaySettingsModel.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        if (str.equals("needClearStorage")) {
            this.needClearStorage = C02TQ.LIZ(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("NationalDaySettingsModel:%s", getObjects());
    }

    public final boolean getNeedClearStorage() {
        return this.needClearStorage;
    }

    public NationalDaySettingsModel() {
        this(false);
    }

    public final void setNeedClearStorage(boolean z) {
        this.needClearStorage = z;
    }

    public NationalDaySettingsModel(boolean z) {
        this.needClearStorage = z;
    }
}
