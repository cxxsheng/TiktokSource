package com.ss.android.ugc.aweme.main.landing.newgenerallanding;

import X.C1BSE;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes44.dex */
public final class GeneralBootLandingPitayaManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final GeneralBootLandingPitayaManager$hostSetupListener$1 LIZIZ = new HostSetupListener() { // from class: com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingPitayaManager$hostSetupListener$1
        @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
        public void onHostSetup(boolean z) {
            HostSetupWatcher.INSTANCE.unregisterHostSetupListener(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHostSetup success: ");
            sb.append(z);
            C1BSE.LIZ("GeneralBootLandingPitayaManager", StringBuilderCache.release(sb));
        }
    };

    public static void LIZ() {
        if (LIZ.compareAndSet(false, true)) {
            C1BSE.LIZ("GeneralBootLandingPitayaManager", "initPitayaMessageHandler");
            HostSetupWatcher.INSTANCE.registerHostSetupListener(LIZIZ);
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("cold_launch_landing_strategy", new PitayaMessageHandler());
        }
    }

    public static final class PitayaMessageHandler implements PTYMessageHandler {
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01ab  */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.util.Map] */
        @Override // com.bytedance.pitaya.api.PTYMessageHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public org.json.JSONObject onMessage(org.json.JSONObject r17) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1206
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingPitayaManager.PitayaMessageHandler.onMessage(org.json.JSONObject):org.json.JSONObject");
        }
    }
}
