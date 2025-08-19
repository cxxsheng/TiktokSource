package com.ss.android.ugc.aweme.services.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class MomentCameraRatio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentCameraRatio[] $VALUES;
    public static final Companion Companion;
    public final int code;
    public final String mobDesc;
    public static final MomentCameraRatio One2One = new MomentCameraRatio("One2One", 0, 0, "square");
    public static final MomentCameraRatio Full = new MomentCameraRatio("Full", 1, 1, "full");
    public static final MomentCameraRatio Four2Three = new MomentCameraRatio("Four2Three", 2, 2, "four_2_three");

    public static final /* synthetic */ MomentCameraRatio[] $values() {
        return new MomentCameraRatio[]{One2One, Full, Four2Three};
    }

    public static EnumEntries<MomentCameraRatio> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMobDesc() {
        return this.mobDesc;
    }

    public static MomentCameraRatio[] values() {
        return (MomentCameraRatio[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.services.camera.MomentCameraRatio$Companion] */
    static {
        MomentCameraRatio[] momentCameraRatioArr$values = $values();
        $VALUES = momentCameraRatioArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(momentCameraRatioArr$values);
        Companion = new Object() { // from class: com.ss.android.ugc.aweme.services.camera.MomentCameraRatio.Companion
            public final MomentCameraRatio of(int i) {
                if (i != 1) {
                    if (i != 2) {
                        return MomentCameraRatio.One2One;
                    }
                    return MomentCameraRatio.Four2Three;
                }
                return MomentCameraRatio.Full;
            }
        };
    }

    public static MomentCameraRatio valueOf(String str) {
        return (MomentCameraRatio) Enum.valueOf(MomentCameraRatio.class, str);
    }

    public MomentCameraRatio(String str, int i, int i2, String str2) {
        this.code = i2;
        this.mobDesc = str2;
    }
}
