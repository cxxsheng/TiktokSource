package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecommendSearchWordsResponse extends AbstractC2317351FgY<RecommendSearchWordsResponse> implements Serializable {
    public RecommendSearchWordsModel data;
    public String message;
    public int status_code;

    public final RecommendSearchWordsResponse copy(RecommendSearchWordsModel recommendSearchWordsModel, int i, String str) {
        return new RecommendSearchWordsResponse(recommendSearchWordsModel, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendSearchWordsResponse)) {
            return false;
        }
        RecommendSearchWordsResponse recommendSearchWordsResponse = (RecommendSearchWordsResponse) obj;
        return Intrinsics.areEqual(this.data, recommendSearchWordsResponse.data) && this.status_code == recommendSearchWordsResponse.status_code && Intrinsics.areEqual(this.message, recommendSearchWordsResponse.message);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public RecommendSearchWordsResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        RecommendSearchWordsModel recommendSearchWordsModel = this.data;
        int iHashCode = (((recommendSearchWordsModel == null ? 0 : recommendSearchWordsModel.hashCode()) * 31) + this.status_code) * 31;
        String str = this.message;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendSearchWordsResponse(data=");
        sb.append(this.data);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RecommendSearchWordsModel getData() {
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

    public RecommendSearchWordsResponse() {
        this(null, 0, null);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (this.data != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ RecommendSearchWordsResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setData(RecommendSearchWordsModel recommendSearchWordsModel) {
        this.data = recommendSearchWordsModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public RecommendSearchWordsResponse(RecommendSearchWordsModel recommendSearchWordsModel, int i, String str) {
        this.data = recommendSearchWordsModel;
        this.status_code = i;
        this.message = str;
    }
}
