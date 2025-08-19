package com.ss.android.ugc.aweme.hotspot.xtab.skylight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class SkyLightState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkyLightState[] $VALUES;
    public static final SkyLightState Hide;
    public static final SkyLightState Init;
    public static final SkyLightState Show;

    public static EnumEntries<SkyLightState> getEntries() {
        return $ENTRIES;
    }

    public static SkyLightState[] values() {
        return (SkyLightState[]) $VALUES.clone();
    }

    static {
        SkyLightState skyLightState = new SkyLightState("Init", 0);
        Init = skyLightState;
        SkyLightState skyLightState2 = new SkyLightState("Show", 1);
        Show = skyLightState2;
        SkyLightState skyLightState3 = new SkyLightState("Hide", 2);
        Hide = skyLightState3;
        SkyLightState[] skyLightStateArr = {skyLightState, skyLightState2, skyLightState3};
        $VALUES = skyLightStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skyLightStateArr);
    }

    public static SkyLightState valueOf(String str) {
        return (SkyLightState) Enum.valueOf(SkyLightState.class, str);
    }

    public SkyLightState(String str, int i) {
    }
}
