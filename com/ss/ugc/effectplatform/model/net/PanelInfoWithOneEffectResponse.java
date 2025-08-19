package com.ss.ugc.effectplatform.model.net;

import X.AbstractC2317351FgY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PanelInfoWithOneEffectResponse extends AbstractC2317351FgY<PanelInfoWithOneEffectData> implements Serializable {
    public PanelInfoWithOneEffectData data;
    public String message;
    public int status_code;

    public final PanelInfoWithOneEffectResponse copy(PanelInfoWithOneEffectData panelInfoWithOneEffectData, String str, int i) {
        return new PanelInfoWithOneEffectResponse(panelInfoWithOneEffectData, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelInfoWithOneEffectResponse)) {
            return false;
        }
        PanelInfoWithOneEffectResponse panelInfoWithOneEffectResponse = (PanelInfoWithOneEffectResponse) obj;
        return Intrinsics.areEqual(this.data, panelInfoWithOneEffectResponse.data) && Intrinsics.areEqual(this.message, panelInfoWithOneEffectResponse.message) && this.status_code == panelInfoWithOneEffectResponse.status_code;
    }

    public int hashCode() {
        PanelInfoWithOneEffectData panelInfoWithOneEffectData = this.data;
        int iHashCode = (panelInfoWithOneEffectData == null ? 0 : panelInfoWithOneEffectData.hashCode()) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfoWithOneEffectResponse(data=");
        sb.append(this.data);
        sb.append(", message=");
        sb.append((Object) this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PanelInfoWithOneEffectData getData() {
        return this.data;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public PanelInfoWithOneEffectData getResponseData() {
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

    public PanelInfoWithOneEffectResponse() {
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
        List<CategoryEffect> list;
        Effect effect;
        Effect effect2;
        PanelInfoWithOneEffectData panelInfoWithOneEffectData = this.data;
        if (panelInfoWithOneEffectData != null && (effect2 = panelInfoWithOneEffectData.front_effect) != null && !effect2.verifySign()) {
            return false;
        }
        PanelInfoWithOneEffectData panelInfoWithOneEffectData2 = this.data;
        if (panelInfoWithOneEffectData2 != null && (effect = panelInfoWithOneEffectData2.rear_effect) != null && !effect.verifySign()) {
            return false;
        }
        PanelInfoWithOneEffectData panelInfoWithOneEffectData3 = this.data;
        if (panelInfoWithOneEffectData3 != null && (list = panelInfoWithOneEffectData3.category_effect_list) != null) {
            for (CategoryEffect categoryEffect : list) {
                Effect effect3 = categoryEffect.effects;
                if (effect3 != null && !effect3.verifySign()) {
                    return false;
                }
                List<? extends Effect> list2 = categoryEffect.bind_effects;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((Effect) it.next()).verifySign()) {
                            return false;
                        }
                    }
                }
                List<? extends Effect> list3 = categoryEffect.collection;
                if (list3 != null) {
                    Iterator<T> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        if (!((Effect) it2.next()).verifySign()) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        return true;
    }

    public final void setData(PanelInfoWithOneEffectData panelInfoWithOneEffectData) {
        this.data = panelInfoWithOneEffectData;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public PanelInfoWithOneEffectResponse(PanelInfoWithOneEffectData panelInfoWithOneEffectData, String str, int i) {
        this.data = panelInfoWithOneEffectData;
        this.message = str;
        this.status_code = i;
    }
}
