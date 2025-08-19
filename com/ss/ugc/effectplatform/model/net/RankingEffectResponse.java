package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.RankingEffectInfoModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RankingEffectResponse extends AbstractC2317351FgY<List<? extends RankingEffectInfoModel>> implements Serializable {
    public List<? extends RankingEffectInfoModel> data;
    public String message;
    public int status_code;

    public final RankingEffectResponse copy(List<? extends RankingEffectInfoModel> list, String str, int i) {
        return new RankingEffectResponse(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankingEffectResponse)) {
            return false;
        }
        RankingEffectResponse rankingEffectResponse = (RankingEffectResponse) obj;
        return Intrinsics.areEqual(this.data, rankingEffectResponse.data) && Intrinsics.areEqual(this.message, rankingEffectResponse.message) && this.status_code == rankingEffectResponse.status_code;
    }

    public int hashCode() {
        List<? extends RankingEffectInfoModel> list = this.data;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankingEffectResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<RankingEffectInfoModel> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public List<? extends RankingEffectInfoModel> getResponseData() {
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

    public RankingEffectResponse() {
        this(null, null, 0);
    }

    public final void setData(List<? extends RankingEffectInfoModel> list) {
        this.data = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public RankingEffectResponse(List<? extends RankingEffectInfoModel> list, String str, int i) {
        this.data = list;
        this.message = str;
        this.status_code = i;
    }
}
