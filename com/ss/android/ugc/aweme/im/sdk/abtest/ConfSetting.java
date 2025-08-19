package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes29.dex */
public final class ConfSetting {

    @SerializedName("conv_conf_interval")
    public long convConfInterval;

    @SerializedName("global_conf_interval")
    public long globalConfInterval;

    @SerializedName("menu_conf_interval")
    public long menuConfInterval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.globalConfInterval), Long.valueOf(this.convConfInterval), Long.valueOf(this.menuConfInterval)};
    }

    public final ConfSetting copy(long j, long j2, long j3) {
        return new ConfSetting(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfSetting) {
            return CheckNpe.checkEqual(((ConfSetting) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return ConfSetting.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == 818873781) {
            if (str.equals("conv_conf_interval")) {
                this.convConfInterval = C02TQ.LJFF(obj);
            }
        } else if (iHashCode == 1309240292) {
            if (str.equals("global_conf_interval")) {
                this.globalConfInterval = C02TQ.LJFF(obj);
            }
        } else if (iHashCode == 1577305248 && str.equals("menu_conf_interval")) {
            this.menuConfInterval = C02TQ.LJFF(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("ConfSetting:%s,%s,%s", getObjects());
    }

    public final long getConvConfInterval() {
        return this.convConfInterval;
    }

    public final long getGlobalConfInterval() {
        return this.globalConfInterval;
    }

    public final long getMenuConfInterval() {
        return this.menuConfInterval;
    }

    public ConfSetting() {
        this(21600000L, 21600000L, 21600000L);
    }

    public final void setConvConfInterval(long j) {
        this.convConfInterval = j;
    }

    public final void setGlobalConfInterval(long j) {
        this.globalConfInterval = j;
    }

    public final void setMenuConfInterval(long j) {
        this.menuConfInterval = j;
    }

    public ConfSetting(long j, long j2, long j3) {
        this.globalConfInterval = j;
        this.convConfInterval = j2;
        this.menuConfInterval = j3;
    }
}
