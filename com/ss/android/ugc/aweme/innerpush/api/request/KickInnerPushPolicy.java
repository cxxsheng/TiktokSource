package com.ss.android.ugc.aweme.innerpush.api.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class KickInnerPushPolicy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KickInnerPushPolicy[] $VALUES;
    public static final KickInnerPushPolicy None = new KickInnerPushPolicy("None", 0);
    public static final KickInnerPushPolicy ReplaceOwn = new KickInnerPushPolicy("ReplaceOwn", 1);
    public static final KickInnerPushPolicy KickLowPriorityPush = new KickInnerPushPolicy("KickLowPriorityPush", 2);

    public static final /* synthetic */ KickInnerPushPolicy[] $values() {
        return new KickInnerPushPolicy[]{None, ReplaceOwn, KickLowPriorityPush};
    }

    public static EnumEntries<KickInnerPushPolicy> getEntries() {
        return $ENTRIES;
    }

    public static KickInnerPushPolicy[] values() {
        return (KickInnerPushPolicy[]) $VALUES.clone();
    }

    static {
        KickInnerPushPolicy[] kickInnerPushPolicyArr$values = $values();
        $VALUES = kickInnerPushPolicyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(kickInnerPushPolicyArr$values);
    }

    public static KickInnerPushPolicy valueOf(String str) {
        return (KickInnerPushPolicy) Enum.valueOf(KickInnerPushPolicy.class, str);
    }

    public KickInnerPushPolicy(String str, int i) {
    }
}
