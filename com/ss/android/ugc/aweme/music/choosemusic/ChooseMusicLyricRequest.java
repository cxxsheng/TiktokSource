package com.ss.android.ugc.aweme.music.choosemusic;

import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicLyricRequest implements Serializable {
    public String cancelToast;
    public String challengeId;
    public String contentSource;
    public String contentType;
    public String creationId;
    public int cutLimit;
    public String draftId;
    public String enterFrom;
    public boolean isAutoLoop;
    public String isCommercial;
    public boolean isLoopSwitchOn;
    public Boolean isPhotoMode;
    public boolean isPhotoMvMode;
    public String label;
    public Integer photographAlbumType;
    public String position;
    public MusicBuzModel selectMusic;
    public int selectMusicStart;
    public int shootMode;
    public String shootWay;
    public boolean showTip;
    public Serializable style;
    public boolean supportManuallySetMusicLoop;
    public int veDuration;
    public boolean canCancel = true;
    public String title = "选择音乐";
    public int musicChooseType = 1;
    public String zipUri = "";

    public final boolean getCanCancel() {
        return this.canCancel;
    }

    public final String getCancelToast() {
        return this.cancelToast;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final int getCutLimit() {
        return this.cutLimit;
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getMusicChooseType() {
        return this.musicChooseType;
    }

    public final Integer getPhotographAlbumType() {
        return this.photographAlbumType;
    }

    public final String getPosition() {
        return this.position;
    }

    public final MusicBuzModel getSelectMusic() {
        return this.selectMusic;
    }

    public final int getSelectMusicStart() {
        return this.selectMusicStart;
    }

    public final int getShootMode() {
        return this.shootMode;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowTip() {
        return this.showTip;
    }

    public final Serializable getStyle() {
        return this.style;
    }

    public final boolean getSupportManuallySetMusicLoop() {
        return this.supportManuallySetMusicLoop;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVeDuration() {
        return this.veDuration;
    }

    public final String getZipUri() {
        return this.zipUri;
    }

    public final boolean isAutoLoop() {
        return this.isAutoLoop;
    }

    public final String isCommercial() {
        return this.isCommercial;
    }

    public final boolean isLoopSwitchOn() {
        return this.isLoopSwitchOn;
    }

    public final Boolean isPhotoMode() {
        return this.isPhotoMode;
    }

    public final boolean isPhotoMvMode() {
        return this.isPhotoMvMode;
    }

    public final void setAutoLoop(boolean z) {
        this.isAutoLoop = z;
    }

    public final void setCanCancel(boolean z) {
        this.canCancel = z;
    }

    public final void setCancelToast(String str) {
        this.cancelToast = str;
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setCommercial(String str) {
        this.isCommercial = str;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setCutLimit(int i) {
        this.cutLimit = i;
    }

    public final void setDraftId(String str) {
        this.draftId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLoopSwitchOn(boolean z) {
        this.isLoopSwitchOn = z;
    }

    public final void setMusicChooseType(int i) {
        this.musicChooseType = i;
    }

    public final void setPhotoMode(Boolean bool) {
        this.isPhotoMode = bool;
    }

    public final void setPhotoMvMode(boolean z) {
        this.isPhotoMvMode = z;
    }

    public final void setPhotographAlbumType(Integer num) {
        this.photographAlbumType = num;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setSelectMusic(MusicBuzModel musicBuzModel) {
        this.selectMusic = musicBuzModel;
    }

    public final void setSelectMusicStart(int i) {
        this.selectMusicStart = i;
    }

    public final void setShootMode(int i) {
        this.shootMode = i;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShowTip(boolean z) {
        this.showTip = z;
    }

    public final void setStyle(Serializable serializable) {
        this.style = serializable;
    }

    public final void setSupportManuallySetMusicLoop(boolean z) {
        this.supportManuallySetMusicLoop = z;
    }

    public final void setVeDuration(int i) {
        this.veDuration = i;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setZipUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zipUri = str;
    }
}
