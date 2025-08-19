package com.ss.android.ugc.aweme.shortvideo.publish;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes11.dex */
public final class QuickPublishSettingModel {

    @SerializedName("enabled")
    public boolean enable = true;

    @SerializedName("whitelist")
    public List<String> whiteList = CollectionsKt__CollectionsJVMKt.listOf("aweme_avatar");

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setWhiteList(List<String> list) {
        this.whiteList = list;
    }
}
