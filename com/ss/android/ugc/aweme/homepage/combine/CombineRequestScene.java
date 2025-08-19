package com.ss.android.ugc.aweme.homepage.combine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CombineRequestScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CombineRequestScene[] $VALUES;
    public static final CombineRequestScene ACCOUNT_CHANGE;
    public static final CombineRequestScene BUSINESS;
    public static final CombineRequestScene COLD_LAUNCH;
    public static final CombineRequestScene HOT_LAUNCH;
    public static final CombineRequestScene NET_CHANGE;
    public static final CombineRequestScene TIME_UP;
    public final String value;

    public static EnumEntries<CombineRequestScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isPassiveRequest() {
        if (this != BUSINESS) {
            return true;
        }
        return false;
    }

    public static CombineRequestScene[] values() {
        return (CombineRequestScene[]) $VALUES.clone();
    }

    public final boolean needFrequencyControl() {
        if (this != TIME_UP && this != HOT_LAUNCH) {
            return false;
        }
        return true;
    }

    static {
        CombineRequestScene combineRequestScene = new CombineRequestScene("COLD_LAUNCH", 0, "cold_launch");
        COLD_LAUNCH = combineRequestScene;
        CombineRequestScene combineRequestScene2 = new CombineRequestScene("HOT_LAUNCH", 1, "hot_launch");
        HOT_LAUNCH = combineRequestScene2;
        CombineRequestScene combineRequestScene3 = new CombineRequestScene("ACCOUNT_CHANGE", 2, "account_change");
        ACCOUNT_CHANGE = combineRequestScene3;
        CombineRequestScene combineRequestScene4 = new CombineRequestScene("NET_CHANGE", 3, "net_change");
        NET_CHANGE = combineRequestScene4;
        CombineRequestScene combineRequestScene5 = new CombineRequestScene("TIME_UP", 4, "timer");
        TIME_UP = combineRequestScene5;
        CombineRequestScene combineRequestScene6 = new CombineRequestScene("BUSINESS", 5, "force");
        BUSINESS = combineRequestScene6;
        CombineRequestScene[] combineRequestSceneArr = {combineRequestScene, combineRequestScene2, combineRequestScene3, combineRequestScene4, combineRequestScene5, combineRequestScene6};
        $VALUES = combineRequestSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(combineRequestSceneArr);
    }

    public static CombineRequestScene valueOf(String str) {
        return (CombineRequestScene) Enum.valueOf(CombineRequestScene.class, str);
    }

    public CombineRequestScene(String str, int i, String str2) {
        this.value = str2;
    }
}
