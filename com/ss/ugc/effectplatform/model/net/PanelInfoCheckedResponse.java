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
public final class PanelInfoCheckedResponse extends AbstractC2317351FgY<PanelInfoModel> implements Serializable {
    public PanelInfoModel data;
    public String message;
    public int status_code;
    public Boolean updated;

    public final PanelInfoCheckedResponse copy(PanelInfoModel panelInfoModel, String str, Boolean bool, int i) {
        return new PanelInfoCheckedResponse(panelInfoModel, str, bool, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelInfoCheckedResponse)) {
            return false;
        }
        PanelInfoCheckedResponse panelInfoCheckedResponse = (PanelInfoCheckedResponse) obj;
        return Intrinsics.areEqual(this.data, panelInfoCheckedResponse.data) && Intrinsics.areEqual(this.message, panelInfoCheckedResponse.message) && Intrinsics.areEqual(this.updated, panelInfoCheckedResponse.updated) && this.status_code == panelInfoCheckedResponse.status_code;
    }

    public int hashCode() {
        PanelInfoModel panelInfoModel = this.data;
        int iHashCode = (panelInfoModel == null ? 0 : panelInfoModel.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.updated;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfoCheckedResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", updated=");
        sb.append(this.updated);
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

    public final Boolean getUpdated() {
        return this.updated;
    }

    public PanelInfoCheckedResponse() {
        this(null, null, Boolean.TRUE, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        if (!Intrinsics.areEqual(this.updated, Boolean.TRUE) || this.data != null) {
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

    public final void setUpdated(Boolean bool) {
        this.updated = bool;
    }

    public PanelInfoCheckedResponse(PanelInfoModel panelInfoModel, String str, Boolean bool, int i) {
        this.data = panelInfoModel;
        this.message = str;
        this.updated = bool;
        this.status_code = i;
    }
}
