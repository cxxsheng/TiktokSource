package com.ss.android.ugc.aweme.splash.hook;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes53.dex */
public final class JumpMarketInterceptConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("white_list")
    public final List<String> whiteList;

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public JumpMarketInterceptConfig() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public JumpMarketInterceptConfig(boolean z, List<String> list) {
        this.enable = z;
        this.whiteList = list;
    }
}
