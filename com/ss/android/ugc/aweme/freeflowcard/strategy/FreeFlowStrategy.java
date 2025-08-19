package com.ss.android.ugc.aweme.freeflowcard.strategy;

import X.C19W8;
import X.C19W9;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes40.dex */
public class FreeFlowStrategy implements IFreeFlowStrategy {
    public static volatile String LIZIZ = "";
    public static volatile boolean LIZJ;
    public static volatile FreeFlowStrategy LIZLLL;
    public List<IPlayStrategy> LIZ;

    public static FreeFlowStrategy LIZLLL() {
        if (LIZLLL == null) {
            synchronized (FreeFlowStrategy.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FreeFlowStrategy();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean canHandle() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IFreeFlowStrategy
    public final boolean LIZ() {
        LIZJ = true;
        boolean zShouldPlay = shouldPlay(false);
        LIZJ = false;
        return zShouldPlay;
    }

    public static IFreeFlowStrategy LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFreeFlowStrategy.class, false);
        if (serviceFromMap != null) {
            return (IFreeFlowStrategy) serviceFromMap;
        }
        return LIZLLL();
    }

    public FreeFlowStrategy() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(C19W8.LIZ);
        ((ArrayList) this.LIZ).add(MobileStrategyV2.LIZ);
        ((ArrayList) this.LIZ).add(C19W9.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean shouldPlay(boolean z) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            return true;
        }
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            IPlayStrategy iPlayStrategy = (IPlayStrategy) it.next();
            if (iPlayStrategy.canHandle()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shouldPlay() called with: isSplashAd = [");
                sb.append(z);
                sb.append("], handle strategy = [");
                sb.append(iPlayStrategy.getClass().getName());
                sb.append("]");
                CrashlyticsWrapper.log(4, "FreeFlowStrategy", StringBuilderCache.release(sb));
                return iPlayStrategy.shouldPlay(z);
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IFreeFlowStrategy
    public final boolean LIZIZ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        LIZIZ = str;
        boolean zShouldPlay = shouldPlay(z);
        LIZIZ = "";
        return zShouldPlay;
    }
}
