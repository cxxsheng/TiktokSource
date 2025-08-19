package com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootmode;

import X.C687530QrE;
import X.C690750QwQ;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordFlowControlShootMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordFlowControlShootMode[] $VALUES;
    public static final C690750QwQ Companion;
    public static final RecordFlowControlShootMode LIVE_PHOTO;
    public static final RecordFlowControlShootMode PHOTO;
    public static final RecordFlowControlShootMode QUICK_VIDEO;
    public static final RecordFlowControlShootMode SPLIT_VIDEO;

    public static EnumEntries<RecordFlowControlShootMode> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final RecordFlowControlShootMode matchMode(C687530QrE c687530QrE) {
        Companion.getClass();
        return C690750QwQ.LIZ(c687530QrE);
    }

    @JvmStatic
    public static final RecordFlowControlShootMode matchMode(CountdownShootMode countdownShootMode) {
        Companion.getClass();
        return C690750QwQ.LIZIZ(countdownShootMode);
    }

    public static RecordFlowControlShootMode[] values() {
        return (RecordFlowControlShootMode[]) $VALUES.clone();
    }

    static {
        RecordFlowControlShootMode recordFlowControlShootMode = new RecordFlowControlShootMode("PHOTO", 0);
        PHOTO = recordFlowControlShootMode;
        RecordFlowControlShootMode recordFlowControlShootMode2 = new RecordFlowControlShootMode("QUICK_VIDEO", 1);
        QUICK_VIDEO = recordFlowControlShootMode2;
        RecordFlowControlShootMode recordFlowControlShootMode3 = new RecordFlowControlShootMode("SPLIT_VIDEO", 2);
        SPLIT_VIDEO = recordFlowControlShootMode3;
        RecordFlowControlShootMode recordFlowControlShootMode4 = new RecordFlowControlShootMode("LIVE_PHOTO", 3);
        LIVE_PHOTO = recordFlowControlShootMode4;
        RecordFlowControlShootMode[] recordFlowControlShootModeArr = {recordFlowControlShootMode, recordFlowControlShootMode2, recordFlowControlShootMode3, recordFlowControlShootMode4};
        $VALUES = recordFlowControlShootModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordFlowControlShootModeArr);
        Companion = new C690750QwQ();
    }

    public static RecordFlowControlShootMode valueOf(String str) {
        return (RecordFlowControlShootMode) Enum.valueOf(RecordFlowControlShootMode.class, str);
    }

    public RecordFlowControlShootMode(String str, int i) {
    }
}
