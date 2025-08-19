package com.ss.android.ugc.aweme.im.service;

import X.C400901aO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MayaIMOpenPushService$1$1 implements PTYMessageHandler {
    public final /* synthetic */ C400901aO this$0;

    public MayaIMOpenPushService$1$1(C400901aO c400901aO) {
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            new JSONObject();
            new JSONObject();
            throw null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.MayaIMOpenPushService$1$1", "ome", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
