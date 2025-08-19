package com.tt.miniapp.video.event;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.log.VideoEventListener;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class TTVideoEngineEventReporter implements VideoEventListener {
    public static final TTVideoEngineEventReporter INSTANCE = new TTVideoEngineEventReporter();
    public static volatile BdpAppContext appContext;

    @Override // com.ss.ttvideoengine.log.VideoEventListener
    public void onEvent() {
        JSONArray jSONArrayPopAllEvents = VideoEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null && jSONArrayPopAllEvents.length() > 0) {
            int length = jSONArrayPopAllEvents.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                    if (jSONObject != null) {
                        HostProcessBridge.logMisc("video_playq", jSONObject);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.vi.ev.ttv14", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void init(BdpAppContext bdpAppContext) {
        synchronized (this) {
            if (bdpAppContext != null) {
                if (!Intrinsics.areEqual(bdpAppContext, appContext)) {
                    appContext = bdpAppContext;
                    VideoEventManager videoEventManager = VideoEventManager.instance;
                    videoEventManager.setListener(this);
                    videoEventManager.setLoggerVersion(2);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.VideoEventListener
    public void onEventV2(String str) {
        JSONArray jSONArrayPopAllEventsV2 = VideoEventManager.instance.popAllEventsV2();
        int length = jSONArrayPopAllEventsV2.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEventsV2, i);
                if (jSONObject != null && !TextUtils.isEmpty(str)) {
                    jSONObject.putOpt("params_for_special", "videoplayer_monitor");
                    HostProcessBridge.logEvent(str, jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.vi.ev.ttv14", "oev2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
