package com.ss.android.ugc.aweme.feed.alien_card.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OtherFeedAlienCardControlConfig {

    @SerializedName("page")
    public final String page;

    @SerializedName("time_hours_limit")
    public final float timeHoursLimit;

    @SerializedName("time_hours_limit_counter")
    public final int timeHoursLimitCounter;

    @SerializedName("vv_limit")
    public final int vvLimit;

    private Object[] getObjects() {
        return new Object[]{this.page, Integer.valueOf(this.vvLimit), Float.valueOf(this.timeHoursLimit), Integer.valueOf(this.timeHoursLimitCounter)};
    }

    public final OtherFeedAlienCardControlConfig copy(String page, int i, float f, int i2) {
        Intrinsics.checkNotNullParameter(page, "page");
        return new OtherFeedAlienCardControlConfig(page, i, f, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OtherFeedAlienCardControlConfig) {
            return CheckNpe.checkEqual(((OtherFeedAlienCardControlConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OtherFeedAlienCardControlConfig:%s,%s,%s,%s", getObjects());
    }

    public final String getPage() {
        return this.page;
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

    public OtherFeedAlienCardControlConfig() {
        this("", 0, 0.0f, 0);
    }

    public OtherFeedAlienCardControlConfig(String page, int i, float f, int i2) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.vvLimit = i;
        this.timeHoursLimit = f;
        this.timeHoursLimitCounter = i2;
    }
}
