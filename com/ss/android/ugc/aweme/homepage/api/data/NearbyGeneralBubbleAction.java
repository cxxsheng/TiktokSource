package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralBubbleAction[] $VALUES;
    public static final NearbyGeneralBubbleAction ACTION_HIDE_BUBBLE;
    public static final NearbyGeneralBubbleAction ACTION_SHOW_BUBBLE;
    public static final NearbyGeneralBubbleAction ACTION_SHOW_DOT;
    public static final NearbyGeneralBubbleAction ACTION_UNKNOWN;
    public static final NearbyGeneralBubbleAction ACTION_UPDATE_DOT;
    public final int value;

    public static EnumEntries<NearbyGeneralBubbleAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralBubbleAction[] values() {
        return (NearbyGeneralBubbleAction[]) $VALUES.clone();
    }

    static {
        NearbyGeneralBubbleAction nearbyGeneralBubbleAction = new NearbyGeneralBubbleAction("ACTION_UNKNOWN", 0, 0);
        ACTION_UNKNOWN = nearbyGeneralBubbleAction;
        NearbyGeneralBubbleAction nearbyGeneralBubbleAction2 = new NearbyGeneralBubbleAction("ACTION_SHOW_BUBBLE", 1, 1);
        ACTION_SHOW_BUBBLE = nearbyGeneralBubbleAction2;
        NearbyGeneralBubbleAction nearbyGeneralBubbleAction3 = new NearbyGeneralBubbleAction("ACTION_HIDE_BUBBLE", 2, 2);
        ACTION_HIDE_BUBBLE = nearbyGeneralBubbleAction3;
        NearbyGeneralBubbleAction nearbyGeneralBubbleAction4 = new NearbyGeneralBubbleAction("ACTION_SHOW_DOT", 3, 3);
        ACTION_SHOW_DOT = nearbyGeneralBubbleAction4;
        NearbyGeneralBubbleAction nearbyGeneralBubbleAction5 = new NearbyGeneralBubbleAction("ACTION_UPDATE_DOT", 4, 4);
        ACTION_UPDATE_DOT = nearbyGeneralBubbleAction5;
        NearbyGeneralBubbleAction[] nearbyGeneralBubbleActionArr = {nearbyGeneralBubbleAction, nearbyGeneralBubbleAction2, nearbyGeneralBubbleAction3, nearbyGeneralBubbleAction4, nearbyGeneralBubbleAction5};
        $VALUES = nearbyGeneralBubbleActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralBubbleActionArr);
    }

    public static NearbyGeneralBubbleAction valueOf(String str) {
        return (NearbyGeneralBubbleAction) Enum.valueOf(NearbyGeneralBubbleAction.class, str);
    }

    public NearbyGeneralBubbleAction(String str, int i, int i2) {
        this.value = i2;
    }
}
