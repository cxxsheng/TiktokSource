package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class CategoryEffectsWithThemeData implements Serializable {
    public CategoryEffect category_effects_theme;
    public PanelInfoModel.Extra extra;
    public List<String> url_prefix;

    public CategoryEffectsWithThemeData() {
        this(null, null, null);
    }

    public CategoryEffectsWithThemeData(CategoryEffect categoryEffect, List<String> list, PanelInfoModel.Extra extra) {
        this.category_effects_theme = categoryEffect;
        this.url_prefix = list;
        this.extra = extra;
    }
}
