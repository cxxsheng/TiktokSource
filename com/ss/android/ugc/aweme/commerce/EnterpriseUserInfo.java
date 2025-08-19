package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.ProfileLimitInfo;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes33.dex */
public class EnterpriseUserInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterpriseUserInfo> CREATOR = new C445510HSg(EnterpriseUserInfo.class);

    @SerializedName("attic_info")
    public AtticInfo atticInfo;

    @SerializedName("blue_label_edit_jump_url")
    public String blueLabelEditJumpUrl;

    @SerializedName("commerce_info")
    public CommerceInfo commerceInfo;

    @SerializedName("e_role_key")
    public String eRoleKey;

    @SerializedName("elite_center")
    public EliteCenter eliteCenter;

    @SerializedName("limiters")
    public List<EnterpriseLimiter> limiters;

    @SerializedName("permissions")
    public List<EnterprisePermission> permissions;

    @SerializedName("profile_edit_button")
    public ProfileEditButton profileEditButton;

    @SerializedName("profile_limit_info")
    public ProfileLimitInfo profileLimitInfo;

    @SerializedName("tab_ceiling_toast")
    public List<EnterpriseCommonToast> tabCeilingToast;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.commerceInfo, i);
        parcel.writeString(this.eRoleKey);
        parcel.writeTypedList(this.permissions);
        parcel.writeParcelable(this.atticInfo, i);
        parcel.writeTypedList(this.tabCeilingToast);
        parcel.writeTypedList(this.limiters);
        parcel.writeParcelable(this.profileEditButton, i);
        parcel.writeParcelable(this.eliteCenter, i);
        parcel.writeParcelable(this.profileLimitInfo, i);
        parcel.writeString(this.blueLabelEditJumpUrl);
    }

    public EnterpriseUserInfo() {
    }

    public AtticInfo getAtticInfo() {
        return this.atticInfo;
    }

    public String getBlueLabelEditJumpUrl() {
        return this.blueLabelEditJumpUrl;
    }

    public CommerceInfo getCommerceInfo() {
        return this.commerceInfo;
    }

    public String getERoleKey() {
        return this.eRoleKey;
    }

    public EliteCenter getEliteCenter() {
        return this.eliteCenter;
    }

    public List<EnterpriseLimiter> getLimiters() {
        return this.limiters;
    }

    public List<EnterprisePermission> getPermissions() {
        return this.permissions;
    }

    public ProfileEditButton getProfileEditButton() {
        return this.profileEditButton;
    }

    public ProfileLimitInfo getProfileLimitInfo() {
        return this.profileLimitInfo;
    }

    public List<EnterpriseCommonToast> getTabCeilingToast() {
        return this.tabCeilingToast;
    }

    public String geteRoleKey() {
        return this.eRoleKey;
    }

    public void setAtticInfo(AtticInfo atticInfo) {
        this.atticInfo = atticInfo;
    }

    public void setBlueLabelEditJumpUrl(String str) {
        this.blueLabelEditJumpUrl = str;
    }

    public void setCommerceInfo(CommerceInfo commerceInfo) {
        this.commerceInfo = commerceInfo;
    }

    public void setERoleKey(String str) {
        this.eRoleKey = str;
    }

    public void setEliteCenter(EliteCenter eliteCenter) {
        this.eliteCenter = eliteCenter;
    }

    public void setLimiters(List<EnterpriseLimiter> list) {
        this.limiters = list;
    }

    public void setPermissions(List<EnterprisePermission> list) {
        this.permissions = list;
    }

    public void setProfileEditButton(ProfileEditButton profileEditButton) {
        this.profileEditButton = profileEditButton;
    }

    public void setTabCeilingToast(List<EnterpriseCommonToast> list) {
        this.tabCeilingToast = list;
    }

    public void seteRoleKey(String str) {
        this.eRoleKey = str;
    }

    public boolean hasPermission(String str) {
        List<EnterprisePermission> list;
        if (!TextUtils.isEmpty(str) && (list = this.permissions) != null && !list.isEmpty()) {
            Iterator<EnterprisePermission> it = this.permissions.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(str, it.next().getKey())) {
                    return true;
                }
            }
        }
        return false;
    }

    public EnterpriseUserInfo(Parcel parcel) {
        this.commerceInfo = (CommerceInfo) parcel.readParcelable(CommerceInfo.class.getClassLoader());
        this.eRoleKey = parcel.readString();
        this.permissions = parcel.createTypedArrayList(EnterprisePermission.CREATOR);
        this.atticInfo = (AtticInfo) parcel.readParcelable(AtticInfo.class.getClassLoader());
        this.tabCeilingToast = parcel.createTypedArrayList(EnterpriseCommonToast.CREATOR);
        this.limiters = parcel.createTypedArrayList(EnterpriseLimiter.CREATOR);
        this.profileEditButton = (ProfileEditButton) parcel.readParcelable(ProfileEditButton.class.getClassLoader());
        this.eliteCenter = (EliteCenter) parcel.readParcelable(EliteCenter.class.getClassLoader());
        this.profileLimitInfo = (ProfileLimitInfo) parcel.readParcelable(ProfileLimitInfo.class.getClassLoader());
        this.blueLabelEditJumpUrl = parcel.readString();
    }
}
