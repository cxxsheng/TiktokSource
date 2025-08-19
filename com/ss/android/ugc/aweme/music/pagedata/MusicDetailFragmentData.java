package com.ss.android.ugc.aweme.music.pagedata;

import X.C1337630knu;
import android.net.Uri;
import com.bytedance.android.page_params.base.BasePageData;
import com.bytedance.ies.ugc.aweme.category.utils.CachedAweme;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.List;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes22.dex */
public final class MusicDetailFragmentData extends BasePageData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1337630knu Companion;
    public final CachedAweme _aweme;
    public transient Integer activityId;
    public String awemeId;
    public int awemeType;
    public Music candidateMusic;
    public String changeType;
    public ChooseMusicRequest chooseMusicRequest;
    public int clickReason;
    public String customizedPropInfo;
    public String duetOriginAwemeId;
    public String effectSocialData;
    public String enterMethod;
    public Uri enterRouteUri;
    public Uri extraUriData;
    public String followMaterialInfo;
    public String from;
    public String fromTokenType;
    public String groupId;
    public String imageTemplateId;
    public boolean isAutoPlay;
    public Boolean isHalfScreen;
    public Boolean isHighFollow;
    public boolean isMixUser;
    public boolean isMobEnterMusicDetail;
    public transient boolean isMultiDetail;
    public Boolean isPromote;
    public boolean isShowGuideText;
    public Long majorUgId;
    public boolean maskCover;
    public MusicModel mergedMusicModel;
    public String metaSongId;
    public Long minorUgId;
    public String musicAuthorId;
    public transient Integer musicCardType;
    public String musicId;
    public int musicStart;
    public String musicUnavailableReason;
    public String mvId;
    public int mvType;
    public String newSelectedMethod;
    public String partnerMusicId;
    public String partnerName;
    public String previousPage;
    public String processId;

    @SerializedName("rhap_retriever_names")
    public String rhapRetrieverNames;
    public String searchParams;
    public String shootPreviousPage;
    public boolean showDuetTab;
    public String stickerIds;

    @SerializedName("multi_music")
    public int supportMultiMusic;
    public String tickerIconType;
    public String toolTrackParams;
    public TrackParams trackingParams;
    public TTSAndVCRefIDsModel ttsAndVCRefIDsModel;
    public Long ugId;
    public boolean useMergeMusic;
    public int videoLength;
    public List<VideoTagStruct> videoTags;
    public String videoType;

    public final Integer getActivityId() {
        return this.activityId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final Music getCandidateMusic() {
        return this.candidateMusic;
    }

    public final String getChangeType() {
        return this.changeType;
    }

    public final ChooseMusicRequest getChooseMusicRequest() {
        return this.chooseMusicRequest;
    }

    public final int getClickReason() {
        return this.clickReason;
    }

    public final String getCustomizedPropInfo() {
        return this.customizedPropInfo;
    }

    public final String getDuetOriginAwemeId() {
        return this.duetOriginAwemeId;
    }

    public final String getEffectSocialData() {
        return this.effectSocialData;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Uri getEnterRouteUri() {
        return this.enterRouteUri;
    }

    public final Uri getExtraUriData() {
        return this.extraUriData;
    }

    public final String getFollowMaterialInfo() {
        return this.followMaterialInfo;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getFromTokenType() {
        return this.fromTokenType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final Long getMajorUgId() {
        return this.majorUgId;
    }

    public final boolean getMaskCover() {
        return this.maskCover;
    }

    public final MusicModel getMergedMusicModel() {
        return this.mergedMusicModel;
    }

    public final String getMetaSongId() {
        return this.metaSongId;
    }

    public final Long getMinorUgId() {
        return this.minorUgId;
    }

    public final String getMusicAuthorId() {
        return this.musicAuthorId;
    }

    public final Integer getMusicCardType() {
        return this.musicCardType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final int getMusicStart() {
        return this.musicStart;
    }

    public final String getMusicUnavailableReason() {
        return this.musicUnavailableReason;
    }

    public final String getMvId() {
        return this.mvId;
    }

    public final int getMvType() {
        return this.mvType;
    }

    public final String getNewSelectedMethod() {
        return this.newSelectedMethod;
    }

    public final String getPartnerMusicId() {
        return this.partnerMusicId;
    }

    public final String getPartnerName() {
        return this.partnerName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getProcessId() {
        return this.processId;
    }

    public final String getRhapRetrieverNames() {
        return this.rhapRetrieverNames;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getShootPreviousPage() {
        return this.shootPreviousPage;
    }

    public final boolean getShowDuetTab() {
        return this.showDuetTab;
    }

    public final String getStickerIds() {
        return this.stickerIds;
    }

    public final int getSupportMultiMusic() {
        return this.supportMultiMusic;
    }

    public final String getTickerIconType() {
        return this.tickerIconType;
    }

    public final String getToolTrackParams() {
        return this.toolTrackParams;
    }

    public final TrackParams getTrackingParams() {
        return this.trackingParams;
    }

    public final TTSAndVCRefIDsModel getTtsAndVCRefIDsModel() {
        return this.ttsAndVCRefIDsModel;
    }

    public final Long getUgId() {
        return this.ugId;
    }

    public final boolean getUseMergeMusic() {
        return this.useMergeMusic;
    }

    public final int getVideoLength() {
        return this.videoLength;
    }

    public final List<VideoTagStruct> getVideoTags() {
        return this.videoTags;
    }

    public final String getVideoType() {
        return this.videoType;
    }

    public final boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final Boolean isHalfScreen() {
        return this.isHalfScreen;
    }

    public final Boolean isHighFollow() {
        return this.isHighFollow;
    }

    public final boolean isMixUser() {
        return this.isMixUser;
    }

    public final boolean isMobEnterMusicDetail() {
        return this.isMobEnterMusicDetail;
    }

    public final boolean isMultiDetail() {
        return this.isMultiDetail;
    }

    public final Boolean isPromote() {
        return this.isPromote;
    }

    public final boolean isShowGuideText() {
        return this.isShowGuideText;
    }

    public MusicDetailFragmentData() {
        this(null);
    }

    public final Aweme getAweme() {
        return this._aweme.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0knu] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MusicDetailFragmentData.class, "aweme", "getAweme()Lcom/ss/android/ugc/aweme/feed/model/Aweme;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0knu
        };
    }

    public final void setActivityId(Integer num) {
        this.activityId = num;
    }

    public final void setAutoPlay(boolean z) {
        this.isAutoPlay = z;
    }

    public final void setAwemeId$follow_shot_api_release(String str) {
        this.awemeId = str;
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setCandidateMusic(Music music) {
        this.candidateMusic = music;
    }

    public final void setChooseMusicRequest(ChooseMusicRequest chooseMusicRequest) {
        this.chooseMusicRequest = chooseMusicRequest;
    }

    public final void setClickReason(int i) {
        this.clickReason = i;
    }

    public final void setCustomizedPropInfo(String str) {
        this.customizedPropInfo = str;
    }

    public final void setDuetOriginAwemeId(String str) {
        this.duetOriginAwemeId = str;
    }

    public final void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterRouteUri(Uri uri) {
        this.enterRouteUri = uri;
    }

    public final void setExtraUriData(Uri uri) {
        this.extraUriData = uri;
    }

    public final void setFollowMaterialInfo(String str) {
        this.followMaterialInfo = str;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setFromTokenType(String str) {
        this.fromTokenType = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHalfScreen(Boolean bool) {
        this.isHalfScreen = bool;
    }

    public final void setHighFollow(Boolean bool) {
        this.isHighFollow = bool;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setMajorUgId(Long l) {
        this.majorUgId = l;
    }

    public final void setMaskCover(boolean z) {
        this.maskCover = z;
    }

    public final void setMergedMusicModel(MusicModel musicModel) {
        this.mergedMusicModel = musicModel;
    }

    public final void setMetaSongId(String str) {
        this.metaSongId = str;
    }

    public final void setMinorUgId(Long l) {
        this.minorUgId = l;
    }

    public final void setMixUser(boolean z) {
        this.isMixUser = z;
    }

    public final void setMobEnterMusicDetail(boolean z) {
        this.isMobEnterMusicDetail = z;
    }

    public final void setMultiDetail$follow_shot_api_release(boolean z) {
        this.isMultiDetail = z;
    }

    public final void setMusicAuthorId(String str) {
        this.musicAuthorId = str;
    }

    public final void setMusicCardType(Integer num) {
        this.musicCardType = num;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicStart(int i) {
        this.musicStart = i;
    }

    public final void setMusicUnavailableReason(String str) {
        this.musicUnavailableReason = str;
    }

    public final void setMvId(String str) {
        this.mvId = str;
    }

    public final void setMvType(int i) {
        this.mvType = i;
    }

    public final void setNewSelectedMethod(String str) {
        this.newSelectedMethod = str;
    }

    public final void setPartnerMusicId(String str) {
        this.partnerMusicId = str;
    }

    public final void setPartnerName(String str) {
        this.partnerName = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setPromote(Boolean bool) {
        this.isPromote = bool;
    }

    public final void setRhapRetrieverNames(String str) {
        this.rhapRetrieverNames = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setShootPreviousPage(String str) {
        this.shootPreviousPage = str;
    }

    public final void setShowDuetTab(boolean z) {
        this.showDuetTab = z;
    }

    public final void setShowGuideText(boolean z) {
        this.isShowGuideText = z;
    }

    public final void setStickerIds(String str) {
        this.stickerIds = str;
    }

    public final void setSupportMultiMusic(int i) {
        this.supportMultiMusic = i;
    }

    public final void setTickerIconType(String str) {
        this.tickerIconType = str;
    }

    public final void setToolTrackParams(String str) {
        this.toolTrackParams = str;
    }

    public final void setTrackingParams(TrackParams trackParams) {
        this.trackingParams = trackParams;
    }

    public final void setTtsAndVCRefIDsModel(TTSAndVCRefIDsModel tTSAndVCRefIDsModel) {
        this.ttsAndVCRefIDsModel = tTSAndVCRefIDsModel;
    }

    public final void setUgId(Long l) {
        this.ugId = l;
    }

    public final void setUseMergeMusic(boolean z) {
        this.useMergeMusic = z;
    }

    public final void setVideoLength(int i) {
        this.videoLength = i;
    }

    public final void setVideoTags(List<VideoTagStruct> list) {
        this.videoTags = list;
    }

    public final void setVideoType(String str) {
        this.videoType = str;
    }

    public final void setChangeType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changeType = str;
    }

    public final void setProcessId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.processId = str;
    }

    public MusicDetailFragmentData(String str) {
        this.awemeId = str;
        this._aweme = new CachedAweme(new ALambdaS859S0100000_28(this, 437));
        this.from = "";
        this.processId = "";
        this.mvType = -1;
        this.changeType = "";
    }
}
