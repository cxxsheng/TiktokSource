package com.ss.android.ugc.aweme.services;

import X.InterfaceC544340LGj;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public interface IAVMobService {
    void creativeEnsureNotReach(Exception exc, String str);

    void mobShoot(Creation creation);

    void onEventV3(String str, Map<String, String> map);

    void onEventV3(String str, JSONObject jSONObject);

    void registerMobInterceptor(InterfaceC544340LGj interfaceC544340LGj);

    void unRegisterMobInterceptor(InterfaceC544340LGj interfaceC544340LGj);
}
