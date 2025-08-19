package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CategoryEffectListResponse extends AbstractC2317351FgY<CategoryPageModel> implements Serializable {
    public CategoryPageModel data;
    public String message;
    public int status_code;

    public final CategoryEffectListResponse copy(CategoryPageModel categoryPageModel, String str, int i) {
        return new CategoryEffectListResponse(categoryPageModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryEffectListResponse)) {
            return false;
        }
        CategoryEffectListResponse categoryEffectListResponse = (CategoryEffectListResponse) obj;
        return Intrinsics.areEqual(this.data, categoryEffectListResponse.data) && Intrinsics.areEqual(this.message, categoryEffectListResponse.message) && this.status_code == categoryEffectListResponse.status_code;
    }

    public int hashCode() {
        CategoryPageModel categoryPageModel = this.data;
        int iHashCode = (categoryPageModel == null ? 0 : categoryPageModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryEffectListResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CategoryPageModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CategoryPageModel getResponseData() {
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

    public CategoryEffectListResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        CategoryPageModel categoryPageModel = this.data;
        if (categoryPageModel == null || categoryPageModel.getCategory_effects() == null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        CategoryEffectModel category_effects;
        List<Effect> category_effects2;
        CategoryEffectModel category_effects3;
        List<Effect> bind_effects;
        CategoryEffectModel category_effects4;
        List<Effect> collection;
        CategoryPageModel categoryPageModel = this.data;
        if (categoryPageModel != null && (category_effects4 = categoryPageModel.getCategory_effects()) != null && (collection = category_effects4.getCollection()) != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        CategoryPageModel categoryPageModel2 = this.data;
        if (categoryPageModel2 != null && (category_effects3 = categoryPageModel2.getCategory_effects()) != null && (bind_effects = category_effects3.getBind_effects()) != null) {
            Iterator<T> it2 = bind_effects.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        CategoryPageModel categoryPageModel3 = this.data;
        if (categoryPageModel3 != null && (category_effects = categoryPageModel3.getCategory_effects()) != null && (category_effects2 = category_effects.getCategory_effects()) != null) {
            Iterator<T> it3 = category_effects2.iterator();
            while (it3.hasNext()) {
                if (!((Effect) it3.next()).verifySign()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void setData(CategoryPageModel categoryPageModel) {
        this.data = categoryPageModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CategoryEffectListResponse(CategoryPageModel categoryPageModel, String str, int i) {
        this.data = categoryPageModel;
        this.message = str;
        this.status_code = i;
    }
}
