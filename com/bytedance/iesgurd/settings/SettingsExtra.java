package com.bytedance.iesgurd.settings;

import X.C1560590qbW;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes26.dex */
public final class SettingsExtra {

    @SerializedName("no_local_ak")
    public List<String> noLocalAk;

    @SerializedName("p2p")
    public C1560590qbW pcdnInfo;

    @SerializedName("probe")
    public ProbeInfo probeInfo;

    public static final class ProbeInfo {

        @SerializedName("probe_threshold")
        public int probeThreshold;

        public final int getProbeThreshold() {
            return this.probeThreshold;
        }

        public final void setProbeThreshold(int i) {
            this.probeThreshold = i;
        }
    }

    public final List<String> getNoLocalAk() {
        return this.noLocalAk;
    }

    public final C1560590qbW getPcdnInfo() {
        return this.pcdnInfo;
    }

    public final ProbeInfo getProbeInfo() {
        return this.probeInfo;
    }

    public final void setNoLocalAk(List<String> list) {
        this.noLocalAk = list;
    }

    public final void setPcdnInfo(C1560590qbW c1560590qbW) {
        this.pcdnInfo = c1560590qbW;
    }

    public final void setProbeInfo(ProbeInfo probeInfo) {
        this.probeInfo = probeInfo;
    }
}
