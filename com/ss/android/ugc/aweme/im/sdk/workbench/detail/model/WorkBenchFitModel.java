package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class WorkBenchFitModel implements Serializable {

    @SerializedName("mission_source")
    public List<FitModelItem> missionSource;

    @SerializedName("mission_status")
    public List<FitModelItem> missionStatus;

    public final List<FitModelItem> getMissionSource() {
        return this.missionSource;
    }

    public final List<FitModelItem> getMissionStatus() {
        return this.missionStatus;
    }

    public final void setMissionSource(List<FitModelItem> list) {
        this.missionSource = list;
    }

    public final void setMissionStatus(List<FitModelItem> list) {
        this.missionStatus = list;
    }
}
