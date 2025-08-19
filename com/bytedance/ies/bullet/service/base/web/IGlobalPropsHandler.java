package com.bytedance.ies.bullet.service.base.web;

import android.webkit.WebView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IGlobalPropsHandler {
    void LIZ(ContextProviderFactory contextProviderFactory);

    void injectGlobalProps(WebView webView);

    void updateGlobalProps(Map<String, ? extends Object> map);
}
