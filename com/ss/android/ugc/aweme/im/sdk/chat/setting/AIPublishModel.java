package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AIPublishModel implements Serializable {

    @SerializedName("anchor_info")
    public AIPublishAnchorModel anchorInfo;

    @SerializedName("challenge_info")
    public ChallengeInfo challengeInfo;

    @SerializedName("jump_info")
    public AIPublishJumpInfoModel jumpInfo;

    @SerializedName("style_id_list")
    public ArrayList<String> styleIdList = new ArrayList<>();

    public final AIPublishAnchorModel getAnchorInfo() {
        return this.anchorInfo;
    }

    public final ChallengeInfo getChallengeInfo() {
        return this.challengeInfo;
    }

    public final AIPublishJumpInfoModel getJumpInfo() {
        return this.jumpInfo;
    }

    public final ArrayList<String> getStyleIdList() {
        return this.styleIdList;
    }

    public final void setAnchorInfo(AIPublishAnchorModel aIPublishAnchorModel) {
        this.anchorInfo = aIPublishAnchorModel;
    }

    public final void setChallengeInfo(ChallengeInfo challengeInfo) {
        this.challengeInfo = challengeInfo;
    }

    public final void setJumpInfo(AIPublishJumpInfoModel aIPublishJumpInfoModel) {
        this.jumpInfo = aIPublishJumpInfoModel;
    }

    public final void setStyleIdList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.styleIdList = arrayList;
    }
}
