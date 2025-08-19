package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SafeInfoNoticeMsg {

    @SerializedName("args")
    public final SafeInfoNoticeMsgArgs args;

    @SerializedName("has_notice")
    public final boolean has_notice;

    @SerializedName("highlight")
    public final List<SafeInfoNoticeMsgHighlight> highlight;

    @SerializedName("notice")
    public final String notice;

    @SerializedName("notice_id")
    public final Long noticeId;

    @SerializedName("notice_model")
    public final String noticeModel;

    @SerializedName("notice_tag")
    public final String noticeTag;

    @SerializedName("notice_type")
    public final String noticeType;

    @SerializedName("scheme")
    public final String scheme;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeInfoNoticeMsg)) {
            return false;
        }
        SafeInfoNoticeMsg safeInfoNoticeMsg = (SafeInfoNoticeMsg) obj;
        return Intrinsics.areEqual(this.notice, safeInfoNoticeMsg.notice) && Intrinsics.areEqual(this.args, safeInfoNoticeMsg.args) && Intrinsics.areEqual(this.highlight, safeInfoNoticeMsg.highlight) && this.has_notice == safeInfoNoticeMsg.has_notice && Intrinsics.areEqual(this.noticeId, safeInfoNoticeMsg.noticeId) && Intrinsics.areEqual(this.noticeType, safeInfoNoticeMsg.noticeType) && Intrinsics.areEqual(this.scheme, safeInfoNoticeMsg.scheme) && Intrinsics.areEqual(this.noticeModel, safeInfoNoticeMsg.noticeModel) && Intrinsics.areEqual(this.noticeTag, safeInfoNoticeMsg.noticeTag);
    }

    public final int hashCode() {
        String str = this.notice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SafeInfoNoticeMsgArgs safeInfoNoticeMsgArgs = this.args;
        int iHashCode2 = (iHashCode + (safeInfoNoticeMsgArgs == null ? 0 : safeInfoNoticeMsgArgs.hashCode())) * 31;
        List<SafeInfoNoticeMsgHighlight> list = this.highlight;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.has_notice ? 1231 : 1237)) * 31;
        Long l = this.noticeId;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.noticeType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scheme;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.noticeModel;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.noticeTag;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SafeInfoNoticeMsg(notice=");
        sb.append(this.notice);
        sb.append(", args=");
        sb.append(this.args);
        sb.append(", highlight=");
        sb.append(this.highlight);
        sb.append(", has_notice=");
        sb.append(this.has_notice);
        sb.append(", noticeId=");
        sb.append(this.noticeId);
        sb.append(", noticeType=");
        sb.append(this.noticeType);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", noticeModel=");
        sb.append(this.noticeModel);
        sb.append(", noticeTag=");
        sb.append(this.noticeTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SafeInfoNoticeMsg(String str, SafeInfoNoticeMsgArgs safeInfoNoticeMsgArgs, List<SafeInfoNoticeMsgHighlight> list, boolean z, Long l, String str2, String str3, String str4, String str5) {
        this.notice = str;
        this.args = safeInfoNoticeMsgArgs;
        this.highlight = list;
        this.has_notice = z;
        this.noticeId = l;
        this.noticeType = str2;
        this.scheme = str3;
        this.noticeModel = str4;
        this.noticeTag = str5;
    }
}
