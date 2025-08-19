package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;

/* loaded from: classes31.dex */
public final class IMPlatformGlobalConf extends BaseResponse implements Serializable {
    public static final Parcelable.Creator<IMPlatformGlobalConf> CREATOR = new C445510HSg(IMPlatformGlobalConf.class);

    @SerializedName("group_config")
    public final GroupConfig groupConfig;

    @SerializedName("message_type_setting_list")
    public final List<MessageMenuConf> messageTypeSettings;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.messageTypeSettings);
        parcel.writeParcelable(this.groupConfig, i);
    }

    public IMPlatformGlobalConf() {
    }

    public final GroupConfig getGroupConfig() {
        return this.groupConfig;
    }

    public final List<MessageMenuConf> getMessageTypeSettings() {
        return this.messageTypeSettings;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        String strJoinToString$default;
        List<MessageMenuConf> list = this.messageTypeSettings;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS394S0000000_36.get$arr$(83), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public IMPlatformGlobalConf(Parcel parcel) {
        super(parcel);
        this.messageTypeSettings = parcel.createTypedArrayList(MessageMenuConf.CREATOR);
        this.groupConfig = (GroupConfig) parcel.readParcelable(GroupConfig.class.getClassLoader());
    }
}
