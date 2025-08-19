package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadGameSkyLightOpenMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadGameSkyLightOpenMethod[] $VALUES;
    public static final PadGameSkyLightOpenMethod AUTO_SHOW;
    public static final PadGameSkyLightOpenMethod MANUAL_CLICK;

    public static EnumEntries<PadGameSkyLightOpenMethod> getEntries() {
        return $ENTRIES;
    }

    public static PadGameSkyLightOpenMethod[] values() {
        return (PadGameSkyLightOpenMethod[]) $VALUES.clone();
    }

    static {
        PadGameSkyLightOpenMethod padGameSkyLightOpenMethod = new PadGameSkyLightOpenMethod("MANUAL_CLICK", 0);
        MANUAL_CLICK = padGameSkyLightOpenMethod;
        PadGameSkyLightOpenMethod padGameSkyLightOpenMethod2 = new PadGameSkyLightOpenMethod("AUTO_SHOW", 1);
        AUTO_SHOW = padGameSkyLightOpenMethod2;
        PadGameSkyLightOpenMethod[] padGameSkyLightOpenMethodArr = {padGameSkyLightOpenMethod, padGameSkyLightOpenMethod2};
        $VALUES = padGameSkyLightOpenMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padGameSkyLightOpenMethodArr);
    }

    public static PadGameSkyLightOpenMethod valueOf(String str) {
        return (PadGameSkyLightOpenMethod) Enum.valueOf(PadGameSkyLightOpenMethod.class, str);
    }

    public PadGameSkyLightOpenMethod(String str, int i) {
    }
}
