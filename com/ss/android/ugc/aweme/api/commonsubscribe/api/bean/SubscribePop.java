package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SubscribePop implements Serializable {

    @SerializedName("big_text_after_sub")
    public String bigTextAfterSub;

    @SerializedName("icon_url_after_sub")
    public String iconUrlAfterSub;

    @SerializedName("pop_scene")
    public String popScene;

    @SerializedName("pop_type")
    public int popType;

    @SerializedName("service_account")
    public ServiceAccount serviceAccount;

    @SerializedName("text_after_sub")
    public String textAfterSub;

    @SerializedName("text_after_unsub")
    public String textAfterUnSub;

    public final String getBigTextAfterSub() {
        return this.bigTextAfterSub;
    }

    public final String getIconUrlAfterSub() {
        return this.iconUrlAfterSub;
    }

    public final String getPopScene() {
        return this.popScene;
    }

    public final int getPopType() {
        return this.popType;
    }

    public final ServiceAccount getServiceAccount() {
        return this.serviceAccount;
    }

    public final String getTextAfterSub() {
        return this.textAfterSub;
    }

    public final String getTextAfterUnSub() {
        return this.textAfterUnSub;
    }

    public final void setBigTextAfterSub(String str) {
        this.bigTextAfterSub = str;
    }

    public final void setIconUrlAfterSub(String str) {
        this.iconUrlAfterSub = str;
    }

    public final void setPopScene(String str) {
        this.popScene = str;
    }

    public final void setPopType(int i) {
        this.popType = i;
    }

    public final void setServiceAccount(ServiceAccount serviceAccount) {
        this.serviceAccount = serviceAccount;
    }

    public final void setTextAfterSub(String str) {
        this.textAfterSub = str;
    }

    public final void setTextAfterUnSub(String str) {
        this.textAfterUnSub = str;
    }
}
