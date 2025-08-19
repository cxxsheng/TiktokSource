package com.ss.android.ugc.aweme.shortvideo.edit.differ;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Scenario {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Scenario[] $VALUES;
    public static final Scenario INIT;
    public static final Scenario SHARE_MSG;
    public static final Scenario SUBTITLE;

    public static EnumEntries<Scenario> getEntries() {
        return $ENTRIES;
    }

    public static Scenario[] values() {
        return (Scenario[]) $VALUES.clone();
    }

    static {
        Scenario scenario = new Scenario("INIT", 0);
        INIT = scenario;
        Scenario scenario2 = new Scenario("SUBTITLE", 1);
        SUBTITLE = scenario2;
        Scenario scenario3 = new Scenario("SHARE_MSG", 2);
        SHARE_MSG = scenario3;
        Scenario[] scenarioArr = {scenario, scenario2, scenario3};
        $VALUES = scenarioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scenarioArr);
    }

    public static Scenario valueOf(String str) {
        return (Scenario) Enum.valueOf(Scenario.class, str);
    }

    public Scenario(String str, int i) {
    }
}
