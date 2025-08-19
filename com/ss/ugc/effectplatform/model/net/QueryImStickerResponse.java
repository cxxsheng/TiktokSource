package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QueryImStickerResponse extends AbstractC2317351FgY<QueryImStickerResponse> implements Serializable {
    public List<QueryImStickerListModel> im_sticker_list;
    public String message;
    public int status_code;

    public final QueryImStickerResponse copy(List<QueryImStickerListModel> list, String str, int i) {
        return new QueryImStickerResponse(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryImStickerResponse)) {
            return false;
        }
        QueryImStickerResponse queryImStickerResponse = (QueryImStickerResponse) obj;
        return Intrinsics.areEqual(this.im_sticker_list, queryImStickerResponse.im_sticker_list) && Intrinsics.areEqual(this.message, queryImStickerResponse.message) && this.status_code == queryImStickerResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public QueryImStickerResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        List<QueryImStickerListModel> list = this.im_sticker_list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryImStickerResponse(im_sticker_list=");
        sb.append(this.im_sticker_list);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<QueryImStickerListModel> getIm_sticker_list() {
        return this.im_sticker_list;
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

    public QueryImStickerResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ QueryImStickerResponse getResponseData() {
        getResponseData();
        return this;
    }

    public final void setIm_sticker_list(List<QueryImStickerListModel> list) {
        this.im_sticker_list = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public QueryImStickerResponse(List<QueryImStickerListModel> list, String str, int i) {
        this.im_sticker_list = list;
        this.message = str;
        this.status_code = i;
    }
}
