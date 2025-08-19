package com.ss.android.ugc.aweme.search.component.ui.input.config;

import X.C1206990hPC;
import X.C791730Uuu;
import X.C938603ev;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class BaseAiInputConfig extends C791730Uuu implements Serializable {
    public transient Function0<C1206990hPC> a;
    public final EnterMobParams enterMobParams;
    public final int inputCoreLayout;
    public final int inputRootLayout;
    public boolean shouldHideDefaultMarginBottom;
    public boolean shouldInterceptLogin;
    public final boolean shouldShowAlterArea;
    public boolean shouldShowClearContent;
    public final boolean shouldShowDeepThink;
    public final boolean shouldShowHistoryArea;
    public final boolean shouldShowPlusArea;
    public final boolean shouldShowTopArea;
    public boolean shouldUseAutoHideWhenFold;
    public final boolean shouldUseDefaultBorderHandleWhenShowKeyboard;
    public VoiceConfig voiceConfig;
    public final int initialEditMaxHeight = (int) C938603ev.LIZ(232);
    public final boolean enableInputBoxBlueStroke = true;

    public boolean getEnableInputBoxBlueStroke() {
        return this.enableInputBoxBlueStroke;
    }

    public final EnterMobParams getEnterMobParams() {
        return this.enterMobParams;
    }

    public Function0<C1206990hPC> getGetAsrState() {
        return this.a;
    }

    public int getInitialEditMaxHeight() {
        return this.initialEditMaxHeight;
    }

    public final int getInputCoreLayout() {
        return this.inputCoreLayout;
    }

    public final int getInputRootLayout() {
        return this.inputRootLayout;
    }

    public boolean getShouldHideDefaultMarginBottom() {
        return this.shouldHideDefaultMarginBottom;
    }

    public boolean getShouldInterceptLogin() {
        return this.shouldInterceptLogin;
    }

    public boolean getShouldShowAlterArea() {
        return this.shouldShowAlterArea;
    }

    public boolean getShouldShowClearContent() {
        return this.shouldShowClearContent;
    }

    public boolean getShouldShowDeepThink() {
        return this.shouldShowDeepThink;
    }

    public boolean getShouldShowHistoryArea() {
        return this.shouldShowHistoryArea;
    }

    public boolean getShouldShowPlusArea() {
        return this.shouldShowPlusArea;
    }

    public boolean getShouldShowTopArea() {
        return this.shouldShowTopArea;
    }

    public boolean getShouldUseAutoHideWhenFold() {
        return this.shouldUseAutoHideWhenFold;
    }

    public boolean getShouldUseDefaultBorderHandleWhenShowKeyboard() {
        return this.shouldUseDefaultBorderHandleWhenShowKeyboard;
    }

    public VoiceConfig getVoiceConfig() {
        return this.voiceConfig;
    }

    public void setGetAsrState(Function0<C1206990hPC> function0) {
        this.a = function0;
    }

    public void setShouldHideDefaultMarginBottom(boolean z) {
        this.shouldHideDefaultMarginBottom = z;
    }

    public void setShouldInterceptLogin(boolean z) {
        this.shouldInterceptLogin = z;
    }

    public void setShouldShowClearContent(boolean z) {
        this.shouldShowClearContent = z;
    }

    public void setShouldUseAutoHideWhenFold(boolean z) {
        this.shouldUseAutoHideWhenFold = z;
    }

    public void setVoiceConfig(VoiceConfig voiceConfig) {
        this.voiceConfig = voiceConfig;
    }

    public BaseAiInputConfig(int i, int i2, EnterMobParams enterMobParams) {
        this.inputCoreLayout = i;
        this.inputRootLayout = i2;
        this.enterMobParams = enterMobParams;
    }
}
