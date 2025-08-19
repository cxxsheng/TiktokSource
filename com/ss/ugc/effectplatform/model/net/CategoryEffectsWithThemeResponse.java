package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CategoryEffectsWithThemeResponse extends AbstractC2317351FgY<CategoryEffectsWithThemeData> implements Serializable {
    public CategoryEffectsWithThemeData data;
    public String message;
    public int status_code;

    public final CategoryEffectsWithThemeResponse copy(CategoryEffectsWithThemeData categoryEffectsWithThemeData, String str, int i) {
        return new CategoryEffectsWithThemeResponse(categoryEffectsWithThemeData, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryEffectsWithThemeResponse)) {
            return false;
        }
        CategoryEffectsWithThemeResponse categoryEffectsWithThemeResponse = (CategoryEffectsWithThemeResponse) obj;
        return Intrinsics.areEqual(this.data, categoryEffectsWithThemeResponse.data) && Intrinsics.areEqual(this.message, categoryEffectsWithThemeResponse.message) && this.status_code == categoryEffectsWithThemeResponse.status_code;
    }

    public int hashCode() {
        CategoryEffectsWithThemeData categoryEffectsWithThemeData = this.data;
        int iHashCode = (categoryEffectsWithThemeData == null ? 0 : categoryEffectsWithThemeData.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryEffectsWithThemeResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CategoryEffectsWithThemeData getData() {
        return this.data;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CategoryEffectsWithThemeData getResponseData() {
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

    public CategoryEffectsWithThemeResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (this.data != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        CategoryEffect categoryEffect;
        Effect effect;
        CategoryEffect categoryEffect2;
        List<? extends Effect> list;
        CategoryEffect categoryEffect3;
        List<? extends Effect> list2;
        CategoryEffectsWithThemeData categoryEffectsWithThemeData = this.data;
        if (categoryEffectsWithThemeData != null && (categoryEffect3 = categoryEffectsWithThemeData.category_effects_theme) != null && (list2 = categoryEffect3.collection) != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        CategoryEffectsWithThemeData categoryEffectsWithThemeData2 = this.data;
        if (categoryEffectsWithThemeData2 != null && (categoryEffect2 = categoryEffectsWithThemeData2.category_effects_theme) != null && (list = categoryEffect2.bind_effects) != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        CategoryEffectsWithThemeData categoryEffectsWithThemeData3 = this.data;
        if (categoryEffectsWithThemeData3 != null && (categoryEffect = categoryEffectsWithThemeData3.category_effects_theme) != null && (effect = categoryEffect.effects) != null && !effect.verifySign()) {
            return false;
        }
        return true;
    }

    public final void setData(CategoryEffectsWithThemeData categoryEffectsWithThemeData) {
        this.data = categoryEffectsWithThemeData;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CategoryEffectsWithThemeResponse(CategoryEffectsWithThemeData categoryEffectsWithThemeData, String str, int i) {
        this.data = categoryEffectsWithThemeData;
        this.message = str;
        this.status_code = i;
    }
}
