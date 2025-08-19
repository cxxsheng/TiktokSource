package com.ss.android.ugc.aweme.homepage.api.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class NearbyGeneralBubbleOnShowAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyGeneralBubbleOnShowAction[] $VALUES;
    public static final NearbyGeneralBubbleOnShowAction ACTION_POLLING;
    public static final NearbyGeneralBubbleOnShowAction ACTION_REFRESH_DIAMOND;
    public static final NearbyGeneralBubbleOnShowAction ACTION_REFRESH_FEED;
    public final int value;

    public static EnumEntries<NearbyGeneralBubbleOnShowAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyGeneralBubbleOnShowAction[] values() {
        return (NearbyGeneralBubbleOnShowAction[]) $VALUES.clone();
    }

    static {
        NearbyGeneralBubbleOnShowAction nearbyGeneralBubbleOnShowAction = new NearbyGeneralBubbleOnShowAction("ACTION_POLLING", 0, 1);
        ACTION_POLLING = nearbyGeneralBubbleOnShowAction;
        NearbyGeneralBubbleOnShowAction nearbyGeneralBubbleOnShowAction2 = new NearbyGeneralBubbleOnShowAction("ACTION_REFRESH_FEED", 1, 2);
        ACTION_REFRESH_FEED = nearbyGeneralBubbleOnShowAction2;
        NearbyGeneralBubbleOnShowAction nearbyGeneralBubbleOnShowAction3 = new NearbyGeneralBubbleOnShowAction("ACTION_REFRESH_DIAMOND", 2, 3);
        ACTION_REFRESH_DIAMOND = nearbyGeneralBubbleOnShowAction3;
        NearbyGeneralBubbleOnShowAction[] nearbyGeneralBubbleOnShowActionArr = {nearbyGeneralBubbleOnShowAction, nearbyGeneralBubbleOnShowAction2, nearbyGeneralBubbleOnShowAction3};
        $VALUES = nearbyGeneralBubbleOnShowActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyGeneralBubbleOnShowActionArr);
    }

    public static NearbyGeneralBubbleOnShowAction valueOf(String str) {
        return (NearbyGeneralBubbleOnShowAction) Enum.valueOf(NearbyGeneralBubbleOnShowAction.class, str);
    }

    public NearbyGeneralBubbleOnShowAction(String str, int i, int i2) {
        this.value = i2;
    }
}
