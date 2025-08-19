package com.bytedance.android.xr.fusion.business;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes45.dex */
public final class XrGameAudioPreloadModel {

    @SerializedName("data")
    public final List<String> filePaths;

    public final List<String> getFilePaths() {
        return this.filePaths;
    }

    public XrGameAudioPreloadModel(List<String> list) {
        this.filePaths = list;
    }
}
