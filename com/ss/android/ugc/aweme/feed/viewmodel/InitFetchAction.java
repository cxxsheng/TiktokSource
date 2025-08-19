package com.ss.android.ugc.aweme.feed.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class InitFetchAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitFetchAction[] $VALUES;
    public static final InitFetchAction LoadMore;
    public static final InitFetchAction None;
    public static final InitFetchAction Refresh;
    public static final InitFetchAction RefreshByCacheReq;

    public static EnumEntries<InitFetchAction> getEntries() {
        return $ENTRIES;
    }

    public static InitFetchAction[] values() {
        return (InitFetchAction[]) $VALUES.clone();
    }

    static {
        InitFetchAction initFetchAction = new InitFetchAction("LoadMore", 0);
        LoadMore = initFetchAction;
        InitFetchAction initFetchAction2 = new InitFetchAction("Refresh", 1);
        Refresh = initFetchAction2;
        InitFetchAction initFetchAction3 = new InitFetchAction("RefreshByCacheReq", 2);
        RefreshByCacheReq = initFetchAction3;
        InitFetchAction initFetchAction4 = new InitFetchAction("None", 3);
        None = initFetchAction4;
        InitFetchAction[] initFetchActionArr = {initFetchAction, initFetchAction2, initFetchAction3, initFetchAction4};
        $VALUES = initFetchActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initFetchActionArr);
    }

    public static InitFetchAction valueOf(String str) {
        return (InitFetchAction) Enum.valueOf(InitFetchAction.class, str);
    }

    public InitFetchAction(String str, int i) {
    }
}
