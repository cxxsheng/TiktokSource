package com.ss.android.ugc.aweme.feature.ab;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class DeviceInfoTrackerConfig {

    @SerializedName("device_info_tracker_enable")
    public final boolean deviceInfoEnable;

    @SerializedName("skip_count")
    public int skipCount = 1;

    @SerializedName("skip_time")
    public int skipTime = 5000;

    public Class getGsonSetClass() {
        return DeviceInfoTrackerConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1012746062) {
            if (str.equals("device_info_tracker_enable")) {
                this.deviceInfoEnable = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 493960783) {
            if (str.equals("skip_count")) {
                this.skipCount = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 2094644621 && str.equals("skip_time")) {
            this.skipTime = C02TQ.LIZLLL(obj);
        }
    }

    public final boolean getDeviceInfoEnable() {
        return this.deviceInfoEnable;
    }

    public final int getSkipCount() {
        return this.skipCount;
    }

    public final int getSkipTime() {
        return this.skipTime;
    }

    public String toString() {
        return super.toString();
    }

    public final void setSkipCount(int i) {
        this.skipCount = i;
    }

    public final void setSkipTime(int i) {
        this.skipTime = i;
    }
}
