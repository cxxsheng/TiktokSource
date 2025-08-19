package com.ss.android.ugc.aweme.discover.mob;

import X.C1972707hK;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.metrics.ExtraMetricsParam;
import java.util.HashMap;

/* loaded from: classes15.dex */
public class SearchMetricsParam extends ExtraMetricsParam {
    public String enterFrom;
    public String enterMethod;
    public String listItemId;
    public int order;
    public String rid;
    public String searchKeyword;
    public String searchResultId;

    @Override // com.ss.android.ugc.aweme.metrics.ExtraMetricsParam
    public HashMap<String, String> buildParams() {
        String strValueOf = String.valueOf(this.order);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        appendParam("order", strValueOf, c8398039t);
        appendParam("search_keyword", this.searchKeyword, c8398039t);
        appendParam("enter_from", this.enterFrom, c8398039t);
        appendParam("enter_method", this.enterMethod, c8398039t);
        if (!TextUtils.isEmpty(this.searchResultId)) {
            appendParam("search_result_id", this.searchResultId, c8398039t);
        }
        if (!TextUtils.isEmpty(this.listItemId)) {
            appendParam("list_item_id", this.listItemId, c8398039t);
        }
        if (!TextUtils.isEmpty(this.rid)) {
            appendParam("request_id", this.rid, c8398039t);
            appendParam("log_pb", C1972707hK.LIZ.LIZIZ(this.rid), c8398039t);
        }
        return this.params;
    }

    public SearchMetricsParam setEnterFrom(String str) {
        this.enterFrom = str;
        return this;
    }

    public SearchMetricsParam setEnterMethod(String str) {
        this.enterMethod = str;
        return this;
    }

    public SearchMetricsParam setListItemId(String str) {
        this.listItemId = str;
        return this;
    }

    public SearchMetricsParam setOrder(int i) {
        this.order = i;
        return this;
    }

    public SearchMetricsParam setRid(String str) {
        this.rid = str;
        return this;
    }

    public SearchMetricsParam setSearchKeyword(String str) {
        this.searchKeyword = str;
        return this;
    }

    public SearchMetricsParam setSearchResultId(String str) {
        this.searchResultId = str;
        return this;
    }
}
