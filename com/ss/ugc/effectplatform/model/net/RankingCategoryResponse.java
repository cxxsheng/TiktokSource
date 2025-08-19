package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.RankingCategoryListModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RankingCategoryResponse extends AbstractC2317351FgY<RankingCategoryListModel> implements Serializable {
    public RankingCategoryListModel data;
    public String message;
    public int status_code;

    public final RankingCategoryResponse copy(RankingCategoryListModel rankingCategoryListModel, String str, int i) {
        return new RankingCategoryResponse(rankingCategoryListModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankingCategoryResponse)) {
            return false;
        }
        RankingCategoryResponse rankingCategoryResponse = (RankingCategoryResponse) obj;
        return Intrinsics.areEqual(this.data, rankingCategoryResponse.data) && Intrinsics.areEqual(this.message, rankingCategoryResponse.message) && this.status_code == rankingCategoryResponse.status_code;
    }

    public int hashCode() {
        RankingCategoryListModel rankingCategoryListModel = this.data;
        int iHashCode = (rankingCategoryListModel == null ? 0 : rankingCategoryListModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingCategoryResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RankingCategoryListModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public RankingCategoryListModel getResponseData() {
        return this.data;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public RankingCategoryResponse() {
        this(null, null, 0);
    }

    public final void setData(RankingCategoryListModel rankingCategoryListModel) {
        this.data = rankingCategoryListModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public RankingCategoryResponse(RankingCategoryListModel rankingCategoryListModel, String str, int i) {
        this.data = rankingCategoryListModel;
        this.message = str;
        this.status_code = i;
    }
}
