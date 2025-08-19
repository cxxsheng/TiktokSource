package com.ss.android.ugc.aweme.profile.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ProfileTabMergeEvent {
    public final int LIZ;
    public final EventType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProfileTabMergeEvent) {
            return CheckNpe.checkEqual(((ProfileTabMergeEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileTabMergeEvent:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType DISMISSED;
        public static final EventType LANDING;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("LANDING", 0);
            LANDING = eventType;
            EventType eventType2 = new EventType("DISMISSED", 1);
            DISMISSED = eventType2;
            EventType[] eventTypeArr = {eventType, eventType2};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    public ProfileTabMergeEvent(int i, EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = i;
        this.LIZIZ = eventType;
    }
}
