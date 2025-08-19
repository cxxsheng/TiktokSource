package com.ss.ugc.aweme;

import java.io.Serializable;

/* loaded from: classes17.dex */
public final class EffectRelationData implements Serializable {
    public DuetData duetData;
    public String effectUgcData;

    public final DuetData getDuetData() {
        return this.duetData;
    }

    public final String getEffectUgcData() {
        return this.effectUgcData;
    }

    public EffectRelationData() {
        this(null, null);
    }

    public final void setDuetData(DuetData duetData) {
        this.duetData = duetData;
    }

    public final void setEffectUgcData(String str) {
        this.effectUgcData = str;
    }

    public EffectRelationData(String str, DuetData duetData) {
        this.effectUgcData = str;
        this.duetData = duetData;
    }
}
