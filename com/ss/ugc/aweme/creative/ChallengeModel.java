package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ChallengeModel implements Serializable {

    @SerializedName("challenge_center")
    public ChallengeCenter challengeCenter;

    @SerializedName("challenge_list")
    public List<AVChallenge> challengeList;

    @SerializedName("current_bind_challenge_infos")
    public List<BindChallengeEntry> currentBindChallengeInfos;

    @SerializedName("record_challenge")
    public Challenge recordChallenge;

    @SerializedName("sticker_challenge")
    public StickerChallenge stickerChallenge;

    public final ChallengeCenter getChallengeCenter() {
        return this.challengeCenter;
    }

    public final List<AVChallenge> getChallengeList() {
        return this.challengeList;
    }

    public final List<BindChallengeEntry> getCurrentBindChallengeInfos() {
        return this.currentBindChallengeInfos;
    }

    public final Challenge getRecordChallenge() {
        return this.recordChallenge;
    }

    public final StickerChallenge getStickerChallenge() {
        return this.stickerChallenge;
    }

    public ChallengeModel() {
        this(null, null, null, new ArrayList(), new ArrayList());
    }

    public final void setChallengeCenter(ChallengeCenter challengeCenter) {
        this.challengeCenter = challengeCenter;
    }

    public final void setRecordChallenge(Challenge challenge) {
        this.recordChallenge = challenge;
    }

    public final void setStickerChallenge(StickerChallenge stickerChallenge) {
        this.stickerChallenge = stickerChallenge;
    }

    public final void setChallengeList(List<AVChallenge> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.challengeList = list;
    }

    public final void setCurrentBindChallengeInfos(List<BindChallengeEntry> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentBindChallengeInfos = list;
    }

    public ChallengeModel(Challenge challenge, ChallengeCenter challengeCenter, StickerChallenge stickerChallenge, List<BindChallengeEntry> currentBindChallengeInfos, List<AVChallenge> challengeList) {
        Intrinsics.checkNotNullParameter(currentBindChallengeInfos, "currentBindChallengeInfos");
        Intrinsics.checkNotNullParameter(challengeList, "challengeList");
        this.recordChallenge = challenge;
        this.challengeCenter = challengeCenter;
        this.stickerChallenge = stickerChallenge;
        this.currentBindChallengeInfos = currentBindChallengeInfos;
        this.challengeList = challengeList;
    }
}
