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
public final class PanelInfoResponse extends AbstractC2317351FgY<PanelInfoModel> implements Serializable {
    public PanelInfoModel data;
    public String message;
    public int status_code;

    public final PanelInfoResponse copy(PanelInfoModel panelInfoModel, String str, int i) {
        return new PanelInfoResponse(panelInfoModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelInfoResponse)) {
            return false;
        }
        PanelInfoResponse panelInfoResponse = (PanelInfoResponse) obj;
        return Intrinsics.areEqual(this.data, panelInfoResponse.data) && Intrinsics.areEqual(this.message, panelInfoResponse.message) && this.status_code == panelInfoResponse.status_code;
    }

    public int hashCode() {
        PanelInfoModel panelInfoModel = this.data;
        int iHashCode = (panelInfoModel == null ? 0 : panelInfoModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfoResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PanelInfoModel getData() {
        return this.data;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public PanelInfoModel getResponseData() {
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

    public PanelInfoResponse() {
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
        CategoryEffectModel category_effects;
        List<Effect> category_effects2;
        CategoryEffectModel category_effects3;
        List<Effect> bind_effects;
        CategoryEffectModel category_effects4;
        List<Effect> collection;
        PanelInfoModel panelInfoModel = this.data;
        if (panelInfoModel != null && (category_effects4 = panelInfoModel.getCategory_effects()) != null && (collection = category_effects4.getCollection()) != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        PanelInfoModel panelInfoModel2 = this.data;
        if (panelInfoModel2 != null && (category_effects3 = panelInfoModel2.getCategory_effects()) != null && (bind_effects = category_effects3.getBind_effects()) != null) {
            Iterator<T> it2 = bind_effects.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        PanelInfoModel panelInfoModel3 = this.data;
        if (panelInfoModel3 != null && (category_effects = panelInfoModel3.getCategory_effects()) != null && (category_effects2 = category_effects.getCategory_effects()) != null) {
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

    public final void setData(PanelInfoModel panelInfoModel) {
        this.data = panelInfoModel;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public PanelInfoResponse(PanelInfoModel panelInfoModel, String str, int i) {
        this.data = panelInfoModel;
        this.message = str;
        this.status_code = i;
    }
}
