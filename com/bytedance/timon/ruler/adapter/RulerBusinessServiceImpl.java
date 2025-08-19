package com.bytedance.timon.ruler.adapter;

import X.C025X;
import X.C5727025a;
import X.C721202kx;
import X.C722102l6;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.Map;

/* loaded from: classes.dex */
public final class RulerBusinessServiceImpl implements IRulerBusinessService {
    public static volatile RulerBusinessServiceImpl LIZ;

    public static RulerBusinessServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (RulerBusinessServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RulerBusinessServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final String LJJIJLIJ() {
        return StrategyStore.LIZLLL;
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final C025X LJIILJJIL() {
        return C5727025a.LIZ.get("enable_auto_read_clip_board");
    }

    public static IRulerBusinessService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRulerBusinessService.class, false);
        if (serviceFromMap != null) {
            return (IRulerBusinessService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final void LIZJ(Func func) {
        C721202kx.LIZ(func);
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final void LJ(C025X<?> c025x) {
        C721202kx.LJIIJ(c025x);
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final C722102l6 LIZLLL(Map<String, ?> map) {
        return StrategyCenter.LJFF(map);
    }

    @Override // com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService
    public final C722102l6 LJIIJ(String str, Map<String, ?> map) {
        return StrategyCenter.LJ(str, map);
    }
}
