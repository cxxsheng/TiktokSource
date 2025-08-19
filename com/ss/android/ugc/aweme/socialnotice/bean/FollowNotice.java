package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes33.dex */
public class FollowNotice {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_source")
    public int contentSource;
    public transient List<UserItem> coverStructList;

    @SerializedName("detail")
    public FollowNoticeDetail followNoticeDetail;

    @SerializedName("from")
    public String from;

    @SerializedName("from_pre")
    public String fromPre;

    @SerializedName("greet_msg")
    public String greetMsg;

    @SerializedName("inspire_info")
    public RedPacketInfo redPacketInfo;

    @SerializedName("relation_label")
    public RelationDynamicLabel relationLabel;

    @SerializedName("show_follow_btn")
    public boolean showFollowBtn;

    @SerializedName("from_user")
    public User user;

    public String getContent() {
        return this.content;
    }

    public int getContentSource() {
        return this.contentSource;
    }

    public List<UserItem> getCoverStructList() {
        return this.coverStructList;
    }

    public FollowNoticeDetail getFollowNoticeDetail() {
        return this.followNoticeDetail;
    }

    public String getFrom() {
        return this.from;
    }

    public String getFromPre() {
        return this.fromPre;
    }

    public RedPacketInfo getRedPacketInfo() {
        return this.redPacketInfo;
    }

    public RelationDynamicLabel getRelationLabel() {
        return this.relationLabel;
    }

    public User getUser() {
        return this.user;
    }

    public boolean isShowFollowBtn() {
        return this.showFollowBtn;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FollowNotice m978clone() {
        User userM949clone;
        FollowNotice followNotice = new FollowNotice();
        User user = this.user;
        if (user == null) {
            userM949clone = null;
        } else {
            userM949clone = user.m949clone();
        }
        followNotice.user = userM949clone;
        followNotice.content = this.content;
        followNotice.relationLabel = this.relationLabel;
        followNotice.followNoticeDetail = this.followNoticeDetail;
        followNotice.from = this.from;
        followNotice.fromPre = this.fromPre;
        followNotice.contentSource = this.contentSource;
        followNotice.redPacketInfo = this.redPacketInfo;
        followNotice.showFollowBtn = this.showFollowBtn;
        return followNotice;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setContentSource(int i) {
        this.contentSource = i;
    }

    public void setCoverStructList(List<UserItem> list) {
        this.coverStructList = list;
    }

    public void setFollowNoticeDetail(FollowNoticeDetail followNoticeDetail) {
        this.followNoticeDetail = followNoticeDetail;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setFromPre(String str) {
        this.fromPre = str;
    }

    public void setRedPacketInfo(RedPacketInfo redPacketInfo) {
        this.redPacketInfo = redPacketInfo;
    }

    public void setRelationLabel(RelationDynamicLabel relationDynamicLabel) {
        this.relationLabel = relationDynamicLabel;
    }

    public void setShowFollowBtn(boolean z) {
        this.showFollowBtn = z;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
