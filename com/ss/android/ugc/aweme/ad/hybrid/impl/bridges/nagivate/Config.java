package com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class Config implements Serializable {

    @SerializedName("forbidden_open_3rd_app")
    public final Boolean forbiddenOpen3rdApp;

    @SerializedName("forbidden_open_form")
    public final Boolean forbiddenOpenForm;

    @SerializedName("forbidden_open_light_page")
    public final Boolean forbiddenOpenLightPage;

    @SerializedName("log_timing")
    public final int logTiming;

    @SerializedName("need_login")
    public final Boolean needLogin;

    @SerializedName("open_ecom_list_panel")
    public final Boolean openEcomListPanel;

    public final Config copy(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        return new Config(i, bool, bool2, bool3, bool4, bool5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return this.logTiming == config.logTiming && Intrinsics.areEqual(this.forbiddenOpen3rdApp, config.forbiddenOpen3rdApp) && Intrinsics.areEqual(this.forbiddenOpenForm, config.forbiddenOpenForm) && Intrinsics.areEqual(this.forbiddenOpenLightPage, config.forbiddenOpenLightPage) && Intrinsics.areEqual(this.needLogin, config.needLogin) && Intrinsics.areEqual(this.openEcomListPanel, config.openEcomListPanel);
    }

    public int hashCode() {
        int i = this.logTiming * 31;
        Boolean bool = this.forbiddenOpen3rdApp;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.forbiddenOpenForm;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.forbiddenOpenLightPage;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.needLogin;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.openEcomListPanel;
        return iHashCode4 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(logTiming=");
        sb.append(this.logTiming);
        sb.append(", forbiddenOpen3rdApp=");
        sb.append(this.forbiddenOpen3rdApp);
        sb.append(", forbiddenOpenForm=");
        sb.append(this.forbiddenOpenForm);
        sb.append(", forbiddenOpenLightPage=");
        sb.append(this.forbiddenOpenLightPage);
        sb.append(", needLogin=");
        sb.append(this.needLogin);
        sb.append(", openEcomListPanel=");
        sb.append(this.openEcomListPanel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getForbiddenOpen3rdApp() {
        return this.forbiddenOpen3rdApp;
    }

    public final Boolean getForbiddenOpenForm() {
        return this.forbiddenOpenForm;
    }

    public final Boolean getForbiddenOpenLightPage() {
        return this.forbiddenOpenLightPage;
    }

    public final int getLogTiming() {
        return this.logTiming;
    }

    public final Boolean getNeedLogin() {
        return this.needLogin;
    }

    public final Boolean getOpenEcomListPanel() {
        return this.openEcomListPanel;
    }

    public Config() {
        this(-1, null, null, null, null, null);
    }

    public Config(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.logTiming = i;
        this.forbiddenOpen3rdApp = bool;
        this.forbiddenOpenForm = bool2;
        this.forbiddenOpenLightPage = bool3;
        this.needLogin = bool4;
        this.openEcomListPanel = bool5;
    }
}
