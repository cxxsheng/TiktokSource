package com.ss.android.ugc.aweme.live.preinflate;

import X.C934280aJL;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveNitaViewInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveNitaViewInfo[] $VALUES;
    public static final LiveNitaViewInfo LIVE_ACTIVITY_LIVE_PLAY;

    public static EnumEntries<LiveNitaViewInfo> getEntries() {
        return $ENTRIES;
    }

    public final int getCount() {
        return 1;
    }

    public final String getTag() {
        return name();
    }

    public static LiveNitaViewInfo[] values() {
        return (LiveNitaViewInfo[]) $VALUES.clone();
    }

    static {
        LiveNitaViewInfo liveNitaViewInfo = new LiveNitaViewInfo();
        LIVE_ACTIVITY_LIVE_PLAY = liveNitaViewInfo;
        LiveNitaViewInfo[] liveNitaViewInfoArr = {liveNitaViewInfo};
        $VALUES = liveNitaViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveNitaViewInfoArr);
    }

    public final int getResId() {
        if (C934280aJL.LIZ[ordinal()] == 1) {
            return R.layout.__res_0x7f0d21e2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int getTheme() {
        if (C934280aJL.LIZ[ordinal()] == 1) {
            return R.style.__res_0x7f1201ad;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static LiveNitaViewInfo valueOf(String str) {
        return (LiveNitaViewInfo) Enum.valueOf(LiveNitaViewInfo.class, str);
    }
}
