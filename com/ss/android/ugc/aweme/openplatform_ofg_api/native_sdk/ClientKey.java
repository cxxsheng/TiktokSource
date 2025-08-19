package com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ClientKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClientKey[] $VALUES;
    public static final ClientKey MicroGame = new ClientKey("MicroGame", 0);
    public static final ClientKey MicroApp = new ClientKey("MicroApp", 1);
    public static final ClientKey Novel = new ClientKey("Novel", 2);

    public static final /* synthetic */ ClientKey[] $values() {
        return new ClientKey[]{MicroGame, MicroApp, Novel};
    }

    public static EnumEntries<ClientKey> getEntries() {
        return $ENTRIES;
    }

    public static ClientKey[] values() {
        return (ClientKey[]) $VALUES.clone();
    }

    static {
        ClientKey[] clientKeyArr$values = $values();
        $VALUES = clientKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(clientKeyArr$values);
    }

    public static ClientKey valueOf(String str) {
        return (ClientKey) Enum.valueOf(ClientKey.class, str);
    }

    public ClientKey(String str, int i) {
    }
}
