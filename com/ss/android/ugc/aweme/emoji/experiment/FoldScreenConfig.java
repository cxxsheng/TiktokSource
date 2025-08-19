package com.ss.android.ugc.aweme.emoji.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes26.dex */
public final class FoldScreenConfig implements Serializable {

    @SerializedName("fold_device_list")
    public List<String> foldDevices = CollectionsKt__CollectionsKt.mutableListOf("V2178A", "PEUM00", "PGU110");

    public final List<String> getFoldDevices() {
        return this.foldDevices;
    }

    public final void setFoldDevices(List<String> list) {
        this.foldDevices = list;
    }
}
