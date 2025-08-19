package com.ss.android.ugc.aweme.playlet.preload;

import X.C1289000jXT;
import X.C1289040jXX;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PlayletPreloadParamHandler implements InterfaceC1291470jbS {
    public static final PlayletPreloadParamHandler LIZ = new PlayletPreloadParamHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1289000jXT.LIZ("PlayletPreloadParamHandler handle ");
        C1289040jXX c1289040jXX = request.LIZIZ.LJI;
        Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
        if (c1289040jXX.LIZJ("aid") != null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String tweakedChannel = appContextManager.getTweakedChannel();
        if (tweakedChannel != null) {
            linkedHashMap.put("channel", tweakedChannel);
        }
        linkedHashMap.put("aid", String.valueOf(appContextManager.getAppId()));
        linkedHashMap.put("app_name", appContextManager.getAppName());
        linkedHashMap.put("version_code", String.valueOf(appContextManager.getVersionCode()));
        linkedHashMap.put("version_name", appContextManager.getVersionName());
        linkedHashMap.put("device_platform", "android");
        linkedHashMap.put("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode()));
        String packageName = appContextManager.getApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        linkedHashMap.put("package", packageName);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c1289040jXX.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
