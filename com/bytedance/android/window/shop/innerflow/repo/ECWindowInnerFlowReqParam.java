package com.bytedance.android.window.shop.innerflow.repo;

import X.C0LU4;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ECWindowInnerFlowReqParam implements Serializable {
    public static final C0LU4 Companion = new Object() { // from class: X.0LU4
    };
    public String customId;
    public int innerFlowType;
    public long pageNum;
    public String passThroughApi;
    public String promotionId;
    public String secAuthorId = "";
    public final int pageSize = 10;
    public final StringBuilder filterPromotionIds = new StringBuilder();

    public final String getCustomId() {
        return this.customId;
    }

    public final StringBuilder getFilterPromotionIds() {
        return this.filterPromotionIds;
    }

    public final int getInnerFlowType() {
        return this.innerFlowType;
    }

    public final long getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getPassThroughApi() {
        return this.passThroughApi;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final void setCustomId(String str) {
        this.customId = str;
    }

    public final void setInnerFlowType(int i) {
        this.innerFlowType = i;
    }

    public final void setPageNum(long j) {
        this.pageNum = j;
    }

    public final void setPassThroughApi(String str) {
        this.passThroughApi = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secAuthorId = str;
    }
}
