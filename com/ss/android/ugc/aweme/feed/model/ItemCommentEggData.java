package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public class ItemCommentEggData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ItemCommentEggData> CREATOR = new C445510HSg(ItemCommentEggData.class);

    @SerializedName("compliance_data")
    public String complianceData;

    @SerializedName("config_id")
    public String configId;

    @SerializedName("egg_id")
    public String eggId;

    @SerializedName("file_type")
    public String fileType;

    @SerializedName("material_url")
    public String materialUrl;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("regex")
    public String regex;

    @SerializedName("web_url")
    public String webUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.regex);
        parcel.writeString(this.fileType);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.materialUrl);
        parcel.writeString(this.eggId);
        parcel.writeString(this.complianceData);
        parcel.writeString(this.configId);
    }

    public ItemCommentEggData() {
    }

    public String getComplianceData() {
        return this.complianceData;
    }

    public String getConfigId() {
        return this.configId;
    }

    public String getEggId() {
        return this.eggId;
    }

    public String getFileType() {
        return this.fileType;
    }

    public String getMaterialUrl() {
        return this.materialUrl;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getRegex() {
        return this.regex;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemCommentEggData{regex='");
        sb.append(this.regex);
        sb.append('\'');
        sb.append(", fileType='");
        sb.append(this.fileType);
        sb.append('\'');
        sb.append(", webUrl='");
        sb.append(this.webUrl);
        sb.append('\'');
        sb.append(", openUrl='");
        sb.append(this.openUrl);
        sb.append('\'');
        sb.append(", materialUrl='");
        sb.append(this.materialUrl);
        sb.append('\'');
        sb.append(", eggId='");
        sb.append(this.eggId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setComplianceData(String str) {
        this.complianceData = str;
    }

    public void setConfigId(String str) {
        this.configId = str;
    }

    public void setEggId(String str) {
        this.eggId = str;
    }

    public void setFileType(String str) {
        this.fileType = str;
    }

    public void setMaterialUrl(String str) {
        this.materialUrl = str;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setRegex(String str) {
        this.regex = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public ItemCommentEggData(Parcel parcel) {
        this.regex = parcel.readString();
        this.fileType = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
        this.materialUrl = parcel.readString();
        this.eggId = parcel.readString();
        this.complianceData = parcel.readString();
        this.configId = parcel.readString();
    }
}
