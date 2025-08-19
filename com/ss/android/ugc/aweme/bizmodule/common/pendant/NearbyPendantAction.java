package com.ss.android.ugc.aweme.bizmodule.common.pendant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NearbyPendantAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyPendantAction[] $VALUES;
    public static final NearbyPendantAction CLOSE;
    public static final NearbyPendantAction EXPAND;
    public static final NearbyPendantAction FOLD;
    public static final NearbyPendantAction HIDE;
    public static final NearbyPendantAction SHOW;

    public static EnumEntries<NearbyPendantAction> getEntries() {
        return $ENTRIES;
    }

    public static NearbyPendantAction[] values() {
        return (NearbyPendantAction[]) $VALUES.clone();
    }

    static {
        NearbyPendantAction nearbyPendantAction = new NearbyPendantAction("EXPAND", 0);
        EXPAND = nearbyPendantAction;
        NearbyPendantAction nearbyPendantAction2 = new NearbyPendantAction("FOLD", 1);
        FOLD = nearbyPendantAction2;
        NearbyPendantAction nearbyPendantAction3 = new NearbyPendantAction("SHOW", 2);
        SHOW = nearbyPendantAction3;
        NearbyPendantAction nearbyPendantAction4 = new NearbyPendantAction("HIDE", 3);
        HIDE = nearbyPendantAction4;
        NearbyPendantAction nearbyPendantAction5 = new NearbyPendantAction("CLOSE", 4);
        CLOSE = nearbyPendantAction5;
        NearbyPendantAction[] nearbyPendantActionArr = {nearbyPendantAction, nearbyPendantAction2, nearbyPendantAction3, nearbyPendantAction4, nearbyPendantAction5};
        $VALUES = nearbyPendantActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyPendantActionArr);
    }

    public static NearbyPendantAction valueOf(String str) {
        return (NearbyPendantAction) Enum.valueOf(NearbyPendantAction.class, str);
    }

    public NearbyPendantAction(String str, int i) {
    }
}
