package com.tt.miniapp.video.player;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VideoEventListenerImpl implements VideoEventListenerCompat {

    public static class LazyHolder {
        public static VideoEventListenerImpl INSTANCE = new VideoEventListenerImpl();
    }

    @Override // com.tt.miniapp.video.player.VideoEventListenerCompat, com.ss.ttvideoengine.log.VideoEventListener
    public void onEventV2(String str) {
    }

    public static VideoEventListenerImpl getInstance() {
        return LazyHolder.INSTANCE;
    }

    public VideoEventListenerImpl() {
    }

    @Override // com.ss.ttvideoengine.log.VideoEventListener
    public void onEvent() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("VideoEventListenerImpl", "onEvent");
        }
        final JSONArray jSONArrayPopAllEvents = VideoEventManager.instance.popAllEvents();
        if (jSONArrayPopAllEvents != null && jSONArrayPopAllEvents.length() > 0) {
            ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.video.player.VideoEventListenerImpl.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < jSONArrayPopAllEvents.length(); i++) {
                        try {
                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                            if (jSONObject != null) {
                                HostProcessBridge.logMisc("video_playq", jSONObject);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.m.vi.pl.VideoEventListenerImpl$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("VideoEventListenerImpl", th);
                        }
                    }
                }
            }, ThreadPools.longIO());
        }
    }
}
