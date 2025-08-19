package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import X.C394760FTb;
import X.InterfaceC390210FBo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ServiceAccount implements Serializable, InterfaceC390210FBo<ServiceAccount> {

    @SerializedName(Constants.APP_ID)
    public int appId;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("service_account_id")
    public String id;

    @SerializedName("service_account_name")
    public String name;

    @SerializedName("permission_control")
    public PermissionControl permissionControl;

    @SerializedName("service_account_icon_type")
    public int serviceAccountIconType;

    @SerializedName("subcategory_list")
    public List<Subcategory> subcategoryList;

    @SerializedName("update_time")
    public long updateTime;

    public final int getAppId() {
        return this.appId;
    }

    public final String getBizExtra() {
        return this.bizExtra;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final PermissionControl getPermissionControl() {
        return this.permissionControl;
    }

    public final int getServiceAccountIconType() {
        return this.serviceAccountIconType;
    }

    public final List<Subcategory> getSubcategoryList() {
        return this.subcategoryList;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC390210FBo
    public ServiceAccount clone() {
        List<Subcategory> listLIZ;
        ServiceAccount serviceAccount = new ServiceAccount();
        serviceAccount.id = this.id;
        serviceAccount.name = this.name;
        serviceAccount.iconUrl = this.iconUrl;
        List<Subcategory> list = this.subcategoryList;
        PermissionControl permissionControlClone = null;
        if (list != null) {
            listLIZ = C394760FTb.LIZ(list);
        } else {
            listLIZ = null;
        }
        serviceAccount.subcategoryList = listLIZ;
        PermissionControl permissionControl = this.permissionControl;
        if (permissionControl != null) {
            permissionControlClone = permissionControl.clone();
        }
        serviceAccount.permissionControl = permissionControlClone;
        serviceAccount.updateTime = this.updateTime;
        serviceAccount.bizExtra = this.bizExtra;
        serviceAccount.appId = this.appId;
        serviceAccount.serviceAccountIconType = this.serviceAccountIconType;
        return serviceAccount;
    }

    public final void setAppId(int i) {
        this.appId = i;
    }

    public final void setBizExtra(String str) {
        this.bizExtra = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPermissionControl(PermissionControl permissionControl) {
        this.permissionControl = permissionControl;
    }

    public final void setServiceAccountIconType(int i) {
        this.serviceAccountIconType = i;
    }

    public final void setSubcategoryList(List<Subcategory> list) {
        this.subcategoryList = list;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void update(ServiceAccount serviceAccount) {
        Object next;
        if (serviceAccount == null) {
            return;
        }
        this.id = serviceAccount.id;
        this.name = serviceAccount.name;
        this.iconUrl = serviceAccount.iconUrl;
        List<Subcategory> list = serviceAccount.subcategoryList;
        if (list != null) {
            for (Subcategory subcategory : list) {
                List<Subcategory> list2 = this.subcategoryList;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Subcategory) next).getId(), subcategory.getId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Subcategory subcategory2 = (Subcategory) next;
                    if (subcategory2 != null) {
                        subcategory2.update(subcategory);
                    }
                }
            }
        }
        PermissionControl permissionControl = this.permissionControl;
        if (permissionControl != null) {
            permissionControl.update(serviceAccount.permissionControl);
        }
        this.updateTime = serviceAccount.updateTime;
        this.bizExtra = serviceAccount.bizExtra;
        this.appId = serviceAccount.appId;
        this.serviceAccountIconType = serviceAccount.serviceAccountIconType;
    }
}
