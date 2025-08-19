package com.ss.android.ugc.aweme.services.external;

import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;

/* loaded from: classes5.dex */
public interface IChallengeService {
    void clearChallenges();

    AVChallenge tranformMusicModelToChallenge(Challenge challenge);
}
