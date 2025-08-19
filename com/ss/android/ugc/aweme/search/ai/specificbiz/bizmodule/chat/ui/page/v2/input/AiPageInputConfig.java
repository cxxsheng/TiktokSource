package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.input;

import X.C3268018l;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;

/* loaded from: classes20.dex */
public final class AiPageInputConfig extends BaseAiInputConfig {
    public final boolean shouldShowAlterArea;
    public final boolean shouldShowDeepThink;
    public final boolean shouldShowTopArea;

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowHistoryArea() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getShouldShowPlusArea() {
        return true;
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

    public AiPageInputConfig() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig
    public boolean getEnableInputBoxBlueStroke() {
        boolean z = C3268018l.LIZ;
        return !C3268018l.LIZ;
    }

    public AiPageInputConfig(EnterMobParams enterMobParams) {
        super(R.layout.__res_0x7f0d021a, R.layout.__res_0x7f0d021d, enterMobParams);
        this.shouldShowAlterArea = true;
        this.shouldShowDeepThink = true;
    }
}
