package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TranscodeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TranscodeType[] $VALUES;
    public static final TranscodeType NORMAL;
    public static final TranscodeType NOVEL;
    public static final TranscodeType VIDEO;
    public final String value;

    public static EnumEntries<TranscodeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TranscodeType[] values() {
        return (TranscodeType[]) $VALUES.clone();
    }

    static {
        TranscodeType transcodeType = new TranscodeType("VIDEO", 0, UGCMonitor.TYPE_VIDEO);
        VIDEO = transcodeType;
        TranscodeType transcodeType2 = new TranscodeType("NOVEL", 1, "novel");
        NOVEL = transcodeType2;
        TranscodeType transcodeType3 = new TranscodeType("NORMAL", 2, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = transcodeType3;
        TranscodeType[] transcodeTypeArr = {transcodeType, transcodeType2, transcodeType3};
        $VALUES = transcodeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transcodeTypeArr);
    }

    public static TranscodeType valueOf(String str) {
        return (TranscodeType) Enum.valueOf(TranscodeType.class, str);
    }

    public TranscodeType(String str, int i, String str2) {
        this.value = str2;
    }
}
