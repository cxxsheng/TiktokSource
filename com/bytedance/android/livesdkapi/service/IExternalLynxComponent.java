package com.bytedance.android.livesdkapi.service;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IExternalLynxComponent {
    View getHybridView();

    void loadUrl(String str);

    <P, R> void registerStatefulMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerStatelessMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    void reload();

    void renderTemplate(String str, Map<String, ? extends Object> map);

    <T> void sendJsEvent(String str, T t2);

    void updateData(Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map, boolean z, String str);
}
