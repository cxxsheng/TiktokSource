package com.ss.android.ugc.aweme.feed.mensa.behavior.transform;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class MensaTransformPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MensaTransformPhase[] $VALUES;
    public static final MensaTransformPhase BEFORE_LAYOUT;
    public static final MensaTransformPhase INVOKE_LAYOUT;

    public static EnumEntries<MensaTransformPhase> getEntries() {
        return $ENTRIES;
    }

    public static MensaTransformPhase[] values() {
        return (MensaTransformPhase[]) $VALUES.clone();
    }

    static {
        MensaTransformPhase mensaTransformPhase = new MensaTransformPhase("BEFORE_LAYOUT", 0);
        BEFORE_LAYOUT = mensaTransformPhase;
        MensaTransformPhase mensaTransformPhase2 = new MensaTransformPhase("INVOKE_LAYOUT", 1);
        INVOKE_LAYOUT = mensaTransformPhase2;
        MensaTransformPhase[] mensaTransformPhaseArr = {mensaTransformPhase, mensaTransformPhase2};
        $VALUES = mensaTransformPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mensaTransformPhaseArr);
    }

    public static MensaTransformPhase valueOf(String str) {
        return (MensaTransformPhase) Enum.valueOf(MensaTransformPhase.class, str);
    }

    public MensaTransformPhase(String str, int i) {
    }
}
