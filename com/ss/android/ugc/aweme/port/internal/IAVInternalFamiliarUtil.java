package com.ss.android.ugc.aweme.port.internal;

import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;

/* loaded from: classes9.dex */
public interface IAVInternalFamiliarUtil {
    IFamiliarToolsServiceProxy LIZ();

    boolean LJ(List<? extends AVChallenge> list, ChallengeCenter challengeCenter, CommerceModel commerceModel);
}
