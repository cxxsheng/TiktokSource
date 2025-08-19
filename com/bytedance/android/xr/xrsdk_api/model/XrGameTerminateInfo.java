package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class XrGameTerminateInfo {
    public final long from_uid;
    public final Long game_room_id;
    public final long room_id;
    public final int terminate_type;

    public final XrGameTerminateInfo copy(int i, long j, long j2, Long l) {
        return new XrGameTerminateInfo(i, j, j2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGameTerminateInfo)) {
            return false;
        }
        XrGameTerminateInfo xrGameTerminateInfo = (XrGameTerminateInfo) obj;
        return this.terminate_type == xrGameTerminateInfo.terminate_type && this.from_uid == xrGameTerminateInfo.from_uid && this.room_id == xrGameTerminateInfo.room_id && Intrinsics.areEqual(this.game_room_id, xrGameTerminateInfo.game_room_id);
    }

    public int hashCode() {
        int i = this.terminate_type * 31;
        long j = this.from_uid;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.room_id;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l = this.game_room_id;
        return i3 + (l == null ? 0 : l.hashCode());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TerminateType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TerminateType[] $VALUES;
        public static final TerminateType AFTER_GAME;
        public static final TerminateType BY_OWNER;
        public static final TerminateType BY_PAGE_OWNER;
        public static final TerminateType DURINGGAME_USER_LEAVE;
        public static final TerminateType EXCEPTION;
        public static final TerminateType INSUFFICIENT_USER;
        public final int value;

        public static EnumEntries<TerminateType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static TerminateType[] values() {
            return (TerminateType[]) $VALUES.clone();
        }

        static {
            TerminateType terminateType = new TerminateType("BY_OWNER", 0, 0);
            BY_OWNER = terminateType;
            TerminateType terminateType2 = new TerminateType("BY_PAGE_OWNER", 1, 1);
            BY_PAGE_OWNER = terminateType2;
            TerminateType terminateType3 = new TerminateType("AFTER_GAME", 2, 101);
            AFTER_GAME = terminateType3;
            TerminateType terminateType4 = new TerminateType("INSUFFICIENT_USER", 3, 102);
            INSUFFICIENT_USER = terminateType4;
            TerminateType terminateType5 = new TerminateType("DURINGGAME_USER_LEAVE", 4, 103);
            DURINGGAME_USER_LEAVE = terminateType5;
            TerminateType terminateType6 = new TerminateType("EXCEPTION", 5, 104);
            EXCEPTION = terminateType6;
            TerminateType[] terminateTypeArr = {terminateType, terminateType2, terminateType3, terminateType4, terminateType5, terminateType6};
            $VALUES = terminateTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(terminateTypeArr);
        }

        public static TerminateType valueOf(String str) {
            return (TerminateType) Enum.valueOf(TerminateType.class, str);
        }

        public TerminateType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final long getFrom_uid() {
        return this.from_uid;
    }

    public final Long getGame_room_id() {
        return this.game_room_id;
    }

    public final long getRoom_id() {
        return this.room_id;
    }

    public final int getTerminate_type() {
        return this.terminate_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("terminate_type = ");
        sb.append(this.terminate_type);
        sb.append(", from_uid = ");
        sb.append(this.from_uid);
        sb.append(", room_id=");
        sb.append(this.room_id);
        sb.append(", game_room_id = ");
        sb.append(this.game_room_id);
        return StringBuilderCache.release(sb);
    }

    public XrGameTerminateInfo(int i, long j, long j2, Long l) {
        this.terminate_type = i;
        this.from_uid = j;
        this.room_id = j2;
        this.game_room_id = l;
    }
}
