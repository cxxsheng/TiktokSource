package com.ss.android.ugc.aweme.interaction.api.browserecord.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BrowseRecordListDialogParams implements Serializable {
    public String aid;
    public long browseCount;
    public final String browsePanelTitlePre;
    public String browseRecordStatus;
    public final String enterFrom;
    public final boolean fromViewerHead;
    public final String insertUserList;
    public final boolean isDialogStyle;
    public final boolean isStory;
    public final Boolean needFilterMoreAction;
    public Boolean needResetFooterView;
    public final String noticeAccountType;
    public long playUvCount;
    public final String previousPage;
    public final Boolean shouldShowDiggActive;

    public final BrowseRecordListDialogParams copy(String str, long j, String str2, String str3, boolean z, boolean z2, String str4, String str5, String enterFrom, boolean z3, long j2, Boolean bool, Boolean bool2, Boolean bool3, String str6) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new BrowseRecordListDialogParams(str, j, str2, str3, z, z2, str4, str5, enterFrom, z3, j2, bool, bool2, bool3, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseRecordListDialogParams)) {
            return false;
        }
        BrowseRecordListDialogParams browseRecordListDialogParams = (BrowseRecordListDialogParams) obj;
        return Intrinsics.areEqual(this.aid, browseRecordListDialogParams.aid) && this.browseCount == browseRecordListDialogParams.browseCount && Intrinsics.areEqual(this.browseRecordStatus, browseRecordListDialogParams.browseRecordStatus) && Intrinsics.areEqual(this.previousPage, browseRecordListDialogParams.previousPage) && this.isDialogStyle == browseRecordListDialogParams.isDialogStyle && this.isStory == browseRecordListDialogParams.isStory && Intrinsics.areEqual(this.insertUserList, browseRecordListDialogParams.insertUserList) && Intrinsics.areEqual(this.noticeAccountType, browseRecordListDialogParams.noticeAccountType) && Intrinsics.areEqual(this.enterFrom, browseRecordListDialogParams.enterFrom) && this.fromViewerHead == browseRecordListDialogParams.fromViewerHead && this.playUvCount == browseRecordListDialogParams.playUvCount && Intrinsics.areEqual(this.shouldShowDiggActive, browseRecordListDialogParams.shouldShowDiggActive) && Intrinsics.areEqual(this.needResetFooterView, browseRecordListDialogParams.needResetFooterView) && Intrinsics.areEqual(this.needFilterMoreAction, browseRecordListDialogParams.needFilterMoreAction) && Intrinsics.areEqual(this.browsePanelTitlePre, browseRecordListDialogParams.browsePanelTitlePre);
    }

    public int hashCode() {
        String str = this.aid;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.browseCount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.browseRecordStatus;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previousPage;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isDialogStyle ? 1231 : 1237)) * 31) + (this.isStory ? 1231 : 1237)) * 31;
        String str4 = this.insertUserList;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.noticeAccountType;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.enterFrom.hashCode()) * 31) + (this.fromViewerHead ? 1231 : 1237)) * 31;
        long j2 = this.playUvCount;
        int i2 = (iHashCode5 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Boolean bool = this.shouldShowDiggActive;
        int iHashCode6 = (i2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.needResetFooterView;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.needFilterMoreAction;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str6 = this.browsePanelTitlePre;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "BrowseRecordListDialogParams(aid=" + this.aid + ", browseCount=" + this.browseCount + ", browseRecordStatus=" + this.browseRecordStatus + ", previousPage=" + this.previousPage + ", isDialogStyle=" + this.isDialogStyle + ", isStory=" + this.isStory + ", insertUserList=" + this.insertUserList + ", noticeAccountType=" + this.noticeAccountType + ", enterFrom=" + this.enterFrom + ", fromViewerHead=" + this.fromViewerHead + ", playUvCount=" + this.playUvCount + ", shouldShowDiggActive=" + this.shouldShowDiggActive + ", needResetFooterView=" + this.needResetFooterView + ", needFilterMoreAction=" + this.needFilterMoreAction + ", browsePanelTitlePre=" + this.browsePanelTitlePre + ')';
    }

    public final String getAid() {
        return this.aid;
    }

    public final long getBrowseCount() {
        return this.browseCount;
    }

    public final String getBrowsePanelTitlePre() {
        return this.browsePanelTitlePre;
    }

    public final String getBrowseRecordStatus() {
        return this.browseRecordStatus;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getFromViewerHead() {
        return this.fromViewerHead;
    }

    public final String getInsertUserList() {
        return this.insertUserList;
    }

    public final Boolean getNeedFilterMoreAction() {
        return this.needFilterMoreAction;
    }

    public final Boolean getNeedResetFooterView() {
        return this.needResetFooterView;
    }

    public final String getNoticeAccountType() {
        return this.noticeAccountType;
    }

    public final long getPlayUvCount() {
        return this.playUvCount;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Boolean getShouldShowDiggActive() {
        return this.shouldShowDiggActive;
    }

    public final boolean isDialogStyle() {
        return this.isDialogStyle;
    }

    public final boolean isStory() {
        return this.isStory;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setBrowseCount(long j) {
        this.browseCount = j;
    }

    public final void setBrowseRecordStatus(String str) {
        this.browseRecordStatus = str;
    }

    public final void setNeedResetFooterView(Boolean bool) {
        this.needResetFooterView = bool;
    }

    public final void setPlayUvCount(long j) {
        this.playUvCount = j;
    }

    public BrowseRecordListDialogParams(String str, long j, String str2, String str3, boolean z, boolean z2, String str4, String str5, String enterFrom, boolean z3, long j2, Boolean bool, Boolean bool2, Boolean bool3, String str6) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.aid = str;
        this.browseCount = j;
        this.browseRecordStatus = str2;
        this.previousPage = str3;
        this.isDialogStyle = z;
        this.isStory = z2;
        this.insertUserList = str4;
        this.noticeAccountType = str5;
        this.enterFrom = enterFrom;
        this.fromViewerHead = z3;
        this.playUvCount = j2;
        this.shouldShowDiggActive = bool;
        this.needResetFooterView = bool2;
        this.needFilterMoreAction = bool3;
        this.browsePanelTitlePre = str6;
    }
}
