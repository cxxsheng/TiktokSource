package com.ss.android.ugc.aweme.shortvideo.dylite.data;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class DyliteShootConfigs$LowQualityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DyliteShootConfigs$LowQualityType[] $VALUES;
    public static final DyliteShootConfigs$LowQualityType BlackScreen;
    public static final Companion Companion;
    public static final DyliteShootConfigs$LowQualityType NoFace;
    public static final DyliteShootConfigs$LowQualityType ShortDuration;
    public final int maskBit;
    public final String promptDesc;
    public final String promptTitle;
    public final String value;

    public static EnumEntries<DyliteShootConfigs$LowQualityType> getEntries() {
        return $ENTRIES;
    }

    public final int getMaskBit() {
        return this.maskBit;
    }

    public final String getPromptDesc() {
        return this.promptDesc;
    }

    public final String getPromptTitle() {
        return this.promptTitle;
    }

    public final String getValue() {
        return this.value;
    }

    public static DyliteShootConfigs$LowQualityType[] values() {
        return (DyliteShootConfigs$LowQualityType[]) $VALUES.clone();
    }

    static {
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115149);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115148);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DyliteShootConfigs$LowQualityType dyliteShootConfigs$LowQualityType = new DyliteShootConfigs$LowQualityType(0, 1, "ShortDuration", "short_duration", string, string2);
        ShortDuration = dyliteShootConfigs$LowQualityType;
        String string3 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115130);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11512f);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        DyliteShootConfigs$LowQualityType dyliteShootConfigs$LowQualityType2 = new DyliteShootConfigs$LowQualityType(1, 2, "BlackScreen", "black_screen", string3, string4);
        BlackScreen = dyliteShootConfigs$LowQualityType2;
        String string5 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115147);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f115146);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        DyliteShootConfigs$LowQualityType dyliteShootConfigs$LowQualityType3 = new DyliteShootConfigs$LowQualityType(2, 4, "NoFace", "no_face", string5, string6);
        NoFace = dyliteShootConfigs$LowQualityType3;
        DyliteShootConfigs$LowQualityType[] dyliteShootConfigs$LowQualityTypeArr = {dyliteShootConfigs$LowQualityType, dyliteShootConfigs$LowQualityType2, dyliteShootConfigs$LowQualityType3};
        $VALUES = dyliteShootConfigs$LowQualityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dyliteShootConfigs$LowQualityTypeArr);
        Companion = new Companion();
    }

    public static DyliteShootConfigs$LowQualityType valueOf(String str) {
        return (DyliteShootConfigs$LowQualityType) Enum.valueOf(DyliteShootConfigs$LowQualityType.class, str);
    }

    public static final class Companion {
        public static String LIZ(List list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            return CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(196), 30, null);
        }
    }

    public DyliteShootConfigs$LowQualityType(int i, int i2, String str, String str2, String str3, String str4) {
        this.maskBit = i2;
        this.value = str2;
        this.promptTitle = str3;
        this.promptDesc = str4;
    }
}
