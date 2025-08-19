package com.ss.android.ugc.aweme.search.component.ui.input.config;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;

/* loaded from: classes20.dex */
public class BasicInputConfig extends BaseAiInputConfig {
    public final boolean shouldShowAlterArea;
    public final boolean shouldShowDeepThink;
    public final boolean shouldShowTopArea;

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowHistoryArea() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowPlusArea() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldUseDefaultBorderHandleWhenShowKeyboard() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowAlterArea() {
        return this.shouldShowAlterArea;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowDeepThink() {
        return this.shouldShowDeepThink;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowTopArea() {
        return this.shouldShowTopArea;
    }

    public BasicInputConfig() {
        this(R.layout.__res_0x7f0d021a, null);
    }

    public BasicInputConfig(int i, EnterMobParams enterMobParams) {
        super(i, R.layout.__res_0x7f0d021d, enterMobParams);
    }
}
