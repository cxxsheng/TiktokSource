package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C281360Atf;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class AVMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AVMediaType[] $VALUES;
    public static final C281360Atf Companion;
    public static final AVMediaType MEDIA_AUDIO;
    public static final AVMediaType MEDIA_VIDEO;
    public final int number;
    public final String value;

    public static EnumEntries<AVMediaType> getEntries() {
        return $ENTRIES;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isAudio() {
        if (this == MEDIA_AUDIO) {
            return true;
        }
        return false;
    }

    public static AVMediaType[] values() {
        return (AVMediaType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Atf] */
    static {
        AVMediaType aVMediaType = new AVMediaType("MEDIA_AUDIO", 0, "audio", 1);
        MEDIA_AUDIO = aVMediaType;
        AVMediaType aVMediaType2 = new AVMediaType("MEDIA_VIDEO", 1, UGCMonitor.TYPE_VIDEO, 2);
        MEDIA_VIDEO = aVMediaType2;
        AVMediaType[] aVMediaTypeArr = {aVMediaType, aVMediaType2};
        $VALUES = aVMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aVMediaTypeArr);
        Companion = new Object() { // from class: X.0Atf
        };
    }

    public static AVMediaType valueOf(String str) {
        return (AVMediaType) Enum.valueOf(AVMediaType.class, str);
    }

    public AVMediaType(String str, int i, String str2, int i2) {
        this.value = str2;
        this.number = i2;
    }
}
