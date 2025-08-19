package com.ss.android.ugc.aweme.account.business.ui;

import X.C0QRE;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AccountActionState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountActionState[] $VALUES;
    public static final C0QRE Companion;
    public static final AccountActionState FINISH;
    public static final AccountActionState LOADING;
    public static final AccountActionState NORMAL;
    public static final Map<Integer, AccountActionState> map;
    public final int value;

    public static EnumEntries<AccountActionState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AccountActionState[] values() {
        return (AccountActionState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0QRE] */
    static {
        AccountActionState accountActionState = new AccountActionState("NORMAL", 0, 0);
        NORMAL = accountActionState;
        AccountActionState accountActionState2 = new AccountActionState("LOADING", 1, 1);
        LOADING = accountActionState2;
        AccountActionState accountActionState3 = new AccountActionState("FINISH", 2, 2);
        FINISH = accountActionState3;
        AccountActionState[] accountActionStateArr = {accountActionState, accountActionState2, accountActionState3};
        $VALUES = accountActionStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountActionStateArr);
        Companion = new Object() { // from class: X.0QRE
        };
        AccountActionState[] accountActionStateArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(accountActionStateArrValues.length), 16));
        for (AccountActionState accountActionState4 : accountActionStateArrValues) {
            linkedHashMap.put(Integer.valueOf(accountActionState4.value), accountActionState4);
        }
        map = linkedHashMap;
    }

    public static AccountActionState valueOf(String str) {
        return (AccountActionState) Enum.valueOf(AccountActionState.class, str);
    }

    public AccountActionState(String str, int i, int i2) {
        this.value = i2;
    }
}
