package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes49.dex */
public class GCTypeBoost {
    public static long getFromOrToValue(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        long j = i >= 0 ? 0 | i : 0L;
        if (i2 >= 0) {
            j |= i2 << 4;
        }
        if (i3 >= 0) {
            j |= i3 << 8;
        }
        if (i4 >= 0) {
            j |= i4 << 12;
        }
        if (i5 >= 0) {
            j |= i5 << 20;
        }
        if (i6 >= 0) {
            j |= i6 << 24;
        }
        if (i7 >= 0) {
            j |= i7 << 28;
        }
        if (i8 >= 0) {
            j |= i8 << 32;
        }
        return i9 >= 0 ? j | (i9 << 36) : j;
    }

    public static native boolean nBoost();

    public static native int nIgnore(int i, int i2);

    public static native int nObserve(int i, int i2);

    public static native int nRestore(int i, int i2);

    public static native int nStrategy(int i, int i2, int i3, int i4, long j, long j2, int i5);

    public static native boolean nUnboost();

    public static class StrategyBuilder {
        public boolean forceAll;
        public boolean forceOnce;
        public int gcCause;
        public int gcType;
        public boolean ignore;
        public boolean modifyPriority;
        public int targetValue1;
        public int targetValue2;
        public int type;
        public int allocMemoryRateFrom = -1;
        public int allocMemoryRateTo = -1;
        public int freeMemoryRateFrom = -1;
        public int freeMemoryRateTo = -1;
        public int useMemoryRateFrom = -1;
        public int useMemoryRateTo = -1;
        public int totalMemoryRateFrom = -1;
        public int totalMemoryRateTo = -1;
        public int totalMemoryOver = -1;
        public int processCpuRateFrom = -1;
        public int processCpuRateTo = -1;
        public int lastGCCpuRateFrom = -1;
        public int lastGCCpuRateTo = -1;
        public int timeIntervalFrom = -1;
        public int timeIntervalTo = -1;
        public int timeCostFrom = -1;
        public int timeCostTo = -1;
        public int countFrom = -1;
        public int countTo = -1;

        public StrategyBuilder ignore() {
            this.ignore = true;
            return this;
        }

        public int getType() {
            return this.type;
        }

        public StrategyBuilder forceAll() {
            this.forceAll = true;
            this.forceOnce = false;
            return this;
        }

        public StrategyBuilder forceOnce() {
            this.forceOnce = true;
            this.forceAll = false;
            return this;
        }

        public int build() {
            int i;
            int typeByFromCondition = GCTypeBoost.getTypeByFromCondition(this.gcType, this.gcCause, this.allocMemoryRateFrom, this.freeMemoryRateFrom, this.useMemoryRateFrom, this.totalMemoryRateFrom, this.totalMemoryOver, this.processCpuRateFrom, this.lastGCCpuRateFrom, this.timeIntervalFrom, this.timeCostFrom, this.countFrom) | GCTypeBoost.getTypeByToCondition(this.targetValue1, this.targetValue2, this.allocMemoryRateTo, this.freeMemoryRateTo, this.useMemoryRateTo, this.totalMemoryRateTo, this.totalMemoryOver, this.processCpuRateTo, this.lastGCCpuRateTo, this.timeIntervalTo, this.timeCostTo, this.countTo);
            if (this.modifyPriority) {
                int i2 = this.targetValue1;
                boolean z = false;
                if (i2 < 20) {
                    if (i2 < -19) {
                        return -1;
                    }
                } else {
                    if (i2 != 100) {
                        z = true;
                    }
                    if (true & z) {
                        return -1;
                    }
                }
                typeByFromCondition |= StrategyType.kStrategyTypeModifyPriority.value;
            } else {
                int i3 = this.targetValue1;
                if (i3 >= 4 || i3 < 0 || (i = this.targetValue2) >= 17 || i < 0) {
                    return -1;
                }
            }
            if (this.forceOnce) {
                typeByFromCondition |= StrategyType.kStrategyTypeForceOnce.value;
            }
            if (this.forceAll) {
                typeByFromCondition |= StrategyType.kStrategyTypeForceAll.value;
            }
            if (this.ignore) {
                typeByFromCondition |= StrategyType.kStrategyTypeIgnore.value;
            }
            long fromOrToValue = GCTypeBoost.getFromOrToValue(this.allocMemoryRateFrom, this.freeMemoryRateFrom, this.useMemoryRateFrom, this.totalMemoryRateFrom, this.processCpuRateFrom, this.lastGCCpuRateFrom, this.timeIntervalFrom, this.timeCostFrom, this.countFrom);
            long fromOrToValue2 = GCTypeBoost.getFromOrToValue(this.allocMemoryRateTo, this.freeMemoryRateTo, this.useMemoryRateTo, this.totalMemoryRateTo, this.processCpuRateTo, this.lastGCCpuRateTo, this.timeIntervalTo, this.timeCostTo, this.countTo);
            this.type = typeByFromCondition;
            return GCTypeBoost.strategy(this.gcType, this.gcCause, this.targetValue1, this.targetValue2, fromOrToValue, fromOrToValue2, typeByFromCondition);
        }

        public StrategyBuilder totalMemoryOver(boolean z) {
            this.totalMemoryOver = z ? 1 : 0;
            return this;
        }

        private int checkRate(int i) {
            return Math.max(-1, Math.min(15, i));
        }

        public StrategyBuilder targetPriority(int i) {
            if (i <= 20 && i >= -19) {
                this.modifyPriority = true;
                this.targetValue1 = i;
            }
            return this;
        }

        public StrategyBuilder targetGC(int i, int i2) {
            this.modifyPriority = false;
            this.targetValue1 = i;
            this.targetValue2 = i2;
            return this;
        }

        public StrategyBuilder whenGc(int i, int i2) {
            this.gcType = i;
            this.gcCause = i2;
            return this;
        }

        public StrategyBuilder allocMemory(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.allocMemoryRateFrom = iCheckRate;
            this.allocMemoryRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder freeMemory(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.freeMemoryRateFrom = iCheckRate;
            this.freeMemoryRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder lastGCCpuRate(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.lastGCCpuRateFrom = iCheckRate;
            this.lastGCCpuRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder processCpuRate(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.processCpuRateFrom = iCheckRate;
            this.processCpuRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder totalMemory(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.totalMemoryRateFrom = iCheckRate;
            this.totalMemoryRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder useMemory(int i, int i2) {
            int iCheckRate = checkRate(i);
            int iCheckRate2 = checkRate(i2);
            if (iCheckRate2 < iCheckRate) {
                return this;
            }
            this.useMemoryRateFrom = iCheckRate;
            this.useMemoryRateTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder count(int i, int i2) {
            int iLog;
            if (i == -1 && i2 == -1) {
                this.countFrom = -1;
                this.countTo = -1;
                return this;
            }
            int iLog2 = 0;
            if (i <= 0) {
                iLog = 0;
            } else {
                iLog = ((int) (Math.log(i) / Math.log(2.0d))) + 1;
            }
            if (i2 > 0) {
                iLog2 = ((int) (Math.log(i2) / Math.log(2.0d))) + 1;
            }
            if (iLog2 < iLog) {
                return this;
            }
            int iCheckRate = checkRate(iLog);
            int iCheckRate2 = checkRate(iLog2);
            this.countFrom = iCheckRate;
            this.countTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder timeCost(int i, int i2) {
            int i3;
            if (i == -1 && i2 == -1) {
                this.timeCostFrom = -1;
                this.timeCostTo = -1;
                return this;
            }
            int i4 = 0;
            if (i <= 0) {
                i3 = 0;
            } else {
                i3 = i / 1000;
            }
            if (i2 > 0) {
                i4 = i2 / 1000;
            }
            if (i4 < i3) {
                return this;
            }
            int iCheckRate = checkRate(i3);
            int iCheckRate2 = checkRate(i4);
            this.timeCostFrom = iCheckRate;
            this.timeCostTo = iCheckRate2;
            return this;
        }

        public StrategyBuilder timeInterval(int i, int i2) {
            int iLog;
            if (i == -1 && i2 == -1) {
                this.timeIntervalFrom = -1;
                this.timeIntervalTo = -1;
                return this;
            }
            int iLog2 = 0;
            if (i <= 0) {
                iLog = 0;
            } else {
                iLog = ((int) (Math.log(i / 500.0d) / Math.log(2.0d))) + 1;
            }
            if (i2 > 0) {
                iLog2 = ((int) (Math.log(i2 / 500.0d) / Math.log(2.0d))) + 1;
            }
            if (iLog2 < iLog) {
                return this;
            }
            int iCheckRate = checkRate(iLog);
            int iCheckRate2 = checkRate(iLog2);
            this.timeIntervalFrom = iCheckRate;
            this.timeIntervalTo = iCheckRate2;
            return this;
        }
    }

    public enum StrategyType {
        kStrategyTypeNone(0),
        kStrategyTypeGcType(1),
        kStrategyTypeGcCause(2),
        kStrategyTypeAllocMemory(4),
        kStrategyTypeFreeMemory(8),
        kStrategyTypeUseMemory(16),
        kStrategyTypeTotalMemory(32),
        kStrategyTypeTotalMemoryOver(64),
        kStrategyTypeProcessCpuRate(128),
        kStrategyTypeLastGCCpuRate(256),
        kStrategyTypeTimeInterval(512),
        kStrategyTypeTimeCost(1024),
        kStrategyTypeCount(2048),
        kStrategyTypeForceOnce(1048576),
        kStrategyTypeForceAll(2097152),
        kStrategyTypeIgnore(4194304),
        kStrategyTypeModifyPriority(8388608);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static int getValue(ArrayList<StrategyType> arrayList) {
            Iterator<StrategyType> it = arrayList.iterator();
            int value = 0;
            while (it.hasNext()) {
                value |= it.next().getValue();
            }
            return value;
        }

        StrategyType(int i) {
            this.value = i;
        }
    }

    public static boolean boost() {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nBoost();
        }
        return false;
    }

    public static boolean unboost() {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nUnboost();
        }
        return false;
    }

    public static int ignore(int i, int i2) {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nIgnore(i, i2);
        }
        return -1;
    }

    public static int observe(int i, int i2) {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nObserve(i, i2);
        }
        return -1;
    }

    public static int restore(int i, int i2) {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nRestore(i, i2);
        }
        return -1;
    }

    public static int strategy(int i, int i2, int i3, int i4, long j, long j2, int i5) {
        if (JatoXL.isInited() && JatoNativeLoader.isLoaded()) {
            return nStrategy(i, i2, i3, i4, j, j2, i5);
        }
        return -1;
    }

    public static int getTypeByFromCondition(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        return getTypeByCondition(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, true);
    }

    public static int getTypeByToCondition(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        return getTypeByCondition(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, false);
    }

    public static int getTypeByCondition(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z) {
        int i13 = 0;
        if (z) {
            if (i != 0) {
                i13 = 0 | StrategyType.kStrategyTypeGcType.value;
            }
            if (i2 != 0) {
                i13 |= StrategyType.kStrategyTypeGcCause.value;
            }
        }
        if (i3 >= 0) {
            i13 |= StrategyType.kStrategyTypeAllocMemory.value;
        }
        if (i4 >= 0) {
            i13 |= StrategyType.kStrategyTypeFreeMemory.value;
        }
        if (i5 >= 0) {
            i13 |= StrategyType.kStrategyTypeUseMemory.value;
        }
        if (i6 >= 0) {
            i13 |= StrategyType.kStrategyTypeTotalMemory.value;
        }
        if (i7 >= 0) {
            i13 |= StrategyType.kStrategyTypeTotalMemoryOver.value;
        }
        if (i8 >= 0) {
            i13 |= StrategyType.kStrategyTypeProcessCpuRate.value;
        }
        if (i9 >= 0) {
            i13 |= StrategyType.kStrategyTypeLastGCCpuRate.value;
        }
        if (i10 >= 0) {
            i13 |= StrategyType.kStrategyTypeTimeInterval.value;
        }
        if (i11 >= 0) {
            i13 |= StrategyType.kStrategyTypeTimeCost.value;
        }
        if (i12 >= 0) {
            return i13 | StrategyType.kStrategyTypeCount.value;
        }
        return i13;
    }
}
