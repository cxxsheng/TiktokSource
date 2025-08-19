package com.ss.android.ugc.aweme.longervideo.landscape.home.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes17.dex */
public final class TransitionDeviceConfig implements Serializable {

    @SerializedName("device_list")
    public List<String> deviceList = CollectionsKt__CollectionsKt.mutableListOf("OnePlus");

    public final List<String> getDeviceList() {
        return this.deviceList;
    }

    public final void setDeviceList(List<String> list) {
        this.deviceList = list;
    }
}
