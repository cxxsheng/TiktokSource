package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QueueType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueueType[] $VALUES;
    public static final QueueType QUEUE_ALL_SCENE;
    public static final QueueType QUEUE_DEFAULT;
    public static final QueueType QUEUE_MEDIA_COMPILE_SCENE;

    public static EnumEntries<QueueType> getEntries() {
        return $ENTRIES;
    }

    public static QueueType[] values() {
        return (QueueType[]) $VALUES.clone();
    }

    static {
        QueueType queueType = new QueueType("QUEUE_ALL_SCENE", 0);
        QUEUE_ALL_SCENE = queueType;
        QueueType queueType2 = new QueueType("QUEUE_MEDIA_COMPILE_SCENE", 1);
        QUEUE_MEDIA_COMPILE_SCENE = queueType2;
        QueueType queueType3 = new QueueType("QUEUE_DEFAULT", 2);
        QUEUE_DEFAULT = queueType3;
        QueueType[] queueTypeArr = {queueType, queueType2, queueType3};
        $VALUES = queueTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queueTypeArr);
    }

    public static QueueType valueOf(String str) {
        return (QueueType) Enum.valueOf(QueueType.class, str);
    }

    public QueueType(String str, int i) {
    }
}
