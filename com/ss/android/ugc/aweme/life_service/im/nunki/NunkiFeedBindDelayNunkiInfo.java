package com.ss.android.ugc.aweme.life_service.im.nunki;

import X.C2388171IUa;
import X.InterfaceC20172313pe;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyParam;

/* loaded from: classes50.dex */
public class NunkiFeedBindDelayNunkiInfo implements InterfaceC20172313pe {
    @Override // X.InterfaceC20172313pe
    public final NunkiStrategyParam LIZ() {
        return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "nunki_group_feed_bind_delay", 31744, NunkiStrategyParam.class, C2388171IUa.LIZ);
    }
}
