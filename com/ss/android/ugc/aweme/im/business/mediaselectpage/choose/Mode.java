package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class Mode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Mode[] $VALUES;
    public static final Mode ALL;
    public static final Mode IMAGE_ONLY;
    public static final Mode VIDEO_ONLY;
    public final String text;

    public static EnumEntries<Mode> getEntries() {
        return $ENTRIES;
    }

    public final String getText() {
        return this.text;
    }

    public static Mode[] values() {
        return (Mode[]) $VALUES.clone();
    }

    static {
        Mode mode = new Mode("VIDEO_ONLY", 0, "视频");
        VIDEO_ONLY = mode;
        Mode mode2 = new Mode("IMAGE_ONLY", 1, "图片");
        IMAGE_ONLY = mode2;
        Mode mode3 = new Mode("ALL", 2, "全部");
        ALL = mode3;
        Mode[] modeArr = {mode, mode2, mode3};
        $VALUES = modeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
    }

    public static Mode valueOf(String str) {
        return (Mode) Enum.valueOf(Mode.class, str);
    }

    public Mode(String str, int i, String str2) {
        this.text = str2;
    }
}
