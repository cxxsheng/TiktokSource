package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BulletVideoPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BulletVideoPlayState[] $VALUES;
    public static final BulletVideoPlayState PAUSE;
    public static final BulletVideoPlayState RESUME;

    public static EnumEntries<BulletVideoPlayState> getEntries() {
        return $ENTRIES;
    }

    public static BulletVideoPlayState[] values() {
        return (BulletVideoPlayState[]) $VALUES.clone();
    }

    static {
        BulletVideoPlayState bulletVideoPlayState = new BulletVideoPlayState("PAUSE", 0);
        PAUSE = bulletVideoPlayState;
        BulletVideoPlayState bulletVideoPlayState2 = new BulletVideoPlayState("RESUME", 1);
        RESUME = bulletVideoPlayState2;
        BulletVideoPlayState[] bulletVideoPlayStateArr = {bulletVideoPlayState, bulletVideoPlayState2};
        $VALUES = bulletVideoPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bulletVideoPlayStateArr);
    }

    public static BulletVideoPlayState valueOf(String str) {
        return (BulletVideoPlayState) Enum.valueOf(BulletVideoPlayState.class, str);
    }

    public BulletVideoPlayState(String str, int i) {
    }
}
