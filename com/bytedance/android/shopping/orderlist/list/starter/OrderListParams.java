package com.bytedance.android.shopping.orderlist.list.starter;

import X.C337620D5h;
import com.bytedance.android.shopping.orderlist.list.model.PageContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class OrderListParams implements Serializable {

    @SerializedName("pageContext")
    public PageContext pageContext;

    @SerializedName("sourceBtmToken")
    public String sourceBtmToken;

    @SerializedName("tabId")
    public int tabId;

    @SerializedName("schemaParamsMap")
    public Map<String, String> schemaParamsMap = new LinkedHashMap();

    @SerializedName("bizIdentity")
    public String bizIdentity = "";

    public final String getBizIdentity() {
        return this.bizIdentity;
    }

    public final PageContext getPageContext() {
        return this.pageContext;
    }

    public final Map<String, String> getSchemaParamsMap() {
        return this.schemaParamsMap;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String isNewEntryFromMall() {
        Map<String, String> map = this.schemaParamsMap;
        if (map != null) {
            return map.get("is_new_entry_from_mall");
        }
        return null;
    }

    public final String getEnterFrom() {
        String str;
        Map<String, String> map = this.schemaParamsMap;
        if (map == null || (str = map.get("enter_from")) == null) {
            return "";
        }
        return str;
    }

    public final String getPreviousPage() {
        String str;
        Map<String, String> map = this.schemaParamsMap;
        if (map == null || (str = map.get("history_path")) == null || StringsKt__StringsKt.isBlank(str)) {
            return getEnterFrom();
        }
        return str;
    }

    public final boolean hasScrollAnchorId() {
        String str;
        Map<String, String> map = this.schemaParamsMap;
        if (map != null) {
            str = map.get("scroll_anchor_id");
        } else {
            str = null;
        }
        return C337620D5h.LIZJ(str);
    }

    public final boolean ifMustReport() {
        String str;
        Map<String, String> map = this.schemaParamsMap;
        if (map != null) {
            str = map.get("performance_task_id");
        } else {
            str = null;
        }
        return C337620D5h.LIZJ(str);
    }

    public final boolean isHideGul() {
        String str;
        Map<String, String> map = this.schemaParamsMap;
        if (map != null && (str = map.get("hide_guess_you_like")) != null) {
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        return false;
    }

    public final void setPageContext(PageContext pageContext) {
        this.pageContext = pageContext;
    }

    public final void setSchemaParamsMap(Map<String, String> map) {
        this.schemaParamsMap = map;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    public final void setTabId(int i) {
        this.tabId = i;
    }

    public final void setBizIdentity(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizIdentity = str;
    }
}
