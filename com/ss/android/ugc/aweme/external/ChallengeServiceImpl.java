package com.ss.android.ugc.aweme.external;

import X.C2317371Fga;
import X.C701580RXd;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.services.external.IChallengeService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class ChallengeServiceImpl implements IChallengeService {
    public static final Lazy<ChallengeServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(286));

    @Override // com.ss.android.ugc.aweme.services.external.IChallengeService
    public final void clearChallenges() {
        C701580RXd.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IChallengeService
    public final AVChallenge tranformMusicModelToChallenge(Challenge challenge) {
        return C2317371Fga.LJII.tranformMusicModelToChallenge(challenge);
    }
}
