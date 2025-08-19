package com.ss.android.vesdk.runtime;

import com.ss.android.ttve.nativePort.TECodecNativeLibsLoader;
import com.ss.android.vesdk.VEConfigCenter;

/* loaded from: classes30.dex */
public class TEConfigCenter {
    public static final /* synthetic */ int LIZ = 0;

    public static native void nativeClear();

    public static native void nativeSetABSetType(int i);

    public static native void nativeSetBoolConfig(String str, boolean z, boolean z2, int i);

    public static native void nativeSetFloatConfig(String str, float f, boolean z, int i);

    public static native void nativeSetIntConfig(String str, int i, boolean z, int i2);

    public static native void nativeSetStringConfig(String str, String str2, boolean z, int i);

    static {
        TECodecNativeLibsLoader.LIZJ();
    }

    public static void LIZ(String str, VEConfigCenter.ValuePkt valuePkt) {
        boolean z;
        if (valuePkt.getABType() == VEConfigCenter.ABType.FOREFFECT) {
            z = true;
        } else {
            z = false;
        }
        int iOrdinal = valuePkt.getDataType().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 && iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        nativeSetStringConfig(str, (String) valuePkt.getValue(), z, valuePkt.getConfigType().ordinal());
                        return;
                    }
                    return;
                }
                nativeSetFloatConfig(str, ((Float) valuePkt.getValue()).floatValue(), z, valuePkt.getConfigType().ordinal());
                return;
            }
            nativeSetIntConfig(str, ((Integer) valuePkt.getValue()).intValue(), z, valuePkt.getConfigType().ordinal());
            return;
        }
        nativeSetBoolConfig(str, ((Boolean) valuePkt.getValue()).booleanValue(), z, valuePkt.getConfigType().ordinal());
    }
}
