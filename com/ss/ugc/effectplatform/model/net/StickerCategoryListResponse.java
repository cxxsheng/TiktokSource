package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StickerCategoryListResponse extends AbstractC2317351FgY<StickerCategoryListResponse> implements Serializable {
    public List<StickerCategoryListModel> categorys;
    public int status_code;
    public String status_msg;

    public final StickerCategoryListResponse copy(List<StickerCategoryListModel> categorys, String str, int i) {
        Intrinsics.checkNotNullParameter(categorys, "categorys");
        return new StickerCategoryListResponse(categorys, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerCategoryListResponse)) {
            return false;
        }
        StickerCategoryListResponse stickerCategoryListResponse = (StickerCategoryListResponse) obj;
        return Intrinsics.areEqual(this.categorys, stickerCategoryListResponse.categorys) && Intrinsics.areEqual(this.status_msg, stickerCategoryListResponse.status_msg) && this.status_code == stickerCategoryListResponse.status_code;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public StickerCategoryListResponse getResponseData() {
        return this;
    }

    public int hashCode() {
        int iHashCode = this.categorys.hashCode() * 31;
        String str = this.status_msg;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerCategoryListResponse(categorys=");
        sb.append(this.categorys);
        sb.append(", status_msg=");
        sb.append((Object) this.status_msg);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<StickerCategoryListModel> getCategorys() {
        return this.categorys;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.status_msg;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ StickerCategoryListResponse getResponseData() {
        getResponseData();
        return this;
    }

    public StickerCategoryListResponse() {
        this(new ArrayList(), null, 0);
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setStatus_msg(String str) {
        this.status_msg = str;
    }

    public final void setCategorys(List<StickerCategoryListModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.categorys = list;
    }

    public StickerCategoryListResponse(List<StickerCategoryListModel> categorys, String str, int i) {
        Intrinsics.checkNotNullParameter(categorys, "categorys");
        this.categorys = categorys;
        this.status_msg = str;
        this.status_code = i;
    }
}
