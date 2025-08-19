package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes27.dex */
public final class CollectToTargetInfo implements Serializable {

    @SerializedName("entity_id")
    public String entityId;

    @SerializedName("finished_temlpate")
    public String finishedTemplate;

    @SerializedName("mutual_followed")
    public boolean mutualFollowed;

    @SerializedName("remain_num")
    public int remainNum;

    @SerializedName("unfinished_template")
    public String unfinishedTemplate;

    public final String getEntityId() {
        return this.entityId;
    }

    public final String getFinishedTemplate() {
        return this.finishedTemplate;
    }

    public final boolean getMutualFollowed() {
        return this.mutualFollowed;
    }

    public final int getRemainNum() {
        return this.remainNum;
    }

    public final String getUnfinishedTemplate() {
        return this.unfinishedTemplate;
    }

    public final void setEntityId(String str) {
        this.entityId = str;
    }

    public final void setFinishedTemplate(String str) {
        this.finishedTemplate = str;
    }

    public final void setMutualFollowed(boolean z) {
        this.mutualFollowed = z;
    }

    public final void setRemainNum(int i) {
        this.remainNum = i;
    }

    public final void setUnfinishedTemplate(String str) {
        this.unfinishedTemplate = str;
    }
}
