package com.ss.android.ugc.aweme.profile.tab.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.PostUnreadNoticeInfo;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.PostReachModule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class WeakPostAwemeList {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("collection_weak_post")
    public List<WeakPostAwemeStruct> collectionWeakPostAwemeList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("need_force_refresh")
    public boolean needForceRefresh;

    @SerializedName("status_code")
    public Integer statusCode = 0;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("time_list")
    public List<String> timeList;

    @SerializedName("post_unread_notice_info")
    public List<PostUnreadNoticeInfo> unreadNoticeInfoList;

    @SerializedName("weak_post")
    public List<WeakPostAwemeStruct> weakPostAwemeList;

    public static final class WeakPostAwemeStruct {

        @SerializedName("aweme_id")
        public String awemeId;

        @SerializedName("creator_diagnose")
        public CreatorDiagnoseSturct creatorDiagnose;

        @SerializedName("desc")
        public String desc;

        @SerializedName("digg_count")
        public Long diggCount;

        @SerializedName("play_count")
        public Long playCount;

        @SerializedName("post_reach_module")
        public PostReachModule postReachModule;

        public final WeakPostAwemeStruct copy(String str, String str2, Long l, Long l2, PostReachModule postReachModule, CreatorDiagnoseSturct creatorDiagnoseSturct) {
            return new WeakPostAwemeStruct(str, str2, l, l2, postReachModule, creatorDiagnoseSturct);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WeakPostAwemeStruct)) {
                return false;
            }
            WeakPostAwemeStruct weakPostAwemeStruct = (WeakPostAwemeStruct) obj;
            return Intrinsics.areEqual(this.awemeId, weakPostAwemeStruct.awemeId) && Intrinsics.areEqual(this.desc, weakPostAwemeStruct.desc) && Intrinsics.areEqual(this.playCount, weakPostAwemeStruct.playCount) && Intrinsics.areEqual(this.diggCount, weakPostAwemeStruct.diggCount) && Intrinsics.areEqual(this.postReachModule, weakPostAwemeStruct.postReachModule) && Intrinsics.areEqual(this.creatorDiagnose, weakPostAwemeStruct.creatorDiagnose);
        }

        public int hashCode() {
            String str = this.awemeId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l = this.playCount;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.diggCount;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            PostReachModule postReachModule = this.postReachModule;
            int iHashCode5 = (iHashCode4 + (postReachModule == null ? 0 : postReachModule.hashCode())) * 31;
            CreatorDiagnoseSturct creatorDiagnoseSturct = this.creatorDiagnose;
            return iHashCode5 + (creatorDiagnoseSturct != null ? creatorDiagnoseSturct.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WeakPostAwemeStruct(awemeId=");
            sb.append(this.awemeId);
            sb.append(", desc=");
            sb.append(this.desc);
            sb.append(", playCount=");
            sb.append(this.playCount);
            sb.append(", diggCount=");
            sb.append(this.diggCount);
            sb.append(", postReachModule=");
            sb.append(this.postReachModule);
            sb.append(", creatorDiagnose=");
            sb.append(this.creatorDiagnose);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAwemeId() {
            return this.awemeId;
        }

        public final CreatorDiagnoseSturct getCreatorDiagnose() {
            return this.creatorDiagnose;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final Long getDiggCount() {
            return this.diggCount;
        }

        public final Long getPlayCount() {
            return this.playCount;
        }

        public final PostReachModule getPostReachModule() {
            return this.postReachModule;
        }

        public WeakPostAwemeStruct() {
            this("", "", 0L, 0L, null, null);
        }

        public final void setAwemeId(String str) {
            this.awemeId = str;
        }

        public final void setCreatorDiagnose(CreatorDiagnoseSturct creatorDiagnoseSturct) {
            this.creatorDiagnose = creatorDiagnoseSturct;
        }

        public final void setDesc(String str) {
            this.desc = str;
        }

        public final void setDiggCount(Long l) {
            this.diggCount = l;
        }

        public final void setPlayCount(Long l) {
            this.playCount = l;
        }

        public final void setPostReachModule(PostReachModule postReachModule) {
            this.postReachModule = postReachModule;
        }

        public WeakPostAwemeStruct(String str, String str2, Long l, Long l2, PostReachModule postReachModule, CreatorDiagnoseSturct creatorDiagnoseSturct) {
            this.awemeId = str;
            this.desc = str2;
            this.playCount = l;
            this.diggCount = l2;
            this.postReachModule = postReachModule;
            this.creatorDiagnose = creatorDiagnoseSturct;
        }
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final List<WeakPostAwemeStruct> getCollectionWeakPostAwemeList() {
        return this.collectionWeakPostAwemeList;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final boolean getNeedForceRefresh() {
        return this.needForceRefresh;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<String> getTimeList() {
        return this.timeList;
    }

    public final List<PostUnreadNoticeInfo> getUnreadNoticeInfoList() {
        return this.unreadNoticeInfoList;
    }

    public final List<WeakPostAwemeStruct> getWeakPostAwemeList() {
        return this.weakPostAwemeList;
    }

    public final boolean hasNoticeInfo() {
        boolean z;
        List<PostUnreadNoticeInfo> list = this.unreadNoticeInfoList;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean isEmpty() {
        List<WeakPostAwemeStruct> list = this.weakPostAwemeList;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public final int size() {
        List<WeakPostAwemeStruct> list = this.weakPostAwemeList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setCollectionWeakPostAwemeList(List<WeakPostAwemeStruct> list) {
        this.collectionWeakPostAwemeList = list;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setNeedForceRefresh(boolean z) {
        this.needForceRefresh = z;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setTimeList(List<String> list) {
        this.timeList = list;
    }

    public final void setUnreadNoticeInfoList(List<PostUnreadNoticeInfo> list) {
        this.unreadNoticeInfoList = list;
    }

    public final void setWeakPostAwemeList(List<WeakPostAwemeStruct> list) {
        this.weakPostAwemeList = list;
    }
}
