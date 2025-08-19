package com.bytedance.timon.ruler.adapter;

import X.C029I;
import X.C5780027b;
import X.C721202kx;
import com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RulerHardCodeValidatorServiceImpl implements IRulerHardCodeValidatorService {
    public static volatile RulerHardCodeValidatorServiceImpl LIZJ;
    public String LIZ = "guard";
    public String LIZIZ = "guard_fuse";

    public static RulerHardCodeValidatorServiceImpl LJI() {
        if (LIZJ == null) {
            synchronized (RulerHardCodeValidatorServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new RulerHardCodeValidatorServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService
    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService
    public final String LJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService
    public final void LIZIZ() {
        this.LIZ = "api_control_guard";
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService
    public final void LIZLLL() {
        this.LIZIZ = "api_control_fuse";
    }

    public static IRulerHardCodeValidatorService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRulerHardCodeValidatorService.class, false);
        if (serviceFromMap != null) {
            return (IRulerHardCodeValidatorService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerHardCodeValidatorService
    public final void LIZ(Map<String, ? extends C029I> map) {
        C721202kx.LJIJJ = true;
        for (Map.Entry<String, ? extends C029I> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), "guard")) {
                boolean z = C5780027b.LIZ;
                entry.getValue();
            } else if (Intrinsics.areEqual(entry.getKey(), "guard_fuse")) {
                boolean z2 = C5780027b.LIZ;
                entry.getValue();
            }
            entry.getKey();
            entry.getValue();
        }
        C721202kx.LJII = true;
        TMEnv.LJIILL = true;
    }
}
