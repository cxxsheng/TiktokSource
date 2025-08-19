package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class HashtagNetworkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HashtagNetworkState[] $VALUES;
    public static final HashtagNetworkState Default;
    public static final HashtagNetworkState Empty;
    public static final HashtagNetworkState Error;
    public static final HashtagNetworkState HasMore;
    public static final HashtagNetworkState InitEmpty;
    public static final HashtagNetworkState Loading;
    public static final HashtagNetworkState NoMore;

    public static EnumEntries<HashtagNetworkState> getEntries() {
        return $ENTRIES;
    }

    public static HashtagNetworkState[] values() {
        return (HashtagNetworkState[]) $VALUES.clone();
    }

    static {
        HashtagNetworkState hashtagNetworkState = new HashtagNetworkState("Loading", 0);
        Loading = hashtagNetworkState;
        HashtagNetworkState hashtagNetworkState2 = new HashtagNetworkState("Error", 1);
        Error = hashtagNetworkState2;
        HashtagNetworkState hashtagNetworkState3 = new HashtagNetworkState("NoMore", 2);
        NoMore = hashtagNetworkState3;
        HashtagNetworkState hashtagNetworkState4 = new HashtagNetworkState("HasMore", 3);
        HasMore = hashtagNetworkState4;
        HashtagNetworkState hashtagNetworkState5 = new HashtagNetworkState("Empty", 4);
        Empty = hashtagNetworkState5;
        HashtagNetworkState hashtagNetworkState6 = new HashtagNetworkState("InitEmpty", 5);
        InitEmpty = hashtagNetworkState6;
        HashtagNetworkState hashtagNetworkState7 = new HashtagNetworkState("Default", 6);
        Default = hashtagNetworkState7;
        HashtagNetworkState[] hashtagNetworkStateArr = {hashtagNetworkState, hashtagNetworkState2, hashtagNetworkState3, hashtagNetworkState4, hashtagNetworkState5, hashtagNetworkState6, hashtagNetworkState7};
        $VALUES = hashtagNetworkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hashtagNetworkStateArr);
    }

    public static HashtagNetworkState valueOf(String str) {
        return (HashtagNetworkState) Enum.valueOf(HashtagNetworkState.class, str);
    }

    public HashtagNetworkState(String str, int i) {
    }
}
