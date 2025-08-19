package com.ss.android.ugc.aweme.inspire.detail.model;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.rv.ICategory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecordInspireDetailFeedParam extends DetailFeedParam {
    public final ICategory category;
    public final List<TmpMaterialDetail> dataList;
    public final AiPortraitModelListResponse loraUgcMultiPortraitListResp;
    public final List<String> loraUgcPortraitUrlList;
    public final RecordInspireDetailFeedMobParam mobParam;
    public final String searchTabName;

    @Override // com.ss.android.ugc.aweme.feed.param.FeedParam
    public String getEventType() {
        return "record_inspire_detail";
    }

    @Override // com.ss.android.ugc.aweme.feed.param.FeedParam
    public boolean isDisableDoubleClick() {
        return true;
    }

    public final ICategory getCategory() {
        return this.category;
    }

    public final List<TmpMaterialDetail> getDataList() {
        return this.dataList;
    }

    public final AiPortraitModelListResponse getLoraUgcMultiPortraitListResp() {
        return this.loraUgcMultiPortraitListResp;
    }

    public final List<String> getLoraUgcPortraitUrlList() {
        return this.loraUgcPortraitUrlList;
    }

    public final RecordInspireDetailFeedMobParam getMobParam() {
        return this.mobParam;
    }

    public final String getSearchTabName() {
        return this.searchTabName;
    }

    public RecordInspireDetailFeedParam(ICategory category, List<TmpMaterialDetail> dataList, List<String> list, RecordInspireDetailFeedMobParam mobParam, AiPortraitModelListResponse aiPortraitModelListResponse, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.category = category;
        this.dataList = dataList;
        this.loraUgcPortraitUrlList = list;
        this.mobParam = mobParam;
        this.loraUgcMultiPortraitListResp = aiPortraitModelListResponse;
        this.searchTabName = str;
    }
}
