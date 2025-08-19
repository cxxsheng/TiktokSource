package com.ss.android.ugc.aweme.ml.feature.track;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes36.dex */
public final class SaveContent {

    @SerializedName("list")
    public ArrayList<TrackerMonitorData> list;

    public final ArrayList<TrackerMonitorData> getList() {
        return this.list;
    }

    public final void setList(ArrayList<TrackerMonitorData> arrayList) {
        this.list = arrayList;
    }
}
