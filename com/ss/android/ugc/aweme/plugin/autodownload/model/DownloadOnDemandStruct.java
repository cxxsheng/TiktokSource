package com.ss.android.ugc.aweme.plugin.autodownload.model;

import X.C2319511Fk2;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class DownloadOnDemandStruct {

    @SerializedName("device_type")
    public int LIZ;

    @SerializedName("on_demand")
    public boolean LIZIZ;

    @SerializedName("serial")
    public boolean LIZJ;

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final DeviceType LIZ() {
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return DeviceType.ALL;
                }
                return DeviceType.LOW_DEVICE;
            }
            return DeviceType.MID_DEVICE;
        }
        return DeviceType.HIGH_DEVICE;
    }

    public enum DeviceType {
        LOW_DEVICE,
        MID_DEVICE,
        HIGH_DEVICE,
        ALL;

        public boolean match(int i) {
            int i2 = C2319511Fk2.LIZ[ordinal()];
            if (i2 != 1) {
                if (i2 != 2 || i == 2 || i == 1) {
                    return true;
                }
                return false;
            }
            if (i == 2) {
                return true;
            }
            return false;
        }
    }
}
