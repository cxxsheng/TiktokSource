package io.github.alexzhirkevich.compottie;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LottieCancellationBehavior {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LottieCancellationBehavior[] $VALUES;
    public static final LottieCancellationBehavior Immediately;
    public static final LottieCancellationBehavior OnIterationFinish;

    public static EnumEntries<LottieCancellationBehavior> getEntries() {
        return $ENTRIES;
    }

    public static LottieCancellationBehavior[] values() {
        return (LottieCancellationBehavior[]) $VALUES.clone();
    }

    static {
        LottieCancellationBehavior lottieCancellationBehavior = new LottieCancellationBehavior("Immediately", 0);
        Immediately = lottieCancellationBehavior;
        LottieCancellationBehavior lottieCancellationBehavior2 = new LottieCancellationBehavior("OnIterationFinish", 1);
        OnIterationFinish = lottieCancellationBehavior2;
        LottieCancellationBehavior[] lottieCancellationBehaviorArr = {lottieCancellationBehavior, lottieCancellationBehavior2};
        $VALUES = lottieCancellationBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lottieCancellationBehaviorArr);
    }

    public static LottieCancellationBehavior valueOf(String str) {
        return (LottieCancellationBehavior) Enum.valueOf(LottieCancellationBehavior.class, str);
    }

    public LottieCancellationBehavior(String str, int i) {
    }
}
