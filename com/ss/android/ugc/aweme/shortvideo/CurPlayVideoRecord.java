package com.ss.android.ugc.aweme.shortvideo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class CurPlayVideoRecord {
    public static final /* synthetic */ CurPlayVideoRecord[] $VALUES;
    public static final CurPlayVideoRecord INSTANCE;
    public String videoId;

    public String getVideoId() {
        String str = this.videoId;
        if (str == null) {
            return "";
        }
        return str;
    }

    static {
        CurPlayVideoRecord curPlayVideoRecord = new CurPlayVideoRecord();
        INSTANCE = curPlayVideoRecord;
        $VALUES = new CurPlayVideoRecord[]{curPlayVideoRecord};
    }

    public static CurPlayVideoRecord[] values() {
        return (CurPlayVideoRecord[]) $VALUES.clone();
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public static CurPlayVideoRecord valueOf(String str) {
        return (CurPlayVideoRecord) Enum.valueOf(CurPlayVideoRecord.class, str);
    }
}
