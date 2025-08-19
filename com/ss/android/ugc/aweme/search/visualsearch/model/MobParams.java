package com.ss.android.ugc.aweme.search.visualsearch.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MobParams implements Serializable {
    public final String authorId;
    public final String enterFrom;
    public final String enterFromSecond;
    public final String groupId;
    public final MobType mobType;
    public final String pageType;
    public final String previousPage;
    public final String rawPic;
    public final String searchCoord;
    public final String searchEntranceStyle;
    public final String searchFrom;
    public final String searchId;
    public final String searchKeyword;

    public final MobParams copy(MobType mobType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String pageType, String searchEntranceStyle, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(searchEntranceStyle, "searchEntranceStyle");
        return new MobParams(mobType, str, str2, str3, str4, str5, str6, str7, pageType, searchEntranceStyle, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobParams)) {
            return false;
        }
        MobParams mobParams = (MobParams) obj;
        return this.mobType == mobParams.mobType && Intrinsics.areEqual(this.enterFrom, mobParams.enterFrom) && Intrinsics.areEqual(this.enterFromSecond, mobParams.enterFromSecond) && Intrinsics.areEqual(this.rawPic, mobParams.rawPic) && Intrinsics.areEqual(this.searchId, mobParams.searchId) && Intrinsics.areEqual(this.searchKeyword, mobParams.searchKeyword) && Intrinsics.areEqual(this.groupId, mobParams.groupId) && Intrinsics.areEqual(this.authorId, mobParams.authorId) && Intrinsics.areEqual(this.pageType, mobParams.pageType) && Intrinsics.areEqual(this.searchEntranceStyle, mobParams.searchEntranceStyle) && Intrinsics.areEqual(this.searchCoord, mobParams.searchCoord) && Intrinsics.areEqual(this.previousPage, mobParams.previousPage) && Intrinsics.areEqual(this.searchFrom, mobParams.searchFrom);
    }

    public int hashCode() {
        int iHashCode = this.mobType.hashCode() * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterFromSecond;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rawPic;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.searchKeyword;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.authorId;
        int iHashCode8 = (((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.pageType.hashCode()) * 31) + this.searchEntranceStyle.hashCode()) * 31;
        String str8 = this.searchCoord;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.previousPage;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.searchFrom;
        return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "MobParams(mobType=" + this.mobType + ", enterFrom=" + this.enterFrom + ", enterFromSecond=" + this.enterFromSecond + ", rawPic=" + this.rawPic + ", searchId=" + this.searchId + ", searchKeyword=" + this.searchKeyword + ", groupId=" + this.groupId + ", authorId=" + this.authorId + ", pageType=" + this.pageType + ", searchEntranceStyle=" + this.searchEntranceStyle + ", searchCoord=" + this.searchCoord + ", previousPage=" + this.previousPage + ", searchFrom=" + this.searchFrom + ')';
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final MobType getMobType() {
        return this.mobType;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getRawPic() {
        return this.rawPic;
    }

    public final String getSearchCoord() {
        return this.searchCoord;
    }

    public final String getSearchEntranceStyle() {
        return this.searchEntranceStyle;
    }

    public final String getSearchFrom() {
        return this.searchFrom;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public MobParams(MobType mobType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String pageType, String searchEntranceStyle, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(mobType, "mobType");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(searchEntranceStyle, "searchEntranceStyle");
        this.mobType = mobType;
        this.enterFrom = str;
        this.enterFromSecond = str2;
        this.rawPic = str3;
        this.searchId = str4;
        this.searchKeyword = str5;
        this.groupId = str6;
        this.authorId = str7;
        this.pageType = pageType;
        this.searchEntranceStyle = searchEntranceStyle;
        this.searchCoord = str8;
        this.previousPage = str9;
        this.searchFrom = str10;
    }
}
