package com.ss.android.ugc.aweme.setting;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class JankDataSettingType {

    @SerializedName("delay")
    public long delay = 2000;

    @SerializedName("enable")
    public boolean enable;

    public Class getGsonSetClass() {
        return JankDataSettingType.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1298848381) {
            if (str.equals("enable")) {
                this.enable = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 95467907 && str.equals("delay")) {
            this.delay = C02TQ.LJFF(obj);
        }
    }

    public final long getDelay() {
        return this.delay;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
