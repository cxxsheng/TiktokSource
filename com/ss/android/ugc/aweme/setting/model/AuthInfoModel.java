package com.ss.android.ugc.aweme.setting.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AuthInfoModel implements Serializable {

    @SerializedName("authorized_time")
    public String authorizedTime;

    @SerializedName("client_key")
    public String clientKey;

    @SerializedName("icon")
    public String icon;

    @SerializedName("name")
    public String name;

    @SerializedName("scope_names")
    public List<String> scopeNames;

    @SerializedName("status")
    public String status;

    public final AuthInfoModel copy(String str, String str2, String str3, List<String> list, String str4, String str5) {
        return new AuthInfoModel(str, str2, str3, list, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthInfoModel)) {
            return false;
        }
        AuthInfoModel authInfoModel = (AuthInfoModel) obj;
        return Intrinsics.areEqual(this.name, authInfoModel.name) && Intrinsics.areEqual(this.authorizedTime, authInfoModel.authorizedTime) && Intrinsics.areEqual(this.icon, authInfoModel.icon) && Intrinsics.areEqual(this.scopeNames, authInfoModel.scopeNames) && Intrinsics.areEqual(this.status, authInfoModel.status) && Intrinsics.areEqual(this.clientKey, authInfoModel.clientKey);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorizedTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.scopeNames;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clientKey;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthInfoModel(name=");
        sb.append(this.name);
        sb.append(", authorizedTime=");
        sb.append(this.authorizedTime);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", scopeNames=");
        sb.append(this.scopeNames);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", clientKey=");
        sb.append(this.clientKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorizedTime() {
        return this.authorizedTime;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getScopeNames() {
        return this.scopeNames;
    }

    public final String getStatus() {
        return this.status;
    }

    public AuthInfoModel() {
        this(null, null, null, new ArrayList(), null, null);
    }

    public final void setAuthorizedTime(String str) {
        this.authorizedTime = str;
    }

    public final void setClientKey(String str) {
        this.clientKey = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setScopeNames(List<String> list) {
        this.scopeNames = list;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public AuthInfoModel(String str, String str2, String str3, List<String> list, String str4, String str5) {
        this.name = str;
        this.authorizedTime = str2;
        this.icon = str3;
        this.scopeNames = list;
        this.status = str4;
        this.clientKey = str5;
    }
}
