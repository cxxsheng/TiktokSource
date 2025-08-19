package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PanelInfoPagingCheckedResponse extends AbstractC2317351FgY<PanelInfoModel> implements Serializable {
    public CategoryEffectListResponse CategoryEffectsResponse;
    public PanelInfoCheckedResponse PanelInfoResponse;
    public String message;
    public int status_code;

    public final PanelInfoPagingCheckedResponse copy(PanelInfoCheckedResponse panelInfoCheckedResponse, CategoryEffectListResponse categoryEffectListResponse, String str, int i) {
        return new PanelInfoPagingCheckedResponse(panelInfoCheckedResponse, categoryEffectListResponse, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelInfoPagingCheckedResponse)) {
            return false;
        }
        PanelInfoPagingCheckedResponse panelInfoPagingCheckedResponse = (PanelInfoPagingCheckedResponse) obj;
        return Intrinsics.areEqual(this.PanelInfoResponse, panelInfoPagingCheckedResponse.PanelInfoResponse) && Intrinsics.areEqual(this.CategoryEffectsResponse, panelInfoPagingCheckedResponse.CategoryEffectsResponse) && Intrinsics.areEqual(this.message, panelInfoPagingCheckedResponse.message) && this.status_code == panelInfoPagingCheckedResponse.status_code;
    }

    public int hashCode() {
        PanelInfoCheckedResponse panelInfoCheckedResponse = this.PanelInfoResponse;
        int iHashCode = (panelInfoCheckedResponse == null ? 0 : panelInfoCheckedResponse.hashCode()) * 31;
        CategoryEffectListResponse categoryEffectListResponse = this.CategoryEffectsResponse;
        int iHashCode2 = (iHashCode + (categoryEffectListResponse == null ? 0 : categoryEffectListResponse.hashCode())) * 31;
        String str = this.message;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfoPagingCheckedResponse(PanelInfoResponse=");
        sb.append(this.PanelInfoResponse);
        sb.append(", CategoryEffectsResponse=");
        sb.append(this.CategoryEffectsResponse);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CategoryEffectListResponse getCategoryEffectsResponse() {
        return this.CategoryEffectsResponse;
    }

    public final PanelInfoCheckedResponse getPanelInfoResponse() {
        return this.PanelInfoResponse;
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

    public PanelInfoPagingCheckedResponse() {
        this(null, null, null, 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public PanelInfoModel getResponseData() {
        return new PanelInfoPagingCheckedModel(this.PanelInfoResponse, this.CategoryEffectsResponse).getPanelInfo();
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        PanelInfoCheckedResponse panelInfoCheckedResponse;
        PanelInfoCheckedResponse panelInfoCheckedResponse2 = this.PanelInfoResponse;
        if (panelInfoCheckedResponse2 == null) {
            return false;
        }
        if (Intrinsics.areEqual(panelInfoCheckedResponse2.getUpdated(), Boolean.TRUE) && ((panelInfoCheckedResponse = this.PanelInfoResponse) == null || panelInfoCheckedResponse.getData() == null)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        PanelInfoModel data;
        CategoryEffectModel category_effects;
        List<Effect> category_effects2;
        PanelInfoModel data2;
        CategoryEffectModel category_effects3;
        List<Effect> bind_effects;
        PanelInfoModel data3;
        CategoryEffectModel category_effects4;
        List<Effect> collection;
        PanelInfoCheckedResponse panelInfoCheckedResponse = this.PanelInfoResponse;
        if (panelInfoCheckedResponse != null && (data3 = panelInfoCheckedResponse.getData()) != null && (category_effects4 = data3.getCategory_effects()) != null && (collection = category_effects4.getCollection()) != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        PanelInfoCheckedResponse panelInfoCheckedResponse2 = this.PanelInfoResponse;
        if (panelInfoCheckedResponse2 != null && (data2 = panelInfoCheckedResponse2.getData()) != null && (category_effects3 = data2.getCategory_effects()) != null && (bind_effects = category_effects3.getBind_effects()) != null) {
            Iterator<T> it2 = bind_effects.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        PanelInfoCheckedResponse panelInfoCheckedResponse3 = this.PanelInfoResponse;
        if (panelInfoCheckedResponse3 != null && (data = panelInfoCheckedResponse3.getData()) != null && (category_effects = data.getCategory_effects()) != null && (category_effects2 = category_effects.getCategory_effects()) != null) {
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

    public final void setCategoryEffectsResponse(CategoryEffectListResponse categoryEffectListResponse) {
        this.CategoryEffectsResponse = categoryEffectListResponse;
    }

    public final void setPanelInfoResponse(PanelInfoCheckedResponse panelInfoCheckedResponse) {
        this.PanelInfoResponse = panelInfoCheckedResponse;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public PanelInfoPagingCheckedResponse(PanelInfoCheckedResponse panelInfoCheckedResponse, CategoryEffectListResponse categoryEffectListResponse, String str, int i) {
        this.PanelInfoResponse = panelInfoCheckedResponse;
        this.CategoryEffectsResponse = categoryEffectListResponse;
        this.message = str;
        this.status_code = i;
    }
}
