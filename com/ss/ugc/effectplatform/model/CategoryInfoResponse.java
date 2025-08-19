package com.ss.ugc.effectplatform.model;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CategoryInfoResponse extends AbstractC2317351FgY<CategoryInfoModelList> implements Serializable {
    public CategoryInfoModelList data;
    public String message;
    public int status_code;

    public final CategoryInfoResponse copy(CategoryInfoModelList categoryInfoModelList, String str, int i) {
        return new CategoryInfoResponse(categoryInfoModelList, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryInfoResponse)) {
            return false;
        }
        CategoryInfoResponse categoryInfoResponse = (CategoryInfoResponse) obj;
        return Intrinsics.areEqual(this.data, categoryInfoResponse.data) && Intrinsics.areEqual(this.message, categoryInfoResponse.message) && this.status_code == categoryInfoResponse.status_code;
    }

    public int hashCode() {
        CategoryInfoModelList categoryInfoModelList = this.data;
        int iHashCode = (categoryInfoModelList == null ? 0 : categoryInfoModelList.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryInfoResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        return true;
    }

    public final CategoryInfoModelList getData() {
        return this.data;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CategoryInfoModelList getResponseData() {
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

    public CategoryInfoResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (this.data != null) {
            return true;
        }
        return false;
    }

    public final void setData(CategoryInfoModelList categoryInfoModelList) {
        this.data = categoryInfoModelList;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CategoryInfoResponse(CategoryInfoModelList categoryInfoModelList, String str, int i) {
        this.data = categoryInfoModelList;
        this.message = str;
        this.status_code = i;
    }
}
