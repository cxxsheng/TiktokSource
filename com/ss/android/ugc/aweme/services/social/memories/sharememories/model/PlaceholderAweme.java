package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.UUID;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PlaceholderAweme extends Aweme {
    public StatusType type = StatusType.DEFAULT;

    public final StatusType getType() {
        return this.type;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusType[] $VALUES;
        public static final StatusType DEFAULT = new StatusType("DEFAULT", 0);
        public static final StatusType EMPTY = new StatusType("EMPTY", 1);
        public static final StatusType NET_ERROR = new StatusType("NET_ERROR", 2);
        public static final StatusType REQUEST_PERMISSION = new StatusType("REQUEST_PERMISSION", 3);

        public static final /* synthetic */ StatusType[] $values() {
            return new StatusType[]{DEFAULT, EMPTY, NET_ERROR, REQUEST_PERMISSION};
        }

        public static EnumEntries<StatusType> getEntries() {
            return $ENTRIES;
        }

        public static StatusType[] values() {
            return (StatusType[]) $VALUES.clone();
        }

        static {
            StatusType[] statusTypeArr$values = $values();
            $VALUES = statusTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusTypeArr$values);
        }

        public static StatusType valueOf(String str) {
            return (StatusType) Enum.valueOf(StatusType.class, str);
        }

        public StatusType(String str, int i) {
        }
    }

    public PlaceholderAweme() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("placeholder_");
        sb.append(UUID.randomUUID());
        setAid(StringBuilderCache.release(sb));
    }

    public final void setType(StatusType statusType) {
        Intrinsics.checkNotNullParameter(statusType, "<set-?>");
        this.type = statusType;
    }
}
