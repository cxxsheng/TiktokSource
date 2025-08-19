package com.bytedance.ies.ugc.aweme.plugin.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LiveSpiAnrOpt {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveSpiAnrOpt[] $VALUES;
    public static final LiveSpiAnrOpt DISABLE;
    public static final LiveSpiAnrOpt DYNAMIC_REGISTER;
    public static final LiveSpiAnrOpt STATIC_REGISTER;

    public static EnumEntries<LiveSpiAnrOpt> getEntries() {
        return $ENTRIES;
    }

    public static LiveSpiAnrOpt[] values() {
        return (LiveSpiAnrOpt[]) $VALUES.clone();
    }

    static {
        LiveSpiAnrOpt liveSpiAnrOpt = new LiveSpiAnrOpt("DISABLE", 0);
        DISABLE = liveSpiAnrOpt;
        LiveSpiAnrOpt liveSpiAnrOpt2 = new LiveSpiAnrOpt("STATIC_REGISTER", 1);
        STATIC_REGISTER = liveSpiAnrOpt2;
        LiveSpiAnrOpt liveSpiAnrOpt3 = new LiveSpiAnrOpt("DYNAMIC_REGISTER", 2);
        DYNAMIC_REGISTER = liveSpiAnrOpt3;
        LiveSpiAnrOpt[] liveSpiAnrOptArr = {liveSpiAnrOpt, liveSpiAnrOpt2, liveSpiAnrOpt3};
        $VALUES = liveSpiAnrOptArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveSpiAnrOptArr);
    }

    public static LiveSpiAnrOpt valueOf(String str) {
        return (LiveSpiAnrOpt) Enum.valueOf(LiveSpiAnrOpt.class, str);
    }

    public LiveSpiAnrOpt(String str, int i) {
    }
}
