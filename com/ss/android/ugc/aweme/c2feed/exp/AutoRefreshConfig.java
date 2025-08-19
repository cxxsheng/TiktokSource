package com.ss.android.ugc.aweme.c2feed.exp;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes42.dex */
public final class AutoRefreshConfig {

    @SerializedName("enable_refer_string")
    public final List<String> enableScene = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("time_config")
    public final TimeConfig timeConfig = new TimeConfig();

    public final List<String> getEnableScene() {
        return this.enableScene;
    }

    public final TimeConfig getTimeConfig() {
        return this.timeConfig;
    }
}
