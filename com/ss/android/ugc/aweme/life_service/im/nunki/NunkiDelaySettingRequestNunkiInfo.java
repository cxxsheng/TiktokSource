package com.ss.android.ugc.aweme.life_service.im.nunki;

import X.C1IUV;
import X.InterfaceC20172313pe;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyParam;

/* loaded from: classes50.dex */
public class NunkiDelaySettingRequestNunkiInfo implements InterfaceC20172313pe {
    @Override // X.InterfaceC20172313pe
    public final NunkiStrategyParam LIZ() {
        return (NunkiStrategyParam) ABManager.getInstance().getValueSafely(true, "setting_response_delay", 31744, NunkiStrategyParam.class, C1IUV.LIZ);
    }
}
