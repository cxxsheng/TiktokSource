package com.ss.android.ugc.aweme.legoImp.task.memory.watcher.action;

import X.C0UOM;
import X.InterfaceC20272114Ds;
import android.content.Context;
import com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LargeObjectThresholdAction implements InterfaceC20272114Ds {
    public static volatile boolean LIZIZ;
    public static final LargeObjectThresholdAction LIZ = new LargeObjectThresholdAction();
    public static volatile LargeObjLevel LIZJ = LargeObjLevel.UNKNOWN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LargeObjLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LargeObjLevel[] $VALUES;
        public static final LargeObjLevel HIGH;
        public static final LargeObjLevel LOW;
        public static final LargeObjLevel NORMAL;
        public static final LargeObjLevel UNKNOWN;

        public static EnumEntries<LargeObjLevel> getEntries() {
            return $ENTRIES;
        }

        public static LargeObjLevel[] values() {
            return (LargeObjLevel[]) $VALUES.clone();
        }

        static {
            LargeObjLevel largeObjLevel = new LargeObjLevel("UNKNOWN", 0);
            UNKNOWN = largeObjLevel;
            LargeObjLevel largeObjLevel2 = new LargeObjLevel("LOW", 1);
            LOW = largeObjLevel2;
            LargeObjLevel largeObjLevel3 = new LargeObjLevel("NORMAL", 2);
            NORMAL = largeObjLevel3;
            LargeObjLevel largeObjLevel4 = new LargeObjLevel("HIGH", 3);
            HIGH = largeObjLevel4;
            LargeObjLevel[] largeObjLevelArr = {largeObjLevel, largeObjLevel2, largeObjLevel3, largeObjLevel4};
            $VALUES = largeObjLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(largeObjLevelArr);
        }

        public static LargeObjLevel valueOf(String str) {
            return (LargeObjLevel) Enum.valueOf(LargeObjLevel.class, str);
        }

        public LargeObjLevel(String str, int i) {
        }
    }

    public static void LIZ() {
        LargeObjThresholdOptConfig largeObjThresholdOptConfig = (LargeObjThresholdOptConfig) LargeObjThresholdOptExperiment.LIZ.getValue();
        if (largeObjThresholdOptConfig != null) {
            float largeObjectAllocatedBytes = HeapLargeObjectExclusion.getLargeObjectAllocatedBytes() / Runtime.getRuntime().maxMemory();
            if (largeObjectAllocatedBytes < 0.3f) {
                LargeObjLevel largeObjLevel = LIZJ;
                LargeObjLevel largeObjLevel2 = LargeObjLevel.LOW;
                if (largeObjLevel == largeObjLevel2) {
                    return;
                }
                LIZIZ(largeObjLevel2, largeObjThresholdOptConfig);
                return;
            }
            if (largeObjectAllocatedBytes >= 0.3f && largeObjectAllocatedBytes < 0.5f) {
                if (LIZJ != LargeObjLevel.NORMAL) {
                    LargeObjLevel largeObjLevel3 = LIZJ;
                    LargeObjLevel largeObjLevel4 = LargeObjLevel.LOW;
                    if (largeObjLevel3 != largeObjLevel4) {
                        LIZIZ(largeObjLevel4, largeObjThresholdOptConfig);
                        return;
                    }
                    return;
                }
                return;
            }
            if (largeObjectAllocatedBytes >= 0.5f && largeObjectAllocatedBytes < 0.7f) {
                LargeObjLevel largeObjLevel5 = LIZJ;
                LargeObjLevel largeObjLevel6 = LargeObjLevel.NORMAL;
                if (largeObjLevel5 == largeObjLevel6) {
                    return;
                }
                LIZIZ(largeObjLevel6, largeObjThresholdOptConfig);
                return;
            }
            if (largeObjectAllocatedBytes >= 0.7f && largeObjectAllocatedBytes < 0.85f) {
                if (LIZJ != LargeObjLevel.HIGH) {
                    LargeObjLevel largeObjLevel7 = LIZJ;
                    LargeObjLevel largeObjLevel8 = LargeObjLevel.NORMAL;
                    if (largeObjLevel7 != largeObjLevel8) {
                        LIZIZ(largeObjLevel8, largeObjThresholdOptConfig);
                        return;
                    }
                    return;
                }
                return;
            }
            if (largeObjectAllocatedBytes < 0.85f) {
                return;
            }
            LargeObjLevel largeObjLevel9 = LIZJ;
            LargeObjLevel largeObjLevel10 = LargeObjLevel.HIGH;
            if (largeObjLevel9 == largeObjLevel10) {
                return;
            }
            LIZIZ(largeObjLevel10, largeObjThresholdOptConfig);
        }
    }

    @Override // X.InterfaceC20272114Ds
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20272114Ds
    public final void LJLJLLL(long j, long j2) {
        if (!LIZIZ) {
            return;
        }
        LIZ();
    }

    public static void LIZIZ(LargeObjLevel largeObjLevel, LargeObjThresholdOptConfig largeObjThresholdOptConfig) {
        LIZJ = largeObjLevel;
        if (largeObjThresholdOptConfig.getHighThreshold() >= 0 && largeObjThresholdOptConfig.getNormalThreshold() >= 0 && largeObjThresholdOptConfig.getLowThreshold() >= 0) {
            int i = C0UOM.LIZ[largeObjLevel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return;
                    } else {
                        HeapLargeObjectExclusion.nativeSetLargeObjectThreshold(largeObjThresholdOptConfig.getHighThreshold());
                        return;
                    }
                }
                HeapLargeObjectExclusion.nativeSetLargeObjectThreshold(largeObjThresholdOptConfig.getNormalThreshold());
                return;
            }
            HeapLargeObjectExclusion.nativeSetLargeObjectThreshold(largeObjThresholdOptConfig.getLowThreshold());
        }
    }
}
