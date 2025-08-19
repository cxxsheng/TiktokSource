package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.RankingDesignerInfoConvertModel;
import com.ss.ugc.effectplatform.model.RankingDesignerInfoModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RankingDesignerResponse extends AbstractC2317351FgY<RankingDesignerInfoConvertModel> implements Serializable {
    public List<? extends RankingDesignerInfoModel> data;
    public String message;
    public int status_code;
    public int total;

    public final RankingDesignerResponse copy(List<? extends RankingDesignerInfoModel> list, String str, int i, int i2) {
        return new RankingDesignerResponse(list, str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankingDesignerResponse)) {
            return false;
        }
        RankingDesignerResponse rankingDesignerResponse = (RankingDesignerResponse) obj;
        return Intrinsics.areEqual(this.data, rankingDesignerResponse.data) && Intrinsics.areEqual(this.message, rankingDesignerResponse.message) && this.status_code == rankingDesignerResponse.status_code && this.total == rankingDesignerResponse.total;
    }

    public int hashCode() {
        List<? extends RankingDesignerInfoModel> list = this.data;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.message;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code) * 31) + this.total;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingDesignerResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<RankingDesignerInfoModel> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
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

    public final int getTotal() {
        return this.total;
    }

    public RankingDesignerResponse() {
        this(null, null, 0, 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public RankingDesignerInfoConvertModel getResponseData() {
        return new RankingDesignerInfoConvertModel(this.data, this.total);
    }

    public final void setData(List<? extends RankingDesignerInfoModel> list) {
        this.data = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setTotal(int i) {
        this.total = i;
    }

    public RankingDesignerResponse(List<? extends RankingDesignerInfoModel> list, String str, int i, int i2) {
        this.data = list;
        this.message = str;
        this.status_code = i;
        this.total = i2;
    }
}
