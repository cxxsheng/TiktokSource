package com.ss.android.ugc.aweme.video.simplayer;

import X.AnonymousClass1373;
import X.C1017450cTU;
import X.C1017460cTV;
import X.C1017470cTW;
import X.C19929112rW;
import X.C19948612uf;
import X.C20101313eC;
import X.C548780LXl;
import X.C595102Dq;
import X.C774460UJl;
import X.InterfaceC1013140cMX;
import X.InterfaceC1279060jHR;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal;
import com.ss.android.ugc.aweme.player.sdk.smart.PerfLevel;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ProfileSignalImpl implements IProfileSignal {
    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getCpuScore() {
        float fDeviceFeaturePortrait = deviceFeaturePortrait("client.super_resolution_v0", "m_cpu_score_2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("super_resolution_v0 deviceScore: ");
        sb.append(fDeviceFeaturePortrait);
        C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb));
        if (fDeviceFeaturePortrait == -1.0f) {
            float fDeviceFeaturePortrait2 = deviceFeaturePortrait("client.performance_dynamic_identification", "m_cpu_score_2");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("performance_dynamic_identification deviceScore: ");
            sb2.append(fDeviceFeaturePortrait2);
            C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb2));
            if (fDeviceFeaturePortrait2 == -1.0f) {
                float fDeviceFeatureStatic = deviceFeatureStatic("cpu_score");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("static deviceCpuScore: ");
                sb3.append(fDeviceFeatureStatic);
                C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb3));
                return fDeviceFeatureStatic;
            }
            return fDeviceFeaturePortrait2;
        }
        return fDeviceFeaturePortrait;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getDeviceScore() {
        float fDeviceFeaturePortrait = deviceFeaturePortrait("client.super_resolution_v0", "m_overall_score_2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("super_resolution_v0 deviceScore: ");
        sb.append(fDeviceFeaturePortrait);
        C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb));
        if (fDeviceFeaturePortrait == -1.0f) {
            float fDeviceFeaturePortrait2 = deviceFeaturePortrait("client.performance_dynamic_identification", "m_overall_score_2");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("performance_dynamic_identification deviceScore: ");
            sb2.append(fDeviceFeaturePortrait2);
            C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb2));
            if (fDeviceFeaturePortrait2 == -1.0f) {
                float fDeviceFeatureStatic = deviceFeatureStatic("overall_score");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("static deviceScore: ");
                sb3.append(fDeviceFeatureStatic);
                C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb3));
                return fDeviceFeatureStatic;
            }
            return fDeviceFeaturePortrait2;
        }
        return fDeviceFeaturePortrait;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getGpuScore() {
        float fDeviceFeaturePortrait = deviceFeaturePortrait("client.super_resolution_v0", "m_gpu_score_2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("super_resolution_v0 deviceScore: ");
        sb.append(fDeviceFeaturePortrait);
        C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb));
        if (fDeviceFeaturePortrait == -1.0f) {
            float fDeviceFeaturePortrait2 = deviceFeaturePortrait("client.performance_dynamic_identification", "m_gpu_score_2");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("performance_dynamic_identification deviceScore: ");
            sb2.append(fDeviceFeaturePortrait2);
            C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb2));
            if (fDeviceFeaturePortrait2 == -1.0f) {
                float fDeviceFeatureStatic = deviceFeatureStatic("gpu_score");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("static deviceGpuScore: ");
                sb3.append(fDeviceFeatureStatic);
                C20101313eC.LIZ("ProfileSignalImpl", StringBuilderCache.release(sb3));
                return fDeviceFeatureStatic;
            }
            return fDeviceFeaturePortrait2;
        }
        return fDeviceFeaturePortrait;
    }

    private final PythiaPerfLevel toPythiaPerfLevel(PerfLevel perfLevel) {
        C1017460cTV c1017460cTV = PythiaPerfLevel.Companion;
        int level = perfLevel.getLevel();
        c1017460cTV.getClass();
        return C1017460cTV.LIZ(level);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getMainProfile(PerfLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return C1017470cTW.LIZ(toPythiaPerfLevel(level));
    }

    private final float deviceFeatureStatic(String str) {
        Object objLJFF;
        String string;
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
        if (c19948612ufLJIIL != null && (objLJFF = c19948612ufLJIIL.LJFF(str, null)) != null && (string = objLJFF.toString()) != null) {
            return Float.parseFloat(string);
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getCpuUsage(PerfLevel level) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C774460UJl.LIZ[level.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                iLIZ = C548780LXl.LIZ();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (CollectionsKt___CollectionsKt.lastOrNull((List) C548780LXl.LIZIZ) != null) {
            iLIZ = 0;
        } else {
            iLIZ = -1;
        }
        return iLIZ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getComputeProfile(PerfLevel level) {
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ;
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZJ3;
        Intrinsics.checkNotNullParameter(level, "level");
        PythiaPerfLevel level2 = toPythiaPerfLevel(level);
        Intrinsics.checkNotNullParameter(level2, "level");
        int i = C1017450cTU.LIZ[level2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMXLIZJ3 = interfaceC1279060jHRLIZ.LIZJ()) != null) {
                        return interfaceC1013140cMXLIZJ3.LIZ();
                    }
                    return -1.0f;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 != null && (interfaceC1013140cMXLIZJ2 = interfaceC1279060jHRLIZ2.LIZJ()) != null) {
                return interfaceC1013140cMXLIZJ2.LIZIZ();
            }
            return -1.0f;
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 != null && (interfaceC1013140cMXLIZJ = interfaceC1279060jHRLIZ3.LIZJ()) != null) {
            return interfaceC1013140cMXLIZJ.LIZJ();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getMemoryProfile(PerfLevel level) {
        InterfaceC1013140cMX memory;
        InterfaceC1013140cMX memory2;
        InterfaceC1013140cMX memory3;
        Intrinsics.checkNotNullParameter(level, "level");
        PythiaPerfLevel level2 = toPythiaPerfLevel(level);
        Intrinsics.checkNotNullParameter(level2, "level");
        int i = C1017450cTU.LIZ[level2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (memory3 = interfaceC1279060jHRLIZ.getMemory()) != null) {
                        return memory3.LIZ();
                    }
                    return -1.0f;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 != null && (memory2 = interfaceC1279060jHRLIZ2.getMemory()) != null) {
                return memory2.LIZIZ();
            }
            return -1.0f;
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 != null && (memory = interfaceC1279060jHRLIZ3.getMemory()) != null) {
            return memory.LIZJ();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getNetworkProfile(PerfLevel level) {
        InterfaceC1013140cMX interfaceC1013140cMXLIZ;
        InterfaceC1013140cMX interfaceC1013140cMXLIZ2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZ3;
        Intrinsics.checkNotNullParameter(level, "level");
        PythiaPerfLevel level2 = toPythiaPerfLevel(level);
        Intrinsics.checkNotNullParameter(level2, "level");
        int i = C1017450cTU.LIZ[level2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMXLIZ3 = interfaceC1279060jHRLIZ.LIZ()) != null) {
                        return interfaceC1013140cMXLIZ3.LIZ();
                    }
                    return -1.0f;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 != null && (interfaceC1013140cMXLIZ2 = interfaceC1279060jHRLIZ2.LIZ()) != null) {
                return interfaceC1013140cMXLIZ2.LIZIZ();
            }
            return -1.0f;
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 != null && (interfaceC1013140cMXLIZ = interfaceC1279060jHRLIZ3.LIZ()) != null) {
            return interfaceC1013140cMXLIZ.LIZJ();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal
    public float getPowerProfile(PerfLevel level) {
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL;
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL2;
        InterfaceC1013140cMX interfaceC1013140cMXLIZLLL3;
        Intrinsics.checkNotNullParameter(level, "level");
        PythiaPerfLevel level2 = toPythiaPerfLevel(level);
        Intrinsics.checkNotNullParameter(level2, "level");
        int i = C1017450cTU.LIZ[level2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMXLIZLLL3 = interfaceC1279060jHRLIZ.LIZLLL()) != null) {
                        return interfaceC1013140cMXLIZLLL3.LIZ();
                    }
                    return -1.0f;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 != null && (interfaceC1013140cMXLIZLLL2 = interfaceC1279060jHRLIZ2.LIZLLL()) != null) {
                return interfaceC1013140cMXLIZLLL2.LIZIZ();
            }
            return -1.0f;
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 != null && (interfaceC1013140cMXLIZLLL = interfaceC1279060jHRLIZ3.LIZLLL()) != null) {
            return interfaceC1013140cMXLIZLLL.LIZJ();
        }
        return -1.0f;
    }

    private final float deviceFeaturePortrait(String str, String str2) {
        PortraitCenterService.LJIIJ.getClass();
        String strLJI = C19929112rW.LIZ().LJI(str, str2);
        if (strLJI != null) {
            return Float.parseFloat(strLJI);
        }
        return -1.0f;
    }
}
