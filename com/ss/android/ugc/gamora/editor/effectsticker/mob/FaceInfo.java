package com.ss.android.ugc.gamora.editor.effectsticker.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class FaceInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FaceInfo[] $VALUES;
    public static final FaceInfo NO;
    public static final FaceInfo NON;
    public static final FaceInfo YES;

    public static EnumEntries<FaceInfo> getEntries() {
        return $ENTRIES;
    }

    public static FaceInfo[] values() {
        return (FaceInfo[]) $VALUES.clone();
    }

    static {
        FaceInfo faceInfo = new FaceInfo("NON", 0);
        NON = faceInfo;
        FaceInfo faceInfo2 = new FaceInfo("YES", 1);
        YES = faceInfo2;
        FaceInfo faceInfo3 = new FaceInfo("NO", 2);
        NO = faceInfo3;
        FaceInfo[] faceInfoArr = {faceInfo, faceInfo2, faceInfo3};
        $VALUES = faceInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(faceInfoArr);
    }

    public static FaceInfo valueOf(String str) {
        return (FaceInfo) Enum.valueOf(FaceInfo.class, str);
    }

    public FaceInfo(String str, int i) {
    }
}
