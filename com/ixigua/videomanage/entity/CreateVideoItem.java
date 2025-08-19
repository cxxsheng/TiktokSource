package com.ixigua.videomanage.entity;

import X.C2353161GxD;
import X.InterfaceC851620XMf;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class CreateVideoItem implements Serializable, InterfaceC851620XMf<Integer> {
    public String mAbstract;
    public long mActivityId;
    public int mAdType;
    public int mAppealStatus;
    public String mAuditLatencyStage;
    public boolean mCanCancelVideoExclusive;
    public boolean mCanPostNow;
    public boolean mCanPublic;
    public boolean mCanStick;
    public boolean mCanSyncToAweme;
    public boolean mCanUnstick;
    public int mCellType;
    public int mCommentCount;
    public String mCoverUrl;
    public long mCreateTime;
    public int mDYCommentCount;
    public boolean mDYDataReady;
    public boolean mDYHasVideoData;
    public float mDYImpressCount;
    public long mDYIncome;
    public int mDYPlayCount;
    public int mDYStatus;
    public boolean mDataReady;
    public int mDiggCount;
    public String mDraftCoverUrl;
    public long mDraftUpdateTime;
    public int mDuration;
    public boolean mEnableEdit;
    public boolean mEnableHide;
    public boolean mEnableRecovery;
    public boolean mEnableShare;
    public boolean mExclusiveIncomeDataReady;
    public String mFeedBackReason;
    public int mFeedBackStatus;
    public long mGroupId;
    public int mGroupSource;
    public boolean mHasAdType;
    public boolean mHasCommodity;
    public boolean mHasDYItemData;
    public boolean mHasVideoData;
    public int mImpressCount;
    public long mIncome;
    public int mIncomeComposition;
    public boolean mIsAwemeSync;
    public boolean mIsHide;
    public boolean mIsNewAuthor;
    public boolean mIsOrigin;
    public boolean mIsRewardAuthor;
    public boolean mIsRewardProject;
    public boolean mIsStick;
    public boolean mIsSyncToAweme;
    public boolean mJumpDetail;
    public boolean mOrigin;
    public int mPlayCount;
    public boolean mReasonExtend;
    public int mRewardProjectStatus;
    public long mScheduledPublishTime;
    public String mShareUrl;
    public int mStatus;
    public ArrayList<String> mStatusDesc;
    public int mSyncType;
    public float mTimePublish;
    public String mTitle;
    public String mUnpassedReason;
    public int mVideoExclusiveIncome;
    public int mVideoExclusiveType;
    public int mVideoPlayType;
    public boolean misExclusiveVideo;
    public boolean mEnableDelete = true;
    public boolean mNeedUpdate = true;
    public String mDYItemID = "";
    public String mDYNewItemID = "";
    public String mDYStatusText = "";
    public boolean mDYNeedUpdate = true;
    public boolean mExclusiveIncomeNeedUpdate = true;
    public String mCanNotCancelVideoExclusiveReason = "";
    public String mNoSyncReason = "";
    public String mPublishTime = "";
    public String mStatusText = "";
    public String mNoEditReason = "";
    public String mNoJumpToast = "";
    public boolean mCanPublish = true;
    public String mActivityName = "";
    public String mActivitySchema = "";
    public final ArrayList<C2353161GxD> mCommodityModelItems = new ArrayList<>();
    public boolean mAddToAlbum = false;
    public long mAlbumId = 0;
    public String mAlbumName = "";
    public int mSeqsCount = 1;
    public boolean mBanDanmaku = false;
    public String hotTag = "";
    public String hotNoticeText = "";
    public String jumpNotice = "";
    public String jumLink = "";
    public int mDraftType = 0;
    public int mDraftManageStatus = 0;
    public boolean mIsSelect = false;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC851620XMf
    public Integer getDataType() {
        return Integer.valueOf(this.mCellType);
    }

    public boolean isValid() {
        if (this.mGroupId > 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CreateVideoItem) {
            long j = ((CreateVideoItem) obj).mGroupId;
            if (j > 0) {
                long j2 = this.mGroupId;
                if (j2 > 0 && j == j2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void update(CreateVideoItem createVideoItem) {
        this.mTitle = createVideoItem.mTitle;
        this.mCoverUrl = createVideoItem.mCoverUrl;
        this.mDraftCoverUrl = createVideoItem.mDraftCoverUrl;
        this.mDuration = createVideoItem.mDuration;
        this.mPublishTime = createVideoItem.mPublishTime;
        this.mHasVideoData = createVideoItem.mHasVideoData;
        this.mImpressCount = createVideoItem.mImpressCount;
        this.mPlayCount = createVideoItem.mPlayCount;
        this.mCommentCount = createVideoItem.mCommentCount;
        this.mDiggCount = createVideoItem.mDiggCount;
        this.mIncome = createVideoItem.mIncome;
        this.mStatus = createVideoItem.mStatus;
        this.mStatusText = createVideoItem.mStatusText;
        ArrayList<String> arrayList = createVideoItem.mStatusDesc;
        if (arrayList != null && arrayList.size() > 0) {
            if (this.mStatusDesc == null) {
                this.mStatusDesc = new ArrayList<>();
            }
            this.mStatusDesc.clear();
            this.mStatusDesc.addAll(createVideoItem.mStatusDesc);
        }
        this.mEnableEdit = createVideoItem.mEnableEdit;
        this.mNoEditReason = createVideoItem.mNoEditReason;
        this.mCanPostNow = createVideoItem.mCanPostNow;
        this.mEnableHide = createVideoItem.mEnableHide;
        this.mCanPublic = createVideoItem.mCanPublic;
        this.mIsStick = createVideoItem.mIsStick;
        this.mIsHide = createVideoItem.mIsHide;
        this.mCanStick = createVideoItem.mCanStick;
        this.mCanUnstick = createVideoItem.mCanUnstick;
        this.mCanSyncToAweme = createVideoItem.mCanSyncToAweme;
        this.mEnableDelete = createVideoItem.mEnableDelete;
        this.mEnableShare = createVideoItem.mEnableShare;
        this.mShareUrl = createVideoItem.mShareUrl;
        this.mAppealStatus = createVideoItem.mAppealStatus;
        this.mAbstract = createVideoItem.mAbstract;
        this.mCreateTime = createVideoItem.mCreateTime;
        this.mOrigin = createVideoItem.mOrigin;
        this.mHasAdType = createVideoItem.mHasAdType;
        this.mEnableRecovery = createVideoItem.mEnableRecovery;
        this.mAdType = createVideoItem.mAdType;
        this.mGroupSource = createVideoItem.mGroupSource;
        this.mUnpassedReason = createVideoItem.mUnpassedReason;
        this.mAuditLatencyStage = createVideoItem.mAuditLatencyStage;
        this.mCellType = createVideoItem.mCellType;
        this.mVideoPlayType = createVideoItem.mVideoPlayType;
        this.mDraftUpdateTime = createVideoItem.mDraftUpdateTime;
        this.mScheduledPublishTime = createVideoItem.mScheduledPublishTime;
        this.mFeedBackStatus = createVideoItem.mFeedBackStatus;
        this.mFeedBackReason = createVideoItem.mFeedBackReason;
        this.mIsSyncToAweme = createVideoItem.mIsSyncToAweme;
        this.mNoSyncReason = createVideoItem.mNoSyncReason;
        this.mIsAwemeSync = createVideoItem.mIsAwemeSync;
    }

    public static CreateVideoItem parseItemData(JSONObject jSONObject, boolean z) {
        boolean z2;
        JSONArray jSONArrayOptJSONArray;
        boolean z3;
        if (jSONObject == null) {
            return null;
        }
        CreateVideoItem createVideoItem = new CreateVideoItem();
        createVideoItem.mGroupId = jSONObject.optLong("gid", 0L);
        createVideoItem.mTitle = jSONObject.optString(MiPushMessage.KEY_TITLE, "");
        createVideoItem.mCoverUrl = jSONObject.optString("cover_url", "");
        createVideoItem.mDraftCoverUrl = jSONObject.optString("image_url", "");
        createVideoItem.mDuration = jSONObject.optInt("duration", 0);
        createVideoItem.mPublishTime = jSONObject.optString("publish_time", "");
        createVideoItem.mIsRewardProject = jSONObject.optBoolean("is_reward_project", false);
        createVideoItem.mTimePublish = jSONObject.optInt("time_publish", 0);
        createVideoItem.mIncomeComposition = jSONObject.optInt("income_composition", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video_data");
        if (jSONObjectOptJSONObject != null) {
            createVideoItem.mImpressCount = jSONObjectOptJSONObject.optInt("impress_count", 0);
            createVideoItem.mPlayCount = jSONObjectOptJSONObject.optInt("play_count", 0);
            createVideoItem.mCommentCount = jSONObjectOptJSONObject.optInt("comment_count", 0);
            createVideoItem.mIncome = jSONObjectOptJSONObject.optLong("income", 0L);
            createVideoItem.mNeedUpdate = jSONObjectOptJSONObject.optBoolean("need_update", true);
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("data_ready", false);
            createVideoItem.mDataReady = zOptBoolean;
            createVideoItem.mHasVideoData = zOptBoolean;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("aweme_item");
        if (jSONObjectOptJSONObject2 != null) {
            createVideoItem.mHasDYItemData = true;
            createVideoItem.mDYItemID = jSONObjectOptJSONObject2.optString("item_id", "");
            createVideoItem.mDYStatus = jSONObjectOptJSONObject2.optInt("article_status", 3);
            createVideoItem.mDYStatusText = jSONObjectOptJSONObject2.optString("article_status_text", "");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("video_data");
            if (jSONObjectOptJSONObject3 != null) {
                createVideoItem.mDYImpressCount = jSONObjectOptJSONObject3.optInt("impress_count", 0);
                createVideoItem.mDYPlayCount = jSONObjectOptJSONObject3.optInt("play_count", 0);
                createVideoItem.mDYCommentCount = jSONObjectOptJSONObject3.optInt("comment_count", 0);
                createVideoItem.mDYIncome = jSONObjectOptJSONObject3.optLong("income", 0L);
                boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("data_ready", false);
                createVideoItem.mDYDataReady = zOptBoolean2;
                createVideoItem.mDYHasVideoData = zOptBoolean2;
                z2 = true;
                createVideoItem.mDYNeedUpdate = jSONObjectOptJSONObject3.optBoolean("need_update", true);
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        createVideoItem.mVideoExclusiveIncome = jSONObject.optInt("video_exclusive_income", 0);
        createVideoItem.mExclusiveIncomeNeedUpdate = jSONObject.optBoolean("exclusive_income_need_update", z2);
        createVideoItem.mExclusiveIncomeDataReady = jSONObject.optBoolean("exclusive_income_data_ready", false);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("video_exclusive");
        if (jSONObjectOptJSONObject4 != null) {
            int iOptInt = jSONObjectOptJSONObject4.optInt("video_exclusive_type", 0);
            createVideoItem.mVideoExclusiveType = iOptInt;
            if (iOptInt == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            createVideoItem.misExclusiveVideo = z3;
            createVideoItem.mCanCancelVideoExclusive = jSONObjectOptJSONObject4.optBoolean("can_cancel_video_exclusive", false);
            createVideoItem.mCanNotCancelVideoExclusiveReason = jSONObjectOptJSONObject4.optString("can_not_cancel_video_exclusive_reason", "");
        }
        createVideoItem.mStatus = jSONObject.optInt("article_status", 3);
        createVideoItem.mStatusText = jSONObject.optString("status_text", "");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("status_desc");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i));
                }
                createVideoItem.mStatusDesc = arrayList;
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        createVideoItem.mEnableEdit = jSONObject.optBoolean("can_edit", false);
        createVideoItem.mNoEditReason = jSONObject.optString("no_edit_reason", "");
        createVideoItem.mCanPostNow = jSONObject.optBoolean("can_post_now", false);
        createVideoItem.mEnableHide = jSONObject.optBoolean("can_hide", false);
        createVideoItem.mCanPublic = jSONObject.optBoolean("can_public", false);
        createVideoItem.mIsStick = jSONObject.optBoolean("is_stick", false);
        createVideoItem.mIsHide = jSONObject.optBoolean("is_hide", false);
        createVideoItem.mCanStick = jSONObject.optBoolean("can_stick", false);
        createVideoItem.mCanUnstick = jSONObject.optBoolean("can_unstick", false);
        createVideoItem.mCanSyncToAweme = jSONObject.optBoolean("can_sync_aweme", false);
        createVideoItem.mEnableDelete = jSONObject.optBoolean("can_delete", false);
        createVideoItem.mEnableShare = jSONObject.optBoolean("can_share", false);
        createVideoItem.mShareUrl = jSONObject.optString("share_url", "");
        createVideoItem.mAppealStatus = jSONObject.optInt("appeal_status", 0);
        createVideoItem.mAbstract = jSONObject.optString("abstract", "");
        createVideoItem.mCreateTime = jSONObject.optLong("create_time", 0L);
        createVideoItem.mOrigin = jSONObject.optBoolean("has_origin", false);
        createVideoItem.mHasAdType = jSONObject.optBoolean("has_ad_type", false);
        createVideoItem.mEnableRecovery = jSONObject.optBoolean("can_recovery", false);
        createVideoItem.mAdType = jSONObject.optInt("ad_type", 2);
        createVideoItem.mGroupSource = jSONObject.optInt("group_source", 0);
        createVideoItem.mUnpassedReason = jSONObject.optString("unpass_reason", "");
        createVideoItem.mAuditLatencyStage = jSONObject.optString("audit_latency_stage", "");
        createVideoItem.mCellType = jSONObject.optInt("cell_type", 0);
        createVideoItem.mVideoPlayType = jSONObject.optInt("video_play_type", 0);
        createVideoItem.mReasonExtend = false;
        if (z || createVideoItem.mCellType == 1) {
            createVideoItem.mCellType = 0;
        }
        createVideoItem.mDraftUpdateTime = jSONObject.optLong("draft_update_time", 0L);
        createVideoItem.mScheduledPublishTime = jSONObject.optLong("timer_time", 0L);
        createVideoItem.mFeedBackStatus = jSONObject.optInt("feed_back_status", 0);
        createVideoItem.mFeedBackReason = jSONObject.optString("feed_back_reason", "");
        createVideoItem.mIsSyncToAweme = jSONObject.optBoolean("is_sync_to_aweme", false);
        createVideoItem.mNoSyncReason = jSONObject.optString("no_sync_reason", "");
        createVideoItem.mIsAwemeSync = jSONObject.optBoolean("is_aweme_sync", false);
        createVideoItem.mJumpDetail = jSONObject.optBoolean("jump_detail", false);
        createVideoItem.mNoJumpToast = jSONObject.optString("no_jump_toast", "");
        createVideoItem.mIsOrigin = jSONObject.optBoolean("is_origin", false);
        createVideoItem.mIsHide = jSONObject.optBoolean("is_hide", false);
        createVideoItem.mSyncType = jSONObject.optInt("sync_type", 0);
        createVideoItem.mBanDanmaku = jSONObject.optBoolean("ban_danmaku", false);
        createVideoItem.mDYNewItemID = jSONObject.optString("aweme_item_id", "");
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("activity_info");
        if (jSONObjectOptJSONObject5 != null) {
            createVideoItem.mActivityId = jSONObjectOptJSONObject5.optLong("activity_tag");
            createVideoItem.mActivityName = jSONObjectOptJSONObject5.optString("activity_name");
            createVideoItem.mActivitySchema = jSONObjectOptJSONObject5.optString("activity_scheme");
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("album");
        if (jSONObjectOptJSONObject6 != null) {
            createVideoItem.mAddToAlbum = jSONObjectOptJSONObject6.optBoolean("add_to_album");
            createVideoItem.mAlbumId = jSONObjectOptJSONObject6.optLong("album_id");
            createVideoItem.mAlbumName = jSONObjectOptJSONObject6.optString("album_name");
            createVideoItem.mSeqsCount = jSONObjectOptJSONObject6.optInt("seqs_count");
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("commodity_info");
        if (jSONObjectOptJSONObject7 != null) {
            createVideoItem.mHasCommodity = jSONObjectOptJSONObject7.optBoolean("has_commodity", false);
        }
        if (createVideoItem.mHasCommodity && (jSONArrayOptJSONArray = jSONObjectOptJSONObject7.optJSONArray("commodity_items")) != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray.optJSONObject(i2);
                C2353161GxD c2353161GxD = new C2353161GxD();
                c2353161GxD.LIZ = jSONObjectOptJSONObject8.optString("charge_url");
                c2353161GxD.LIZIZ = jSONObjectOptJSONObject8.optString("img_url");
                c2353161GxD.LIZJ = jSONObjectOptJSONObject8.optLong("promotion_id");
                createVideoItem.mCommodityModelItems.add(c2353161GxD);
            }
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("hot_info");
        if (jSONObjectOptJSONObject9 != null) {
            createVideoItem.hotTag = jSONObjectOptJSONObject9.optString("tag", "");
            createVideoItem.hotNoticeText = jSONObjectOptJSONObject9.optString("notice", "");
            createVideoItem.jumpNotice = jSONObjectOptJSONObject9.optString("jump_notice", "");
            createVideoItem.jumLink = jSONObjectOptJSONObject9.optString("jump_link", "");
        }
        return createVideoItem;
    }
}
