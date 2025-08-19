package com.ss.android.ugc.aweme.notice.api.bean;

import X.AnonymousClass1576;
import X.C037S;
import X.C205116157v;
import X.InterfaceC205118157x;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.notification.sidebar.SceneNoticeCount;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeList extends BaseResponse implements InterfaceC205118157x {

    @SerializedName("check_count_groups")
    public List<Integer> checkCountGroups;

    @SerializedName("follow_feed_item_ids")
    public List<String> followFeedItemIds;

    @SerializedName("follow_tab_channel_count")
    public List<AnonymousClass1576> followTabChannelCounts;

    @SerializedName("interactive_group")
    public List<C205116157v> groupList;

    @SerializedName("is_follow_data_limited")
    public boolean isFollowDataLimited;

    @SerializedName("is_room_data_limited")
    public boolean isRoomDataLimited;

    @SerializedName("notice_count")
    public List<NoticeCount> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("follow_sort_no_data_reason")
    public Integer noDataReason;
    public int pullType;
    public int responseFrom;

    @SerializedName("notice_count_v2")
    public List<SceneNoticeCount> sceneItems;

    @SerializedName("template_count")
    public C037S templateCount;
    public int version;

    public final List<Integer> getCheckCountGroups() {
        return this.checkCountGroups;
    }

    public final List<String> getFollowFeedItemIds() {
        return this.followFeedItemIds;
    }

    public final List<AnonymousClass1576> getFollowTabChannelCounts() {
        return this.followTabChannelCounts;
    }

    public final List<C205116157v> getGroupList() {
        return this.groupList;
    }

    public final List<NoticeCount> getItems() {
        return this.items;
    }

    @Override // X.InterfaceC205118157x
    public int getListVersion() {
        return this.version;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final Integer getNoDataReason() {
        return this.noDataReason;
    }

    public final int getPullType() {
        return this.pullType;
    }

    public final int getResponseFrom() {
        return this.responseFrom;
    }

    public final List<SceneNoticeCount> getSceneItems() {
        return this.sceneItems;
    }

    @Override // X.InterfaceC205118157x
    public int getSocialCountPullType() {
        return this.pullType;
    }

    public final C037S getTemplateCount() {
        return this.templateCount;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean isFollowDataLimited() {
        return this.isFollowDataLimited;
    }

    public final boolean isRoomDataLimited() {
        return this.isRoomDataLimited;
    }

    public NoticeList() {
        this(null, null, null, null, null, null, null, false, false, null, null);
    }

    public final void setCheckCountGroups(List<Integer> list) {
        this.checkCountGroups = list;
    }

    public final void setFollowDataLimited(boolean z) {
        this.isFollowDataLimited = z;
    }

    public final void setFollowFeedItemIds(List<String> list) {
        this.followFeedItemIds = list;
    }

    public final void setFollowTabChannelCounts(List<AnonymousClass1576> list) {
        this.followTabChannelCounts = list;
    }

    public final void setGroupList(List<C205116157v> list) {
        this.groupList = list;
    }

    public final void setItems(List<NoticeCount> list) {
        this.items = list;
    }

    @Override // X.InterfaceC205118157x
    public void setListVersion(int i) {
        this.version = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setNoDataReason(Integer num) {
        this.noDataReason = num;
    }

    public final void setPullType(int i) {
        this.pullType = i;
    }

    public final void setResponseFrom(int i) {
        this.responseFrom = i;
    }

    public final void setRoomDataLimited(boolean z) {
        this.isRoomDataLimited = z;
    }

    public final void setSceneItems(List<SceneNoticeCount> list) {
        this.sceneItems = list;
    }

    public final void setTemplateCount(C037S c037s) {
        this.templateCount = c037s;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public void setSocialCountPullType(int i) {
        this.pullType = this.pullType;
    }

    public final int sumCount(int... groups) {
        int count;
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<NoticeCount> list = this.items;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (NoticeCount noticeCount : list) {
            if (ArraysKt___ArraysKt.contains(groups, noticeCount.getGroup())) {
                if (noticeCount.getGroup() != PlatformAbility.LIZIZ.getSocialNotice().LJLLLL() && noticeCount.getGroup() != 3) {
                    count = noticeCount.getCount();
                } else {
                    int iMax = Math.max(i, noticeCount.getCount());
                    count = iMax - i;
                    i = iMax;
                }
            } else {
                count = 0;
            }
            arrayList.add(Integer.valueOf(count));
        }
        return CollectionsKt___CollectionsKt.sumOfInt(arrayList);
    }

    public NoticeList(List<NoticeCount> list, List<SceneNoticeCount> list2, LogPbBean logPbBean, List<C205116157v> list3, List<AnonymousClass1576> list4, List<String> list5, Integer num, boolean z, boolean z2, C037S c037s, List<Integer> list6) {
        this.items = list;
        this.sceneItems = list2;
        this.logPb = logPbBean;
        this.groupList = list3;
        this.followTabChannelCounts = list4;
        this.followFeedItemIds = list5;
        this.noDataReason = num;
        this.isFollowDataLimited = z;
        this.isRoomDataLimited = z2;
        this.templateCount = c037s;
        this.checkCountGroups = list6;
        this.version = -1;
    }
}
