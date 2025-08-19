package com.ss.android.ugc.aweme.search.model;

import X.C1178450gfA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.settings.SearchEnterFrom2HistoryKeySettings;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes20.dex */
public final class SearchConfig implements Serializable {
    public static final C1178450gfA Companion = new Object() { // from class: X.0gfA
    };

    @SerializedName("custom_srp_btm")
    public String customSrpBtm;

    @SerializedName("history_key")
    public String historyKey;

    public final String getCustomSrpBtm() {
        return this.customSrpBtm;
    }

    public final String getHistoryKey() {
        return this.historyKey;
    }

    public final void setCustomSrpBtm(String str) {
        this.customSrpBtm = str;
    }

    public final void setHistoryKey(String str) {
        this.historyKey = str;
    }

    @JvmStatic
    public static final String getHistoryKey(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        SearchConfig searchConfig;
        String historyKey;
        Companion.getClass();
        if (searchEnterParam == null || (searchConfig = searchEnterParam.getSearchConfig()) == null || (historyKey = searchConfig.getHistoryKey()) == null) {
            Map mapLIZ = SearchEnterFrom2HistoryKeySettings.LIZ();
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            return (String) mapLIZ.get(enterSearchFrom);
        }
        return historyKey;
    }
}
