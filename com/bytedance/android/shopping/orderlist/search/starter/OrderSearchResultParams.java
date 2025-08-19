package com.bytedance.android.shopping.orderlist.search.starter;

import X.C620602Nl;
import com.bytedance.common.profilesdk.ProfileManager;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultParams implements Serializable {
    public final Map<String, String> schemaParamsMap;
    public final String sourceBtmToken;

    public final Map<String, String> getSchemaParamsMap() {
        return this.schemaParamsMap;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getEnterFrom() {
        String str = this.schemaParamsMap.get("enter_from");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getSearchSource() {
        String str = this.schemaParamsMap.get("search_source");
        if (str == null) {
            return "";
        }
        return str;
    }

    public OrderSearchResultParams() {
        this(null, new LinkedHashMap());
    }

    public final String getChineseKeyword() {
        String strLIZ;
        String str = this.schemaParamsMap.get("keyword");
        if (str == null || (strLIZ = C620602Nl.LIZ(str)) == null) {
            return "";
        }
        return strLIZ;
    }

    public final boolean isHideGul() {
        String str = this.schemaParamsMap.get("hide_guess_you_like");
        if (str != null) {
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        return false;
    }

    public OrderSearchResultParams(String str, Map<String, String> schemaParamsMap) {
        Intrinsics.checkNotNullParameter(schemaParamsMap, "schemaParamsMap");
        this.sourceBtmToken = str;
        this.schemaParamsMap = schemaParamsMap;
    }
}
