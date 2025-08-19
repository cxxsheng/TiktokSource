package com.bytedance.android.livesdkapi.jsb;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;

/* loaded from: classes48.dex */
public interface IExternalLiveHybridComponent extends IExternalLiveHybridComponentForSaas {

    public static final class DefaultImpls {
    }

    View getHybridView();

    String getUrl();

    void loadUrl(String str, Map<String, ? extends Object> map);

    void registerCrashMonitor();

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    <P, R> void registerMethod(String str, BaseStatelessMethod<P, R> baseStatelessMethod);

    void release();

    void reload();

    void renderTemplate(String str, Map<String, ? extends Object> map);

    <T> void sendJsEvent(String str, T t2);

    void unRegisterCrashMonitor();

    void updateBusinessGlobalProps(Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map);

    void updateData(Map<String, ? extends Object> map, boolean z, String str);
}
