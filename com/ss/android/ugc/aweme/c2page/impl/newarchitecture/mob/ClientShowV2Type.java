package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ClientShowV2Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClientShowV2Type[] $VALUES;
    public static final ClientShowV2Type BACKGROUND;
    public static final ClientShowV2Type CLICK;
    public static final ClientShowV2Type EXIT;
    public static final ClientShowV2Type REFRESH;
    public static final ClientShowV2Type SHOW;
    public final String type;

    public static EnumEntries<ClientShowV2Type> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ClientShowV2Type[] values() {
        return (ClientShowV2Type[]) $VALUES.clone();
    }

    static {
        ClientShowV2Type clientShowV2Type = new ClientShowV2Type("CLICK", 0, "click");
        CLICK = clientShowV2Type;
        ClientShowV2Type clientShowV2Type2 = new ClientShowV2Type("EXIT", 1, "exit");
        EXIT = clientShowV2Type2;
        ClientShowV2Type clientShowV2Type3 = new ClientShowV2Type("REFRESH", 2, "refresh");
        REFRESH = clientShowV2Type3;
        ClientShowV2Type clientShowV2Type4 = new ClientShowV2Type("SHOW", 3, "show");
        SHOW = clientShowV2Type4;
        ClientShowV2Type clientShowV2Type5 = new ClientShowV2Type("BACKGROUND", 4, "background");
        BACKGROUND = clientShowV2Type5;
        ClientShowV2Type[] clientShowV2TypeArr = {clientShowV2Type, clientShowV2Type2, clientShowV2Type3, clientShowV2Type4, clientShowV2Type5};
        $VALUES = clientShowV2TypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clientShowV2TypeArr);
    }

    public static ClientShowV2Type valueOf(String str) {
        return (ClientShowV2Type) Enum.valueOf(ClientShowV2Type.class, str);
    }

    public ClientShowV2Type(String str, int i, String str2) {
        this.type = str2;
    }
}
