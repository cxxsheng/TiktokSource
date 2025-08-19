package com.ss.android.ugc.aweme.interaction.api.mention;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AllowMentionToMeScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AllowMentionToMeScope[] $VALUES;
    public static final AllowMentionToMeScope ALLOW_EVERYONE;
    public static final AllowMentionToMeScope ALLOW_FOLLOWING;
    public static final AllowMentionToMeScope ALLOW_MATE;
    public static final AllowMentionToMeScope ALLOW_MUTUAL_FOLLOWED;
    public static final AllowMentionToMeScope UNKNOWN;
    public final int value;

    public static EnumEntries<AllowMentionToMeScope> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AllowMentionToMeScope[] values() {
        return (AllowMentionToMeScope[]) $VALUES.clone();
    }

    static {
        AllowMentionToMeScope allowMentionToMeScope = new AllowMentionToMeScope("ALLOW_MATE", 0, 8);
        ALLOW_MATE = allowMentionToMeScope;
        AllowMentionToMeScope allowMentionToMeScope2 = new AllowMentionToMeScope("ALLOW_EVERYONE", 1, 7);
        ALLOW_EVERYONE = allowMentionToMeScope2;
        AllowMentionToMeScope allowMentionToMeScope3 = new AllowMentionToMeScope("ALLOW_FOLLOWING", 2, 3);
        ALLOW_FOLLOWING = allowMentionToMeScope3;
        AllowMentionToMeScope allowMentionToMeScope4 = new AllowMentionToMeScope("ALLOW_MUTUAL_FOLLOWED", 3, 1);
        ALLOW_MUTUAL_FOLLOWED = allowMentionToMeScope4;
        AllowMentionToMeScope allowMentionToMeScope5 = new AllowMentionToMeScope("UNKNOWN", 4, -1);
        UNKNOWN = allowMentionToMeScope5;
        AllowMentionToMeScope[] allowMentionToMeScopeArr = {allowMentionToMeScope, allowMentionToMeScope2, allowMentionToMeScope3, allowMentionToMeScope4, allowMentionToMeScope5};
        $VALUES = allowMentionToMeScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(allowMentionToMeScopeArr);
    }

    public static AllowMentionToMeScope valueOf(String str) {
        return (AllowMentionToMeScope) Enum.valueOf(AllowMentionToMeScope.class, str);
    }

    public AllowMentionToMeScope(String str, int i, int i2) {
        this.value = i2;
    }
}
