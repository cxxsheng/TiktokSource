package com.bytedance.unitm.core;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.bytedance.unitm.adapter.AOSPThermalStatusAdapter;
import com.bytedance.unitm.adapter.CommonThermalStatusAdapter;
import com.bytedance.unitm.adapter.OemThermalStatusAdapter;
import com.bytedance.unitm.util.RomUtil;

/* loaded from: classes36.dex */
public class ThermalStatusGeneratorFactory {
    public static Looper SLooper;

    public static void setLooper(Looper looper) {
        SLooper = looper;
    }

    public static BaseThermalStatusGenerator create(int i, Context context) {
        if (i == 0) {
            return new CommonThermalStatusAdapter(context, SLooper);
        }
        if (i == 1) {
            if (Build.VERSION.SDK_INT < 29) {
                return null;
            }
            return new AOSPThermalStatusAdapter(context, SLooper);
        }
        if (i != 2) {
            return null;
        }
        int romType = RomUtil.getRomType();
        if (romType != 2 && romType != 3) {
            return null;
        }
        return new OemThermalStatusAdapter(context, SLooper);
    }
}
