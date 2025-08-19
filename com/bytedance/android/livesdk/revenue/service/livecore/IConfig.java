package com.bytedance.android.livesdk.revenue.service.livecore;

import X.C643870P7e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes8.dex */
public interface IConfig {
    boolean LJIILIIL();

    void LJIILL(boolean z);

    void LJIJI(boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IVendor {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IVendor[] $VALUES;
        public static final IVendor AGORA;
        public static final IVendor BYTE;
        public static final IVendor ZEGO;

        public static EnumEntries<IVendor> getEntries() {
            return $ENTRIES;
        }

        public static IVendor[] values() {
            return (IVendor[]) $VALUES.clone();
        }

        public final String getName() {
            int i = C643870P7e.LIZ[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "unknown";
                    }
                    return "byte";
                }
                return "zego";
            }
            return "agora";
        }

        static {
            IVendor iVendor = new IVendor("AGORA", 0);
            AGORA = iVendor;
            IVendor iVendor2 = new IVendor("ZEGO", 1);
            ZEGO = iVendor2;
            IVendor iVendor3 = new IVendor("BYTE", 2);
            BYTE = iVendor3;
            IVendor[] iVendorArr = {iVendor, iVendor2, iVendor3};
            $VALUES = iVendorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iVendorArr);
        }

        public static IVendor valueOf(String str) {
            return (IVendor) Enum.valueOf(IVendor.class, str);
        }

        public IVendor(String str, int i) {
        }
    }
}
