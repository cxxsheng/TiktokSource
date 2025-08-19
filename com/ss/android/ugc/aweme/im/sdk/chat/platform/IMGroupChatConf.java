package com.ss.android.ugc.aweme.im.sdk.chat.platform;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes22.dex */
public final class IMGroupChatConf extends BaseResponse implements Serializable {
    public static final Parcelable.Creator<IMGroupChatConf> CREATOR = new C445510HSg(IMGroupChatConf.class);

    @SerializedName("feature_bundle_map")
    public final Map<String, GroupChatFeatureMap> bundleMap;

    @SerializedName("management_page_layout_map")
    public final Map<String, GroupChatLayoutConf> managePageLayout;

    @SerializedName("setting_page_layout_map")
    public final Map<String, GroupChatLayoutConf> settingPageLayout;

    public IMGroupChatConf(Parcel parcel) {
        super(parcel);
        this.bundleMap = parcel.readHashMap(IMGroupChatConf.class.getClassLoader());
        this.settingPageLayout = parcel.readHashMap(IMGroupChatConf.class.getClassLoader());
        this.managePageLayout = parcel.readHashMap(IMGroupChatConf.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeMap(this.bundleMap);
        parcel.writeMap(this.settingPageLayout);
        parcel.writeMap(this.managePageLayout);
    }

    public IMGroupChatConf() {
    }

    public final Map<String, GroupChatFeatureMap> getBundleMap() {
        return this.bundleMap;
    }

    public final Map<String, GroupChatLayoutConf> getManagePageLayout() {
        return this.managePageLayout;
    }

    public final Map<String, GroupChatLayoutConf> getSettingPageLayout() {
        return this.settingPageLayout;
    }
}
