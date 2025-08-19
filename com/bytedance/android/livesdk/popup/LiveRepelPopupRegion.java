package com.bytedance.android.livesdk.popup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveRepelPopupRegion {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRepelPopupRegion[] $VALUES;
    public static final LiveRepelPopupRegion NONE;
    public static final LiveRepelPopupRegion PREVIEW;
    public static final LiveRepelPopupRegion PREVIEW_BOTTOM;
    public static final LiveRepelPopupRegion PREVIEW_FULL;
    public static final LiveRepelPopupRegion PREVIEW_RIGHT;
    public static final LiveRepelPopupRegion ROOM;
    public static final LiveRepelPopupRegion ROOM_BOTTOM;
    public static final LiveRepelPopupRegion ROOM_FULL;
    public static final LiveRepelPopupRegion ROOM_TOP;
    public final String region;

    public static EnumEntries<LiveRepelPopupRegion> getEntries() {
        return $ENTRIES;
    }

    public final String getRegion() {
        return this.region;
    }

    public static LiveRepelPopupRegion[] values() {
        return (LiveRepelPopupRegion[]) $VALUES.clone();
    }

    static {
        LiveRepelPopupRegion liveRepelPopupRegion = new LiveRepelPopupRegion("NONE", 0, "none");
        NONE = liveRepelPopupRegion;
        LiveRepelPopupRegion liveRepelPopupRegion2 = new LiveRepelPopupRegion("ROOM", 1, "room");
        ROOM = liveRepelPopupRegion2;
        LiveRepelPopupRegion liveRepelPopupRegion3 = new LiveRepelPopupRegion("PREVIEW", 2, "preview");
        PREVIEW = liveRepelPopupRegion3;
        LiveRepelPopupRegion liveRepelPopupRegion4 = new LiveRepelPopupRegion("ROOM_FULL", 3, "room_full");
        ROOM_FULL = liveRepelPopupRegion4;
        LiveRepelPopupRegion liveRepelPopupRegion5 = new LiveRepelPopupRegion("ROOM_TOP", 4, "room_top");
        ROOM_TOP = liveRepelPopupRegion5;
        LiveRepelPopupRegion liveRepelPopupRegion6 = new LiveRepelPopupRegion("ROOM_BOTTOM", 5, "room_bottom");
        ROOM_BOTTOM = liveRepelPopupRegion6;
        LiveRepelPopupRegion liveRepelPopupRegion7 = new LiveRepelPopupRegion("PREVIEW_FULL", 6, "preview_full");
        PREVIEW_FULL = liveRepelPopupRegion7;
        LiveRepelPopupRegion liveRepelPopupRegion8 = new LiveRepelPopupRegion("PREVIEW_RIGHT", 7, "preview_right");
        PREVIEW_RIGHT = liveRepelPopupRegion8;
        LiveRepelPopupRegion liveRepelPopupRegion9 = new LiveRepelPopupRegion("PREVIEW_BOTTOM", 8, "preview_bottom");
        PREVIEW_BOTTOM = liveRepelPopupRegion9;
        LiveRepelPopupRegion[] liveRepelPopupRegionArr = {liveRepelPopupRegion, liveRepelPopupRegion2, liveRepelPopupRegion3, liveRepelPopupRegion4, liveRepelPopupRegion5, liveRepelPopupRegion6, liveRepelPopupRegion7, liveRepelPopupRegion8, liveRepelPopupRegion9};
        $VALUES = liveRepelPopupRegionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRepelPopupRegionArr);
    }

    public static LiveRepelPopupRegion valueOf(String str) {
        return (LiveRepelPopupRegion) Enum.valueOf(LiveRepelPopupRegion.class, str);
    }

    public LiveRepelPopupRegion(String str, int i, String str2) {
        this.region = str2;
    }
}
