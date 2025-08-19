package com.ss.android.ugc.aweme.trends.network;

import X.InterfaceC1335030kji;
import X.InterfaceC1336370kls;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailFeedParam extends DetailFeedParam implements InterfaceC1335030kji, InterfaceC1336370kls {
    public String passThroughJson;
    public HashMap<String, Object> queryMap;
    public String rhapRetrieverNames;
    public String trendsLabel;
    public String trendsPageEnterMethod;

    @Override // X.InterfaceC1335030kji
    public String getPassThroughJson() {
        return this.passThroughJson;
    }

    public final HashMap<String, Object> getQueryMap() {
        return this.queryMap;
    }

    @Override // X.InterfaceC1336370kls
    public String getRhapRetrieverNames() {
        return this.rhapRetrieverNames;
    }

    public final String getTrendsLabel() {
        return this.trendsLabel;
    }

    public final String getTrendsPageEnterMethod() {
        return this.trendsPageEnterMethod;
    }

    public void setPassThroughJson(String str) {
        this.passThroughJson = str;
    }

    public final void setQueryMap(HashMap<String, Object> map) {
        this.queryMap = map;
    }

    public void setRhapRetrieverNames(String str) {
        this.rhapRetrieverNames = str;
    }

    public final void appendParams(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        if (trendsDetailActivityPageData == null) {
            return;
        }
        Map mapLJIIIZ = CommonUtilsKt.LJIIIZ(TrendsPageReqUtils.LIZJ(trendsDetailActivityPageData, null).LIZLLL);
        Intrinsics.checkNotNullParameter(mapLJIIIZ, "<this>");
        this.queryMap = (HashMap) mapLJIIIZ;
        setRhapRetrieverNames(trendsDetailActivityPageData.getRhapRetrieverNames());
        this.trendsPageEnterMethod = trendsDetailActivityPageData.getTrendsPageEnterMethod();
        TrendsInfo trendsInfo = trendsDetailActivityPageData.getTrendsInfo();
        if (trendsInfo != null) {
            if (trendsInfo.id > 0) {
                setPassThroughJson(trendsInfo.trackPassThrough);
            }
            this.trendsLabel = trendsInfo.trendsLabel;
        }
    }
}
