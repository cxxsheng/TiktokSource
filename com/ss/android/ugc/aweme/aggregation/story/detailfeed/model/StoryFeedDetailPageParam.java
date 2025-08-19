package com.ss.android.ugc.aweme.aggregation.story.detailfeed.model;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes24.dex */
public final class StoryFeedDetailPageParam extends DetailFeedParam {
    public int animType;
    public Bundle bundle;
    public String circleSource;
    public Long clickEntryTimestamp;
    public int colorRingReadStatus;
    public String commentCid;
    public String enterMethod;
    public String enterType;
    public int headCount;
    public String insertedAwemeId;
    public boolean interceptPull2Leave;
    public String isBackToMessage;
    public boolean isFromDiggNotice;
    public boolean isFromMomentTab;
    public Integer pageType;
    public String shootEnterFrom;
    public boolean shouldOpenVisitorPanel;
    public Integer source;
    public String userId;
    public Long userTimestamp;

    public final int getAnimType() {
        return this.animType;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final String getCircleSource() {
        return this.circleSource;
    }

    public final Long getClickEntryTimestamp() {
        return this.clickEntryTimestamp;
    }

    public final int getColorRingReadStatus() {
        return this.colorRingReadStatus;
    }

    public final String getCommentCid() {
        return this.commentCid;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterType() {
        return this.enterType;
    }

    public final int getHeadCount() {
        return this.headCount;
    }

    public final String getInsertedAwemeId() {
        return this.insertedAwemeId;
    }

    public final boolean getInterceptPull2Leave() {
        return this.interceptPull2Leave;
    }

    public final Integer getPageType() {
        return this.pageType;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final boolean getShouldOpenVisitorPanel() {
        return this.shouldOpenVisitorPanel;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Long getUserTimestamp() {
        return this.userTimestamp;
    }

    public final String isBackToMessage() {
        return this.isBackToMessage;
    }

    public final boolean isFromDiggNotice() {
        return this.isFromDiggNotice;
    }

    public final boolean isFromMomentTab() {
        return this.isFromMomentTab;
    }

    public StoryFeedDetailPageParam() {
        setPageType(35000);
        this.source = 1;
        this.pageType = 35000;
    }

    public final void setAnimType(int i) {
        this.animType = i;
    }

    public final void setBackToMessage(String str) {
        this.isBackToMessage = str;
    }

    public final void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public final void setCircleSource(String str) {
        this.circleSource = str;
    }

    public final void setClickEntryTimestamp(Long l) {
        this.clickEntryTimestamp = l;
    }

    public final void setColorRingReadStatus(int i) {
        this.colorRingReadStatus = i;
    }

    public final void setCommentCid(String str) {
        this.commentCid = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterType(String str) {
        this.enterType = str;
    }

    public final void setFromDiggNotice(boolean z) {
        this.isFromDiggNotice = z;
    }

    public final void setFromMomentTab(boolean z) {
        this.isFromMomentTab = z;
    }

    public final void setHeadCount(int i) {
        this.headCount = i;
    }

    public final void setInsertedAwemeId(String str) {
        this.insertedAwemeId = str;
    }

    public final void setInterceptPull2Leave(boolean z) {
        this.interceptPull2Leave = z;
    }

    public final void setPageType(Integer num) {
        this.pageType = num;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShouldOpenVisitorPanel(boolean z) {
        this.shouldOpenVisitorPanel = z;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserTimestamp(Long l) {
        this.userTimestamp = l;
    }
}
