package com.ss.android.ugc.aweme.follow.presenter;

import X.C1024430cek;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.model.live.VSEpisodeStruct;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.camera.sdk.bean.Mode;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class FollowFeed extends BaseFlowFeed {

    @SerializedName("guide_special_follow_status")
    public int SpecialFollowGuideStatus;

    @SerializedName("live_avoid_global_pendant")
    public boolean avoidFeedPendant;

    @SerializedName("aweme")
    public Aweme aweme;
    public long blockFavoriteTime;

    @SerializedName("comment_list")
    public List<Comment> commentList;

    @SerializedName("disable_deduplicate")
    public boolean disableDeduplicate;
    public List<String> favoriteIds;

    @SerializedName("favorite_list")
    public List<Aweme> favorites;

    @SerializedName(UGCMonitor.TYPE_FEED_COMMENTL)
    public FeedCommentStruct feedComment;

    @SerializedName("xdays_guide_mark")
    public int feedCreateTime;

    @SerializedName("feed_type")
    public int feedType;

    @SerializedName("follow_feed_scene_type")
    public int followFeedSceneType;
    public boolean isAidLocal;
    public boolean isFromFollowCache;

    @SerializedName("is_from_sort")
    public boolean isFromSort;

    @SerializedName("is_place_item")
    public boolean isPlaceItem;

    @SerializedName("is_recommend_interested_item")
    public boolean isRecommendInterestedItem;

    @SerializedName("item_type")
    public int itemType;
    public C1024430cek lastViewData;

    @SerializedName("count")
    public int likeCount;

    @SerializedName("like_list")
    public List<User> likeList;
    public boolean mIsMomentStyle;
    public User mRecommendUser;

    @SerializedName("quick_comment_type")
    public int quickCommentType;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("cell_room")
    public RoomFeedCellStruct roomStruct;

    @SerializedName("shown_on_other_pages")
    public int shownOnOtherPages;

    @SerializedName("unread_count")
    public int unreadCount;

    @SerializedName("user")
    public List<User> user;

    @SerializedName("variety_video")
    public VSEpisodeStruct vsEpisode;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public boolean needUpdateComment() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public Aweme getAweme() {
        return this.aweme;
    }

    public long getBlockFavoriteTime() {
        return this.blockFavoriteTime;
    }

    public List<String> getFavoriteIds() {
        return this.favoriteIds;
    }

    public List<Aweme> getFavorites() {
        return this.favorites;
    }

    public FeedCommentStruct getFeedComment() {
        return this.feedComment;
    }

    public int getFeedCreateTime() {
        return this.feedCreateTime;
    }

    public int getFollowFeedSceneType() {
        return this.followFeedSceneType;
    }

    public int getItemType() {
        return this.itemType;
    }

    public C1024430cek getLastViewData() {
        return this.lastViewData;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public List<User> getLikeList() {
        return this.likeList;
    }

    public int getQuickCommentType() {
        return this.quickCommentType;
    }

    public String getRecommendReason() {
        return this.recommendReason;
    }

    public User getRecommendUser() {
        return this.mRecommendUser;
    }

    public RoomFeedCellStruct getRoomStruct() {
        return this.roomStruct;
    }

    public int getShownOnOtherPages() {
        return this.shownOnOtherPages;
    }

    public int getSpecialFollowGuideStatus() {
        return this.SpecialFollowGuideStatus;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public List<User> getUser() {
        return this.user;
    }

    public VSEpisodeStruct getVsEpisode() {
        return this.vsEpisode;
    }

    public boolean isAidLocal() {
        return this.isAidLocal;
    }

    public boolean isAvoidFeedPendant() {
        return this.avoidFeedPendant;
    }

    public boolean isDisableDeduplicate() {
        return this.disableDeduplicate;
    }

    public boolean isFromFollowCache() {
        return this.isFromFollowCache;
    }

    public boolean isFromSort() {
        return this.isFromSort;
    }

    public boolean isMomentStyle() {
        return this.mIsMomentStyle;
    }

    public boolean isPlaceItem() {
        return this.isPlaceItem;
    }

    public boolean isRecommendInterestedItem() {
        return this.isRecommendInterestedItem;
    }

    public FollowFeed() {
        this.unreadCount = -1;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public List<Comment> getCommentList() {
        Aweme aweme;
        if (this.commentList == null || (aweme = this.aweme) == null || !aweme.getAwemeControl().canShowComment()) {
            this.commentList = new ArrayList();
        }
        return this.commentList;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        int i = this.feedType;
        if (i != -1) {
            if (i != 6) {
                if (i != 8) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return i;
                            }
                            return Mode.BOKEH;
                        }
                        return 65281;
                    }
                    return 65280;
                }
                return 65304;
            }
            return 65303;
        }
        return 65288;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setBlockFavoriteTime(long j) {
        this.blockFavoriteTime = j;
    }

    public void setFavoriteIds(List<String> list) {
        this.favoriteIds = list;
    }

    public void setFavorites(List<Aweme> list) {
        this.favorites = list;
    }

    public void setFeedComment(FeedCommentStruct feedCommentStruct) {
        this.feedComment = feedCommentStruct;
    }

    public void setFeedCreateTime(int i) {
        this.feedCreateTime = i;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
        this.feedType = i;
    }

    public void setFollowFeedSceneType(int i) {
        this.followFeedSceneType = i;
    }

    public void setFromFollowCache(boolean z) {
        this.isFromFollowCache = z;
    }

    public void setFromSort(boolean z) {
        this.isFromSort = z;
    }

    public void setIsAidLocal(boolean z) {
        this.isAidLocal = z;
    }

    public void setIsMomentStyle(boolean z) {
        this.mIsMomentStyle = z;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    public void setLastViewData(C1024430cek c1024430cek) {
        this.lastViewData = c1024430cek;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public void setLikeList(List<User> list) {
        this.likeList = list;
    }

    public void setPlaceItem(boolean z) {
        this.isPlaceItem = z;
    }

    public void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public void setRecommendUser(User user) {
        this.mRecommendUser = user;
    }

    public void setRoomStruct(RoomFeedCellStruct roomFeedCellStruct) {
        this.roomStruct = roomFeedCellStruct;
    }

    public void setShownOnOtherPages(int i) {
        this.shownOnOtherPages = i;
    }

    public void setSpecialFollowGuideStatus(int i) {
        this.SpecialFollowGuideStatus = i;
    }

    public void setUnreadCount(int i) {
        this.unreadCount = i;
    }

    public void setUser(List<User> list) {
        this.user = list;
    }

    public static FollowFeed createLastWatchHistoryItem(C1024430cek c1024430cek) {
        FollowFeed followFeed = new FollowFeed();
        followFeed.setFeedType(Mode.VIDEO_SUPERNIGHT);
        followFeed.setLastViewData(c1024430cek);
        return followFeed;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setCommentList(List<Comment> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.commentList = list;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed, X.InterfaceC1331780keT
    public void setRequestId(String str) {
        super.setRequestId(str);
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
    }

    public FollowFeed(Aweme aweme) {
        this.unreadCount = -1;
        this.feedType = 65280;
        this.aweme = aweme;
        this.itemType = -1;
        this.commentList = new ArrayList();
    }
}
