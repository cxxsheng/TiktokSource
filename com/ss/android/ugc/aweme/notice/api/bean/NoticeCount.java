package com.ss.android.ugc.aweme.notice.api.bean;

import X.C14LD;
import X.C2236501CYr;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeCount {

    @SerializedName("hint_bubble")
    public C2236501CYr bubbleStruct;

    @SerializedName("cf_count")
    public int cf_count;

    @SerializedName("not_high_value_or_recent_follow_live_count")
    public int commonLiveCount;

    @SerializedName("component_id")
    public String componentId;

    @SerializedName(alternate = {"c"}, value = "count")
    public int count;
    public int deleteNoticeType;

    @SerializedName(alternate = {"ds"}, value = "demote_state")
    public int demoteState;

    @SerializedName(alternate = {"dc"}, value = "dot_count")
    public int dotCount;

    @SerializedName("duration")
    public int duration;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C14LD extra;

    @SerializedName("friend_apply_count")
    public int friendApplyCount;
    public boolean fromLocal;

    @SerializedName(alternate = {"g"}, value = "group")
    public int group;

    @SerializedName("high_value_or_recent_follow_live_count")
    public int highValueLiveCount;

    @SerializedName("high_value_update_count")
    public int highValueVideoCount;

    @SerializedName("hint_count")
    public int hintCnt;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("insert_aweme_ids")
    public List<String> insertAwemeIds;

    @SerializedName("insert_room_ids")
    public List<String> insertRoomsIds;

    @SerializedName("interactive_show_type")
    public int interactiveShowType;

    @SerializedName(alternate = {"l"}, value = "latest_time")
    public Long latestTime;
    public int noticeCountPullType;

    @SerializedName("notice_name")
    public String noticeName;
    public int realCount;

    @SerializedName(alternate = {"sc"}, value = "show_scope")
    public int showScope;

    @SerializedName(alternate = {"s"}, value = "show_type")
    public int showType;

    @SerializedName("sk2_cf_count")
    public int sk2CfCount;
    public int source;

    @SerializedName("special_follow_cnt")
    public int specialFollowCount;

    @SerializedName("special_follow_sky_light_strategy")
    public int specialFollowSkylightStrategy;

    @SerializedName("style")
    public int style;

    public final NoticeCount copy(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19, int i20, int i21, boolean z, int i22) {
        return new NoticeCount(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, i19, i20, i21, z, i22);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeCount)) {
            return false;
        }
        NoticeCount noticeCount = (NoticeCount) obj;
        return this.count == noticeCount.count && this.group == noticeCount.group && this.cf_count == noticeCount.cf_count && Intrinsics.areEqual(this.extra, noticeCount.extra) && this.showType == noticeCount.showType && Intrinsics.areEqual(this.latestTime, noticeCount.latestTime) && this.interactiveShowType == noticeCount.interactiveShowType && this.noticeCountPullType == noticeCount.noticeCountPullType && this.dotCount == noticeCount.dotCount && Intrinsics.areEqual(this.insertAwemeIds, noticeCount.insertAwemeIds) && Intrinsics.areEqual(this.insertRoomsIds, noticeCount.insertRoomsIds) && this.highValueLiveCount == noticeCount.highValueLiveCount && this.commonLiveCount == noticeCount.commonLiveCount && this.highValueVideoCount == noticeCount.highValueVideoCount && this.specialFollowSkylightStrategy == noticeCount.specialFollowSkylightStrategy && this.sk2CfCount == noticeCount.sk2CfCount && this.specialFollowCount == noticeCount.specialFollowCount && this.style == noticeCount.style && this.hintCnt == noticeCount.hintCnt && Intrinsics.areEqual(this.hintText, noticeCount.hintText) && this.duration == noticeCount.duration && Intrinsics.areEqual(this.noticeName, noticeCount.noticeName) && this.showScope == noticeCount.showScope && this.demoteState == noticeCount.demoteState && Intrinsics.areEqual(this.componentId, noticeCount.componentId) && Intrinsics.areEqual(this.bubbleStruct, noticeCount.bubbleStruct) && this.friendApplyCount == noticeCount.friendApplyCount && this.deleteNoticeType == noticeCount.deleteNoticeType && this.realCount == noticeCount.realCount && this.fromLocal == noticeCount.fromLocal && this.source == noticeCount.source;
    }

    public int hashCode() {
        int i = ((((this.count * 31) + this.group) * 31) + this.cf_count) * 31;
        C14LD c14ld = this.extra;
        int iHashCode = (((i + (c14ld == null ? 0 : c14ld.hashCode())) * 31) + this.showType) * 31;
        Long l = this.latestTime;
        int iHashCode2 = (((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.interactiveShowType) * 31) + this.noticeCountPullType) * 31) + this.dotCount) * 31;
        List<String> list = this.insertAwemeIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.insertRoomsIds;
        int iHashCode4 = (((((((((((((((((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.highValueLiveCount) * 31) + this.commonLiveCount) * 31) + this.highValueVideoCount) * 31) + this.specialFollowSkylightStrategy) * 31) + this.sk2CfCount) * 31) + this.specialFollowCount) * 31) + this.style) * 31) + this.hintCnt) * 31;
        String str = this.hintText;
        int iHashCode5 = (((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + this.duration) * 31;
        String str2 = this.noticeName;
        int iHashCode6 = (((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.showScope) * 31) + this.demoteState) * 31;
        String str3 = this.componentId;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C2236501CYr c2236501CYr = this.bubbleStruct;
        return ((((((((((iHashCode7 + (c2236501CYr != null ? c2236501CYr.hashCode() : 0)) * 31) + this.friendApplyCount) * 31) + this.deleteNoticeType) * 31) + this.realCount) * 31) + (this.fromLocal ? 1231 : 1237)) * 31) + this.source;
    }

    public final C2236501CYr getBubbleStruct() {
        return this.bubbleStruct;
    }

    public final int getCf_count() {
        return this.cf_count;
    }

    public final int getCommonLiveCount() {
        return this.commonLiveCount;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getDeleteNoticeType() {
        return this.deleteNoticeType;
    }

    public final int getDemoteState() {
        return this.demoteState;
    }

    public final int getDotCount() {
        return this.dotCount;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final C14LD getExtra() {
        return this.extra;
    }

    public final int getFriendApplyCount() {
        return this.friendApplyCount;
    }

    public final boolean getFromLocal() {
        return this.fromLocal;
    }

    public final int getGroup() {
        return this.group;
    }

    public final int getHighValueLiveCount() {
        return this.highValueLiveCount;
    }

    public final int getHighValueVideoCount() {
        return this.highValueVideoCount;
    }

    public final int getHintCnt() {
        return this.hintCnt;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final List<String> getInsertAwemeIds() {
        return this.insertAwemeIds;
    }

    public final List<String> getInsertRoomsIds() {
        return this.insertRoomsIds;
    }

    public final int getInteractiveShowType() {
        return this.interactiveShowType;
    }

    public final Long getLatestTime() {
        return this.latestTime;
    }

    public final int getNoticeCountPullType() {
        return this.noticeCountPullType;
    }

    public final String getNoticeName() {
        return this.noticeName;
    }

    public final int getRealCount() {
        return this.realCount;
    }

    public final int getShowScope() {
        return this.showScope;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final int getSk2CfCount() {
        return this.sk2CfCount;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getSpecialFollowCount() {
        return this.specialFollowCount;
    }

    public final int getSpecialFollowSkylightStrategy() {
        return this.specialFollowSkylightStrategy;
    }

    public final int getStyle() {
        return this.style;
    }

    public NoticeCount() {
        this(0, 0, 0, null, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i) {
        this(i, 0, 0, null, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2) {
        this(i, i2, 0, null, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, i19, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19, int i20) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, i19, i20, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19, int i20, int i21) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, i19, i20, i21, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19, int i20, int i21, boolean z) {
        this(i, i2, i3, c14ld, i4, l, i5, i6, i7, list, list2, i8, i9, i10, i11, i12, i13, i14, i15, str, i16, str2, i17, i18, str3, c2236501CYr, i19, i20, i21, z, -1);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(g:");
        sb.append(this.group);
        sb.append(", c:");
        sb.append(this.count);
        sb.append(", dc:");
        sb.append(this.dotCount);
        sb.append(", s:");
        sb.append(this.showType);
        sb.append(", t:");
        sb.append(this.latestTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NoticeCount clone() {
        return new NoticeCount(this.count, this.group, this.cf_count, this.extra, this.showType, this.latestTime, this.interactiveShowType, this.noticeCountPullType, this.dotCount, this.insertAwemeIds, this.insertRoomsIds, this.highValueLiveCount, this.commonLiveCount, this.highValueVideoCount, this.specialFollowSkylightStrategy, this.sk2CfCount, this.specialFollowCount, this.style, this.hintCnt, this.hintText, this.duration, this.noticeName, this.showScope, this.demoteState, this.componentId, this.bubbleStruct, this.friendApplyCount, this.deleteNoticeType, this.realCount, this.fromLocal, this.source);
    }

    public final void setBubbleStruct(C2236501CYr c2236501CYr) {
        this.bubbleStruct = c2236501CYr;
    }

    public final void setCf_count(int i) {
        this.cf_count = i;
    }

    public final void setCommonLiveCount(int i) {
        this.commonLiveCount = i;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setDeleteNoticeType(int i) {
        this.deleteNoticeType = i;
    }

    public final void setDemoteState(int i) {
        this.demoteState = i;
    }

    public final void setDotCount(int i) {
        this.dotCount = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setExtra(C14LD c14ld) {
        this.extra = c14ld;
    }

    public final void setFriendApplyCount(int i) {
        this.friendApplyCount = i;
    }

    public final void setFromLocal(boolean z) {
        this.fromLocal = z;
    }

    public final void setGroup(int i) {
        this.group = i;
    }

    public final void setHighValueLiveCount(int i) {
        this.highValueLiveCount = i;
    }

    public final void setHighValueVideoCount(int i) {
        this.highValueVideoCount = i;
    }

    public final void setHintCnt(int i) {
        this.hintCnt = i;
    }

    public final void setHintText(String str) {
        this.hintText = str;
    }

    public final void setInsertAwemeIds(List<String> list) {
        this.insertAwemeIds = list;
    }

    public final void setInsertRoomsIds(List<String> list) {
        this.insertRoomsIds = list;
    }

    public final void setInteractiveShowType(int i) {
        this.interactiveShowType = i;
    }

    public final void setLatestTime(Long l) {
        this.latestTime = l;
    }

    public final void setNoticeCountPullType(int i) {
        this.noticeCountPullType = i;
    }

    public final void setNoticeName(String str) {
        this.noticeName = str;
    }

    public final void setRealCount(int i) {
        this.realCount = i;
    }

    public final void setShowScope(int i) {
        this.showScope = i;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setSk2CfCount(int i) {
        this.sk2CfCount = i;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setSpecialFollowCount(int i) {
        this.specialFollowCount = i;
    }

    public final void setSpecialFollowSkylightStrategy(int i) {
        this.specialFollowSkylightStrategy = i;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public NoticeCount(int i, int i2, int i3) {
        this(i, i2, i3, null, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld) {
        this(i, i2, i3, c14ld, 1, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4) {
        this(i, i2, i3, c14ld, i4, 0L, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l) {
        this(i, i2, i3, c14ld, i4, l, 2, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5) {
        this(i, i2, i3, c14ld, i4, l, i5, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, "", 0, 0, "", null, 0, 0, 0, false, -1);
    }

    public NoticeCount(int i, int i2, int i3, C14LD c14ld, int i4, Long l, int i5, int i6, int i7, List<String> list, List<String> list2, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, String str, int i16, String str2, int i17, int i18, String str3, C2236501CYr c2236501CYr, int i19, int i20, int i21, boolean z, int i22) {
        this.count = i;
        this.group = i2;
        this.cf_count = i3;
        this.extra = c14ld;
        this.showType = i4;
        this.latestTime = l;
        this.interactiveShowType = i5;
        this.noticeCountPullType = i6;
        this.dotCount = i7;
        this.insertAwemeIds = list;
        this.insertRoomsIds = list2;
        this.highValueLiveCount = i8;
        this.commonLiveCount = i9;
        this.highValueVideoCount = i10;
        this.specialFollowSkylightStrategy = i11;
        this.sk2CfCount = i12;
        this.specialFollowCount = i13;
        this.style = i14;
        this.hintCnt = i15;
        this.hintText = str;
        this.duration = i16;
        this.noticeName = str2;
        this.showScope = i17;
        this.demoteState = i18;
        this.componentId = str3;
        this.bubbleStruct = c2236501CYr;
        this.friendApplyCount = i19;
        this.deleteNoticeType = i20;
        this.realCount = i21;
        this.fromLocal = z;
        this.source = i22;
    }
}
