package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class QueryImFavoriteStickerResponse extends AbstractC2317351FgY<QueryImFavoriteStickerResponse> implements Serializable {
    public QueryImStickerSubListModel data;
    public String message;
    public int status_code;

    public final QueryImFavoriteStickerResponse copy(QueryImStickerSubListModel queryImStickerSubListModel, String str, int i) {
        return new QueryImFavoriteStickerResponse(queryImStickerSubListModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryImFavoriteStickerResponse)) {
            return false;
        }
        QueryImFavoriteStickerResponse queryImFavoriteStickerResponse = (QueryImFavoriteStickerResponse) obj;
        return Intrinsics.areEqual(this.data, queryImFavoriteStickerResponse.data) && Intrinsics.areEqual(this.message, queryImFavoriteStickerResponse.message) && this.status_code == queryImFavoriteStickerResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public QueryImFavoriteStickerResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        QueryImStickerSubListModel queryImStickerSubListModel = this.data;
        int iHashCode = (queryImStickerSubListModel == null ? 0 : queryImStickerSubListModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryImFavoriteStickerResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final QueryImStickerSubListModel getData() {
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

    public QueryImFavoriteStickerResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ QueryImFavoriteStickerResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setData(QueryImStickerSubListModel queryImStickerSubListModel) {
        this.data = queryImStickerSubListModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public QueryImFavoriteStickerResponse(QueryImStickerSubListModel queryImStickerSubListModel, String str, int i) {
        this.data = queryImStickerSubListModel;
        this.message = str;
        this.status_code = i;
    }
}
