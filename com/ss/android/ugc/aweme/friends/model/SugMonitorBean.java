package com.ss.android.ugc.aweme.friends.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SugMonitorBean {
    public String groupId;
    public String imprId;
    public String queryId;
    public String rawQuery;
    public String sugSessionId;
    public String userTag;
    public String wordContent;
    public String wordPosition;
    public String wordsNum;

    public final SugMonitorBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new SugMonitorBean(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SugMonitorBean)) {
            return false;
        }
        SugMonitorBean sugMonitorBean = (SugMonitorBean) obj;
        return Intrinsics.areEqual(this.imprId, sugMonitorBean.imprId) && Intrinsics.areEqual(this.queryId, sugMonitorBean.queryId) && Intrinsics.areEqual(this.rawQuery, sugMonitorBean.rawQuery) && Intrinsics.areEqual(this.sugSessionId, sugMonitorBean.sugSessionId) && Intrinsics.areEqual(this.groupId, sugMonitorBean.groupId) && Intrinsics.areEqual(this.wordContent, sugMonitorBean.wordContent) && Intrinsics.areEqual(this.wordPosition, sugMonitorBean.wordPosition) && Intrinsics.areEqual(this.wordsNum, sugMonitorBean.wordsNum) && Intrinsics.areEqual(this.userTag, sugMonitorBean.userTag);
    }

    public int hashCode() {
        String str = this.imprId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.queryId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rawQuery;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sugSessionId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.wordContent;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.wordPosition;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.wordsNum;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.userTag;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SugMonitorBean(imprId=");
        sb.append(this.imprId);
        sb.append(", queryId=");
        sb.append(this.queryId);
        sb.append(", rawQuery=");
        sb.append(this.rawQuery);
        sb.append(", sugSessionId=");
        sb.append(this.sugSessionId);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", wordContent=");
        sb.append(this.wordContent);
        sb.append(", wordPosition=");
        sb.append(this.wordPosition);
        sb.append(", wordsNum=");
        sb.append(this.wordsNum);
        sb.append(", userTag=");
        sb.append(this.userTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getImprId() {
        return this.imprId;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final String getRawQuery() {
        return this.rawQuery;
    }

    public final String getSugSessionId() {
        return this.sugSessionId;
    }

    public final String getUserTag() {
        return this.userTag;
    }

    public final String getWordContent() {
        return this.wordContent;
    }

    public final String getWordPosition() {
        return this.wordPosition;
    }

    public final String getWordsNum() {
        return this.wordsNum;
    }

    public SugMonitorBean() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }

    public final void setRawQuery(String str) {
        this.rawQuery = str;
    }

    public final void setSugSessionId(String str) {
        this.sugSessionId = str;
    }

    public final void setUserTag(String str) {
        this.userTag = str;
    }

    public final void setWordContent(String str) {
        this.wordContent = str;
    }

    public final void setWordPosition(String str) {
        this.wordPosition = str;
    }

    public final void setWordsNum(String str) {
        this.wordsNum = str;
    }

    public SugMonitorBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.imprId = str;
        this.queryId = str2;
        this.rawQuery = str3;
        this.sugSessionId = str4;
        this.groupId = str5;
        this.wordContent = str6;
        this.wordPosition = str7;
        this.wordsNum = str8;
        this.userTag = str9;
    }
}
