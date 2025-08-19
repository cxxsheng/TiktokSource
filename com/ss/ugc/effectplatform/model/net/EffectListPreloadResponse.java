package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectListPreloadResponse extends AbstractC2317351FgY<EffectListPreloadResponse> implements Serializable {
    public List<? extends ModelInfo> arithmetics;
    public List<? extends Effect> bind_effects;
    public List<? extends Effect> collection;
    public List<? extends Effect> data;
    public String message;
    public final List<String> preloading_effect_id_list;
    public List<String> preloading_model_list;
    public int status_code;
    public List<String> url_prefix;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public EffectListPreloadResponse getResponseData() {
        return this;
    }

    public final List<ModelInfo> getArithmetics() {
        return this.arithmetics;
    }

    public final List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public final List<Effect> getCollection() {
        return this.collection;
    }

    public final List<Effect> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<String> getPreloading_effect_id_list() {
        return this.preloading_effect_id_list;
    }

    public final List<String> getPreloading_model_list() {
        return this.preloading_model_list;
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

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    @Override // X.AbstractC2317351FgY
    public /* bridge */ /* synthetic */ EffectListPreloadResponse getResponseData() {
        getResponseData();
        return this;
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        return !this.data.isEmpty();
    }

    public final List<Effect> getPreloadEffectList() {
        ArrayList arrayList = new ArrayList();
        if (this.data != null) {
            arrayList.addAll(getData());
        }
        if (this.collection != null) {
            arrayList.addAll(getCollection());
        }
        if (this.bind_effects != null) {
            arrayList.addAll(getBind_effects());
        }
        return arrayList;
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        List<? extends Effect> list = this.data;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        List<? extends Effect> list2 = this.collection;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
        }
        List<? extends Effect> list3 = this.bind_effects;
        if (list3 != null) {
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                if (!((Effect) it3.next()).verifySign()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void setArithmetics(List<? extends ModelInfo> list) {
        this.arithmetics = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setPreloading_model_list(List<String> list) {
        this.preloading_model_list = list;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setBind_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bind_effects = list;
    }

    public final void setCollection(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collection = list;
    }

    public final void setData(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public EffectListPreloadResponse(List<String> preloading_effect_id_list, List<? extends Effect> data, List<? extends Effect> collection, List<? extends Effect> bind_effects, List<String> url_prefix, int i, String str, List<String> list, List<? extends ModelInfo> list2) {
        Intrinsics.checkNotNullParameter(preloading_effect_id_list, "preloading_effect_id_list");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.preloading_effect_id_list = preloading_effect_id_list;
        this.data = data;
        this.collection = collection;
        this.bind_effects = bind_effects;
        this.url_prefix = url_prefix;
        this.status_code = i;
        this.message = str;
        this.preloading_model_list = list;
        this.arithmetics = list2;
    }
}
