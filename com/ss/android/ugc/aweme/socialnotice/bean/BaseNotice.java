package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C01JO;
import X.C205137158q;
import X.C2240441Cfn;
import X.C2240851CgS;
import X.C2240861CgT;
import X.C2240871CgU;
import X.C2242301Cin;
import X.C266290AOy;
import X.C269090AZs;
import X.C709902j8;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes44.dex */
public class BaseNotice {
    public static final int CREATOR = 62;

    @SerializedName("migrate_notice")
    public C01JO accountMigrateNotice;

    @SerializedName("at")
    public AtMe atMe;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public CommentNotice commentNotice;

    @SerializedName("compat_tip")
    public CompatTipStruct compatTipStruct;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("digg")
    public DiggNotice diggNotice;

    @SerializedName("disable_info")
    public C2240441Cfn disableInfo;
    public Map<String, Object> disableKeysMap;

    @SerializedName("follow")
    public FollowNotice followNotice;

    @SerializedName("general_notice")
    public C205137158q generalNoticeStruct;

    @SerializedName("has_read")
    public boolean hasRead;

    @SerializedName("interactive_biz_id")
    public Long interactiveBizId;

    @SerializedName("interactive_notice")
    public C2242301Cin interactiveGeneralNoticeStruct;
    public transient boolean isUnRead;

    @SerializedName("item_disable")
    public boolean itemDisable;

    @SerializedName("landing_group")
    public int landingGroup;
    public transient long lastReadTime;
    public LogPbBean logPbBean;

    @SerializedName("forward")
    public C2240871CgU mForwardNotice;
    public HashMap<String, String> mMobParams;

    @SerializedName("view_notice")
    public ViewNoticeStruct mViewNotice;

    @SerializedName("nid")
    public String nid;

    @SerializedName("notice_disable")
    public boolean noticeDisable;

    @SerializedName("notice_from")
    public int noticeFrom;

    @SerializedName("notice_pinned")
    public int noticePinned;

    @SerializedName("read_time")
    public Long readTime;

    @SerializedName("recommend_notice")
    public C2240851CgS recommendNoticeStruct;

    @SerializedName("object_id")
    public String refId;

    @SerializedName("shop")
    public C266290AOy shopNotice;
    public int showingPosition;

    @SerializedName("type")
    public int type;
    public int unReadCount;

    @SerializedName("urge")
    public UrgeNotice urgeNotice;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("vcd_auth_status")
    public int vcdAuthStatus;

    @SerializedName("visitor_notice")
    public C2240861CgT visitorNoticeStruct;

    @SerializedName("vote_notice")
    public VoteNotice voteNotice;

    @SerializedName("xs_notice")
    public C269090AZs xsStruct;
    public transient int timeLineType = -1;
    public transient int clientOrder = -1;
    public transient String loadMethod = "update";

    public C01JO getAccountMigrateNotice() {
        return this.accountMigrateNotice;
    }

    public AtMe getAtMe() {
        return this.atMe;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public CommentNotice getCommentNotice() {
        return this.commentNotice;
    }

    public CompatTipStruct getCompatTipStruct() {
        return this.compatTipStruct;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public DiggNotice getDiggNotice() {
        return this.diggNotice;
    }

    public C2240441Cfn getDisableInfo() {
        return this.disableInfo;
    }

    public FollowNotice getFollowNotice() {
        return this.followNotice;
    }

    public C2240871CgU getForwardNotice() {
        return this.mForwardNotice;
    }

    public C205137158q getGeneralNoticeStruct() {
        return this.generalNoticeStruct;
    }

    public Long getInteractiveBizId() {
        return this.interactiveBizId;
    }

    public C2242301Cin getInteractiveGeneralNoticeStruct() {
        return this.interactiveGeneralNoticeStruct;
    }

    public long getLastReadTime() {
        return this.lastReadTime;
    }

    public String getNid() {
        return this.nid;
    }

    public int getNoticeFrom() {
        return this.noticeFrom;
    }

    public C2240851CgS getRecommendNoticeStruct() {
        return this.recommendNoticeStruct;
    }

    public String getRefId() {
        return this.refId;
    }

    public C266290AOy getShopNotice() {
        return this.shopNotice;
    }

    public int getShowingPosition() {
        return this.showingPosition;
    }

    public int getType() {
        return this.type;
    }

    public int getUnReadCount() {
        return this.unReadCount;
    }

    public UrgeNotice getUrgeNotice() {
        return this.urgeNotice;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getVcdAuthStatus() {
        return this.vcdAuthStatus;
    }

    public ViewNoticeStruct getViewNotice() {
        return this.mViewNotice;
    }

    public C2240861CgT getVisitorNoticeStruct() {
        return this.visitorNoticeStruct;
    }

    public VoteNotice getVoteNotice() {
        return this.voteNotice;
    }

    public boolean isItemDisable() {
        return this.itemDisable;
    }

    public boolean isNoticeDisable() {
        return this.noticeDisable;
    }

    public HashMap<String, String> getMobParams() {
        if (this.mMobParams == null) {
            this.mMobParams = new HashMap<>();
        }
        return this.mMobParams;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.nid});
    }

    public boolean isBookCommentNotice() {
        if (this.type == 529) {
            return true;
        }
        return false;
    }

    public boolean isBookDiggNotice() {
        if (this.type == 528) {
            return true;
        }
        return false;
    }

    public String getLabelText() {
        DiggNotice diggNotice = this.diggNotice;
        if (diggNotice != null) {
            return diggNotice.getLabelText();
        }
        AtMe atMe = this.atMe;
        if (atMe != null) {
            return atMe.getLabelText();
        }
        CommentNotice commentNotice = this.commentNotice;
        if (commentNotice != null) {
            return commentNotice.getLabelText();
        }
        return "";
    }

    public String getUniqueId() {
        Comment comment;
        CommentNotice commentNotice = this.commentNotice;
        if (commentNotice != null && commentNotice.isMineComment() && (comment = this.commentNotice.comment) != null) {
            return comment.getCid();
        }
        return this.nid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseNotice{type=");
        sb.append(this.type);
        sb.append(", generalNoticeStruct=");
        sb.append(this.generalNoticeStruct);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BaseNotice m977clone() {
        FollowNotice followNoticeClone;
        BaseNotice baseNotice = new BaseNotice();
        baseNotice.nid = this.nid;
        baseNotice.type = this.type;
        baseNotice.createTime = this.createTime;
        baseNotice.diggNotice = this.diggNotice;
        baseNotice.commentNotice = this.commentNotice;
        FollowNotice followNotice = this.followNotice;
        if (followNotice == null) {
            followNoticeClone = null;
        } else {
            followNoticeClone = followNotice.m978clone();
        }
        baseNotice.followNotice = followNoticeClone;
        baseNotice.atMe = this.atMe;
        baseNotice.userId = this.userId;
        baseNotice.voteNotice = this.voteNotice;
        baseNotice.lastReadTime = this.lastReadTime;
        baseNotice.timeLineType = this.timeLineType;
        baseNotice.clientOrder = this.clientOrder;
        baseNotice.mForwardNotice = this.mForwardNotice;
        baseNotice.isUnRead = this.isUnRead;
        baseNotice.logPbBean = this.logPbBean;
        baseNotice.showingPosition = this.showingPosition;
        baseNotice.unReadCount = this.unReadCount;
        baseNotice.vcdAuthStatus = this.vcdAuthStatus;
        baseNotice.accountMigrateNotice = this.accountMigrateNotice;
        baseNotice.mMobParams = this.mMobParams;
        baseNotice.refId = this.refId;
        return baseNotice;
    }

    public void setAccountMigrateNotice(C01JO c01jo) {
        this.accountMigrateNotice = c01jo;
    }

    public void setAtMe(AtMe atMe) {
        this.atMe = atMe;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setCommentNotice(CommentNotice commentNotice) {
        this.commentNotice = commentNotice;
    }

    public void setCompatTipStruct(CompatTipStruct compatTipStruct) {
        this.compatTipStruct = compatTipStruct;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDiggNotice(DiggNotice diggNotice) {
        this.diggNotice = diggNotice;
    }

    public void setDisableInfo(C2240441Cfn c2240441Cfn) {
        this.disableInfo = c2240441Cfn;
    }

    public void setFollowNotice(FollowNotice followNotice) {
        this.followNotice = followNotice;
    }

    public void setForwardNotice(C2240871CgU c2240871CgU) {
        this.mForwardNotice = c2240871CgU;
    }

    public void setGeneralNoticeStruct(C205137158q c205137158q) {
        this.generalNoticeStruct = c205137158q;
    }

    public void setInteractiveBizId(Long l) {
        this.interactiveBizId = l;
    }

    public void setInteractiveGeneralNoticeStruct(C2242301Cin c2242301Cin) {
        this.interactiveGeneralNoticeStruct = c2242301Cin;
    }

    public void setItemDisable(boolean z) {
        this.itemDisable = z;
    }

    public void setLastReadTime(long j) {
        this.lastReadTime = j;
    }

    public void setNid(String str) {
        this.nid = str;
    }

    public void setNoticeDisable(boolean z) {
        this.noticeDisable = z;
    }

    public void setNoticeFrom(int i) {
        this.noticeFrom = i;
    }

    public void setRecommendNoticeStruct(C2240851CgS c2240851CgS) {
        this.recommendNoticeStruct = c2240851CgS;
    }

    public void setRefId(String str) {
        this.refId = str;
    }

    public void setShopNotice(C266290AOy c266290AOy) {
        this.shopNotice = c266290AOy;
    }

    public void setShowingPosition(int i) {
        this.showingPosition = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUnReadCount(int i) {
        this.unReadCount = i;
    }

    public void setUrgeNotice(UrgeNotice urgeNotice) {
        this.urgeNotice = urgeNotice;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVcdAuthStatus(int i) {
        this.vcdAuthStatus = i;
    }

    public void setViewNotice(ViewNoticeStruct viewNoticeStruct) {
        this.mViewNotice = viewNoticeStruct;
    }

    public void setVisitorNoticeStruct(C2240861CgT c2240861CgT) {
        this.visitorNoticeStruct = c2240861CgT;
    }

    public void setVoteNotice(VoteNotice voteNotice) {
        this.voteNotice = voteNotice;
    }

    public boolean equals(Object obj) {
        CommentNotice commentNotice;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BaseNotice baseNotice = (BaseNotice) obj;
        if (this.isUnRead != baseNotice.isUnRead) {
            return false;
        }
        if (this.followNotice != null && baseNotice.followNotice != null) {
            if (C709902j8.LIZ(this.nid, baseNotice.nid) && C709902j8.LIZ(this.followNotice.user, baseNotice.followNotice.user)) {
                return true;
            }
            return false;
        }
        CommentNotice commentNotice2 = this.commentNotice;
        if (commentNotice2 != null && commentNotice2.isMineComment() && (commentNotice = baseNotice.commentNotice) != null && commentNotice.isMineComment()) {
            Comment comment = this.commentNotice.comment;
            Comment comment2 = baseNotice.commentNotice.comment;
            if (comment != null && comment2 != null) {
                return TextUtils.equals(comment.getCid(), comment2.getCid());
            }
            return C709902j8.LIZ(this.nid, baseNotice.nid);
        }
        return C709902j8.LIZ(this.nid, baseNotice.nid);
    }

    public void appendMobParams(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (this.mMobParams == null) {
                this.mMobParams = new HashMap<>();
            }
            this.mMobParams.put(str, str2);
        }
    }
}
