package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.Challenge;

/* loaded from: classes22.dex */
public class LiveChallenge {

    @SerializedName("ch_info")
    public Challenge challenge;
    public boolean isSelfDef;

    @SerializedName("room_taged")
    public boolean roomTaged;

    @SerializedName("source")
    public int source;

    public final Challenge LIZ() {
        return this.challenge;
    }

    public final int LIZIZ() {
        return this.source;
    }

    public final boolean LIZJ() {
        return this.isSelfDef;
    }

    public final void LIZLLL(Challenge challenge) {
        this.challenge = challenge;
    }

    public final void LJ(boolean z) {
        this.isSelfDef = z;
    }
}
