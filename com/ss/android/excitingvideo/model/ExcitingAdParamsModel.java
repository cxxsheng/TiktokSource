package com.ss.android.excitingvideo.model;

import X.C21456018rD;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ExcitingAdParamsModel implements Parcelable {
    public static final Parcelable.Creator<ExcitingAdParamsModel> CREATOR = new Parcelable.Creator<ExcitingAdParamsModel>() { // from class: X.18rF
        @Override // android.os.Parcelable.Creator
        public final ExcitingAdParamsModel[] newArray(int i) {
            return new ExcitingAdParamsModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ExcitingAdParamsModel createFromParcel(Parcel parcel) {
            return new ExcitingAdParamsModel(parcel);
        }
    };
    public int isChangeFromOneStageRewardInfo;
    public C21456018rD mActivityTransitionAnimStyle;
    public String mAdFrom;
    public String mAdInspire;
    public int mBannerType;
    public JSONObject mBusinessExtraData;
    public int mChangedTimes;
    public String mCoinExtraStr;
    public String mCreatorId;
    public String mCreatorScene;
    public JSONObject mCustomerEventExtra;
    public boolean mDisableTemplateCache;
    public boolean mEnableInnerPrecontrol;
    public boolean mEnableRewardOneMore;
    public List<FeedAdRequestModel> mFeedAdRequestModelList;
    public int mFeedbackChangedTimes;
    public long mFeedbackCid;
    public boolean mFullScreen;
    public String mGroupId;
    public int mInspireTime;
    public boolean mIsNeedHide;
    public boolean mIsPreload;
    public JSONObject mJsonExtra;
    public Map<String, Object> mMpParamsDataMap;
    public NovelAdRequestModel mNovelAdRequestModel;
    public int mOneMoreRound;
    public String mPatchType;
    public int mRequestDataCount;
    public LoadingDialogStyle mRequestLoadingDialogStyle;
    public String mRewardExtra;
    public String mRewardInfo;
    public int mRewardTimes;
    public boolean mRewardVideo;
    public int mRitIdentity;
    public boolean mShowRequestLoading;
    public String mTaskKey;
    public String mTaskParams;
    public int needOneStageAmount;

    public void changeIsPreloadInner() {
        this.mIsPreload = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C21456018rD getActivityTransitionAnimStyle() {
        return this.mActivityTransitionAnimStyle;
    }

    public String getAdFrom() {
        return this.mAdFrom;
    }

    public String getAdInspire() {
        return this.mAdInspire;
    }

    public int getBannerType() {
        return this.mBannerType;
    }

    public JSONObject getBusinessExtraData() {
        return this.mBusinessExtraData;
    }

    public int getChangedTimes() {
        return this.mChangedTimes;
    }

    public String getCoinExtraStr() {
        return this.mCoinExtraStr;
    }

    public String getCreatorId() {
        return this.mCreatorId;
    }

    public String getCreatorScene() {
        return this.mCreatorScene;
    }

    public JSONObject getCustomerEventExtra() {
        return this.mCustomerEventExtra;
    }

    public boolean getEnableInnerPrecontrol() {
        return this.mEnableInnerPrecontrol;
    }

    public boolean getEnableRewardOneMore() {
        return this.mEnableRewardOneMore;
    }

    public List<FeedAdRequestModel> getFeedAdRequestModelList() {
        return this.mFeedAdRequestModelList;
    }

    public int getFeedbackChangedTimes() {
        return this.mFeedbackChangedTimes;
    }

    public long getFeedbackCid() {
        return this.mFeedbackCid;
    }

    public String getGroupId() {
        return this.mGroupId;
    }

    public int getInspireTime() {
        return this.mInspireTime;
    }

    public JSONObject getJsonExtra() {
        return this.mJsonExtra;
    }

    public Map<String, Object> getMpParamsDataMap() {
        return this.mMpParamsDataMap;
    }

    public int getNeedOneStageAmount() {
        return this.needOneStageAmount;
    }

    public NovelAdRequestModel getNovelAdRequestModel() {
        return this.mNovelAdRequestModel;
    }

    public int getOneMoreRound() {
        return this.mOneMoreRound;
    }

    public String getPatchType() {
        return this.mPatchType;
    }

    public int getRequestDataCount() {
        return this.mRequestDataCount;
    }

    public LoadingDialogStyle getRequestLoadingStyle() {
        return this.mRequestLoadingDialogStyle;
    }

    public String getRewardExtra() {
        return this.mRewardExtra;
    }

    public String getRewardInfo() {
        return this.mRewardInfo;
    }

    public int getRewardTimes() {
        return this.mRewardTimes;
    }

    public boolean getRewardVideo() {
        return this.mRewardVideo;
    }

    public int getRitIdentity() {
        return this.mRitIdentity;
    }

    public String getTaskKey() {
        return this.mTaskKey;
    }

    public String getTaskParams() {
        return this.mTaskParams;
    }

    public int isChangeFromOneStageRewardInfo() {
        return this.isChangeFromOneStageRewardInfo;
    }

    public boolean isDisableTemplateCache() {
        return this.mDisableTemplateCache;
    }

    public boolean isFullScreen() {
        return this.mFullScreen;
    }

    public boolean isNeedHide() {
        return this.mIsNeedHide;
    }

    public boolean isPreload() {
        return this.mIsPreload;
    }

    public boolean isShowRequestLoading() {
        return this.mShowRequestLoading;
    }

    public ExcitingAdParamsModel() {
        this.mIsNeedHide = true;
        this.mEnableRewardOneMore = true;
        this.mRequestLoadingDialogStyle = LoadingDialogStyle.NO_LOADING;
        this.mOneMoreRound = -1;
        this.mActivityTransitionAnimStyle = C21456018rD.LJ;
        this.needOneStageAmount = -1;
    }

    public static final class Builder {
        public int isChangeFromOneStageRewardInfo;
        public String mAdFrom;
        public String mAdInspire;
        public JSONObject mBusinessExtraData;
        public int mChangedTimes;
        public String mCoinExtraStr;
        public String mCreatorId;
        public String mCreatorScene;
        public JSONObject mCustomerEventExtra;
        public boolean mDisableTemplateCache;
        public boolean mEnableInnerPrecontrol;
        public List<FeedAdRequestModel> mFeedAdRequestModelList;
        public int mFeedbackChangedTimes;
        public long mFeedbackCid;
        public boolean mFullScreen;
        public String mGroupId;
        public boolean mIsPreload;
        public JSONObject mJsonExtra;
        public Map<String, Object> mMpParamsDataMap;
        public NovelAdRequestModel mNovelAdRequestModel;
        public String mPatchType;
        public int mRequestDataCount;
        public String mRewardExtra;
        public String mRewardInfo;
        public int mRewardTimes;
        public boolean mRewardVideo;
        public int mRitIdentity;
        public boolean mShowRequestLoading;
        public String mTaskKey;
        public String mTaskParams;
        public boolean mIsNeedHide = true;
        public int mBannerType = -1;
        public boolean mEnableRewardOneMore = true;
        public LoadingDialogStyle mRequestLoadingDialogStyle = LoadingDialogStyle.NO_LOADING;
        public int mInspireTime = -1;
        public int mOneMoreRound = -1;
        public int needOneStageAmount = -1;
        public C21456018rD mActivityTransitionAnimStyle = C21456018rD.LJ;

        public ExcitingAdParamsModel build() {
            if (this.mRitIdentity > 0) {
                if (TextUtils.isEmpty(this.mAdFrom)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rit_identity_");
                    sb.append(this.mRitIdentity);
                    this.mAdFrom = StringBuilderCache.release(sb);
                }
                if (TextUtils.isEmpty(this.mCreatorId)) {
                    this.mCreatorId = ProfileManager.VERSION;
                }
            }
            return new ExcitingAdParamsModel(this);
        }

        public Builder isChangeFromOneStageRewardInfo(int i) {
            this.isChangeFromOneStageRewardInfo = i;
            return this;
        }

        public Builder isNeedHide(boolean z) {
            this.mIsNeedHide = z;
            return this;
        }

        public Builder setActivityTransitionAnimStyle(C21456018rD c21456018rD) {
            this.mActivityTransitionAnimStyle = c21456018rD;
            return this;
        }

        public Builder setAdFrom(String str) {
            this.mAdFrom = str;
            return this;
        }

        public Builder setAdInspire(String str) {
            this.mAdInspire = str;
            return this;
        }

        public Builder setBannerType(int i) {
            this.mBannerType = i;
            return this;
        }

        public Builder setBusinessExtraData(JSONObject jSONObject) {
            this.mBusinessExtraData = jSONObject;
            return this;
        }

        public Builder setChangedTimes(int i) {
            this.mChangedTimes = i;
            return this;
        }

        public Builder setCoinExtraStr(String str) {
            this.mCoinExtraStr = str;
            return this;
        }

        public Builder setCreatorId(String str) {
            this.mCreatorId = str;
            return this;
        }

        public Builder setCreatorScene(String str) {
            this.mCreatorScene = str;
            return this;
        }

        public Builder setCustomerEventExtra(JSONObject jSONObject) {
            this.mCustomerEventExtra = jSONObject;
            return this;
        }

        public Builder setDisableTemplateCache(boolean z) {
            this.mDisableTemplateCache = z;
            return this;
        }

        public Builder setEnableInnerPrecontrol(boolean z) {
            this.mEnableInnerPrecontrol = z;
            return this;
        }

        public Builder setEnableRewardOneMore(boolean z) {
            this.mEnableRewardOneMore = z;
            return this;
        }

        public Builder setFeedAdRequestModelList(List<FeedAdRequestModel> list) {
            this.mFeedAdRequestModelList = list;
            return this;
        }

        public Builder setFeedbackChangedTimes(int i) {
            this.mFeedbackChangedTimes = i;
            return this;
        }

        public Builder setFeedbackCid(long j) {
            this.mFeedbackCid = j;
            return this;
        }

        public Builder setFullScreen(boolean z) {
            this.mFullScreen = z;
            return this;
        }

        public Builder setGroupId(String str) {
            this.mGroupId = str;
            return this;
        }

        public Builder setInspireTime(int i) {
            this.mInspireTime = i;
            return this;
        }

        public Builder setIsPreload(boolean z) {
            this.mIsPreload = z;
            return this;
        }

        public Builder setJsonExtra(JSONObject jSONObject) {
            this.mJsonExtra = jSONObject;
            return this;
        }

        public Builder setMpParamsDataMap(Map<String, Object> map) {
            this.mMpParamsDataMap = map;
            return this;
        }

        public Builder setNeedOneStageAmount(int i) {
            this.needOneStageAmount = i;
            return this;
        }

        public Builder setNovelAdRequestModel(NovelAdRequestModel novelAdRequestModel) {
            this.mNovelAdRequestModel = novelAdRequestModel;
            return this;
        }

        public Builder setOneMoreRound(int i) {
            this.mOneMoreRound = i;
            return this;
        }

        public Builder setPatchType(String str) {
            this.mPatchType = str;
            return this;
        }

        public Builder setRequestDataCount(int i) {
            this.mRequestDataCount = i;
            return this;
        }

        public Builder setRequestLoadingDialogStyle(LoadingDialogStyle loadingDialogStyle) {
            this.mRequestLoadingDialogStyle = loadingDialogStyle;
            return this;
        }

        public Builder setRewardExtra(String str) {
            this.mRewardExtra = str;
            return this;
        }

        public Builder setRewardInfo(String str) {
            this.mRewardInfo = str;
            return this;
        }

        public Builder setRewardTimes(int i) {
            this.mRewardTimes = i;
            return this;
        }

        public Builder setRewardVideo(boolean z) {
            this.mRewardVideo = z;
            return this;
        }

        public Builder setRitIdentity(int i) {
            this.mRitIdentity = i;
            return this;
        }

        public Builder setShowRequestLoading(boolean z) {
            this.mShowRequestLoading = z;
            return this;
        }

        public Builder setTaskKey(String str) {
            this.mTaskKey = str;
            return this;
        }

        public Builder setTaskParams(String str) {
            this.mTaskParams = str;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitingAdParamsModel{mGroupId='");
        sb.append(this.mGroupId);
        sb.append('\'');
        sb.append(", mIsNeedHide=");
        sb.append(this.mIsNeedHide);
        sb.append(", mFeedAdRequestModelList=");
        sb.append(this.mFeedAdRequestModelList);
        sb.append(", mNovelAdRequestModel=");
        sb.append(this.mNovelAdRequestModel);
        sb.append(", mAdInspire='");
        sb.append(this.mAdInspire);
        sb.append('\'');
        sb.append(", mCreatorId='");
        sb.append(this.mCreatorId);
        sb.append('\'');
        sb.append(", mBannerType=");
        sb.append(this.mBannerType);
        sb.append(", mAdFrom='");
        sb.append(this.mAdFrom);
        sb.append('\'');
        sb.append(", mRequestDataCount=");
        sb.append(this.mRequestDataCount);
        sb.append(", mPatchType='");
        sb.append(this.mPatchType);
        sb.append('\'');
        sb.append(", mFullScreen=");
        sb.append(this.mFullScreen);
        sb.append(", mMpParamsDataMap=");
        sb.append(this.mMpParamsDataMap);
        sb.append(", mIsPreload=");
        sb.append(this.mIsPreload);
        sb.append(", mJsonExtra=");
        sb.append(this.mJsonExtra);
        sb.append(", mEnableRewardOneMore=");
        sb.append(this.mEnableRewardOneMore);
        sb.append(", mEnableInnerPrecontrol=");
        sb.append(this.mEnableInnerPrecontrol);
        sb.append(", mRewardVideo=");
        sb.append(this.mRewardVideo);
        sb.append(", mCoinExtraStr='");
        sb.append(this.mCoinExtraStr);
        sb.append('\'');
        sb.append(", mTaskParams='");
        sb.append(this.mTaskParams);
        sb.append('\'');
        sb.append(", mRewardInfo='");
        sb.append(this.mRewardInfo);
        sb.append('\'');
        sb.append(", mRewardExtra='");
        sb.append(this.mRewardExtra);
        sb.append('\'');
        sb.append(", mChangedTimes=");
        sb.append(this.mChangedTimes);
        sb.append(", mFeedbackChangedTimes=");
        sb.append(this.mFeedbackChangedTimes);
        sb.append(", mFeedbackCid=");
        sb.append(this.mFeedbackCid);
        sb.append(", mDisableTemplateCache=");
        sb.append(this.mDisableTemplateCache);
        sb.append(", mCustomerEventExtra=");
        sb.append(this.mCustomerEventExtra);
        sb.append(", mBusinessExtraData=");
        sb.append(this.mBusinessExtraData);
        sb.append(", mShowRequestLoading");
        sb.append(this.mShowRequestLoading);
        sb.append(", mRequestLoadingStyle");
        sb.append(this.mRequestLoadingDialogStyle.getStyle());
        sb.append(", mRewardTimes=");
        sb.append(this.mRewardTimes);
        sb.append(", mCreatorScene=");
        sb.append(this.mCreatorScene);
        sb.append(", mRitIdentity=");
        sb.append(this.mRitIdentity);
        sb.append(", mInspireTime=");
        sb.append(this.mInspireTime);
        sb.append(", isChangeFromOneStageRewardInfo=");
        sb.append(this.isChangeFromOneStageRewardInfo);
        sb.append(", mOneMoreRound=");
        sb.append(this.mOneMoreRound);
        sb.append(", mTaskKey=");
        sb.append(this.mTaskKey);
        sb.append(", mActivityTransitionAnimStyle=");
        sb.append(this.mActivityTransitionAnimStyle);
        sb.append(", needOneStageAmount=");
        sb.append(this.needOneStageAmount);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void changeRewardInfoInner(String str) {
        this.mRewardInfo = str;
    }

    public void setNeedOneStageAmount(int i) {
        this.needOneStageAmount = i;
    }

    public ExcitingAdParamsModel(Builder builder) {
        this.mIsNeedHide = true;
        this.mEnableRewardOneMore = true;
        this.mRequestLoadingDialogStyle = LoadingDialogStyle.NO_LOADING;
        this.mOneMoreRound = -1;
        this.mActivityTransitionAnimStyle = C21456018rD.LJ;
        this.needOneStageAmount = -1;
        this.mGroupId = builder.mGroupId;
        this.mIsNeedHide = builder.mIsNeedHide;
        this.mFeedAdRequestModelList = builder.mFeedAdRequestModelList;
        this.mNovelAdRequestModel = builder.mNovelAdRequestModel;
        this.mCreatorId = builder.mCreatorId;
        this.mBannerType = builder.mBannerType;
        this.mAdFrom = builder.mAdFrom;
        this.mRequestDataCount = builder.mRequestDataCount;
        this.mPatchType = builder.mPatchType;
        this.mFullScreen = builder.mFullScreen;
        this.mMpParamsDataMap = builder.mMpParamsDataMap;
        this.mAdInspire = builder.mAdInspire;
        this.mIsPreload = builder.mIsPreload;
        this.mJsonExtra = builder.mJsonExtra;
        this.mEnableRewardOneMore = builder.mEnableRewardOneMore;
        this.mEnableInnerPrecontrol = builder.mEnableInnerPrecontrol;
        this.mRewardVideo = builder.mRewardVideo;
        this.mCoinExtraStr = builder.mCoinExtraStr;
        this.mTaskParams = builder.mTaskParams;
        this.mRewardInfo = builder.mRewardInfo;
        this.mRewardExtra = builder.mRewardExtra;
        this.mChangedTimes = builder.mChangedTimes;
        this.mFeedbackChangedTimes = builder.mFeedbackChangedTimes;
        this.mFeedbackCid = builder.mFeedbackCid;
        this.mDisableTemplateCache = builder.mDisableTemplateCache;
        this.mShowRequestLoading = builder.mShowRequestLoading;
        this.mRequestLoadingDialogStyle = builder.mRequestLoadingDialogStyle;
        this.mCustomerEventExtra = builder.mCustomerEventExtra;
        this.mBusinessExtraData = builder.mBusinessExtraData;
        this.mRewardTimes = builder.mRewardTimes;
        this.mCreatorScene = builder.mCreatorScene;
        this.mRitIdentity = builder.mRitIdentity;
        this.mInspireTime = builder.mInspireTime;
        this.isChangeFromOneStageRewardInfo = builder.isChangeFromOneStageRewardInfo;
        this.mOneMoreRound = builder.mOneMoreRound;
        this.mTaskKey = builder.mTaskKey;
        this.mActivityTransitionAnimStyle = builder.mActivityTransitionAnimStyle;
        this.needOneStageAmount = builder.needOneStageAmount;
    }

    public ExcitingAdParamsModel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        this.mIsNeedHide = true;
        this.mEnableRewardOneMore = true;
        this.mRequestLoadingDialogStyle = LoadingDialogStyle.NO_LOADING;
        this.mOneMoreRound = -1;
        this.mActivityTransitionAnimStyle = C21456018rD.LJ;
        this.needOneStageAmount = -1;
        this.mGroupId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNeedHide = z;
        this.mAdInspire = parcel.readString();
        this.mCreatorId = parcel.readString();
        this.mBannerType = parcel.readInt();
        this.mAdFrom = parcel.readString();
        this.mRequestDataCount = parcel.readInt();
        this.mPatchType = parcel.readString();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mFullScreen = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mIsPreload = z3;
        try {
            String string = parcel.readString();
            if (!TextUtils.isEmpty(string)) {
                this.mJsonExtra = new JSONObject(string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.ExcitingAdParamsModel", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.mEnableRewardOneMore = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.mEnableInnerPrecontrol = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.mRewardVideo = z6;
        this.mCoinExtraStr = parcel.readString();
        this.mTaskParams = parcel.readString();
        this.mRewardInfo = parcel.readString();
        this.mRewardExtra = parcel.readString();
        this.mChangedTimes = parcel.readInt();
        this.mFeedbackChangedTimes = parcel.readInt();
        this.mFeedbackCid = parcel.readLong();
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.mDisableTemplateCache = z7;
        try {
            this.mCustomerEventExtra = new JSONObject(parcel.readString());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.exc.mo.ExcitingAdParamsModel", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            this.mBusinessExtraData = new JSONObject(parcel.readString());
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.exc.mo.ExcitingAdParamsModel", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.mRewardTimes = parcel.readInt();
        this.mCreatorScene = parcel.readString();
        this.mRitIdentity = parcel.readInt();
        this.mShowRequestLoading = parcel.readByte() != 0;
        this.mRequestLoadingDialogStyle = LoadingDialogStyle.values()[parcel.readInt()];
        this.mInspireTime = parcel.readInt();
        this.isChangeFromOneStageRewardInfo = parcel.readInt();
        this.mOneMoreRound = parcel.readInt();
        this.mTaskKey = parcel.readString();
        this.mActivityTransitionAnimStyle = (C21456018rD) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), parcel.readString(), C21456018rD.class);
        this.needOneStageAmount = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        parcel.writeString(this.mGroupId);
        parcel.writeByte(this.mIsNeedHide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mAdInspire);
        parcel.writeString(this.mCreatorId);
        parcel.writeInt(this.mBannerType);
        parcel.writeString(this.mAdFrom);
        parcel.writeInt(this.mRequestDataCount);
        parcel.writeString(this.mPatchType);
        parcel.writeByte(this.mFullScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsPreload ? (byte) 1 : (byte) 0);
        JSONObject jSONObject = this.mJsonExtra;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        parcel.writeByte(this.mEnableRewardOneMore ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mEnableInnerPrecontrol ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mRewardVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mCoinExtraStr);
        parcel.writeString(this.mTaskParams);
        parcel.writeString(this.mRewardInfo);
        parcel.writeString(this.mRewardExtra);
        parcel.writeInt(this.mChangedTimes);
        parcel.writeInt(this.mFeedbackChangedTimes);
        parcel.writeLong(this.mFeedbackCid);
        parcel.writeByte(this.mDisableTemplateCache ? (byte) 1 : (byte) 0);
        JSONObject jSONObject2 = this.mCustomerEventExtra;
        if (jSONObject2 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        JSONObject jSONObject3 = this.mBusinessExtraData;
        if (jSONObject3 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        }
        parcel.writeString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
        parcel.writeInt(this.mRewardTimes);
        parcel.writeString(this.mCreatorScene);
        parcel.writeInt(this.mRitIdentity);
        parcel.writeByte(this.mShowRequestLoading ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mRequestLoadingDialogStyle.ordinal());
        parcel.writeInt(this.mInspireTime);
        parcel.writeInt(this.isChangeFromOneStageRewardInfo);
        parcel.writeInt(this.mOneMoreRound);
        parcel.writeString(this.mTaskKey);
        parcel.writeString(this.mActivityTransitionAnimStyle.toString());
        parcel.writeInt(this.needOneStageAmount);
    }
}
