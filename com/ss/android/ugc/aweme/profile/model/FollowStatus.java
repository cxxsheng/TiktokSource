package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter;
import com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionPopupInfo;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class FollowStatus extends BaseResponse implements Serializable, FeedBlockInteractionInfoGetter {

    @SerializedName("popup")
    public FeedBlockInteractionPopupInfo blockInteractionPopupInfo;

    @SerializedName("contact_name")
    public String contactName;

    @SerializedName("coupon_info")
    public F2fCouponInfo couponInfo;

    @SerializedName("coupon_status")
    public int couponStatus;
    public String enterMethod;
    public int followFrom;
    public int followFromAction;
    public String followFromAid;
    public int followFromPreviousPage;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("footer")
    public UnreadFooter footer;
    public String fromScene;

    @SerializedName("is_biz_account")
    public boolean isBizAccount;

    @SerializedName("is_enterprise")
    public int isEnterprise;

    @SerializedName("mobile_key")
    public String mobileKey;

    @SerializedName("pre_verify_condition")
    public boolean preVerifyCondition;
    public String secUserId;

    @SerializedName("second_verify_type")
    public String secondVerifyType;
    public String userId;

    @SerializedName("watch_status")
    public int watchStatus;
    public int followReqStatus = -1;
    public boolean isFollowSucess = true;
    public boolean isFollowChange = true;
    public int followerStatus = -1;
    public int lastFollowStatus = -1;

    public FeedBlockInteractionPopupInfo getBlockInteractionPopupInfo() {
        return this.blockInteractionPopupInfo;
    }

    public String getContactName() {
        return this.contactName;
    }

    public F2fCouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public int getCouponStatus() {
        return this.couponStatus;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public int getFollowFrom() {
        return this.followFrom;
    }

    public int getFollowFromAction() {
        return this.followFromAction;
    }

    public String getFollowFromAid() {
        return this.followFromAid;
    }

    public int getFollowFromPreviousPage() {
        return this.followFromPreviousPage;
    }

    public int getFollowReqStatus() {
        return this.followReqStatus;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public int getFollowerStatus() {
        return this.followerStatus;
    }

    public UnreadFooter getFooter() {
        return this.footer;
    }

    public String getFromScene() {
        return this.fromScene;
    }

    public int getLastFollowStatus() {
        return this.lastFollowStatus;
    }

    public String getMobileKey() {
        return this.mobileKey;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FeedBlockInteractionInfoGetter
    public FeedBlockInteractionPopupInfo getPopupInfo() {
        return this.blockInteractionPopupInfo;
    }

    public String getSecUserId() {
        return this.secUserId;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getWatchStatus() {
        return this.watchStatus;
    }

    public boolean isBizAccount() {
        return this.isBizAccount;
    }

    public boolean isFollowChange() {
        return this.isFollowChange;
    }

    public boolean isFollowSuccess() {
        return this.isFollowSucess;
    }

    public boolean isPreVerifyCondition() {
        return this.preVerifyCondition;
    }

    public boolean getIsEnterprise() {
        if (this.isEnterprise == 1) {
            return true;
        }
        return false;
    }

    public FollowStatus() {
    }

    public boolean isCheating() {
        if (this.status_code == 2149) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowStatus{watchStatus=");
        sb.append(this.watchStatus);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", isFollowSucess=");
        sb.append(this.isFollowSucess);
        sb.append(", contactName=");
        sb.append(this.contactName);
        sb.append(", isEnterprise=");
        sb.append(this.isEnterprise);
        sb.append(", followFrom");
        sb.append(this.followFrom);
        sb.append(", followFromAction");
        sb.append(this.followFrom);
        sb.append(", followFromAid");
        sb.append(this.followFromAid);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBlockInteractionPopupInfo(FeedBlockInteractionPopupInfo feedBlockInteractionPopupInfo) {
        this.blockInteractionPopupInfo = feedBlockInteractionPopupInfo;
    }

    public void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public void setFollowChange(boolean z) {
        this.isFollowChange = z;
    }

    public void setFollowFrom(int i) {
        this.followFrom = i;
    }

    public void setFollowFromAction(int i) {
        this.followFromAction = i;
    }

    public void setFollowFromAid(String str) {
        this.followFromAid = str;
    }

    public void setFollowFromPreviousPage(int i) {
        this.followFromPreviousPage = i;
    }

    public void setFollowReqStatus(int i) {
        this.followReqStatus = i;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setFollowSuccess(boolean z) {
        this.isFollowSucess = z;
    }

    public void setFollowerStatus(int i) {
        this.followerStatus = i;
    }

    public void setFooter(UnreadFooter unreadFooter) {
        this.footer = unreadFooter;
    }

    public void setFromScene(String str) {
        this.fromScene = str;
    }

    public void setLastFollowStatus(int i) {
        this.lastFollowStatus = i;
    }

    public void setMobileKey(String str) {
        this.mobileKey = str;
    }

    public void setPreVerifyCondition(boolean z) {
        this.preVerifyCondition = z;
    }

    public void setSecUserId(String str) {
        this.secUserId = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setWatchStatus(int i) {
        this.watchStatus = i;
    }

    public FollowStatus(String str, int i) {
        this.userId = str;
        this.followStatus = i;
    }

    public FollowStatus(String str, int i, int i2) {
        this.userId = str;
        this.followStatus = i;
        this.status_code = i2;
    }
}
