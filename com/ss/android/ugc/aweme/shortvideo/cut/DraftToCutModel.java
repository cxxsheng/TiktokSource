package com.ss.android.ugc.aweme.shortvideo.cut;

import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes11.dex */
public final class DraftToCutModel implements Serializable {
    public int allowDownloadSetting;
    public List<AVChallenge> challenges;
    public int commentSetting;
    public CommerceModel commerceModel;
    public DefaultSelectStickerPoi defaultSelectStickerPoi;
    public int downloadSetting;
    public int isPrivate;
    public POIModel poiModel;
    public StickerChallenge stickerChallenge;
    public List<? extends TextExtraStruct> structList;
    public String title;

    public final int getAllowDownloadSetting() {
        return this.allowDownloadSetting;
    }

    public final List<AVChallenge> getChallenges() {
        return this.challenges;
    }

    public final int getCommentSetting() {
        return this.commentSetting;
    }

    public final CommerceModel getCommerceModel() {
        return this.commerceModel;
    }

    public final DefaultSelectStickerPoi getDefaultSelectStickerPoi() {
        return this.defaultSelectStickerPoi;
    }

    public final int getDownloadSetting() {
        return this.downloadSetting;
    }

    public final POIModel getPoiModel() {
        return this.poiModel;
    }

    public final StickerChallenge getStickerChallenge() {
        return this.stickerChallenge;
    }

    public final List<TextExtraStruct> getStructList() {
        return this.structList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int isPrivate() {
        return this.isPrivate;
    }

    public final void setAllowDownloadSetting(int i) {
        this.allowDownloadSetting = i;
    }

    public final void setChallenges(List<AVChallenge> list) {
        this.challenges = list;
    }

    public final void setCommentSetting(int i) {
        this.commentSetting = i;
    }

    public final void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public final void setDefaultSelectStickerPoi(DefaultSelectStickerPoi defaultSelectStickerPoi) {
        this.defaultSelectStickerPoi = defaultSelectStickerPoi;
    }

    public final void setDownloadSetting(int i) {
        this.downloadSetting = i;
    }

    public final void setPoiModel(POIModel pOIModel) {
        this.poiModel = pOIModel;
    }

    public final void setPrivate(int i) {
        this.isPrivate = i;
    }

    public final void setStickerChallenge(StickerChallenge stickerChallenge) {
        this.stickerChallenge = stickerChallenge;
    }

    public final void setStructList(List<? extends TextExtraStruct> list) {
        this.structList = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
