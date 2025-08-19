package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.services.social.composer.ComposerParam;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class EditConfig {
    public static final Companion Companion = new Companion();
    public String activityExtraJson;
    public String activityMobJson;
    public Integer activityVideoType;
    public AVChallenge challenge;
    public List<? extends AVChallenge> challenges;
    public CommerceModel commerceModel;
    public ComposerParam composerParams;
    public String creationId;
    public String diaryActivity;
    public boolean disableMusicModule;
    public boolean downloadMediaPicType;
    public String enterFrom;
    public String hashTagForPlaceholder;
    public String importMusicId;
    public int initType;
    public Boolean isTextAudioMvTemplate;
    public Integer launchFlag;
    public Integer liteActivityRedPacketType;
    public MediaInfo mediaInfo;
    public MusicModel musicModel;
    public String musicPath;
    public Anchor nonCommerceAnchor;
    public boolean notAddHashSticker;
    public Function1<? super Integer, Unit> onFinish;
    public String originTextEffectId;
    public Boolean originTextOpenNew;
    public String placeholder;
    public Boolean publishNoLanding;
    public String publishNoLandingSchema;
    public String reactId;
    public Boolean remoteVideoCanSkipUpload;
    public Integer requestCode;
    public String shootEnterFrom;
    public String shootway;
    public String stickerIdFromIM;
    public String taskId;
    public String taskKey;
    public String taskName;
    public Effect textAudioMVEffect;
    public String[] textAudioMVExtraInfo;
    public UnModifyPublishParams unModifyPublishParams;
    public Boolean useComposer;
    public String videoRemoteVid;
    public String nickname = "";
    public String usernumber = "";
    public final ArrayList<String> textHashTagList = new ArrayList<>();

    public static final class Companion {
    }

    @Deprecated(message = "mv已下线,该字段不再维护使用")
    public static /* synthetic */ void getTextAudioMVEffect$annotations() {
    }

    @Deprecated(message = "mv已下线,该字段不再维护使用")
    public static /* synthetic */ void getTextAudioMVExtraInfo$annotations() {
    }

    @Deprecated(message = "mv已下线,该字段不再维护使用")
    public static /* synthetic */ void isTextAudioMvTemplate$annotations() {
    }

    public static class Builder {
        public EditConfig config = new EditConfig();

        public final EditConfig build() {
            return this.config;
        }

        public final Builder creationId(String str) {
            this.config.setCreationId(str);
            return this;
        }

        public final Builder diaryActivity(String str) {
            this.config.setDiaryActivity(str);
            return this;
        }

        public final Builder disableMusicModule(boolean z) {
            this.config.setDisableMusicModule(z);
            return this;
        }

        public final Builder enterFrom(String str) {
            this.config.setEnterFrom(str);
            return this;
        }

        public final Builder hashTagForPlaceholder(String str) {
            this.config.setHashTagForPlaceholder(str);
            return this;
        }

        public final Builder importMusicId(String str) {
            this.config.setImportMusicId(str);
            return this;
        }

        public final Builder initType(int i) {
            this.config.setInitType(i);
            return this;
        }

        public final Builder liteActivityRedPacketType(Integer num) {
            this.config.setLiteActivityRedPacketType(num);
            return this;
        }

        public final Builder notAddHashSticker(boolean z) {
            this.config.setNotAddHashSticker(z);
            return this;
        }

        public final Builder originTextEffectId(String str) {
            this.config.setOriginTextEffectId(str);
            return this;
        }

        public final Builder placeholder(String str) {
            this.config.setPlaceholder(str);
            return this;
        }

        public final Builder reactId(String str) {
            this.config.setReactId(str);
            return this;
        }

        public final Builder remoteVideoCanSkipUpload(Boolean bool) {
            this.config.setRemoteVideoCanSkipUpload(bool);
            return this;
        }

        public final Builder setDownloadMediaPicType(boolean z) {
            this.config.setDownloadMediaPicType(z);
            return this;
        }

        public final Builder setOnFinish(Function1<? super Integer, Unit> function1) {
            this.config.setOnFinish(function1);
            return this;
        }

        public final Builder shootEnterFrom(String str) {
            this.config.setShootEnterFrom(str);
            return this;
        }

        public final Builder shootWay(String str) {
            this.config.setShootway(str);
            return this;
        }

        public final Builder stickerIdFromIM(String str) {
            this.config.setStickerIdFromIM(str);
            return this;
        }

        public final Builder taskKey(String str) {
            this.config.setTaskKey(str);
            return this;
        }

        public final Builder unModifyPublishParams(UnModifyPublishParams unModifyPublishParams) {
            this.config.setUnModifyPublishParams(unModifyPublishParams);
            return this;
        }

        public final Builder videoRemoteVid(String str) {
            this.config.setVideoRemoteVid(str);
            return this;
        }

        public final Builder activityExtraJson(String str) {
            if (str == null) {
                return this;
            }
            this.config.setActivityExtraJson(str);
            return this;
        }

        public final Builder activityVideoType(Integer num) {
            if (num != null) {
                num.intValue();
                this.config.setActivityVideoType(num);
            }
            return this;
        }

        public final Builder challenge(AVChallenge challenge) {
            Intrinsics.checkNotNullParameter(challenge, "challenge");
            this.config.setChallenge(challenge);
            return this;
        }

        public final Builder commerceModel(CommerceModel commerceModel) {
            if (commerceModel == null) {
                return this;
            }
            this.config.setCommerceModel(commerceModel);
            return this;
        }

        public final Builder composerParam(ComposerParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.config.setComposerParams(param);
            return this;
        }

        @Deprecated(message = "mv 已下线")
        public final Builder isTextAudioMvTemplate(Boolean bool) {
            if (bool != null) {
                bool.booleanValue();
                this.config.setTextAudioMvTemplate(bool);
            }
            return this;
        }

        public final Builder launchFlag(int i) {
            this.config.setLaunchFlag(Integer.valueOf(i));
            return this;
        }

        public final Builder mediaInfo(MediaInfo mediaInfo) {
            Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
            this.config.setMediaInfo(mediaInfo);
            return this;
        }

        public final Builder nickname(String nickname) {
            Intrinsics.checkNotNullParameter(nickname, "nickname");
            this.config.setNickname(nickname);
            return this;
        }

        public final Builder nonCommerceAnchor(Anchor anchor) {
            if (anchor == null) {
                return this;
            }
            this.config.setNonCommerceAnchor(anchor);
            return this;
        }

        public final Builder originTextOpenNew(boolean z) {
            this.config.setOriginTextOpenNew(Boolean.valueOf(z));
            return this;
        }

        public final Builder requestCode(int i) {
            this.config.setRequestCode(Integer.valueOf(i));
            return this;
        }

        @Deprecated(message = "mv 已下线")
        public final Builder textAudioMvTemplateEffect(Effect effect) {
            if (effect == null) {
                return this;
            }
            this.config.setTextAudioMVEffect(effect);
            return this;
        }

        public final Builder textHashtagList(List<String> list) {
            if (list == null) {
                return this;
            }
            this.config.getTextHashTagList().addAll(list);
            return this;
        }

        public final Builder useComposer(boolean z) {
            this.config.setUseComposer(Boolean.valueOf(z));
            return this;
        }

        public final Builder usernumber(String usernumber) {
            Intrinsics.checkNotNullParameter(usernumber, "usernumber");
            this.config.setUsernumber(usernumber);
            return this;
        }

        public final Builder challenges(List<? extends AVChallenge> challenges) {
            Intrinsics.checkNotNullParameter(challenges, "challenges");
            List<? extends AVChallenge> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(challenges);
            if (listFilterNotNull != null && !listFilterNotNull.isEmpty()) {
                this.config.setChallenges(listFilterNotNull);
                return this;
            }
            return this;
        }

        @Deprecated(message = "mv 已下线")
        public final Builder textAudioMvTemplateExtraInfo(String[] strArr) {
            List listFilterNotNull;
            if (strArr != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArr)) != null && !listFilterNotNull.isEmpty()) {
                this.config.setTextAudioMVExtraInfo((String[]) listFilterNotNull.toArray(new String[0]));
                return this;
            }
            return this;
        }

        public final Builder musicInfo(String str, MusicModel musicModel) {
            if (str == null && musicModel == null) {
                return this;
            }
            this.config.setMusicModel(musicModel);
            this.config.setMusicPath(str);
            return this;
        }

        public final Builder publishNoLanding(Boolean bool, String str) {
            this.config.setPublishNoLanding(bool);
            this.config.setPublishNoLandingSchema(str);
            return this;
        }

        public final Builder activityInformation(String str, String str2, Integer num) {
            if ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && ((str == null || StringsKt__StringsKt.isBlank(str)) && num == null)) {
                return this;
            }
            this.config.setActivityMobJson(str);
            this.config.setActivityExtraJson(str2);
            this.config.setActivityVideoType(num);
            return this;
        }
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final Integer getActivityVideoType() {
        return this.activityVideoType;
    }

    public final AVChallenge getChallenge() {
        return this.challenge;
    }

    public final List<AVChallenge> getChallenges() {
        return this.challenges;
    }

    public final CommerceModel getCommerceModel() {
        return this.commerceModel;
    }

    public final ComposerParam getComposerParams() {
        return this.composerParams;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getDiaryActivity() {
        return this.diaryActivity;
    }

    public final boolean getDisableMusicModule() {
        return this.disableMusicModule;
    }

    public final boolean getDownloadMediaPicType() {
        return this.downloadMediaPicType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getHashTagForPlaceholder() {
        return this.hashTagForPlaceholder;
    }

    public final String getImportMusicId() {
        return this.importMusicId;
    }

    public final int getInitType() {
        return this.initType;
    }

    public final Integer getLaunchFlag() {
        return this.launchFlag;
    }

    public final Integer getLiteActivityRedPacketType() {
        return this.liteActivityRedPacketType;
    }

    public final MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public final MusicModel getMusicModel() {
        return this.musicModel;
    }

    public final String getMusicPath() {
        return this.musicPath;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final Anchor getNonCommerceAnchor() {
        return this.nonCommerceAnchor;
    }

    public final boolean getNotAddHashSticker() {
        return this.notAddHashSticker;
    }

    public final Function1<Integer, Unit> getOnFinish() {
        return this.onFinish;
    }

    public final String getOriginTextEffectId() {
        return this.originTextEffectId;
    }

    public final Boolean getOriginTextOpenNew() {
        return this.originTextOpenNew;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final Boolean getPublishNoLanding() {
        return this.publishNoLanding;
    }

    public final String getPublishNoLandingSchema() {
        return this.publishNoLandingSchema;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final Boolean getRemoteVideoCanSkipUpload() {
        return this.remoteVideoCanSkipUpload;
    }

    public final Integer getRequestCode() {
        return this.requestCode;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootway() {
        return this.shootway;
    }

    public final String getStickerIdFromIM() {
        return this.stickerIdFromIM;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final Effect getTextAudioMVEffect() {
        return this.textAudioMVEffect;
    }

    public final String[] getTextAudioMVExtraInfo() {
        return this.textAudioMVExtraInfo;
    }

    public final ArrayList<String> getTextHashTagList() {
        return this.textHashTagList;
    }

    public final UnModifyPublishParams getUnModifyPublishParams() {
        return this.unModifyPublishParams;
    }

    public final Boolean getUseComposer() {
        return this.useComposer;
    }

    public final String getUsernumber() {
        return this.usernumber;
    }

    public final String getVideoRemoteVid() {
        return this.videoRemoteVid;
    }

    public final Boolean isTextAudioMvTemplate() {
        return this.isTextAudioMvTemplate;
    }

    public final boolean hasActivityInformation() {
        String str;
        String str2 = this.activityMobJson;
        if ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && (((str = this.activityExtraJson) == null || StringsKt__StringsKt.isBlank(str)) && this.activityVideoType == null && this.publishNoLanding == null && this.nonCommerceAnchor == null)) {
            return false;
        }
        return true;
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityMobJson(String str) {
        this.activityMobJson = str;
    }

    public final void setActivityVideoType(Integer num) {
        this.activityVideoType = num;
    }

    public final void setChallenge(AVChallenge aVChallenge) {
        this.challenge = aVChallenge;
    }

    public final void setChallenges(List<? extends AVChallenge> list) {
        this.challenges = list;
    }

    public final void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public final void setComposerParams(ComposerParam composerParam) {
        this.composerParams = composerParam;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setDiaryActivity(String str) {
        this.diaryActivity = str;
    }

    public final void setDisableMusicModule(boolean z) {
        this.disableMusicModule = z;
    }

    public final void setDownloadMediaPicType(boolean z) {
        this.downloadMediaPicType = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setHashTagForPlaceholder(String str) {
        this.hashTagForPlaceholder = str;
    }

    public final void setImportMusicId(String str) {
        this.importMusicId = str;
    }

    public final void setInitType(int i) {
        this.initType = i;
    }

    public final void setLaunchFlag(Integer num) {
        this.launchFlag = num;
    }

    public final void setLiteActivityRedPacketType(Integer num) {
        this.liteActivityRedPacketType = num;
    }

    public final void setMediaInfo(MediaInfo mediaInfo) {
        this.mediaInfo = mediaInfo;
    }

    public final void setMusicModel(MusicModel musicModel) {
        this.musicModel = musicModel;
    }

    public final void setMusicPath(String str) {
        this.musicPath = str;
    }

    public final void setNonCommerceAnchor(Anchor anchor) {
        this.nonCommerceAnchor = anchor;
    }

    public final void setNotAddHashSticker(boolean z) {
        this.notAddHashSticker = z;
    }

    public final void setOnFinish(Function1<? super Integer, Unit> function1) {
        this.onFinish = function1;
    }

    public final void setOriginTextEffectId(String str) {
        this.originTextEffectId = str;
    }

    public final void setOriginTextOpenNew(Boolean bool) {
        this.originTextOpenNew = bool;
    }

    public final void setPlaceholder(String str) {
        this.placeholder = str;
    }

    public final void setPublishNoLanding(Boolean bool) {
        this.publishNoLanding = bool;
    }

    public final void setPublishNoLandingSchema(String str) {
        this.publishNoLandingSchema = str;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setRemoteVideoCanSkipUpload(Boolean bool) {
        this.remoteVideoCanSkipUpload = bool;
    }

    public final void setRequestCode(Integer num) {
        this.requestCode = num;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootway(String str) {
        this.shootway = str;
    }

    public final void setStickerIdFromIM(String str) {
        this.stickerIdFromIM = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskKey(String str) {
        this.taskKey = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setTextAudioMVEffect(Effect effect) {
        this.textAudioMVEffect = effect;
    }

    public final void setTextAudioMVExtraInfo(String[] strArr) {
        this.textAudioMVExtraInfo = strArr;
    }

    public final void setTextAudioMvTemplate(Boolean bool) {
        this.isTextAudioMvTemplate = bool;
    }

    public final void setUnModifyPublishParams(UnModifyPublishParams unModifyPublishParams) {
        this.unModifyPublishParams = unModifyPublishParams;
    }

    public final void setUseComposer(Boolean bool) {
        this.useComposer = bool;
    }

    public final void setVideoRemoteVid(String str) {
        this.videoRemoteVid = str;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setUsernumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.usernumber = str;
    }
}
