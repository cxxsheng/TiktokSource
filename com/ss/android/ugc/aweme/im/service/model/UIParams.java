package com.ss.android.ugc.aweme.im.service.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class UIParams implements Serializable {
    public String authorLeftStr;
    public String authorRightStr;
    public boolean canShowCamera;
    public boolean canShowClear;
    public boolean canShowDescriptionView;
    public boolean canShowSmallEmojiBtn;
    public boolean canShowStaticEmoji;
    public UrlModel coverUrlModel;
    public String editHintStr;
    public String editTextStr;
    public boolean isCoverAvatar;
    public String showName;

    public final String getAuthorLeftStr() {
        return this.authorLeftStr;
    }

    public final String getAuthorRightStr() {
        return this.authorRightStr;
    }

    public final boolean getCanShowCamera() {
        return this.canShowCamera;
    }

    public final boolean getCanShowClear() {
        return this.canShowClear;
    }

    public final boolean getCanShowDescriptionView() {
        return this.canShowDescriptionView;
    }

    public final boolean getCanShowSmallEmojiBtn() {
        return this.canShowSmallEmojiBtn;
    }

    public final boolean getCanShowStaticEmoji() {
        return this.canShowStaticEmoji;
    }

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final String getEditHintStr() {
        return this.editHintStr;
    }

    public final String getEditTextStr() {
        return this.editTextStr;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final boolean isCoverAvatar() {
        return this.isCoverAvatar;
    }

    public UIParams() {
        this.authorLeftStr = "私信回复";
        this.authorRightStr = "的视频";
        this.editHintStr = "发送私信";
        this.canShowStaticEmoji = true;
        this.canShowSmallEmojiBtn = true;
        this.canShowDescriptionView = true;
    }

    public final void setAuthorLeftStr(String str) {
        this.authorLeftStr = str;
    }

    public final void setAuthorRightStr(String str) {
        this.authorRightStr = str;
    }

    public final void setCanShowCamera(boolean z) {
        this.canShowCamera = z;
    }

    public final void setCanShowClear(boolean z) {
        this.canShowClear = z;
    }

    public final void setCanShowDescriptionView(boolean z) {
        this.canShowDescriptionView = z;
    }

    public final void setCanShowSmallEmojiBtn(boolean z) {
        this.canShowSmallEmojiBtn = z;
    }

    public final void setCanShowStaticEmoji(boolean z) {
        this.canShowStaticEmoji = z;
    }

    public final void setCoverAvatar(boolean z) {
        this.isCoverAvatar = z;
    }

    public final void setCoverUrlModel(UrlModel urlModel) {
        this.coverUrlModel = urlModel;
    }

    public final void setEditHintStr(String str) {
        this.editHintStr = str;
    }

    public final void setEditTextStr(String str) {
        this.editTextStr = str;
    }

    public final void setShowName(String str) {
        this.showName = str;
    }

    public UIParams(UrlModel urlModel, String str, String str2, String str3) {
        this.editHintStr = "发送私信";
        this.canShowStaticEmoji = true;
        this.canShowSmallEmojiBtn = true;
        this.canShowDescriptionView = true;
        this.coverUrlModel = urlModel;
        this.authorLeftStr = str;
        this.showName = str2;
        this.authorRightStr = str3;
    }
}
