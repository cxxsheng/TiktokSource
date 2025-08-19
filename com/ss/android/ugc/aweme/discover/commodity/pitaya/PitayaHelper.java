package com.ss.android.ugc.aweme.discover.commodity.pitaya;

import X.InterfaceC1194430h4w;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class PitayaHelper {
    public static final String LIZ = String.valueOf(AppContextManager.INSTANCE.getAppId());

    public static void LIZIZ(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        PitayaCoreFactory.getCore(LIZ).removeMessageHandler(businessName);
    }

    public static void LIZ(String businessName, final InterfaceC1194430h4w listener, final String errorType) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        PitayaCoreFactory.getCore(LIZ).registerMessageHandler(businessName, new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper$registerMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                try {
                    if (JSONObjectProtectorUtils.getInt(message, "code") == 0) {
                        listener.onSuccess(message);
                        return message;
                    }
                    if (Intrinsics.areEqual(errorType, LiveAudienceAvatarConfig.DEFAULT)) {
                        InterfaceC1194430h4w interfaceC1194430h4w = listener;
                        JSONObjectProtectorUtils.getString(message, "msg");
                        interfaceC1194430h4w.onFailed();
                        return message;
                    }
                    listener.LIZ(message);
                    return message;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.pit.PitayaHelper$registerMessageHandler$1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC1194430h4w interfaceC1194430h4w2 = listener;
                    e.getMessage();
                    interfaceC1194430h4w2.onFailed();
                    return null;
                }
            }
        });
    }
}
