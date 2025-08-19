package com.ss.android.ugc.aweme.photo.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PermissionWrapper implements Serializable {

    @SerializedName("allowRecommend")
    public final int allowRecommend;

    @SerializedName("dontShareUidList")
    public final List<String> dontShareUidList;

    @SerializedName("excludeUserList")
    public final List<User> excludeUserList;

    @SerializedName("needResetAdvancedSettings")
    public final boolean needResetAdvancedSettings;

    @SerializedName("partSeeUserList")
    public final List<User> partSeeUserList;

    @SerializedName("permission")
    public final int permission;

    @SerializedName("xgPermission")
    public final int xgPermission;

    public final PermissionWrapper copy(int i, List<? extends User> list, int i2, List<? extends User> list2, boolean z, int i3, List<String> list3) {
        return new PermissionWrapper(i, list, i2, list2, z, i3, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermissionWrapper)) {
            return false;
        }
        PermissionWrapper permissionWrapper = (PermissionWrapper) obj;
        return this.permission == permissionWrapper.permission && Intrinsics.areEqual(this.excludeUserList, permissionWrapper.excludeUserList) && this.allowRecommend == permissionWrapper.allowRecommend && Intrinsics.areEqual(this.partSeeUserList, permissionWrapper.partSeeUserList) && this.needResetAdvancedSettings == permissionWrapper.needResetAdvancedSettings && this.xgPermission == permissionWrapper.xgPermission && Intrinsics.areEqual(this.dontShareUidList, permissionWrapper.dontShareUidList);
    }

    public int hashCode() {
        int i = this.permission * 31;
        List<User> list = this.excludeUserList;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.allowRecommend) * 31;
        List<User> list2 = this.partSeeUserList;
        int iHashCode2 = (((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.needResetAdvancedSettings ? 1231 : 1237)) * 31) + this.xgPermission) * 31;
        List<String> list3 = this.dontShareUidList;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionWrapper(permission=");
        sb.append(this.permission);
        sb.append(", excludeUserList=");
        sb.append(this.excludeUserList);
        sb.append(", allowRecommend=");
        sb.append(this.allowRecommend);
        sb.append(", partSeeUserList=");
        sb.append(this.partSeeUserList);
        sb.append(", needResetAdvancedSettings=");
        sb.append(this.needResetAdvancedSettings);
        sb.append(", xgPermission=");
        sb.append(this.xgPermission);
        sb.append(", dontShareUidList=");
        sb.append(this.dontShareUidList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAllowRecommend() {
        return this.allowRecommend;
    }

    public final List<String> getDontShareUidList() {
        return this.dontShareUidList;
    }

    public final List<User> getExcludeUserList() {
        return this.excludeUserList;
    }

    public final boolean getNeedResetAdvancedSettings() {
        return this.needResetAdvancedSettings;
    }

    public final List<User> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final int getPermission() {
        return this.permission;
    }

    public final int getXgPermission() {
        return this.xgPermission;
    }

    public PermissionWrapper() {
        this(0, null, 0, null, false, 0, null);
    }

    public PermissionWrapper(int i) {
        this(i, null, 0, null, false, 0, null);
    }

    public PermissionWrapper(int i, List<? extends User> list) {
        this(i, list, 0, null, false, 0, null);
    }

    public PermissionWrapper(int i, List<? extends User> list, int i2) {
        this(i, list, i2, null, false, 0, null);
    }

    public PermissionWrapper(int i, List<? extends User> list, int i2, List<? extends User> list2) {
        this(i, list, i2, list2, false, 0, null);
    }

    public PermissionWrapper(int i, List<? extends User> list, int i2, List<? extends User> list2, boolean z) {
        this(i, list, i2, list2, z, 0, null);
    }

    public PermissionWrapper(int i, List<? extends User> list, int i2, List<? extends User> list2, boolean z, int i3) {
        this(i, list, i2, list2, z, i3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PermissionWrapper(int i, List<? extends User> list, int i2, List<? extends User> list2, boolean z, int i3, List<String> list3) {
        this.permission = i;
        this.excludeUserList = list;
        this.allowRecommend = i2;
        this.partSeeUserList = list2;
        this.needResetAdvancedSettings = z;
        this.xgPermission = i3;
        this.dontShareUidList = list3;
    }
}
