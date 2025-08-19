package com.ss.android.ugc.aweme.plugin.xground.player.api.auth;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AuthSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AuthSource[] $VALUES;
    public static final AuthSource DEFAULT;
    public static final AuthSource INTERACTIVE_COMMAND;
    public final int value;

    public static EnumEntries<AuthSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AuthSource[] values() {
        return (AuthSource[]) $VALUES.clone();
    }

    static {
        AuthSource authSource = new AuthSource("DEFAULT", 0, 0);
        DEFAULT = authSource;
        AuthSource authSource2 = new AuthSource("INTERACTIVE_COMMAND", 1, 1);
        INTERACTIVE_COMMAND = authSource2;
        AuthSource[] authSourceArr = {authSource, authSource2};
        $VALUES = authSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(authSourceArr);
    }

    public static AuthSource valueOf(String str) {
        return (AuthSource) Enum.valueOf(AuthSource.class, str);
    }

    public AuthSource(String str, int i, int i2) {
        this.value = i2;
    }
}
