package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class PanelInfoWithOneEffectData implements Serializable {
    public List<CategoryEffect> category_effect_list;
    public List<? extends EffectCategoryModel> category_list;
    public PanelInfoModel.Extra extra;
    public Effect front_effect;
    public EffectPanelModel panel;
    public Effect rear_effect;
    public List<String> url_prefix;
    public String version;

    public PanelInfoWithOneEffectData() {
        this(null, null, null, null, null, null, null, null);
    }

    public PanelInfoWithOneEffectData(String str, List<? extends EffectCategoryModel> list, Effect effect, Effect effect2, List<String> list2, EffectPanelModel effectPanelModel, List<CategoryEffect> list3, PanelInfoModel.Extra extra) {
        this.version = str;
        this.category_list = list;
        this.front_effect = effect;
        this.rear_effect = effect2;
        this.url_prefix = list2;
        this.panel = effectPanelModel;
        this.category_effect_list = list3;
        this.extra = extra;
    }
}
