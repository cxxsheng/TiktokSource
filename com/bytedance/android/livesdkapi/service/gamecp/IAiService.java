package com.bytedance.android.livesdkapi.service.gamecp;

import X.InterfaceC910760ZhP;
import com.bytedance.android.live.base.IService;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IAiService extends IService {
    void stopGameDetailPreloadPredict();

    void stopGamePredict();

    void triggerGameDetailPreloadPredict(JSONObject jSONObject, InterfaceC910760ZhP interfaceC910760ZhP);

    void triggerGamePredict(JSONObject jSONObject, InterfaceC910760ZhP interfaceC910760ZhP);
}
