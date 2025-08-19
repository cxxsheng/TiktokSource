package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C0J9U;
import X.C1809780x5R;
import X.C1809790x5S;
import X.C1809800x5T;
import X.C1809850x5Y;
import X.C481640Inv;
import X.C485620IuL;
import X.C493450JGq;
import X.HandlerC435800GwB;
import X.InterfaceC1370680lfD;
import Y.ARunnableS347S0100000_11;
import Y.ARunnableS371S0100000_35;
import Y.ARunnableS6S0100100_11;
import android.app.Activity;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AppbrandLiveWindow {
    public Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final BdpAppContext LJFF;
    public final C481640Inv LJI;
    public CountDownTimer LJII;
    public View LJIIIIZZ;
    public HSImageView LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public View LJIIL;
    public RelativeLayout LJIILIIL;
    public LiveWindowHelper LJIILJJIL;
    public View LJIILL;
    public RoundedImageView LJIILLIIL;
    public View LJIIZILJ;
    public TextView LJIJ;
    public VideoLiveManager LJIJI;
    public SurfaceView LJIJJ;
    public final String LJIJJLI;
    public HandlerC435800GwB LJIL;
    public long LJJ;
    public String LJJI;
    public boolean LJJIFFI;
    public volatile boolean LJJII;
    public boolean LJJIII;
    public AudioManager LJJIIJ;
    public C1809850x5Y LJJIIJZLJL;
    public long LJJIIZ;
    public int LJJIIZI;
    public final ARunnableS347S0100000_11 LJJIJ;
    public final boolean LJJIJIIJI;
    public final C1809780x5R LJJIJIIJIL;
    public final C1809800x5T LJJIJIL;

    public final void LIZJ() {
        BdpLogger.i("AppbrandLiveWindow", "play");
        if (this.LJIJI != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.LJJIIJ, this.LJJIIJZLJL, 3, 2);
            this.LJIJI.play();
            BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0x5V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILIIL.setVisibility(0);
                    this.a.LJIJJ.setVisibility(0);
                }
            });
        }
    }

    public final void LJ() {
        CountDownTimer countDownTimer = this.LJII;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.LJII = null;
        }
        BdpAppContext bdpAppContext = this.LJFF;
        if (bdpAppContext != null) {
            bdpAppContext.removeLifeObserver(this.LJJIJIIJIL);
            ((HostMethodCtxService) this.LJFF.getService(HostMethodCtxService.class)).removeHostEventListener("live_lottery_state");
            ((HostMethodCtxService) this.LJFF.getService(HostMethodCtxService.class)).removeHostEventListener("live_room_lifecycle_event");
        }
        QmiHandler.removeCallbacks2(this.LJIL, this.LJJIJ);
    }

    public final void LJIIJ() {
        BdpLogger.i("AppbrandLiveWindow", "stop");
        if (this.LJIJI != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.LJJIIJ, this.LJJIIJZLJL);
            this.LJIJI.stop();
            this.LJIILIIL.setVisibility(4);
            this.LJIJJ.setVisibility(4);
        }
    }

    public final void LIZLLL(String str) {
        BdpAppContext bdpAppContext = this.LJFF;
        if (bdpAppContext == null) {
            return;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(bdpAppContext.getAppInfo().getSchemeInfo());
        builder.customField("live_restart_window_status", str);
        this.LJFF.getAppInfo().setSchemeInfo(builder.build());
    }

    public final void LJFF(InterfaceC1370680lfD interfaceC1370680lfD) {
        SchemaInfo schemaInfo = SchemaInfo.parse(this.LJJI);
        if (schemaInfo == null) {
            return;
        }
        try {
            JSONObject commonParamsJSON = BdpAppEventHelper.getCommonParamsJSON(schemaInfo, null);
            JSONObject bdpLog = schemaInfo.getBdpLog();
            if (bdpLog != null) {
                Iterator<String> itKeys = bdpLog.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    commonParamsJSON.put(next, bdpLog.opt(next));
                }
            }
            interfaceC1370680lfD.onEvent(commonParamsJSON);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "re", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeLiveWindowByFinishActivity: ");
        sb.append(z);
        BdpLogger.i("AppbrandLiveWindow", StringBuilderCache.release(sb));
        VideoLiveManager videoLiveManager = this.LJIJI;
        if (videoLiveManager != null && this.LJIILIIL != null) {
            videoLiveManager.stop();
            this.LJIJI.releaseAsync();
            this.LJIILIIL.setVisibility(8);
            this.LJIJJ.setVisibility(8);
            this.LJIJI = null;
            C0J9U.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).liveWindowAction("unregister_live_stream_end_listener", new IpcBaseCallback<String>() { // from class: com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow.5.1
                        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                        public void onResponse(int i, String str, String str2) {
                        }
                    });
                }
            });
            if (z) {
                ((LaunchScheduler) this.LJFF.getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.LIVE_LITTLE_WINDOW, "return live room");
            }
        }
    }

    public final void LIZIZ(boolean z) {
        C481640Inv c481640Inv = this.LJI;
        if (c481640Inv != null) {
            long j = c481640Inv.LIZIZ;
            if (j > 0) {
                if (z) {
                    LJII(2, "任务已完成待开奖", true);
                    return;
                }
                long jCurrentTimeMillis = j - System.currentTimeMillis();
                C481640Inv c481640Inv2 = this.LJI;
                if (jCurrentTimeMillis < c481640Inv2.LIZJ) {
                    LJII(4, "任务参与时长不足", true);
                } else {
                    if (this.LJII != null) {
                        return;
                    }
                    CountDownTimer countDownTimer = new CountDownTimer(c481640Inv2.LIZJ, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.0Int
                        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                        public final void onStart() {
                            AppbrandLiveWindow appbrandLiveWindow = this.a;
                            appbrandLiveWindow.getClass();
                            BdpPool.runOnMainQuickly(new ARunnableS6S0100100_11(appbrandLiveWindow, 0L, 1));
                            Bundle bundle = new Bundle();
                            bundle.putLong("lottery_id", this.a.LJI.LIZ);
                            MiniGameEventBridge.INSTANCE.dispatchEventAsync(this.a.LJFF.getAppInfo().getAppId(), "show_live_lottery_task", bundle);
                        }

                        /* JADX WARN: Type inference failed for: r3v2, types: [X.0Igj] */
                        /* JADX WARN: Type inference failed for: r5v0, types: [X.0Igh, X.0Igi, com.bytedance.bdp.appbase.netapi.base.AbsNetRequester] */
                        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                        public final void onFinish() {
                            AppbrandLiveWindow appbrandLiveWindow = this.a;
                            BdpPool.runOnMainQuickly(new ARunnableS6S0100100_11(appbrandLiveWindow, appbrandLiveWindow.LJI.LIZJ / 1000, 1));
                            final ?? r5 = new C477170Igi(this.a.LJFF) { // from class: X.0Igh
                                @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
                                public final String getHostSessionParam() {
                                    String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                                    if (str != null && str.length() > 0) {
                                        return str;
                                    }
                                    return "";
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(appContext);
                                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                                }
                            };
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.a.LJ);
                            sb.append("");
                            final C477140Igf c477140Igf = new C477140Igf(new C477120Igd(jCurrentTimeMillis2, StringBuilderCache.release(sb), this.a.LJFF.getAppInfo().getAppId()));
                            final ?? r3 = new RequestCallback() { // from class: X.0Igj
                                @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
                                public final void onResult(NetResult netResult) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onReportLiveLotteryTaskFinish: ");
                                    sb2.append(netResult);
                                    BdpLogger.i("AppbrandLiveWindow", StringBuilderCache.release(sb2));
                                }
                            };
                            final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("completeTimeTask");
                            r5.stageCreate(reqInfoCollect);
                            Runnable runnable = new Runnable() { // from class: X.0Igc
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:16:0x0078 A[Catch: all -> 0x017f, LOOP:0: B:14:0x0072->B:16:0x0078, LOOP_END, TryCatch #1 {all -> 0x017f, blocks: (B:3:0x0008, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00ec, B:21:0x00fd, B:23:0x010c, B:24:0x0113, B:25:0x0114, B:26:0x0143, B:27:0x015e, B:30:0x016c, B:7:0x0036), top: B:40:0x0008 }] */
                                /* JADX WARN: Removed duplicated region for block: B:19:0x00ec A[Catch: all -> 0x017f, TryCatch #1 {all -> 0x017f, blocks: (B:3:0x0008, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00ec, B:21:0x00fd, B:23:0x010c, B:24:0x0113, B:25:0x0114, B:26:0x0143, B:27:0x015e, B:30:0x016c, B:7:0x0036), top: B:40:0x0008 }] */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x015e A[Catch: all -> 0x017f, TryCatch #1 {all -> 0x017f, blocks: (B:3:0x0008, B:6:0x0025, B:11:0x0043, B:12:0x0058, B:13:0x0059, B:14:0x0072, B:16:0x0078, B:17:0x008e, B:19:0x00ec, B:21:0x00fd, B:23:0x010c, B:24:0x0113, B:25:0x0114, B:26:0x0143, B:27:0x015e, B:30:0x016c, B:7:0x0036), top: B:40:0x0008 }] */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() {
                                    /*
                                        Method dump skipped, instructions count: 438
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC477110Igc.run():void");
                                }
                            };
                            BdpTask.Builder builderBuildTask = r5.buildTask("completeTimeTask");
                            if (builderBuildTask == null) {
                                builderBuildTask = new BdpTask.Builder();
                            }
                            builderBuildTask.lifecycleOnlyDestroy(r5.LIZ);
                            builderBuildTask.onIO();
                            builderBuildTask.runnable(runnable);
                            builderBuildTask.start();
                            AppbrandLiveWindow appbrandLiveWindow2 = this.a;
                            appbrandLiveWindow2.LJIL.postDelayed(appbrandLiveWindow2.LJJIJ, 5000L);
                            AppbrandLiveWindow appbrandLiveWindow3 = this.a;
                            appbrandLiveWindow3.getClass();
                            appbrandLiveWindow3.LJFF(new C481630Inu(appbrandLiveWindow3, true));
                        }

                        @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                        public final void onTick(long j2) {
                            BdpPool.runOnMainQuickly(new ARunnableS6S0100100_11(this.a, (int) ((r4.LJI.LIZJ - j2) / 1000), 1));
                        }
                    });
                    this.LJII = countDownTimer;
                    countDownTimer.start();
                }
            }
        }
    }

    public static void LJI(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && jSONObject.has("cid") && !TextUtils.isEmpty(jSONObject.optString("cid"))) {
            try {
                String strOptString = jSONObject.optString("cid");
                String strOptString2 = jSONObject.optString("log_extra");
                JSONObject jSONObject2 = new JSONObject();
                String strOptString3 = jSONObject.optString("room_id");
                String strOptString4 = jSONObject.optString("anchor_id");
                String strOptString5 = jSONObject.optString("duration");
                if (!TextUtils.isEmpty(strOptString3)) {
                    jSONObject2.put("room_id", strOptString3);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.put("anchor_id", strOptString4);
                }
                if (!TextUtils.isEmpty(strOptString5)) {
                    jSONObject2.put("live_time", strOptString5);
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("tag", "live_ad");
                jSONObject3.put("value", strOptString);
                jSONObject3.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                jSONObject3.put("log_extra", strOptString2);
                jSONObject3.put("is_ad_event", 1);
                C485620IuL.LJII("exit", jSONObject3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "senade", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIIIZ(int i, int i2, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height != i2 || layoutParams.width != i) {
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LJIIIIZZ(int i, String str, boolean z) {
        LJII(i, str, z);
        ThreadUtils.getMainThreadHandler().postDelayed(new ARunnableS371S0100000_35(this, 15), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void LJII(int i, String str, boolean z) {
        TextView textView = this.LJIJ;
        if (textView != null && !this.LJJIFFI) {
            if (z && textView.getVisibility() != 0) {
                this.LJIJ.setVisibility(0);
            }
            this.LJIJ.setText(str);
            if (this.LJJIIZI != i) {
                this.LJJIIZI = i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJJIIZI);
                sb.append("");
                LIZLLL(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0x5Y] */
    public AppbrandLiveWindow(BdpAppContext bdpAppContext, String str, String str2, String str3, boolean z, long j, String str4, C481640Inv c481640Inv) {
        C1809780x5R c1809780x5R = new C1809780x5R(this);
        this.LJJIJIIJIL = c1809780x5R;
        this.LJJIJIL = new C1809800x5T(this);
        this.LIZ = bdpAppContext.getCurrentActivity();
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJJIJIIJI = z;
        this.LJ = j;
        this.LJIJJLI = str4;
        this.LJFF = bdpAppContext;
        this.LJI = c481640Inv;
        this.LJJIJ = new ARunnableS347S0100000_11(this, 38);
        bdpAppContext.addLifeObserver(c1809780x5R);
        this.LJJIIJ = (AudioManager) this.LIZ.getSystemService("audio");
        this.LJJIIJZLJL = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0x5Y
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                AppbrandLiveWindow appbrandLiveWindow = this.a;
                if (i == -1) {
                    appbrandLiveWindow.LJIIJ();
                } else if (i == 1) {
                    appbrandLiveWindow.LIZJ();
                } else {
                    appbrandLiveWindow.getClass();
                }
            }
        };
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) bdpAppContext.getService(HostMethodCtxService.class);
        IHostEventCallback hostEventCallback = hostMethodCtxService.getHostEventCallback("live_lottery_state");
        hostEventCallback = hostEventCallback == null ? new C1809790x5S(this) : hostEventCallback;
        IHostEventCallback hostEventCallback2 = hostMethodCtxService.getHostEventCallback("live_room_lifecycle_event");
        hostEventCallback2 = hostEventCallback2 == null ? new C493450JGq(this) : hostEventCallback2;
        hostMethodCtxService.addHostEventListener(hostEventCallback);
        hostMethodCtxService.addHostEventListener(hostEventCallback2);
    }
}
