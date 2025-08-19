package com.minigame.merge.miniapp.business.rank;

import X.C1C2M;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;

/* loaded from: classes43.dex */
public enum RelationType {
    DEFAULT("default", GeckoXAdapter.INVALID_BUCKET_ID),
    FRIEND("friend", "0"),
    ALL("all", ProfileManager.VERSION),
    OTHER("other", GeckoXAdapter.INVALID_BUCKET_ID);

    public static final C1C2M Companion = new C1C2M();
    public final String content;
    public final String value;

    public final String getContent() {
        return this.content;
    }

    public final String getValue() {
        return this.value;
    }

    RelationType(String str, String str2) {
        this.content = str;
        this.value = str2;
    }
}
