package com.ss.android.ugc.aweme.commerce.sdk.weaknet;

import X.C354501Jc;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.ttnet.TTMultiNetwork;
import com.bytedance.ttnet.TTNetInit;

/* loaded from: classes.dex */
public final class ECWeakNetOptAbility implements IECWeakNetService {
    public static int openNumber;
    public static ECWeakNetConfig weakConfig;
    public static final ECWeakNetOptAbility INSTANCE = new ECWeakNetOptAbility();
    public static int EC_WEAK_NET_LEVEL = 4;

    private final boolean isECNetWeak() {
        if (TTNetInit.getEffectiveConnectionType() <= EC_WEAK_NET_LEVEL) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService
    public void tryOpenECWeakNetOpt() {
        int i;
        int iIntValue;
        Integer level;
        if (weakConfig == null) {
            ECWeakNetConfig eCWeakNetConfig = C354501Jc.LIZ;
            ECWeakNetConfig eCWeakNetConfig2 = C354501Jc.LIZ;
            weakConfig = eCWeakNetConfig2;
            if (eCWeakNetConfig2 != null && (level = eCWeakNetConfig2.getLevel()) != null) {
                iIntValue = level.intValue();
            } else {
                iIntValue = 4;
            }
            EC_WEAK_NET_LEVEL = iIntValue;
        }
        ECWeakNetConfig eCWeakNetConfig3 = weakConfig;
        if (eCWeakNetConfig3 != null && eCWeakNetConfig3.getOpen() == 1 && isECNetWeak() && ((Number) ECWeakNetOptExperiment.LIZ.getValue()).intValue() == 1 && (i = openNumber) < 3) {
            openNumber = i + 1;
            TTMultiNetwork.notifySwitchToMultiNetwork(true);
        }
    }
}
