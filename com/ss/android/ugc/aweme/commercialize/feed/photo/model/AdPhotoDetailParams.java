package com.ss.android.ugc.aweme.commercialize.feed.photo.model;

import X.C1672980tWn;
import android.graphics.Bitmap;
import com.bytedance.android.page_params.base.BasePageData;

/* loaded from: classes28.dex */
public final class AdPhotoDetailParams extends BasePageData {
    public static final C1672980tWn Companion = new Object() { // from class: X.0tWn
    };
    public boolean autoPlayMusic = true;
    public boolean autoPlaySlides;
    public String awemeId;
    public Bitmap bitmap;
    public int bottomTabHeight;
    public String enterMethod;
    public String eventType;
    public boolean longDescExpanded;
    public Integer pageType;
    public String playerKey;
    public int slidesPosition;
    public int statusBarHeight;

    public final boolean getAutoPlayMusic() {
        return this.autoPlayMusic;
    }

    public final boolean getAutoPlaySlides() {
        return this.autoPlaySlides;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final int getBottomTabHeight() {
        return this.bottomTabHeight;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final boolean getLongDescExpanded() {
        return this.longDescExpanded;
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final String getPlayerKey() {
        return this.playerKey;
    }

    public final int getSlidesPosition() {
        return this.slidesPosition;
    }

    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    public final void setAutoPlayMusic(boolean z) {
        this.autoPlayMusic = z;
    }

    public final void setAutoPlaySlides(boolean z) {
        this.autoPlaySlides = z;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setBottomTabHeight(int i) {
        this.bottomTabHeight = i;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setLongDescExpanded(boolean z) {
        this.longDescExpanded = z;
    }

    public final void setPageType(Integer num) {
        this.pageType = num;
    }

    public final void setPlayerKey(String str) {
        this.playerKey = str;
    }

    public final void setSlidesPosition(int i) {
        this.slidesPosition = i;
    }

    public final void setStatusBarHeight(int i) {
        this.statusBarHeight = i;
    }
}
