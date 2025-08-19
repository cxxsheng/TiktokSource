package com.bytedance.badger;

import X.C0UR2;
import X.C0VTD;
import X.C20305114Qk;
import X.InterfaceC2353421Gxd;
import X.InterfaceC2353431Gxe;
import android.content.Context;
import com.bytedance.news.common.service.manager.IService;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface IBadger extends IService {
    C0UR2 getBadgerReport(C20305114Qk c20305114Qk, int i);

    Context getContext();

    C0VTD getNetRequestInterface();

    InterfaceC2353421Gxd getNetworkHandler();

    boolean init(InterfaceC2353431Gxe interfaceC2353431Gxe);

    boolean initCore();

    boolean isInitialized();

    void updateConfig(JSONObject jSONObject);
}
