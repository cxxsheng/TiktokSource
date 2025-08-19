package com.bytedance.ies.bullet.core;

import android.webkit.WebViewClient;
import com.bytedance.ies.bullet.container.api.ILongClickListenerProvider;
import com.bytedance.ies.bullet.core.container.IActionModeProvider;

/* loaded from: classes26.dex */
public class BulletWebContext {
    public boolean LIZ;
    public IEngineGlobalConfig LIZIZ;
    public IActionModeProvider LIZJ;
    public ILongClickListenerProvider LIZLLL;
    public WebViewClient LJ;

    public final IActionModeProvider getActionModeProvider() {
        return this.LIZJ;
    }

    public final IEngineGlobalConfig getWebGlobalConfig() {
        return this.LIZIZ;
    }

    public final void setWebGlobalConfig(IEngineGlobalConfig iEngineGlobalConfig) {
        this.LIZIZ = iEngineGlobalConfig;
    }
}
