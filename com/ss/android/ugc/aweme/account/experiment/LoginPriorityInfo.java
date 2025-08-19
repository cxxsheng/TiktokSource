package com.ss.android.ugc.aweme.account.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes13.dex */
public final class LoginPriorityInfo implements Serializable {

    @SerializedName("first_show_panel")
    public String firstShowPanel;

    @SerializedName("last_login_contains")
    public List<String> lastLoginContains;

    @SerializedName("login_method_list")
    public List<LoginMethodConfig> loginMethodList;

    public final String getFirstShowPanel() {
        return this.firstShowPanel;
    }

    public final List<String> getLastLoginContains() {
        return this.lastLoginContains;
    }

    public final List<LoginMethodConfig> getLoginMethodList() {
        return this.loginMethodList;
    }

    public final void setFirstShowPanel(String str) {
        this.firstShowPanel = str;
    }

    public final void setLastLoginContains(List<String> list) {
        this.lastLoginContains = list;
    }

    public final void setLoginMethodList(List<LoginMethodConfig> list) {
        this.loginMethodList = list;
    }
}
