package com.ss.android.ugc.aweme.feed.alien_card.ab;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class FeedAlienCardControlConfig {

    @SerializedName("time_hours_limit")
    public final float timeHoursLimit;

    @SerializedName("time_hours_limit_counter")
    public final int timeHoursLimitCounter;

    @SerializedName("vv_limit")
    public final int vvLimit;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.vvLimit), Float.valueOf(this.timeHoursLimit), Integer.valueOf(this.timeHoursLimitCounter)};
    }

    public final FeedAlienCardControlConfig copy(int i, float f, int i2) {
        return new FeedAlienCardControlConfig(i, f, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeedAlienCardControlConfig) {
            return CheckNpe.checkEqual(((FeedAlienCardControlConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return FeedAlienCardControlConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -332812932) {
            if (str.equals("vv_limit")) {
                this.vvLimit = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 186487833) {
            if (str.equals("time_hours_limit")) {
                this.timeHoursLimit = C02TQ.LIZJ(obj);
            }
        } else if (iHashCode == 1855940566 && str.equals("time_hours_limit_counter")) {
            this.timeHoursLimitCounter = C02TQ.LIZLLL(obj);
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeedAlienCardControlConfig:%s,%s,%s", getObjects());
    }

    public final float getTimeHoursLimit() {
        return this.timeHoursLimit;
    }

    public final int getTimeHoursLimitCounter() {
        return this.timeHoursLimitCounter;
    }

    public final int getVvLimit() {
        return this.vvLimit;
    }

    public FeedAlienCardControlConfig() {
        this(0, 0.0f, 0);
    }

    public FeedAlienCardControlConfig(int i, float f, int i2) {
        this.vvLimit = i;
        this.timeHoursLimit = f;
        this.timeHoursLimitCounter = i2;
    }
}
