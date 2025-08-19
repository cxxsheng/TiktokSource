package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.creative.ChallengeModel;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class EditChallengeModel extends ChallengeModel {
    public AVChallenge challengeFromChallengePage;

    public final AVChallenge getChallengeFromChallengePage() {
        return this.challengeFromChallengePage;
    }

    public EditChallengeModel() {
        super(null, null, null, new ArrayList(), new ArrayList());
    }

    public final void setChallengeFromChallengePage(AVChallenge aVChallenge) {
        this.challengeFromChallengePage = aVChallenge;
    }
}
