package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class PreloadedEffectsRecord implements Serializable {
    public List<PreloadDataModel> effect_list;
    public List<PreloadDataModel> model_list;

    public final List<PreloadDataModel> getEffect_list() {
        return this.effect_list;
    }

    public final List<PreloadDataModel> getModel_list() {
        return this.model_list;
    }

    public PreloadedEffectsRecord() {
        this(null, null);
    }

    public final void setEffect_list(List<PreloadDataModel> list) {
        this.effect_list = list;
    }

    public final void setModel_list(List<PreloadDataModel> list) {
        this.model_list = list;
    }

    public PreloadedEffectsRecord(List<PreloadDataModel> list, List<PreloadDataModel> list2) {
        this.effect_list = list;
        this.model_list = list2;
    }
}
