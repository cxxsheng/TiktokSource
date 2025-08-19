package com.ss.android.ugc.aweme.challenge.model;

import X.C1167510gNW;
import X.C1167560gNb;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeDetail extends BaseResponse implements InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("ch_info")
    public Challenge challenge;

    @SerializedName("dynamic_list")
    public List<ChallengeMixFeed> dynamicList;

    @SerializedName("is_preview")
    public Boolean isPreview;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("rec_list")
    public List<? extends RelatedChallengeMusic> relatedChallengeMusicList;
    public BaseHttpRequestInfo<?> requestInfo;

    @SerializedName("shoot_mob_extras")
    public final Map<String, String> shootMobExtras;

    @SerializedName("slide_list")
    public List<? extends Aweme> slideList;

    @SerializedName("slide_title")
    public String slideTitle;

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return null;
    }

    @Override // X.InterfaceC1167540gNZ
    public /* bridge */ /* synthetic */ C1167510gNW getRequestLog() {
        return C1167560gNb.LIZ(this);
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
    }

    public final Challenge getChallenge() {
        return this.challenge;
    }

    public final List<ChallengeMixFeed> getDynamicList() {
        return this.dynamicList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<RelatedChallengeMusic> getRelatedChallengeMusicList() {
        return this.relatedChallengeMusicList;
    }

    @Override // X.InterfaceC1167540gNZ
    public BaseHttpRequestInfo<?> getRequestInfo() {
        return this.requestInfo;
    }

    public final Map<String, String> getShootMobExtras() {
        return this.shootMobExtras;
    }

    public final List<Aweme> getSlideList() {
        return this.slideList;
    }

    public final String getSlideTitle() {
        return this.slideTitle;
    }

    public final Boolean isPreview() {
        return this.isPreview;
    }

    @Deprecated(message = "不安全", replaceWith = @ReplaceWith(expression = "challenge", imports = {}))
    public final Challenge getChallengeSafe() {
        Challenge challenge = this.challenge;
        Intrinsics.checkNotNull(challenge);
        return challenge;
    }

    public final void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }

    public final ChallengeDetail setDynamicList(List<ChallengeMixFeed> list) {
        this.dynamicList = list;
        return this;
    }

    public final ChallengeDetail setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
        return this;
    }

    public final void setRelatedChallengeMusicList(List<? extends RelatedChallengeMusic> list) {
        this.relatedChallengeMusicList = list;
    }

    @Override // X.InterfaceC1167540gNZ
    public void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }

    public final void setSlideList(List<? extends Aweme> list) {
        this.slideList = list;
    }

    public final void setSlideTitle(String str) {
        this.slideTitle = str;
    }

    /* renamed from: setDynamicList, reason: collision with other method in class */
    public final void m812setDynamicList(List<ChallengeMixFeed> list) {
        this.dynamicList = list;
    }
}
