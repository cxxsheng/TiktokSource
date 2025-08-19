package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectNetListResponse extends AbstractC2317351FgY<EffectChannelModel> implements Serializable {
    public EffectChannelModel data;
    public String message;
    public int status_code;

    public final EffectNetListResponse copy(EffectChannelModel effectChannelModel, String str, int i) {
        return new EffectNetListResponse(effectChannelModel, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectNetListResponse)) {
            return false;
        }
        EffectNetListResponse effectNetListResponse = (EffectNetListResponse) obj;
        return Intrinsics.areEqual(this.data, effectNetListResponse.data) && Intrinsics.areEqual(this.message, effectNetListResponse.message) && this.status_code == effectNetListResponse.status_code;
    }

    public int hashCode() {
        EffectChannelModel effectChannelModel = this.data;
        int iHashCode = (effectChannelModel == null ? 0 : effectChannelModel.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectNetListResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EffectChannelModel getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public EffectChannelModel getResponseData() {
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

    public EffectNetListResponse() {
        this(null, null, 0);
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        EffectChannelModel effectChannelModel = this.data;
        if (effectChannelModel == null) {
            return false;
        }
        return effectChannelModel.checkValued();
    }

    @Override // X.AbstractC2317351FgY
    public boolean verifySign() {
        List<Effect> collection_list;
        List<Effect> effect_list;
        EffectChannelModel effectChannelModel = this.data;
        if (effectChannelModel != null && (effect_list = effectChannelModel.getEffect_list()) != null) {
            Iterator<T> it = effect_list.iterator();
            while (it.hasNext()) {
                if (!((Effect) it.next()).verifySign()) {
                    return false;
                }
            }
        }
        EffectChannelModel effectChannelModel2 = this.data;
        if (effectChannelModel2 != null && (collection_list = effectChannelModel2.getCollection_list()) != null) {
            Iterator<T> it2 = collection_list.iterator();
            while (it2.hasNext()) {
                if (!((Effect) it2.next()).verifySign()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void setData(EffectChannelModel effectChannelModel) {
        this.data = effectChannelModel;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public EffectNetListResponse(EffectChannelModel effectChannelModel, String str, int i) {
        this.data = effectChannelModel;
        this.message = str;
        this.status_code = i;
    }
}
