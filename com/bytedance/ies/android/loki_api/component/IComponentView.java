package com.bytedance.ies.android.loki_api.component;

import X.InterfaceC1574920qyd;
import android.view.View;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IComponentView extends InterfaceC1574920qyd {
    void LIZ();

    void changeUGProgressBarText(String str, Float f, String str2);

    void destroy();

    View findLynxViewByIdSelector(String str);

    String getFailReason();

    void load();

    View renderView();

    void sendEvent(String str, Object obj);

    void setFailReason(String str);

    void setGlobalProps(Map<String, ? extends Object> map);

    boolean setScrollEnable(String str);

    void setVisible(boolean z);

    void triggerUGViewFunc(String str, JSONObject jSONObject);

    void updateData(LokiComponentData lokiComponentData);

    void updateData(String str, Map<String, Object> map);

    void updateFontScale(float f);
}
