package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LandingFollowTabSettings {

    @SerializedName("landing_condition_dot")
    public final Boolean landingConditionDot;

    @SerializedName("landing_condition_svr")
    public final Boolean landingConditionSvr;

    public final LandingFollowTabSettings copy(Boolean bool, Boolean bool2) {
        return new LandingFollowTabSettings(bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LandingFollowTabSettings)) {
            return false;
        }
        LandingFollowTabSettings landingFollowTabSettings = (LandingFollowTabSettings) obj;
        return Intrinsics.areEqual(this.landingConditionSvr, landingFollowTabSettings.landingConditionSvr) && Intrinsics.areEqual(this.landingConditionDot, landingFollowTabSettings.landingConditionDot);
    }

    public int hashCode() {
        Boolean bool = this.landingConditionSvr;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.landingConditionDot;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandingFollowTabSettings(landingConditionSvr=");
        sb.append(this.landingConditionSvr);
        sb.append(", landingConditionDot=");
        sb.append(this.landingConditionDot);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getLandingConditionDot() {
        return this.landingConditionDot;
    }

    public final Boolean getLandingConditionSvr() {
        return this.landingConditionSvr;
    }

    public LandingFollowTabSettings() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public final boolean getLandingConditionDotSafely() {
        Boolean bool = this.landingConditionDot;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getLandingConditionSvrSafely() {
        Boolean bool = this.landingConditionSvr;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public LandingFollowTabSettings(Boolean bool, Boolean bool2) {
        this.landingConditionSvr = bool;
        this.landingConditionDot = bool2;
    }
}
