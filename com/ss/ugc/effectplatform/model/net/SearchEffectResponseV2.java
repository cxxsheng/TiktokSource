package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchEffectResponseV2 extends AbstractC2317351FgY<SearchEffectResponseV2> implements Serializable {
    public SearchEffectModel data;
    public String message;
    public int status_code;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public SearchEffectResponseV2 getResponseData() {
        return this;
    }

    public final SearchEffectModel getData() {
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

    public SearchEffectResponseV2() {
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
    public /* bridge */ /* synthetic */ SearchEffectResponseV2 getResponseData() {
        getResponseData();
        return this;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        List<Effect> effects;
        List<Effect> bind_effects;
        List<Effect> collection;
        SearchEffectModel searchEffectModel = this.data;
        if (searchEffectModel != null && (collection = searchEffectModel.getCollection()) != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        SearchEffectModel searchEffectModel2 = this.data;
        if (searchEffectModel2 != null && (bind_effects = searchEffectModel2.getBind_effects()) != null) {
            Iterator<T> it2 = bind_effects.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        SearchEffectModel searchEffectModel3 = this.data;
        if (searchEffectModel3 != null && (effects = searchEffectModel3.getEffects()) != null) {
            Iterator<T> it3 = effects.iterator();
            while (it3.hasNext()) {
                if (!((Effect) it3.next()).verifySign()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void setData(SearchEffectModel searchEffectModel) {
        this.data = searchEffectModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public SearchEffectResponseV2(SearchEffectModel searchEffectModel, int i, String str) {
        this.data = searchEffectModel;
        this.status_code = i;
        this.message = str;
    }
}
