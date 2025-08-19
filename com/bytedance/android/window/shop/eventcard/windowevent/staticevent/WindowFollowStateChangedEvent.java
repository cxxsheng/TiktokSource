package com.bytedance.android.window.shop.eventcard.windowevent.staticevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes2.dex */
public final class WindowFollowStateChangedEvent {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes7.dex */
    public static final class FollowSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FollowSource[] $VALUES;
        public static final FollowSource INFO_AREA;
        public static final FollowSource TOP_BAR;
        public final String area;

        public static EnumEntries<FollowSource> getEntries() {
            return $ENTRIES;
        }

        public final String getArea() {
            return this.area;
        }

        public static FollowSource[] values() {
            return (FollowSource[]) $VALUES.clone();
        }

        static {
            FollowSource followSource = new FollowSource("TOP_BAR", 0, "top_bar");
            TOP_BAR = followSource;
            FollowSource followSource2 = new FollowSource("INFO_AREA", 1, "info_area");
            INFO_AREA = followSource2;
            FollowSource[] followSourceArr = {followSource, followSource2};
            $VALUES = followSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(followSourceArr);
        }

        public static FollowSource valueOf(String str) {
            return (FollowSource) Enum.valueOf(FollowSource.class, str);
        }

        public FollowSource(String str, int i, String str2) {
            this.area = str2;
        }
    }
}
