package com.ss.android.ugc.aweme.port.internal;

import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class IAVInternalFamiliarUtilDefault implements IAVInternalFamiliarUtil {
    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final boolean LJ(List<? extends AVChallenge> list, ChallengeCenter challengeCenter, CommerceModel commerceModel) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final IFamiliarToolsServiceProxy LIZ() {
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        IFamiliarToolsServiceProxy iFamiliarToolsServiceProxyLJIIIZ = FamiliarToolsToolsServiceImpl.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(iFamiliarToolsServiceProxyLJIIIZ, "getFamiliarToolsServiceProxy(...)");
        return iFamiliarToolsServiceProxyLJIIIZ;
    }
}
