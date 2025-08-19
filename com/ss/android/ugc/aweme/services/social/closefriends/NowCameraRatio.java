package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NowCameraRatio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowCameraRatio[] $VALUES;
    public static final Companion Companion;
    public static final NowCameraRatio Four2Three = new NowCameraRatio("Four2Three", 0, 0, "full");
    public static final NowCameraRatio One2One = new NowCameraRatio("One2One", 1, 1, "square");
    public final int code;
    public final String mobDesc;

    public static final /* synthetic */ NowCameraRatio[] $values() {
        return new NowCameraRatio[]{Four2Three, One2One};
    }

    public static EnumEntries<NowCameraRatio> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMobDesc() {
        return this.mobDesc;
    }

    public static NowCameraRatio[] values() {
        return (NowCameraRatio[]) $VALUES.clone();
    }

    static {
        NowCameraRatio[] nowCameraRatioArr$values = $values();
        $VALUES = nowCameraRatioArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nowCameraRatioArr$values);
        Companion = new Companion();
    }

    public static final class Companion {
        public final NowCameraRatio of(int i) {
            if (i == 1) {
                return NowCameraRatio.One2One;
            }
            return NowCameraRatio.Four2Three;
        }
    }

    public static NowCameraRatio valueOf(String str) {
        return (NowCameraRatio) Enum.valueOf(NowCameraRatio.class, str);
    }

    public NowCameraRatio(String str, int i, int i2, String str2) {
        this.code = i2;
        this.mobDesc = str2;
    }
}
