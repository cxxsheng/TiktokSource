package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class GetCustomizedEffectIDData implements Serializable {
    public String effect_id;

    public String getEffect_id() {
        return this.effect_id;
    }

    public GetCustomizedEffectIDData() {
        this(null);
    }

    public void setEffect_id(String str) {
        this.effect_id = str;
    }

    public GetCustomizedEffectIDData(String str) {
        this.effect_id = str;
    }
}
