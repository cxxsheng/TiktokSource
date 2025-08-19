package com.ss.android.ugc.aweme.publish;

import X.C426810Ghg;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.ss.android.vesdk.VEUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MaterialUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MaterialType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MaterialType[] $VALUES;
        public static final MaterialType IMAGE;
        public static final MaterialType UNKNOWN;
        public static final MaterialType VIDEO;

        public static EnumEntries<MaterialType> getEntries() {
            return $ENTRIES;
        }

        public static MaterialType[] values() {
            return (MaterialType[]) $VALUES.clone();
        }

        static {
            MaterialType materialType = new MaterialType("VIDEO", 0);
            VIDEO = materialType;
            MaterialType materialType2 = new MaterialType("IMAGE", 1);
            IMAGE = materialType2;
            MaterialType materialType3 = new MaterialType("UNKNOWN", 2);
            UNKNOWN = materialType3;
            MaterialType[] materialTypeArr = {materialType, materialType2, materialType3};
            $VALUES = materialTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(materialTypeArr);
        }

        public static MaterialType valueOf(String str) {
            return (MaterialType) Enum.valueOf(MaterialType.class, str);
        }

        public MaterialType(String str, int i) {
        }
    }

    public static boolean LIZ(String filepath, MaterialType materialType) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        int i = C426810Ghg.LIZ[materialType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!LIZ(filepath, MaterialType.IMAGE) && !LIZ(filepath, MaterialType.VIDEO)) {
                        return false;
                    }
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(filepath, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                return false;
            }
            return true;
        }
        if (VEUtils.getVideoFileInfo(filepath) == null) {
            return false;
        }
        return true;
    }
}
