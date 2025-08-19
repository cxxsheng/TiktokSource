package com.bytedance.android.shopping.orderlist.list.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PageContext implements Serializable {

    @SerializedName("environment")
    public String environment;

    public static /* synthetic */ void getEnvironment$annotations() {
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final void setEnvironment(String str) {
        this.environment = str;
    }
}
