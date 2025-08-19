package com.ss.android.ugc.aweme.dpf.scenario;

import X.C1268490j0O;
import X.C1272560j6x;
import X.C1272570j6y;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.gc.GCListener;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.ies.abmock.ABManager;

/* loaded from: classes21.dex */
public final class GCScenario extends GCListener {
    public C1272560j6x LIZ;
    public volatile boolean LIZIZ;

    public enum GcCause {
        kGcCauseNone,
        kGcCauseForAlloc,
        kGcCauseBackground,
        kGcCauseExplicit,
        kGcCauseForNativeAlloc,
        kGcCauseCollectorTransition,
        kGcCauseDisableMovingGc,
        kGcCauseTrim,
        kGcCauseInstrumentation,
        kGcCauseAddRemoveAppImageSpace,
        kGcCauseDebugger,
        kGcCauseHomogeneousSpaceCompact,
        kGcCauseClassLinker,
        kGcCauseJitCodeCache,
        kGcCauseAddRemoveSystemWeakHolder,
        kGcCauseHprof,
        kGcCauseGetObjectsAllocated,
        kGcCauseProfileSaver,
        kGcCauseRunEmptyCheckpoint
    }

    public enum GcType {
        kGcTypeNone,
        kGcTypeSticky,
        kGcTypePartial,
        kGcTypeFull,
        kGcTypeMax
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCStart(int i, int i2, int i3) {
        this.LIZIZ = true;
        if (i2 == GcType.kGcTypeFull.ordinal() || i2 == GcType.kGcTypePartial.ordinal()) {
            C1272560j6x c1272560j6x = (C1272560j6x) ABManager.getInstance().getValueSafely(true, "douyin_major_gc_booster_AB", 31744, C1272560j6x.class, null);
            this.LIZ = c1272560j6x;
            if (c1272560j6x != null && c1272560j6x.LIZ && c1272560j6x.LIZIZ) {
                int i4 = c1272560j6x.LIZLLL;
                if (i4 > 0) {
                    C1268490j0O.LIZ.getClass();
                    C1268490j0O.LIZ(i4);
                }
                if (this.LIZ.LJFF) {
                    JatoXL.bindBigCore(i);
                }
                int i5 = this.LIZ.LJ;
                if (i5 != -100) {
                    JatoXL.setPriority(i, i5);
                }
            }
        }
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onWaitGc(int i, int i2, int i3) {
        if (!this.LIZIZ) {
            return;
        }
        C1272560j6x c1272560j6x = (C1272560j6x) ABManager.getInstance().getValueSafely(true, "douyin_major_gc_booster_AB", 31744, C1272560j6x.class, null);
        this.LIZ = c1272560j6x;
        if (c1272560j6x != null && c1272560j6x.LIZ && c1272560j6x.LIZJ) {
            int i4 = c1272560j6x.LIZLLL;
            if (i4 > 0) {
                C1268490j0O.LIZ.getClass();
                C1268490j0O.LIZ(i4);
            }
            if (this.LIZ.LJFF) {
                JatoXL.bindBigCore(i2);
            }
            int i5 = this.LIZ.LJ;
            if (i5 != -100) {
                JatoXL.setPriority(i2, i5);
            }
        }
    }

    @Override // com.bytedance.common.jato.gc.GCListener
    public final void onGCEnd(int i, int i2, int i3, long j, boolean z, long j2, long j3, long j4, long j5, long j6) {
        C1272560j6x c1272560j6x = this.LIZ;
        if (c1272560j6x != null && c1272560j6x.LIZ) {
            JatoXL.resetCoreBind(i);
            JatoXL.resetPriority(i);
        }
        C1272570j6y.LIZ().LIZIZ();
        boolean z2 = true;
        float floatValue = ABManager.getInstance().getFloatValue(true, "douyin_gc_clear_soft_AB", 31744, 0.0f);
        if (floatValue > 0.0f) {
            Runtime runtime = Runtime.getRuntime();
            float fFreeMemory = (runtime.totalMemory() - runtime.freeMemory()) / runtime.maxMemory();
            GCMonitor gCMonitor = GCMonitor.getInstance();
            if (fFreeMemory <= floatValue) {
                z2 = false;
            }
            gCMonitor.setClearSoft(z2);
        }
        this.LIZIZ = false;
    }
}
