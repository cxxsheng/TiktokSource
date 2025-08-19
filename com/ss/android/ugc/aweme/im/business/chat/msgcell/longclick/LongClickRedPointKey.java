package com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class LongClickRedPointKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongClickRedPointKey[] $VALUES;
    public static final LongClickRedPointKey PUBLISH;
    public static final LongClickRedPointKey THREAD;
    public final int priority;
    public final String saveKey;

    public static EnumEntries<LongClickRedPointKey> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getSaveKey() {
        return this.saveKey;
    }

    public static LongClickRedPointKey[] values() {
        return (LongClickRedPointKey[]) $VALUES.clone();
    }

    static {
        LongClickRedPointKey longClickRedPointKey = new LongClickRedPointKey("THREAD", 0, 1, "thread_entrance_guide_show");
        THREAD = longClickRedPointKey;
        LongClickRedPointKey longClickRedPointKey2 = new LongClickRedPointKey("PUBLISH", 1, 0, "publish_entrance_guide_show");
        PUBLISH = longClickRedPointKey2;
        LongClickRedPointKey[] longClickRedPointKeyArr = {longClickRedPointKey, longClickRedPointKey2};
        $VALUES = longClickRedPointKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longClickRedPointKeyArr);
    }

    public static LongClickRedPointKey valueOf(String str) {
        return (LongClickRedPointKey) Enum.valueOf(LongClickRedPointKey.class, str);
    }

    public LongClickRedPointKey(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.saveKey = str2;
    }
}
