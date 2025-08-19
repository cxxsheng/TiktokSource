package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes3.dex */
public class ClientSettings {
    public List<String> apiName;
    public String appId;
    public String clientClassName;
    public String clientPackageName;
    public WeakReference<Activity> cpActivity;
    public boolean hasActivity;
    public String innerHmsPkg;
    public boolean isUseInnerHms;
    public String mCpID;
    public List<Scope> scopes;
    public SubAppInfo subAppId;

    public List<String> getApiName() {
        return this.apiName;
    }

    public String getAppID() {
        return this.appId;
    }

    public String getClientClassName() {
        return this.clientClassName;
    }

    public String getClientPackageName() {
        return this.clientPackageName;
    }

    public String getCpID() {
        return this.mCpID;
    }

    public String getInnerHmsPkg() {
        return this.innerHmsPkg;
    }

    public List<Scope> getScopes() {
        return this.scopes;
    }

    public SubAppInfo getSubAppID() {
        return this.subAppId;
    }

    public boolean isHasActivity() {
        return this.hasActivity;
    }

    public boolean isUseInnerHms() {
        return this.isUseInnerHms;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> weakReference = this.cpActivity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setApiName(List<String> list) {
        this.apiName = list;
    }

    public void setAppID(String str) {
        this.appId = str;
    }

    public void setClientClassName(String str) {
        this.clientClassName = str;
    }

    public void setClientPackageName(String str) {
        this.clientPackageName = str;
    }

    public void setCpID(String str) {
        this.mCpID = str;
    }

    public void setInnerHmsPkg(String str) {
        this.innerHmsPkg = str;
    }

    public void setScopes(List<Scope> list) {
        this.scopes = list;
    }

    public void setSubAppId(SubAppInfo subAppInfo) {
        this.subAppId = subAppInfo;
    }

    public void setUseInnerHms(boolean z) {
        this.isUseInnerHms = z;
    }

    public void setCpActivity(Activity activity) {
        this.cpActivity = new WeakReference<>(activity);
        this.hasActivity = true;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2) {
        this.clientPackageName = str;
        this.clientClassName = str2;
        this.scopes = list;
        this.appId = str3;
        this.apiName = list2;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2, SubAppInfo subAppInfo) {
        this(str, str2, list, str3, list2);
        setSubAppId(subAppInfo);
    }
}
