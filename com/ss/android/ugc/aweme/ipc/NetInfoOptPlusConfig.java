package com.ss.android.ugc.aweme.ipc;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class NetInfoOptPlusConfig {

    @SerializedName("enable_log")
    public boolean enableLog;

    @SerializedName("enhance_no_net_judge")
    public boolean enhanceNoNetJudge;

    @SerializedName("invalid_on_user_touch")
    public int invalidOnUserTouch = -1;

    public Class getGsonSetClass() {
        return NetInfoOptPlusConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -554063901) {
            if (str.equals("invalid_on_user_touch")) {
                this.invalidOnUserTouch = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 1339133672) {
            if (str.equals("enhance_no_net_judge")) {
                this.enhanceNoNetJudge = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1893564040 && str.equals("enable_log")) {
            this.enableLog = C02TQ.LIZ(obj);
        }
    }

    public final boolean getEnableLog() {
        return this.enableLog;
    }

    public final boolean getEnhanceNoNetJudge() {
        return this.enhanceNoNetJudge;
    }

    public final int getInvalidOnUserTouch() {
        return this.invalidOnUserTouch;
    }

    public final void setEnableLog(boolean z) {
        this.enableLog = z;
    }

    public final void setEnhanceNoNetJudge(boolean z) {
        this.enhanceNoNetJudge = z;
    }

    public final void setInvalidOnUserTouch(int i) {
        this.invalidOnUserTouch = i;
    }
}
