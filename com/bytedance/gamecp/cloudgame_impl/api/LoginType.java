package com.bytedance.gamecp.cloudgame_impl.api;

import X.C12BQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LoginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoginType[] $VALUES;
    public static final C12BQ Companion;
    public static final LoginType QQ;
    public static final LoginType UNKNOWN;
    public static final LoginType WECHAT;
    public final int type;
    public final String typeName;

    public static EnumEntries<LoginType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static LoginType[] values() {
        return (LoginType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = this.type;
        if (i == WECHAT.type) {
            return "wx";
        }
        if (i == QQ.type) {
            return "qq";
        }
        return "unknown";
    }

    static {
        LoginType loginType = new LoginType("UNKNOWN", 0, -1, "unKnow");
        UNKNOWN = loginType;
        LoginType loginType2 = new LoginType("WECHAT", 1, 0, "wx");
        WECHAT = loginType2;
        LoginType loginType3 = new LoginType("QQ", 2, 1, "qq");
        QQ = loginType3;
        LoginType[] loginTypeArr = {loginType, loginType2, loginType3};
        $VALUES = loginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loginTypeArr);
        Companion = new C12BQ();
    }

    public static LoginType valueOf(String str) {
        return (LoginType) Enum.valueOf(LoginType.class, str);
    }

    public LoginType(String str, int i, int i2, String str2) {
        this.type = i2;
        this.typeName = str2;
    }
}
