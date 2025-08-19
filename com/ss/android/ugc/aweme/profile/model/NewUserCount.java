package com.ss.android.ugc.aweme.profile.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Map;

/* loaded from: classes17.dex */
public class NewUserCount extends BaseResponse {
    public static final Parcelable.Creator<NewUserCount> CREATOR = new Parcelable.Creator<NewUserCount>() { // from class: com.ss.android.ugc.aweme.profile.model.NewUserCount.1
        @Override // android.os.Parcelable.Creator
        public final NewUserCount[] newArray(int i) {
            return new NewUserCount[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NewUserCount createFromParcel(Parcel parcel) {
            return new NewUserCount(parcel);
        }
    };
    public int count;

    @SerializedName("users")
    public List<RecCountUserStruct> users;

    public static class RecCountUserStruct {

        @SerializedName("client_reason_meta")
        public String clientReasonMeta;

        @SerializedName("reason_code")
        public String reasonCode;

        @SerializedName("recall_codes")
        public Map<String, Boolean> recallCodes;

        @SerializedName("recommend_reason")
        public String recommendReason;

        @SerializedName("user_id")
        public Long uid;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NewUserCount() {
    }

    public int getCount() {
        return this.count;
    }

    public List<RecCountUserStruct> getUsers() {
        return this.users;
    }

    public String getUsersJsonString() {
        List<RecCountUserStruct> list = this.users;
        if (list != null) {
            try {
                return GsonUtil.toJson(list);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.mo.new103", "guse3jstr", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setUserList(List<RecCountUserStruct> list) {
        this.users = list;
    }

    public NewUserCount(int i) {
        this.count = i;
    }

    public NewUserCount(Parcel parcel) {
        this.count = parcel.readInt();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.count);
    }
}
