package com.bytedance.android.ug.expore.widget.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class CameraAppWidgetSettingsModel {

    @SerializedName("popup_interval_days")
    public final int popupIntervalDays;

    @SerializedName("widget_max_pop_count")
    public final int widgetMaxPopCount;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.widgetMaxPopCount), Integer.valueOf(this.popupIntervalDays)};
    }

    public final CameraAppWidgetSettingsModel copy(int i, int i2) {
        return new CameraAppWidgetSettingsModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CameraAppWidgetSettingsModel) {
            return CheckNpe.checkEqual(((CameraAppWidgetSettingsModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CameraAppWidgetSettingsModel:%s,%s", getObjects());
    }

    public final int getPopupIntervalDays() {
        return this.popupIntervalDays;
    }

    public final int getWidgetMaxPopCount() {
        return this.widgetMaxPopCount;
    }

    public CameraAppWidgetSettingsModel() {
        this(0, 0);
    }

    public CameraAppWidgetSettingsModel(int i, int i2) {
        this.widgetMaxPopCount = i;
        this.popupIntervalDays = i2;
    }
}
