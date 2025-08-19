package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class QueueState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueueState[] $VALUES;
    public static final QueueState CountLimit;
    public static final QueueState Failed;
    public static final QueueState Query;
    public static final QueueState SameStyleRunning;
    public static final QueueState Success;
    public static final QueueState Waiting;
    public String code;
    public String description;
    public final String label;

    public QueueState() {
        throw null;
    }

    public static EnumEntries<QueueState> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }

    public static QueueState[] values() {
        return (QueueState[]) $VALUES.clone();
    }

    static {
        QueueState queueState = new QueueState("Waiting", 0, "waiting", null, null, 6, null);
        Waiting = queueState;
        QueueState queueState2 = new QueueState("Failed", 1, "failed", null, null, 6, null);
        Failed = queueState2;
        QueueState queueState3 = new QueueState("Success", 2, "success", null, null, 6, null);
        Success = queueState3;
        QueueState queueState4 = new QueueState("Query", 3, "query", null, null, 6, null);
        Query = queueState4;
        QueueState queueState5 = new QueueState("CountLimit", 4, "limit", null, null, 6, null);
        CountLimit = queueState5;
        QueueState queueState6 = new QueueState("SameStyleRunning", 5, "sameStyle", null, null, 6, null);
        SameStyleRunning = queueState6;
        QueueState[] queueStateArr = {queueState, queueState2, queueState3, queueState4, queueState5, queueState6};
        $VALUES = queueStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queueStateArr);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public static QueueState valueOf(String str) {
        return (QueueState) Enum.valueOf(QueueState.class, str);
    }

    public QueueState(String str, int i, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str3 = (i2 & 2) != 0 ? null : str3;
        str4 = (i2 & 4) != 0 ? null : str4;
        this.label = str2;
        this.code = str3;
        this.description = str4;
    }
}
