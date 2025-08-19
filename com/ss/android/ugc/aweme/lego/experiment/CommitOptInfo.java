package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class CommitOptInfo {

    @SerializedName("scenes")
    public List<String> scenes;

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final void setScenes(List<String> list) {
        this.scenes = list;
    }
}
