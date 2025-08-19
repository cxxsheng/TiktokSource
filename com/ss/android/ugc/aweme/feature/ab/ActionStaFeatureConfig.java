package com.ss.android.ugc.aweme.feature.ab;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public final class ActionStaFeatureConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("time_limit")
    public final long timeLimit = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    public Class getGsonSetClass() {
        return ActionStaFeatureConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1298848381) {
            if (str.equals("enable")) {
                this.enable = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1129182153 && str.equals("time_limit")) {
            this.timeLimit = C02TQ.LJFF(obj);
        }
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getTimeLimit() {
        return this.timeLimit;
    }
}
