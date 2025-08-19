package com.ss.android.ugc.aweme.launcher.config.impl;

import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import com.bytedance.ies.android.rifle.initializer.IRifleConfig;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.ss.android.ugc.aweme.app.IInitAllService;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes21.dex */
public class RifleConfigImpl implements IRifleConfig {
    public static RifleConfigImpl LIZJ() {
        return new RifleConfigImpl();
    }

    @Override // com.bytedance.ies.android.rifle.initializer.IRifleConfig
    public final RifleBuilder LIZ() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.IRifleConfig
    public final List<Pair<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>>> LIZIZ() {
        IInitAllService iInitAllServiceLJJI = InitAllServiceDefaultImpl.LJJI();
        if (iInitAllServiceLJJI != null) {
            return iInitAllServiceLJJI.LJIJ();
        }
        return null;
    }
}
