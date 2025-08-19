package com.minigame.merge.miniapp.business.rank;

import X.C1809080x4J;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes30.dex */
public enum RankType {
    DAY("day", "0"),
    WEEK("week", ProfileManager.VERSION),
    MONTH("month", "2"),
    ALL("all", "3");

    public static final C1809080x4J Companion = new C1809080x4J();
    public final String content;
    public final String value;

    public final String getContent() {
        return this.content;
    }

    public final String getValue() {
        return this.value;
    }

    RankType(String str, String str2) {
        this.content = str;
        this.value = str2;
    }
}
