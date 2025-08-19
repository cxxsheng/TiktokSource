package com.bytedance.ies.ugc.classroom_host_impl.platform;

import X.C02EL;
import com.bytedance.classroom.hostapi.platform.IHostSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ClassroomHostSettings implements IHostSettings {
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public boolean getBooleanValue(String settingsKey, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return C02EL.LJFF().LIZIZ(settingsKey, z2, z);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public double getDoubleValue(String settingsKey, boolean z, double d) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return C02EL.LJFF().LIZLLL(settingsKey, d, z);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public float getFloatValue(String settingsKey, boolean z, float f) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return C02EL.LJFF().LJ(settingsKey, f, z);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public int getIntValue(String settingsKey, boolean z, int i) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return C02EL.LJFF().LJI(settingsKey, i, z);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public long getLongValue(String settingsKey, boolean z, long j) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        return C02EL.LJFF().LJII(settingsKey, j, z);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public String[] getStringArrayValue(String settingsKey, boolean z, String[] defaultValue) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String[] strArrLJIIJJI = C02EL.LJFF().LJIIJJI(settingsKey, z);
        if (strArrLJIIJJI != null) {
            return strArrLJIIJJI;
        }
        return defaultValue;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public String getStringValue(String settingsKey, boolean z, String defaultValue) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strLJIIL = C02EL.LJFF().LJIIL(settingsKey, defaultValue, z);
        if (strLJIIL != null) {
            return strLJIIL;
        }
        return defaultValue;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings
    public <T> T getValue(String settingsKey, boolean z, T defaultValue) {
        Intrinsics.checkNotNullParameter(settingsKey, "settingsKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t2 = (T) C02EL.LJFF().LJIILIIL(settingsKey, z, false, defaultValue.getClass());
        if (t2 != null) {
            return t2;
        }
        return defaultValue;
    }
}
