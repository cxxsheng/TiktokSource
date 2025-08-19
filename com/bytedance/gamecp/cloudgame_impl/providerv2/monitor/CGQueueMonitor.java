package com.bytedance.gamecp.cloudgame_impl.providerv2.monitor;

import X.C127H;
import X.C197407125i;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CGQueueMonitor extends C127H {
    public long b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class QueueAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ QueueAction[] $VALUES;
        public static final QueueAction BACKEND_QUEUE;
        public static final QueueAction CANCEL_QUEUE;
        public static final QueueAction MISS_QUEUE_PUSH;
        public static final QueueAction START_QUEUE;
        public static final QueueAction SUCCESS_QUEUE;

        public static EnumEntries<QueueAction> getEntries() {
            return $ENTRIES;
        }

        public static QueueAction[] values() {
            return (QueueAction[]) $VALUES.clone();
        }

        static {
            QueueAction queueAction = new QueueAction("START_QUEUE", 0);
            START_QUEUE = queueAction;
            QueueAction queueAction2 = new QueueAction("BACKEND_QUEUE", 1);
            BACKEND_QUEUE = queueAction2;
            QueueAction queueAction3 = new QueueAction("SUCCESS_QUEUE", 2);
            SUCCESS_QUEUE = queueAction3;
            QueueAction queueAction4 = new QueueAction("CANCEL_QUEUE", 3);
            CANCEL_QUEUE = queueAction4;
            QueueAction queueAction5 = new QueueAction("MISS_QUEUE_PUSH", 4);
            MISS_QUEUE_PUSH = queueAction5;
            QueueAction[] queueActionArr = {queueAction, queueAction2, queueAction3, queueAction4, queueAction5};
            $VALUES = queueActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(queueActionArr);
        }

        public static QueueAction valueOf(String str) {
            return (QueueAction) Enum.valueOf(QueueAction.class, str);
        }

        public QueueAction(String str, int i) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CGQueueMonitor(C197407125i cgCoreMonitor) {
        super(cgCoreMonitor);
        Intrinsics.checkNotNullParameter(cgCoreMonitor, "cgCoreMonitor");
    }
}
