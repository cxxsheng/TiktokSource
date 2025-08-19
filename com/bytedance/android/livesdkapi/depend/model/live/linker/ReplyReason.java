package com.bytedance.android.livesdkapi.depend.model.live.linker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ReplyReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplyReason[] $VALUES;
    public static final Companion Companion;
    public static final ReplyReason MANUAL;
    public static final ReplyReason TIMEOUT;
    public static final ReplyReason TOUCH_OUTSIDE;
    public static final ReplyReason UNKNOWN;
    public final String value;

    public static EnumEntries<ReplyReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ReplyReason[] values() {
        return (ReplyReason[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdkapi.depend.model.live.linker.ReplyReason$Companion] */
    static {
        ReplyReason replyReason = new ReplyReason("UNKNOWN", 0, "unknown");
        UNKNOWN = replyReason;
        ReplyReason replyReason2 = new ReplyReason("MANUAL", 1, "manual");
        MANUAL = replyReason2;
        ReplyReason replyReason3 = new ReplyReason("TIMEOUT", 2, "timeout");
        TIMEOUT = replyReason3;
        ReplyReason replyReason4 = new ReplyReason("TOUCH_OUTSIDE", 3, "touch_outside");
        TOUCH_OUTSIDE = replyReason4;
        ReplyReason[] replyReasonArr = {replyReason, replyReason2, replyReason3, replyReason4};
        $VALUES = replyReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replyReasonArr);
        Companion = new Object() { // from class: com.bytedance.android.livesdkapi.depend.model.live.linker.ReplyReason.Companion
            public final ReplyReason fromString(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                for (ReplyReason replyReason5 : ReplyReason.values()) {
                    if (Intrinsics.areEqual(replyReason5.getValue(), value)) {
                        return replyReason5;
                    }
                }
                return ReplyReason.UNKNOWN;
            }
        };
    }

    public static ReplyReason valueOf(String str) {
        return (ReplyReason) Enum.valueOf(ReplyReason.class, str);
    }

    public ReplyReason(String str, int i, String str2) {
        this.value = str2;
    }
}
