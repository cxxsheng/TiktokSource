package com.ss.android.ugc.aweme.homepage.experiment;

import X.C1299740jon;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("hp_tab_bar_skin_padding_device_type")
/* loaded from: classes22.dex */
public final class HpTabBarSkinPaddingDeviceTypeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(348));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PaddingDeviceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PaddingDeviceType[] $VALUES;
        public static final PaddingDeviceType FOLD;
        public static final PaddingDeviceType PAD;
        public static final PaddingDeviceType PAD_AND_FOLD;
        public final int type;

        public static EnumEntries<PaddingDeviceType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PaddingDeviceType[] values() {
            return (PaddingDeviceType[]) $VALUES.clone();
        }

        static {
            PaddingDeviceType paddingDeviceType = new PaddingDeviceType("PAD", 0, 1);
            PAD = paddingDeviceType;
            PaddingDeviceType paddingDeviceType2 = new PaddingDeviceType("FOLD", 1, 2);
            FOLD = paddingDeviceType2;
            PaddingDeviceType paddingDeviceType3 = new PaddingDeviceType("PAD_AND_FOLD", 2, 3);
            PAD_AND_FOLD = paddingDeviceType3;
            PaddingDeviceType[] paddingDeviceTypeArr = {paddingDeviceType, paddingDeviceType2, paddingDeviceType3};
            $VALUES = paddingDeviceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(paddingDeviceTypeArr);
        }

        public static PaddingDeviceType valueOf(String str) {
            return (PaddingDeviceType) Enum.valueOf(PaddingDeviceType.class, str);
        }

        public PaddingDeviceType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public static boolean LIZ() {
        int i = C1299740jon.LIZ[((PaddingDeviceType) LIZ.getValue()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
        }
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }
}
