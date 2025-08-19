package com.ss.android.ugc.aweme.interaction.api.mention.userlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AtFriendDataStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtFriendDataStrategy[] $VALUES;
    public static final AtFriendDataStrategy CAMERA;
    public static final AtFriendDataStrategy COMMENT;
    public static final AtFriendDataStrategy FORWARD;
    public static final AtFriendDataStrategy PROFILE;
    public static final AtFriendDataStrategy PUBLISH;
    public final int value;

    public static EnumEntries<AtFriendDataStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AtFriendDataStrategy[] values() {
        return (AtFriendDataStrategy[]) $VALUES.clone();
    }

    static {
        AtFriendDataStrategy atFriendDataStrategy = new AtFriendDataStrategy("COMMENT", 0, 1);
        COMMENT = atFriendDataStrategy;
        AtFriendDataStrategy atFriendDataStrategy2 = new AtFriendDataStrategy("CAMERA", 1, 2);
        CAMERA = atFriendDataStrategy2;
        AtFriendDataStrategy atFriendDataStrategy3 = new AtFriendDataStrategy("PUBLISH", 2, 3);
        PUBLISH = atFriendDataStrategy3;
        AtFriendDataStrategy atFriendDataStrategy4 = new AtFriendDataStrategy("PROFILE", 3, 4);
        PROFILE = atFriendDataStrategy4;
        AtFriendDataStrategy atFriendDataStrategy5 = new AtFriendDataStrategy("FORWARD", 4, 5);
        FORWARD = atFriendDataStrategy5;
        AtFriendDataStrategy[] atFriendDataStrategyArr = {atFriendDataStrategy, atFriendDataStrategy2, atFriendDataStrategy3, atFriendDataStrategy4, atFriendDataStrategy5};
        $VALUES = atFriendDataStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atFriendDataStrategyArr);
    }

    public static AtFriendDataStrategy valueOf(String str) {
        return (AtFriendDataStrategy) Enum.valueOf(AtFriendDataStrategy.class, str);
    }

    public AtFriendDataStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
