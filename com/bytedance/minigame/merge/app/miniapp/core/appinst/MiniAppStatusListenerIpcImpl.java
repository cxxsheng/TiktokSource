package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppStatusListenerIpcImpl implements MiniAppStatusListenerIpc {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppExit(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onAppExit(i);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppFallback(String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (DebugUtil.DEBUG) {
            BdpLogger.d("MiniAppStatusListenerIpcImpl", appId);
        }
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onAppFallback(str);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onLaunchProgress(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onLaunchProgress(i);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onScreenStateChange(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onScreenStateChange(i);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onAppConfigReady(String appId, String appConfigJSON) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appConfigJSON, "appConfigJSON");
        try {
            BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
            if (statusListener != null) {
                statusListener.onAppConfigDataReady(new JSONObject(appConfigJSON));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.app54.min77", "oappconrea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppStatusListenerIpcImpl", "dispatch onAppConfigReady fail", appId, appConfigJSON);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r0 = r1.getBindLaunchConfig();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        r0 = r0.getStartUpParam();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        r1 = r0.getExtras();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (r1.getBoolean("launch_from_feed_direct_play") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        r1.putAll(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateBindExtraInfo(java.lang.String r8, org.json.JSONObject r9) {
        /*
            r7 = this;
            java.lang.String r0 = "orientation"
            r6 = 0
            int r0 = r9.optInt(r0, r6)
            r1 = 1
            if (r0 != r1) goto L54
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "launch_with_landscape_style"
            r5.putBoolean(r0, r1)
            java.lang.Object r0 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LIZ
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r4 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LIZ
            monitor-enter(r4)
            com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo[] r3 = com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool.LJIIIZ     // Catch: java.lang.Throwable -> L50
            int r2 = r3.length     // Catch: java.lang.Throwable -> L50
        L21:
            if (r6 >= r2) goto L53
            r1 = r3[r6]     // Catch: java.lang.Throwable -> L50
            java.lang.String r0 = r1.getBindAppId()     // Catch: java.lang.Throwable -> L50
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L4d
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r1.getBindLaunchConfig()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L53
            com.bytedance.bdp.bdpbase.core.BdpStartUpParam r0 = r0.getStartUpParam()     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L53
            android.os.Bundle r1 = r0.getExtras()     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L53
            java.lang.String r0 = "launch_from_feed_direct_play"
            boolean r0 = r1.getBoolean(r0)     // Catch: java.lang.Throwable -> L50
            if (r0 == 0) goto L53
            r1.putAll(r5)     // Catch: java.lang.Throwable -> L50
            goto L53
        L4d:
            int r6 = r6 + 1
            goto L21
        L50:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L53:
            monitor-exit(r4)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpcImpl.updateBindExtraInfo(java.lang.String, org.json.JSONObject):void");
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onMetaReady(String appId, String metaJSON) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(metaJSON, "metaJSON");
        if (DebugUtil.DEBUG) {
            BdpLogger.d("MiniAppStatusListenerIpcImpl", appId);
        }
        MiniAppStatusListenerManager miniAppStatusListenerManager = MiniAppStatusListenerManager.INSTANCE;
        BdpAppStatusListener statusListener = miniAppStatusListenerManager.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onMetaReady(null);
        }
        try {
            JSONObject jSONObject = new JSONObject(metaJSON);
            BdpAppStatusListener statusListener2 = miniAppStatusListenerManager.getStatusListener(appId);
            if (statusListener2 != null) {
                statusListener2.onMetaReady(jSONObject);
            }
            updateBindExtraInfo(appId, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.app54.min77", "omet1rea2", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppStatusListenerIpcImpl", "dispatch onMetaReady fail", appId, metaJSON);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onCustomEvent(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onCustomEvent(event, bundle);
        }
    }

    @Override // com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerIpc
    public void onLaunchFinish(String appId, int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppStatusListener statusListener = MiniAppStatusListenerManager.INSTANCE.getStatusListener(appId);
        if (statusListener != null) {
            statusListener.onLaunchFinish(i, msg, bundle);
        }
    }
}
