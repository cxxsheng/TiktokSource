package com.bytedance.bdp.cpapi.impl.handler.ui.im;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class JoinGroupType {
    public static final /* synthetic */ JoinGroupType[] $VALUES;
    public static final JoinGroupType FANS;
    public String type = "fans";

    public static JoinGroupType valueOf(String str) {
        return (JoinGroupType) Enum.valueOf(JoinGroupType.class, str);
    }

    public static JoinGroupType[] values() {
        return (JoinGroupType[]) $VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }

    static {
        JoinGroupType joinGroupType = new JoinGroupType();
        FANS = joinGroupType;
        $VALUES = new JoinGroupType[]{joinGroupType};
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
