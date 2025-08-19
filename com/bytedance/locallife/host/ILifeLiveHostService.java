package com.bytedance.locallife.host;

import X.C16M8;
import X.C16VP;
import X.InterfaceC1490600omd;
import X.InterfaceC1677370tds;
import X.InterfaceC2320731Fm0;
import X.InterfaceC2321171Fmi;
import X.InterfaceC2340311GcU;
import X.InterfaceC2343791Gi6;
import X.InterfaceC2343801Gi7;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;

/* loaded from: classes48.dex */
public interface ILifeLiveHostService {
    InterfaceC1490600omd getLifeGoodsDetailService();

    InterfaceC1677370tds getLifeLiveAdaptService();

    InterfaceC2320731Fm0 getLifeLiveDslService();

    InterfaceC2343791Gi6 getLifeLivePluginJsbService();

    C16VP getLifeLivedebugService();

    InterfaceC2321171Fmi getLifeNitaService();

    ILifeUserGrowthService getLifeUserGrowthService();

    InterfaceC2343801Gi7 getLifeUserInteractService();

    InterfaceC2340311GcU getLifeVirgoService();

    C16M8 getLiveFloatWindowService();

    void initialize();
}
