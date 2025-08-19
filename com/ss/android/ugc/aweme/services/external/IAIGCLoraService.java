package com.ss.android.ugc.aweme.services.external;

import X.C0GJ5;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public interface IAIGCLoraService {

    /* loaded from: classes45.dex */
    public interface ICreateModelCallback extends Serializable {
        void onFailed(Integer num);

        boolean onPause(String str, Function0<Unit> function0);

        void onSuccess(String str, AiPortraitModelListResponse aiPortraitModelListResponse);
    }

    String chooseModel(Context context, Business business, ICreateModelCallback iCreateModelCallback, String str, MultiPortraitMobParam multiPortraitMobParam, AiPortraitModelListResponse aiPortraitModelListResponse);

    String createModel(Context context, Business business, boolean z, ICreateModelCallback iCreateModelCallback, String str, MultiPortraitMobParam multiPortraitMobParam, String str2);

    Object createMultiPortraitTask(Business business, String str, int i, List<MultiPortraitModelInfo> list, String str2, String str3, String str4, Continuation<? super MultiPortraitTaskInfo> continuation);

    void destroyCallback(String str);

    Object getDefaultModel(Business business, Continuation<? super AiPortraitModelStruct> continuation);

    Object getModelList(Business business, Continuation<? super Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation);

    Object getMultiPortraitTask(Business business, String str, String str2, String str3, Continuation<? super MultiPortraitTaskDetail> continuation);

    Integer getRunningPortraitResId(Context context, int i);

    Object joinMultiPortraitTask(Business business, String str, String str2, List<MultiPortraitModelInfo> list, String str3, String str4, String str5, Continuation<? super MultiPortraitTaskInfo> continuation);

    void publishMultiPortraitWithoutDraft(Business business, Context context, String str, MultiPortraitMobParam multiPortraitMobParam);

    String retryFailedModel(Context context, String str, Business business, boolean z, ICreateModelCallback iCreateModelCallback, String str2, MultiPortraitMobParam multiPortraitMobParam);

    void shootMultiPortraitWithFriends(Business business, Context context, String str, String str2, boolean z, String str3, MultiPortraitMobParam multiPortraitMobParam, AiPortraitModelListResponse aiPortraitModelListResponse);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Business implements Parcelable {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Business[] $VALUES;
        public static final Parcelable.Creator<Business> CREATOR;
        public final String enterFrom;
        public static final Business IM_GROUP_CHAT = new Business("IM_GROUP_CHAT", 0, "multi_portrait_im_group_chat");
        public static final Business IM_EXTERNAL_SHARE = new Business("IM_EXTERNAL_SHARE", 1, "multi_portrait_im_external_share");
        public static final Business Camera = new Business("Camera", 2, "multi_portrait_camera");

        public static final class Creator implements Parcelable.Creator<Business> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Business createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return Business.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Business[] newArray(int i) {
                return new Business[i];
            }
        }

        public static final /* synthetic */ Business[] $values() {
            return new Business[]{IM_GROUP_CHAT, IM_EXTERNAL_SHARE, Camera};
        }

        public static EnumEntries<Business> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public static Business[] values() {
            return (Business[]) $VALUES.clone();
        }

        static {
            Business[] businessArr$values = $values();
            $VALUES = businessArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(businessArr$values);
            CREATOR = new Creator();
        }

        public static Business valueOf(String str) {
            return (Business) Enum.valueOf(Business.class, str);
        }

        public Business(String str, int i, String str2) {
            this.enterFrom = str2;
        }
    }

    public static final class MultiPortraitMobParam implements Parcelable {
        public static final Parcelable.Creator<MultiPortraitMobParam> CREATOR = new Creator();
        public final String aiEntrance;
        public final String aiRoleEnterMethod;
        public final String enterFrom;
        public final String enterMethod;
        public final int loraAIMaterialType;
        public final String shootWay;

        public static final class Creator implements Parcelable.Creator<MultiPortraitMobParam> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MultiPortraitMobParam createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MultiPortraitMobParam(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MultiPortraitMobParam[] newArray(int i) {
                return new MultiPortraitMobParam[i];
            }
        }

        public final MultiPortraitMobParam copy(String enterFrom, String aiEntrance, String shootWay, int i, String str, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(aiEntrance, "aiEntrance");
            Intrinsics.checkNotNullParameter(shootWay, "shootWay");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return new MultiPortraitMobParam(enterFrom, aiEntrance, shootWay, i, str, enterMethod);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiPortraitMobParam)) {
                return false;
            }
            MultiPortraitMobParam multiPortraitMobParam = (MultiPortraitMobParam) obj;
            return Intrinsics.areEqual(this.enterFrom, multiPortraitMobParam.enterFrom) && Intrinsics.areEqual(this.aiEntrance, multiPortraitMobParam.aiEntrance) && Intrinsics.areEqual(this.shootWay, multiPortraitMobParam.shootWay) && this.loraAIMaterialType == multiPortraitMobParam.loraAIMaterialType && Intrinsics.areEqual(this.aiRoleEnterMethod, multiPortraitMobParam.aiRoleEnterMethod) && Intrinsics.areEqual(this.enterMethod, multiPortraitMobParam.enterMethod);
        }

        public int hashCode() {
            int iHashCode = ((((((this.enterFrom.hashCode() * 31) + this.aiEntrance.hashCode()) * 31) + this.shootWay.hashCode()) * 31) + this.loraAIMaterialType) * 31;
            String str = this.aiRoleEnterMethod;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.enterMethod.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiPortraitMobParam(enterFrom=");
            sb.append(this.enterFrom);
            sb.append(", aiEntrance=");
            sb.append(this.aiEntrance);
            sb.append(", shootWay=");
            sb.append(this.shootWay);
            sb.append(", loraAIMaterialType=");
            sb.append(this.loraAIMaterialType);
            sb.append(", aiRoleEnterMethod=");
            sb.append(this.aiRoleEnterMethod);
            sb.append(", enterMethod=");
            sb.append(this.enterMethod);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.enterFrom);
            dest.writeString(this.aiEntrance);
            dest.writeString(this.shootWay);
            dest.writeInt(this.loraAIMaterialType);
            dest.writeString(this.aiRoleEnterMethod);
            dest.writeString(this.enterMethod);
        }

        public final String getAiEntrance() {
            return this.aiEntrance;
        }

        public final String getAiRoleEnterMethod() {
            return this.aiRoleEnterMethod;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public final int getLoraAIMaterialType() {
            return this.loraAIMaterialType;
        }

        public final String getShootWay() {
            return this.shootWay;
        }

        public MultiPortraitMobParam() {
            this("", "", "", C0GJ5.LIZ.intValue(), null, "");
        }

        public MultiPortraitMobParam(String enterFrom, String aiEntrance, String shootWay, int i, String str, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(aiEntrance, "aiEntrance");
            Intrinsics.checkNotNullParameter(shootWay, "shootWay");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            this.enterFrom = enterFrom;
            this.aiEntrance = aiEntrance;
            this.shootWay = shootWay;
            this.loraAIMaterialType = i;
            this.aiRoleEnterMethod = str;
            this.enterMethod = enterMethod;
        }
    }

    public static final class MultiPortraitModelInfo implements Serializable {

        @SerializedName("im_extra")
        public final String extra;

        @SerializedName("model_id")
        public final String modelId;

        private Object[] getObjects() {
            return new Object[]{this.modelId, this.extra};
        }

        public final MultiPortraitModelInfo copy(String modelId, String extra) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(extra, "extra");
            return new MultiPortraitModelInfo(modelId, extra);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MultiPortraitModelInfo) {
                return CheckNpe.checkEqual(((MultiPortraitModelInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IAIGCLoraService$MultiPortraitModelInfo:%s,%s", getObjects());
        }

        public final String getExtra() {
            return this.extra;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public MultiPortraitModelInfo(String modelId, String extra) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(extra, "extra");
            this.modelId = modelId;
            this.extra = extra;
        }
    }

    public static final class MultiPortraitSlotInfo implements Serializable {
        public final int index;
        public final boolean isSponsor;
        public final String modelId;
        public final int modelStatus;
        public final UrlModel modelUrl;
        public final Integer modelUserType;
        public final Long userId;

        public final MultiPortraitSlotInfo copy(int i, String str, UrlModel urlModel, int i2, Long l, boolean z, Integer num) {
            return new MultiPortraitSlotInfo(i, str, urlModel, i2, l, z, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiPortraitSlotInfo)) {
                return false;
            }
            MultiPortraitSlotInfo multiPortraitSlotInfo = (MultiPortraitSlotInfo) obj;
            return this.index == multiPortraitSlotInfo.index && Intrinsics.areEqual(this.modelId, multiPortraitSlotInfo.modelId) && Intrinsics.areEqual(this.modelUrl, multiPortraitSlotInfo.modelUrl) && this.modelStatus == multiPortraitSlotInfo.modelStatus && Intrinsics.areEqual(this.userId, multiPortraitSlotInfo.userId) && this.isSponsor == multiPortraitSlotInfo.isSponsor && Intrinsics.areEqual(this.modelUserType, multiPortraitSlotInfo.modelUserType);
        }

        public int hashCode() {
            int i = this.index * 31;
            String str = this.modelId;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            UrlModel urlModel = this.modelUrl;
            int iHashCode2 = (((iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.modelStatus) * 31;
            Long l = this.userId;
            int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + (this.isSponsor ? 1231 : 1237)) * 31;
            Integer num = this.modelUserType;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiPortraitSlotInfo(index=");
            sb.append(this.index);
            sb.append(", modelId=");
            sb.append(this.modelId);
            sb.append(", modelUrl=");
            sb.append(this.modelUrl);
            sb.append(", modelStatus=");
            sb.append(this.modelStatus);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", isSponsor=");
            sb.append(this.isSponsor);
            sb.append(", modelUserType=");
            sb.append(this.modelUserType);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final int getModelStatus() {
            return this.modelStatus;
        }

        public final UrlModel getModelUrl() {
            return this.modelUrl;
        }

        public final Integer getModelUserType() {
            return this.modelUserType;
        }

        public final Long getUserId() {
            return this.userId;
        }

        public final boolean isSponsor() {
            return this.isSponsor;
        }

        public MultiPortraitSlotInfo(int i, String str, UrlModel urlModel, int i2, Long l, boolean z, Integer num) {
            this.index = i;
            this.modelId = str;
            this.modelUrl = urlModel;
            this.modelStatus = i2;
            this.userId = l;
            this.isSponsor = z;
            this.modelUserType = num;
        }
    }

    public static final class MultiPortraitTaskDetail implements Serializable {
        public final Integer errorCode;
        public final String errorSubTitle;
        public final String errorTitle;
        public final List<MultiPortraitSlotInfo> slotList;
        public final Integer slotNum;
        public final Integer statusCode;
        public final String statusMsg;
        public final String taskId;
        public final Integer taskStatus;
        public final Long updateTime;
        public final Integer waitMinutes;
        public final String waitTimeTip;

        public final MultiPortraitTaskDetail copy(Integer num, String str, String str2, Integer num2, Integer num3, List<MultiPortraitSlotInfo> list, Long l, Integer num4, String str3, Integer num5, String str4, String str5) {
            return new MultiPortraitTaskDetail(num, str, str2, num2, num3, list, l, num4, str3, num5, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiPortraitTaskDetail)) {
                return false;
            }
            MultiPortraitTaskDetail multiPortraitTaskDetail = (MultiPortraitTaskDetail) obj;
            return Intrinsics.areEqual(this.statusCode, multiPortraitTaskDetail.statusCode) && Intrinsics.areEqual(this.statusMsg, multiPortraitTaskDetail.statusMsg) && Intrinsics.areEqual(this.taskId, multiPortraitTaskDetail.taskId) && Intrinsics.areEqual(this.taskStatus, multiPortraitTaskDetail.taskStatus) && Intrinsics.areEqual(this.slotNum, multiPortraitTaskDetail.slotNum) && Intrinsics.areEqual(this.slotList, multiPortraitTaskDetail.slotList) && Intrinsics.areEqual(this.updateTime, multiPortraitTaskDetail.updateTime) && Intrinsics.areEqual(this.waitMinutes, multiPortraitTaskDetail.waitMinutes) && Intrinsics.areEqual(this.waitTimeTip, multiPortraitTaskDetail.waitTimeTip) && Intrinsics.areEqual(this.errorCode, multiPortraitTaskDetail.errorCode) && Intrinsics.areEqual(this.errorTitle, multiPortraitTaskDetail.errorTitle) && Intrinsics.areEqual(this.errorSubTitle, multiPortraitTaskDetail.errorSubTitle);
        }

        public int hashCode() {
            Integer num = this.statusCode;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.statusMsg;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.taskId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.taskStatus;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.slotNum;
            int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
            List<MultiPortraitSlotInfo> list = this.slotList;
            int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
            Long l = this.updateTime;
            int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
            Integer num4 = this.waitMinutes;
            int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
            String str3 = this.waitTimeTip;
            int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num5 = this.errorCode;
            int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
            String str4 = this.errorTitle;
            int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.errorSubTitle;
            return iHashCode11 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "MultiPortraitTaskDetail(statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", taskId=" + this.taskId + ", taskStatus=" + this.taskStatus + ", slotNum=" + this.slotNum + ", slotList=" + this.slotList + ", updateTime=" + this.updateTime + ", waitMinutes=" + this.waitMinutes + ", waitTimeTip=" + this.waitTimeTip + ", errorCode=" + this.errorCode + ", errorTitle=" + this.errorTitle + ", errorSubTitle=" + this.errorSubTitle + ')';
        }

        public final Integer getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorSubTitle() {
            return this.errorSubTitle;
        }

        public final String getErrorTitle() {
            return this.errorTitle;
        }

        public final List<MultiPortraitSlotInfo> getSlotList() {
            return this.slotList;
        }

        public final Integer getSlotNum() {
            return this.slotNum;
        }

        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final Integer getTaskStatus() {
            return this.taskStatus;
        }

        public final Long getUpdateTime() {
            return this.updateTime;
        }

        public final Integer getWaitMinutes() {
            return this.waitMinutes;
        }

        public final String getWaitTimeTip() {
            return this.waitTimeTip;
        }

        public MultiPortraitTaskDetail() {
            this(-1, "", null, -1, -1, null, null, null, null, -1, null, null);
        }

        public MultiPortraitTaskDetail(Integer num, String str, String str2, Integer num2, Integer num3, List<MultiPortraitSlotInfo> list, Long l, Integer num4, String str3, Integer num5, String str4, String str5) {
            this.statusCode = num;
            this.statusMsg = str;
            this.taskId = str2;
            this.taskStatus = num2;
            this.slotNum = num3;
            this.slotList = list;
            this.updateTime = l;
            this.waitMinutes = num4;
            this.waitTimeTip = str3;
            this.errorCode = num5;
            this.errorTitle = str4;
            this.errorSubTitle = str5;
        }
    }

    /* loaded from: classes6.dex */
    public static final class MultiPortraitTaskInfo {
        public final Integer statusCode;
        public final String statusMsg;
        public final String taskId;
        public final Integer taskStatus;

        public final MultiPortraitTaskInfo copy(Integer num, String str, String str2, Integer num2) {
            return new MultiPortraitTaskInfo(num, str, str2, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiPortraitTaskInfo)) {
                return false;
            }
            MultiPortraitTaskInfo multiPortraitTaskInfo = (MultiPortraitTaskInfo) obj;
            return Intrinsics.areEqual(this.statusCode, multiPortraitTaskInfo.statusCode) && Intrinsics.areEqual(this.statusMsg, multiPortraitTaskInfo.statusMsg) && Intrinsics.areEqual(this.taskId, multiPortraitTaskInfo.taskId) && Intrinsics.areEqual(this.taskStatus, multiPortraitTaskInfo.taskStatus);
        }

        public int hashCode() {
            Integer num = this.statusCode;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.statusMsg;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.taskId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num2 = this.taskStatus;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiPortraitTaskInfo(statusCode=");
            sb.append(this.statusCode);
            sb.append(", statusMsg=");
            sb.append(this.statusMsg);
            sb.append(", taskId=");
            sb.append(this.taskId);
            sb.append(", taskStatus=");
            sb.append(this.taskStatus);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final Integer getTaskStatus() {
            return this.taskStatus;
        }

        public MultiPortraitTaskInfo() {
            this(-1, "", null, -1);
        }

        public MultiPortraitTaskInfo(Integer num, String str, String str2, Integer num2) {
            this.statusCode = num;
            this.statusMsg = str;
            this.taskId = str2;
            this.taskStatus = num2;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ Object getMultiPortraitTask$default(IAIGCLoraService iAIGCLoraService, Business business, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
            String str4 = str2;
            if (obj == null) {
                String str5 = null;
                if ((i & 4) != 0) {
                    str4 = null;
                }
                if ((i & 8) == 0) {
                    str5 = str3;
                }
                return iAIGCLoraService.getMultiPortraitTask(business, str, str4, str5, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMultiPortraitTask");
        }

        public static /* synthetic */ String createModel$default(IAIGCLoraService iAIGCLoraService, Context context, Business business, boolean z, ICreateModelCallback iCreateModelCallback, String str, MultiPortraitMobParam multiPortraitMobParam, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 64) != 0) {
                    str2 = null;
                }
                return iAIGCLoraService.createModel(context, business, z, iCreateModelCallback, str, multiPortraitMobParam, str2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createModel");
        }

        public static /* synthetic */ Object createMultiPortraitTask$default(IAIGCLoraService iAIGCLoraService, Business business, String str, int i, List list, String str2, String str3, String str4, Continuation continuation, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 64) != 0) {
                    str4 = null;
                }
                return iAIGCLoraService.createMultiPortraitTask(business, str, i, list, str2, str3, str4, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMultiPortraitTask");
        }
    }
}
