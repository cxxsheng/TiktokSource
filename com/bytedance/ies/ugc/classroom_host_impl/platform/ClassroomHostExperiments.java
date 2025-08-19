package com.bytedance.ies.ugc.classroom_host_impl.platform;

import X.C02EL;
import com.bytedance.classroom.hostapi.platform.IHostExperiments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ClassroomHostExperiments implements IHostExperiments {
    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public boolean getBooleanValue(String abKey, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return C02EL.LJFF().LIZIZ(abKey, z3, z2);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public double getDoubleValue(String abKey, boolean z, boolean z2, double d) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return C02EL.LJFF().LIZLLL(abKey, d, z2);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public float getFloatValue(String abKey, boolean z, boolean z2, float f) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return C02EL.LJFF().LJ(abKey, f, z2);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public int getIntValue(String abKey, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return C02EL.LJFF().LJI(abKey, i, z2);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public long getLongValue(String abKey, boolean z, boolean z2, long j) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return C02EL.LJFF().LJII(abKey, j, z2);
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public String[] getStringArrayValue(String abKey, boolean z, boolean z2, String[] defaultValue) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String[] strArrLJIIJJI = C02EL.LJFF().LJIIJJI(abKey, z2);
        if (strArrLJIIJJI != null) {
            return strArrLJIIJJI;
        }
        return defaultValue;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public String getStringValue(String abKey, boolean z, boolean z2, String defaultValue) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strLJIIL = C02EL.LJFF().LJIIL(abKey, defaultValue, z2);
        if (strLJIIL != null) {
            return strLJIIL;
        }
        return defaultValue;
    }

    @Override // com.bytedance.classroom.hostapi.platform.base.IBaseHostExperiments
    public <T> T getValue(String abKey, boolean z, boolean z2, T defaultValue) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t2 = (T) C02EL.LJFF().LJIILIIL(abKey, z2, false, defaultValue.getClass());
        if (t2 != null) {
            return t2;
        }
        return defaultValue;
    }
}
