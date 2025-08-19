package com.bytedance.gamecp.cloudgame_impl.providerv2.base;

import X.C197426126b;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class QueueEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueueEventType[] $VALUES;

    @Deprecated(message = "排队加速功能下线，事件废弃")
    public static final QueueEventType ACCELERATE_RESULT;
    public static final QueueEventType CONTINUE_QUEUE;
    public static final QueueEventType EXPIRE;
    public static final QueueEventType FINISH_QUEUE;
    public static final QueueEventType PROGRESS_DID_UPDATE;
    public static final QueueEventType QUEUE_ERROR;
    public static final QueueEventType QUEUE_TOKEN_VALIDATE_SUCCESS;
    public static final QueueEventType START_QUEUE;

    public static EnumEntries<QueueEventType> getEntries() {
        return $ENTRIES;
    }

    public static QueueEventType[] values() {
        return (QueueEventType[]) $VALUES.clone();
    }

    static {
        QueueEventType queueEventType = new QueueEventType("START_QUEUE", 0);
        START_QUEUE = queueEventType;
        QueueEventType queueEventType2 = new QueueEventType("PROGRESS_DID_UPDATE", 1);
        PROGRESS_DID_UPDATE = queueEventType2;
        QueueEventType queueEventType3 = new QueueEventType("FINISH_QUEUE", 2);
        FINISH_QUEUE = queueEventType3;
        QueueEventType queueEventType4 = new QueueEventType("QUEUE_ERROR", 3);
        QUEUE_ERROR = queueEventType4;
        QueueEventType queueEventType5 = new QueueEventType("EXPIRE", 4);
        EXPIRE = queueEventType5;
        QueueEventType queueEventType6 = new QueueEventType("ACCELERATE_RESULT", 5);
        ACCELERATE_RESULT = queueEventType6;
        QueueEventType queueEventType7 = new QueueEventType("CONTINUE_QUEUE", 6);
        CONTINUE_QUEUE = queueEventType7;
        QueueEventType queueEventType8 = new QueueEventType("QUEUE_TOKEN_VALIDATE_SUCCESS", 7);
        QUEUE_TOKEN_VALIDATE_SUCCESS = queueEventType8;
        QueueEventType[] queueEventTypeArr = {queueEventType, queueEventType2, queueEventType3, queueEventType4, queueEventType5, queueEventType6, queueEventType7, queueEventType8};
        $VALUES = queueEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queueEventTypeArr);
    }

    public final Integer getValueForLynx() {
        switch (C197426126b.LIZ[ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 7;
            default:
                return null;
        }
    }

    public static QueueEventType valueOf(String str) {
        return (QueueEventType) Enum.valueOf(QueueEventType.class, str);
    }

    public QueueEventType(String str, int i) {
    }
}
