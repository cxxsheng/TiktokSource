package com.ss.android.ugc.aweme.lancet.telephony;

import X.C02TQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public class TelephonyManagerLancetSwitcher {

    @SerializedName("local_check_enabled")
    public boolean localCheckEnabled;

    @SerializedName("enabled")
    public boolean enabled = true;

    @SerializedName("sdk_version")
    public int sdkVersion = 29;

    public Class getGsonSetClass() {
        return TelephonyManagerLancetSwitcher.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1609594047) {
            if (str.equals("enabled")) {
                this.enabled = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == -376724013) {
            if (str.equals("sdk_version")) {
                this.sdkVersion = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 464021814 && str.equals("local_check_enabled")) {
            this.localCheckEnabled = C02TQ.LIZ(obj);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TelephonyManagerLancetSwitcher@{enabled=");
        sb.append(this.enabled);
        sb.append(", localCheckEnabled=");
        sb.append(this.localCheckEnabled);
        sb.append(", sdkVersion=");
        sb.append(this.sdkVersion);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
