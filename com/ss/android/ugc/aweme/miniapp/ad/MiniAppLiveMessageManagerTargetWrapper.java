package com.ss.android.ugc.aweme.miniapp.ad;

import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MiniAppLiveMessageManagerTargetWrapper implements ILiveMessageManager {
    public static final Companion LJII = new Companion(0);
    public final long LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final int LIZLLL;
    public final Map<String, ILiveMessageManager.OnMessageListener> LJ = new LinkedHashMap();
    public final AtomicInteger LJFF = new AtomicInteger(0);
    public final Map<String, Pair<String, Integer>> LJI = new LinkedHashMap();

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
    public final void release() {
        LJII.getClass();
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJI).clear();
        ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).unsubscribeLiveMessage(this.LIZ);
    }

    @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
    public final void startMessage() {
        LJII.getClass();
        try {
            if (((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).subscribeLiveMessage(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, new IpcBaseCallback<JSONObject>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppLiveMessageManagerTargetWrapper$startMessage$result$1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, JSONObject jSONObject) {
                    String strOptString;
                    int iOptInt;
                    ILiveMessageManager.OnMessageListener onMessageListener;
                    if (i == 100) {
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("mini_app_live_msg_listener_method");
                            iOptInt = jSONObject.optInt("mini_app_live_msg_listener_hashcode");
                        } else {
                            strOptString = null;
                            iOptInt = 0;
                        }
                        String strLIZ = this.LIZ.LIZ(iOptInt, strOptString);
                        if (strLIZ != null && (onMessageListener = (ILiveMessageManager.OnMessageListener) ((LinkedHashMap) this.LIZ.LJ).get(strLIZ)) != null) {
                            onMessageListener.onMessage(jSONObject);
                        }
                    }
                }
            })) {
                this.LJFF.set(1);
                for (Pair pair : ((LinkedHashMap) this.LJI).values()) {
                    ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).addLiveMessageMethod(this.LIZ, (String) pair.getFirst(), ((Number) pair.getSecond()).intValue());
                }
                return;
            }
            this.LJFF.set(-1);
            release();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.min151", "stme", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            Companion companion = LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startMessage error : ");
            sb.append(e);
            String msg = StringBuilderCache.release(sb);
            companion.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.LJFF.set(-1);
        }
    }

    public final String LIZ(int i, String str) {
        if (str != null && str.length() != 0 && i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
    public final void addMessageListener(String messageMethod, ILiveMessageManager.OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Companion companion = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessageListener, messageMethod=");
        sb.append(messageMethod);
        String msg = StringBuilderCache.release(sb);
        companion.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZ = LIZ(listener.hashCode(), messageMethod);
        if (strLIZ != null) {
            int i = this.LJFF.get();
            if (i != 0) {
                if (i == 1) {
                    this.LJ.put(strLIZ, listener);
                    ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).addLiveMessageMethod(this.LIZ, messageMethod, listener.hashCode());
                    return;
                }
                return;
            }
            this.LJ.put(strLIZ, listener);
            this.LJI.put(strLIZ, new Pair<>(messageMethod, Integer.valueOf(listener.hashCode())));
        }
    }

    @Override // com.bytedance.android.ad.rewarded.live.ILiveMessageManager
    public final void removeMessageListener(String messageMethod, ILiveMessageManager.OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Companion companion = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMessageListener, messageMethod=");
        sb.append(messageMethod);
        String msg = StringBuilderCache.release(sb);
        companion.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZ = LIZ(listener.hashCode(), messageMethod);
        if (strLIZ != null) {
            int i = this.LJFF.get();
            if (i != 0) {
                if (i == 1) {
                    this.LJ.remove(strLIZ);
                    this.LJI.remove(strLIZ);
                    ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).removeLiveMessageMethod(this.LIZ, messageMethod, listener.hashCode());
                    return;
                }
                return;
            }
            this.LJ.remove(strLIZ);
            this.LJI.remove(strLIZ);
        }
    }

    public MiniAppLiveMessageManagerTargetWrapper(int i, String str, long j, Map map) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = i;
    }
}
