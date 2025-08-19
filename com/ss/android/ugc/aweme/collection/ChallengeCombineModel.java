package com.ss.android.ugc.aweme.collection;

import X.C410140Fvt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class ChallengeCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public C410140Fvt challengeList;

    public final C410140Fvt getChallengeList() {
        return this.challengeList;
    }

    public final void setChallengeList(C410140Fvt c410140Fvt) {
        this.challengeList = c410140Fvt;
    }

    public ChallengeCombineModel(C410140Fvt c410140Fvt) {
        this.challengeList = c410140Fvt;
    }
}
