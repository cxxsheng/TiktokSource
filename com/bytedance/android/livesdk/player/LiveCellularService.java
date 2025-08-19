package com.bytedance.android.livesdk.player;

import X.C0ZRS;
import X.C1620950sAs;
import X.C2359291HGy;
import X.C905780ZYn;
import X.C936360aMh;
import X.C936440aMp;
import X.InterfaceC935240aKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.TTMultiNetwork;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveCellularService implements ILiveCellularService, InterfaceC935240aKt {
    public int c;
    public boolean d;
    public boolean e;
    public boolean h;
    public final Pair<Integer, String> a = new Pair<>(0, "unknown");
    public final ArrayBlockingQueue<C936440aMp<String, Boolean>> b = new ArrayBlockingQueue<>(3);
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 399));
    public int g = -1;
    public int i = 3;
    public long j = System.currentTimeMillis();

    public final C936360aMh LIZJ() {
        return (C936360aMh) this.f.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void exitLiveDraw() {
        this.e = false;
        if (LIZJ().LIZJ() && !LIZJ().LIZLLL()) {
            LJIILJJIL(1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final boolean showUserCellularEnable() {
        boolean z;
        if ((this.h || this.e) && LIZJ().LJII()) {
            z = true;
        } else {
            z = false;
        }
        this.h = false;
        return z;
    }

    public LiveCellularService() {
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aMg
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r3 = this;
                    com.bytedance.android.livesdk.player.LiveCellularService r2 = r3.a
                    boolean r1 = r2.hasCellularPermission()
                    X.0aMh r0 = r2.LIZJ()
                    boolean r0 = r0.LIZJ()
                    if (r0 == 0) goto L46
                    if (r1 == 0) goto L3a
                    r0 = 1
                L13:
                    r2.g = r0
                    java.lang.Class<com.bytedance.android.livesdkapi.service.IPerformanceManager> r0 = com.bytedance.android.livesdkapi.service.IPerformanceManager.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livesdkapi.service.IPerformanceManager r0 = (com.bytedance.android.livesdkapi.service.IPerformanceManager) r0
                    if (r0 == 0) goto L22
                    r0.addNetworkObserver(r2)
                L22:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "initMultiPath, mpStatus:"
                    r1.append(r0)
                    int r0 = r2.g
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "LiveCellularService"
                    com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                    return
                L3a:
                    X.0aMh r0 = r2.LIZJ()
                    boolean r0 = r0.LJ()
                    if (r0 == 0) goto L46
                    r0 = 0
                    goto L13
                L46:
                    r0 = -1
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC936350aMg.run():void");
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final boolean R0() {
        IHostBusiness iHostBusiness;
        if ((LIZJ().LIZ() && LIZJ().LIZIZ()) || (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) == null) {
            return false;
        }
        return iHostBusiness.hasPermissionLimite();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void enterLiveDraw() {
        int i = 1;
        this.e = true;
        if (LIZJ().LIZJ() && !LIZJ().LIZLLL()) {
            boolean zHasCellularPermission = hasCellularPermission();
            boolean zR0 = R0();
            if (zHasCellularPermission) {
                i = 2;
            } else if (zR0) {
                i = 3;
            }
            LJIILJJIL(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final boolean hasCellularPermission() {
        if (LIZJ().LIZ() && LIZJ().LIZIZ()) {
            return C1620950sAs.LIZ.getBoolean("wifi_switch_4g", false);
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness == null) {
            return false;
        }
        return iHostBusiness.hasCellularPermission();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void triggerSwitchingToCellular() {
        long poorNet;
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            poorNet = iPerformanceManager.getPoorNet();
        } else {
            poorNet = 0;
        }
        if (poorNet >= LIZJ().LJIIJ()) {
            LJ();
        }
    }

    public final void LJ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerSwitchingToCellular? switch:");
        if (LIZJ().LIZ() && LIZJ().LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
        if (LIZJ().LIZ() && LIZJ().LJIIIZ()) {
            TTMultiNetwork.triggerSwitchingToCellular();
        }
        if (this.c == 1 && LIZJ().LIZ() && LIZJ().LJIIIIZZ()) {
            LJIJ();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LJIJ() {
        ILivePlayerClient iLivePlayerClientPlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchToCellularNetwork? switch:");
        sb.append(LIZJ().LIZ());
        ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
        if (LIZJ().LIZ()) {
            LivePlatformPlayerManager livePlatformPlayerManager = LivePlatformPlayerManager.INSTANCE;
            ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = livePlatformPlayerManager.curRoomPlayer();
            if (iLivePlatformPlayerCurRoomPlayer != null && iLivePlatformPlayerCurRoomPlayer.player() != null) {
                ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer2 = livePlatformPlayerManager.curRoomPlayer();
                if (iLivePlatformPlayerCurRoomPlayer2 != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer2.player()) != null) {
                    iLivePlayerClientPlayer.switchToCellularNetwork(this.a.getFirst().intValue(), this.a.getSecond());
                }
            } else {
                ALogger.i("LiveCellularService", "switchToCellularNetwork failed, player is null");
            }
            C905780ZYn.LIZ = 1;
            this.c = 1;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LJJIIJZLJL() {
        ILivePlayerClient iLivePlayerClientPlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchToDefaultNetwork? switch:");
        sb.append(LIZJ().LIZ());
        ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
        if (LIZJ().LIZ()) {
            ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
            if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null) {
                iLivePlayerClientPlayer.switchToDefaultNetwork(this.a.getFirst().intValue(), this.a.getSecond());
            }
            C905780ZYn.LIZ = 0;
            this.c = 0;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LJLLJ() {
        if (!LIZJ().LIZLLL() && !this.e) {
            return;
        }
        if (this.g == 0 && LIZJ().LIZIZ()) {
            ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class);
            if (iLiveExpMiddlewareService != null) {
                iLiveExpMiddlewareService.showWIFISwitch4GPush();
            }
            this.h = true;
        } else if (this.g == 1) {
            if (this.i > 0 && System.currentTimeMillis() - this.j > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                this.i--;
                this.d = true;
                this.j = System.currentTimeMillis();
                ToastUtil.centerToast(R.string.__res_0x7f11a518);
            }
            if (this.i == 0) {
                LJFF(0);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("acquireUserNotify, mpStatus:");
        sb.append(this.g);
        ALogger.e("LiveCellularService", StringBuilderCache.release(sb));
    }

    public final void LJFF(final int i) {
        if (LIZJ().LIZJ()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aMm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                    if (iPullStreamService != null && iPullStreamService.getStreamStrategyOptimizer() != null) {
                        int i2 = i;
                        if (C936400aMl.LIZLLL) {
                            JSONObject jSONObject = C936400aMl.LIZJ;
                            jSONObject.put("multipath_user_toast", i2);
                            LiveStrategyManager.inst().executeCommand(4, 401, 0, jSONObject);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("userToastStatus, mJson:");
                            sb.append(jSONObject);
                            ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
                        }
                    }
                }
            });
            if (i != 0) {
                if (i == 1) {
                    this.g = 1;
                }
            } else {
                this.g = 2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userToastStatus, mpStatus:");
        sb.append(this.g);
        sb.append("，status:{status}");
        ALogger.e("LiveCellularService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LLIL(final int i) {
        if (LIZJ().LIZJ()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aMj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                    if (iPullStreamService != null && iPullStreamService.getStreamStrategyOptimizer() != null) {
                        int i2 = i;
                        if (C936400aMl.LIZLLL) {
                            JSONObject jSONObject = C936400aMl.LIZJ;
                            jSONObject.put("multipath_network_status", i2);
                            LiveStrategyManager.inst().executeCommand(4, 401, 0, jSONObject);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("networkStatus, mJson:");
                            sb.append(jSONObject);
                            ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
                        }
                    }
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("networkStatus, mpStatus:");
        sb.append(this.g);
        sb.append("，status:{status}");
        ALogger.e("LiveCellularService", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [B, java.lang.Boolean] */
    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void e1(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (LIZJ().LIZ() && LIZJ().LJFF()) {
            Iterator<C936440aMp<String, Boolean>> it = this.b.iterator();
            while (it.hasNext()) {
                C936440aMp<String, Boolean> next = it.next();
                if (Intrinsics.areEqual(next.LIZ, roomId)) {
                    next.LIZIZ = Boolean.TRUE;
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LJIILJJIL(final int i) {
        if (LIZJ().LIZJ()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0aMk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IPullStreamService iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class);
                    if (iPullStreamService != null && iPullStreamService.getStreamStrategyOptimizer() != null) {
                        int i2 = i;
                        if (C936400aMl.LIZLLL) {
                            JSONObject jSONObject = C936400aMl.LIZJ;
                            jSONObject.put("multipath_user_access_status", i2);
                            LiveStrategyManager.inst().executeCommand(4, 401, 0, jSONObject);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("userAccessStatus, mJson:");
                            sb.append(jSONObject);
                            ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
                        }
                    }
                }
            });
            if (this.g == 0 && i == 2) {
                this.g = 1;
                LJFF(1);
            } else if (i == 3) {
                this.g = 3;
            } else if (i == 1) {
                this.g = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userAccessStatus, mpStatus:");
        sb.append(this.g);
        sb.append("，status:{status}");
        ALogger.e("LiveCellularService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LJJJJI(String roomId) throws InterruptedException {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        boolean z = true;
        if (LIZJ().LIZ() && LIZJ().LJI() && !this.d && this.c == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a518);
            this.d = true;
        }
        if (LIZJ().LIZ() && LIZJ().LJFF()) {
            if (this.b.size() == 3) {
                Iterator<C936440aMp<String, Boolean>> it = this.b.iterator();
                while (it.hasNext()) {
                    if (it.next().LIZIZ.booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("enterLiveRoom。room for Id:");
                        sb.append(roomId);
                        sb.append(" has first frame.");
                        ALogger.i("LiveCellularService", StringBuilderCache.release(sb));
                        z = false;
                    }
                }
                if (z) {
                    ALogger.i("LiveCellularService", "triggerSwitchingToCellular because of multi room without first frame");
                    LJ();
                }
                this.b.poll();
            }
            this.b.put(new C936440aMp<>(roomId, Boolean.FALSE));
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveCellularService
    public final void LLZZZIL(long j) {
        boolean zHasCellularPermission;
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        IPlayerLogger iPlayerLoggerLogger;
        C0ZRS c0zrsLogAssembler;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            zHasCellularPermission = iHostBusiness.hasCellularPermission();
        } else {
            zHasCellularPermission = false;
        }
        HashMap map = new HashMap();
        String str10 = ProfileManager.VERSION;
        String str11 = "0";
        if (!zHasCellularPermission) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("openCellular", obj);
        Map<String, String> mapLIZIZ = null;
        ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(j, false);
        if (iLivePlayerClientCurPlayer == null || (iPlayerLoggerLogger = iLivePlayerClientCurPlayer.logger()) == null || (c0zrsLogAssembler = iPlayerLoggerLogger.logAssembler()) == null || (mapLIZIZ = c0zrsLogAssembler.LIZIZ()) == null || (str = mapLIZIZ.get("switch_network_occurred_during_playback")) == null) {
            str = "0";
        }
        map.put("useCellular", str);
        if (mapLIZIZ == null || (str2 = mapLIZIZ.get("start_with_cellular")) == null) {
            str2 = "0";
        }
        map.put("startWithCellular", str2);
        if (mapLIZIZ == null || (str3 = mapLIZIZ.get("has_switched_network")) == null) {
            str3 = "0";
        }
        map.put("useCellularSuccess", str3);
        if (mapLIZIZ == null || (str4 = mapLIZIZ.get("cellular_play_time")) == null) {
            str4 = "0";
        }
        map.put("cellularDuration", str4);
        if (mapLIZIZ == null || (str5 = mapLIZIZ.get("play_time")) == null) {
            str5 = "0";
        }
        map.put("duration", str5);
        if (mapLIZIZ == null || (str6 = mapLIZIZ.get("cellular_total_download_size")) == null) {
            str6 = "0";
        }
        map.put("cellularData", str6);
        if (mapLIZIZ == null || (str7 = mapLIZIZ.get("total_download_size")) == null) {
            str7 = "0";
        }
        map.put("totalData", str7);
        if (!this.d) {
            str10 = "0";
        }
        map.put("showCellularToast", str10);
        map.put("roomId", String.valueOf(j));
        if (mapLIZIZ == null || (str8 = mapLIZIZ.get("multipath_running_status")) == null) {
            str8 = "0";
        }
        map.put("multiPathStatus", str8);
        if (mapLIZIZ != null && (str9 = mapLIZIZ.get("multipath_cellular_flow_size")) != null) {
            str11 = str9;
        }
        map.put("multiPathCellularData", str11);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_cellular_traffic", map, new Object[0]);
    }

    @Override // X.InterfaceC935240aKt
    public final void LIZIZ(int i, int i2) {
        if (i2 < 3) {
            LLIL(1);
        } else {
            LLIL(0);
        }
    }
}
