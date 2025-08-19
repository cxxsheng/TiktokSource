package com.ss.android.ugc.aweme.openplatform.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class AuthJsbType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AuthJsbType[] $VALUES;
    public static final AuthJsbType AUTH_NORMAL;
    public static final AuthJsbType AUTH_TEMPLATE;

    public static EnumEntries<AuthJsbType> getEntries() {
        return $ENTRIES;
    }

    public static AuthJsbType[] values() {
        return (AuthJsbType[]) $VALUES.clone();
    }

    static {
        AuthJsbType authJsbType = new AuthJsbType("AUTH_NORMAL", 0);
        AUTH_NORMAL = authJsbType;
        AuthJsbType authJsbType2 = new AuthJsbType("AUTH_TEMPLATE", 1);
        AUTH_TEMPLATE = authJsbType2;
        AuthJsbType[] authJsbTypeArr = {authJsbType, authJsbType2};
        $VALUES = authJsbTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(authJsbTypeArr);
    }

    public static AuthJsbType valueOf(String str) {
        return (AuthJsbType) Enum.valueOf(AuthJsbType.class, str);
    }

    public AuthJsbType(String str, int i) {
    }
}
