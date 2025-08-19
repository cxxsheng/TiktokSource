package com.ss.android.ugc.aweme.hamlet.impl.world.proxy;

import X.AbstractC19797012Qz;
import X.C0WUJ;
import X.C1223300hpV;
import X.C12CZ;
import X.C12DM;
import X.C12DX;
import X.C12EW;
import X.C12QD;
import X.C12QE;
import X.C12QF;
import X.C12QG;
import X.C12QH;
import X.C12QI;
import X.C12QK;
import X.C12QL;
import X.C12QM;
import X.C12QO;
import X.C12QP;
import X.C12QU;
import X.C12RG;
import X.C12RH;
import X.C12RP;
import X.C12TL;
import X.C19760912Dc;
import X.C19793912Pu;
import X.C405550FoU;
import X.C408140Fsf;
import X.C840820Wrt;
import X.InterfaceC789150Uqk;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.core.CreateXplayEngineData;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXEventName;
import com.bytedance.scx.core.SCXMgr;
import com.google.gson.annotations.SerializedName;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.model.XplayExtraInfo;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudWorldProxy extends C12QU {
    public static final List<SCXEventName> LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new SCXEventName[]{SCXEventName.XPLAY_PERFORMANCE_STATS, SCXEventName.XPLAY_TIME_DOWN_CALLBACK, SCXEventName.XPLAY_NETWORK_QUALITY_FLUCTUATED});
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public final C12QF LJIIIIZZ;
    public XplayExtraInfo LJIIIZ;

    @Override // X.C12QU
    public final String LJFF() {
        return "Xplay";
    }

    @Override // X.C12QU
    public final long LIZJ() {
        return this.LJI;
    }

    @Override // X.C12QU
    public final /* bridge */ /* synthetic */ ISCXGameProxy LJ() {
        return LJIIJJI();
    }

    public static C12DM LJIIJJI() {
        ISCXGameProxy iSCXGameProxyLIZIZ = SCXMgr.LIZ.LIZIZ("Xplay");
        if (iSCXGameProxyLIZIZ instanceof C12DM) {
            return (C12DM) iSCXGameProxyLIZIZ;
        }
        return null;
    }

    public static void LJIILIIL() {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        WorldTechMonitor worldTechMonitor = WorldTechMonitor.LIZ;
        if (!worldTechMonitor.hasXPlayLogId()) {
            C12DM c12dmLJIIJJI = LJIIJJI();
            if (c12dmLJIIJJI != null && (jSONObjectOptJSONObject = c12dmLJIIJJI.LIZLLL().optJSONObject("cloudInfo")) != null) {
                strOptString = jSONObjectOptJSONObject.optString("log_id");
            } else {
                strOptString = null;
            }
            worldTechMonitor.setXPlayLogId(strOptString);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xplay_log_Id:");
            sb.append(strOptString);
            LogUtil.LIZ("CloudWorldProxy", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.12QB] */
    @Override // X.C12QU
    public final boolean LIZ() {
        SCXMgr sCXMgr = SCXMgr.LIZ;
        if (XGroundPlayerDependImpl.LJ().isPluginInstalled()) {
            return true;
        }
        LogUtil.LIZIZ("CloudWorldProxy", "isPluginInstalled false");
        C12QL.LIZ("xplayPrepareStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "installing xplay plugin")), null);
        C405550FoU.LJ("xplay_install", null);
        WorldTechMonitor.containerFlow(0L, "StartInstallXPlayPlugin", null, null);
        final ?? r0 = new C12QH() { // from class: X.12QB
            @Override // X.C12QH
            public final void onSuccess() {
                C405550FoU.LIZJ("xplay_install", null);
                WorldTechMonitor.containerFlow(0L, "InstallXPlayPlugin", "Success", null);
                C12QL.LIZ("xplayPrepareStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "xplay plugin installed")), null);
                this.LIZ.LIZIZ();
            }

            @Override // X.C12QH
            public final void onFailed() {
                C405550FoU.LIZIZ("xplay_install");
                WorldTechMonitor.containerFlow(0L, "InstallXPlayPlugin", "Failed", null);
                this.LIZ.LJIIJ("插件下载失败，请重新进入", true);
                WorldActivity worldActivity = this.LIZ.LIZ;
                if (worldActivity != null) {
                    worldActivity.finish();
                }
                C12QO.LIZIZ(null, "Cloud game plugin download failed");
            }

            @Override // X.C12QH
            public final void onFailed(int i) {
                C405550FoU.LIZIZ("xplay_install");
                WorldTechMonitor.containerFlow(0L, "InstallXPlayPlugin", "Failed", null);
                this.LIZ.LJIIJ("插件下载失败，请重新进入", true);
                WorldActivity worldActivity = this.LIZ.LIZ;
                if (worldActivity != null) {
                    worldActivity.finish();
                }
                C12QO.LIZIZ(Integer.valueOf(i), "Cloud game plugin download failed");
            }
        };
        XGroundPlayerDependImpl.LJ().LIZ(false, new InterfaceC789150Uqk() { // from class: X.12QC
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                C789140Uqj.LIZ(this, str, z, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                C789140Uqj.LIZIZ(this, str, z);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z) {
                C12QH c12qh = r0;
                if (c12qh != null) {
                    c12qh.onSuccess();
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z) {
                C12QH c12qh = r0;
                if (c12qh != null) {
                    c12qh.onFailed();
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z, int i) {
                C12QH c12qh = r0;
                if (c12qh != null) {
                    c12qh.onFailed(i);
                }
            }
        });
        return false;
    }

    @Override // X.C12QU
    public final void LIZIZ() {
        String cloudGameId = this.LIZIZ.getCloudGameId();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInitEngine:");
        sb.append(cloudGameId);
        LogUtil.LIZ("CloudWorldProxy", StringBuilderCache.release(sb));
        C408140Fsf.LIZ("cloud");
        if (cloudGameId != null) {
            if (StringsKt__StringsKt.split$default((CharSequence) cloudGameId, new String[]{"###"}, false, 0, 6, (Object) null).size() < 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalid gameUrl:");
                sb2.append(cloudGameId);
                WorldTechMonitor.monitorException("checkInitEngine", StringBuilderCache.release(sb2));
                C12QL.LIZ.LIZLLL("ILLEGAL_PARAM");
                return;
            }
            try {
                WorldActivityManager.LIZJ(cloudGameId, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "checkInitEngine", "java/lang/Throwable", ProfileManager.VERSION);
                C12QL.LIZ.LIZLLL("INIT_ENGINE_FAIL");
            }
        }
    }

    @Override // X.C12QU
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        if (!this.LJ && !this.LJFF) {
            C12QO.LIZIZ(null, "Cloud game not receive first frame when exit");
        }
        this.LIZJ = true;
        this.LJ = false;
        this.LJFF = false;
        WorldTechMonitor.LIZ.setXPlayHasFirstFrame(false);
        ArrayList arrayList = (ArrayList) C19793912Pu.LJIILJJIL;
        if (!arrayList.isEmpty()) {
            Downloader.getInstance(C1223300hpV.LIZ()).stopThrottle((String[]) arrayList.toArray(new String[0]));
            arrayList.clear();
            C19793912Pu.LJIIIIZZ = 0.0f;
            C19793912Pu.LJIILL = 0;
            C19793912Pu.LJIILLIIL = 0;
            C19793912Pu.LJI = false;
            C19793912Pu.LJII = false;
            C19793912Pu.LJIIIZ = 0L;
            C19793912Pu.LJIIJ = 0L;
            C19793912Pu.LJIIJJI = 0L;
            C19793912Pu.LJIIL = 0L;
            C19793912Pu.LIZ = 0;
            C19793912Pu.LIZIZ = 0;
            C19793912Pu.LIZJ = 0;
            C19793912Pu.LIZLLL = 0;
            C19793912Pu.LJ = 0;
            C19793912Pu.LJFF = 0L;
            C19793912Pu.LJIJI = null;
            LogUtil.LIZ("PreDownloadManager", "[resetDownloadSpeed]stopThrottle");
        }
    }

    @Override // X.C12QU
    public final void LJII(JSONObject jSONObject) {
        super.LJII(jSONObject);
        C12RG.LIZ("fps").LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        C12RG.LIZ("cloud_fps").LIZ(0.0f);
        C12RH c12rhLIZ = C12RG.LIZ("cloud_fps");
        AFLambdaS397S0000000_39 callback = AFLambdaS397S0000000_39.get$arr$(220);
        Intrinsics.checkNotNullParameter(callback, "callback");
        c12rhLIZ.LJII = callback;
        c12rhLIZ.LIZLLL(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        if (!this.LJ) {
            LogUtil.LIZIZ("CloudWorldProxy", "onEnterRoomSuccess, but first frame not received");
            WorldActivity worldActivity = this.LIZ;
            if (worldActivity != null) {
                WorldActivity.k4(worldActivity);
            }
            WorldActivity worldActivity2 = this.LIZ;
            if (worldActivity2 != null) {
                WorldActivity.j4(worldActivity2, "进程启动失败", "启动进程失败，是否重新启动？", "重新启动", null, "xplay_no_first_frame", 24);
            }
            C12QO.LIZIZ(null, "Cloud game first frame timeout");
            this.LJFF = true;
        }
    }

    public final void LJIIL(Object obj) {
        try {
            if (obj != null) {
                JSONObject jSONObject = (JSONObject) obj;
                String strOptString = jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                int iOptInt = jSONObject.optInt("errCode");
                if (iOptInt != 2005) {
                    if (iOptInt != 2010) {
                        if (iOptInt != 2011) {
                            WorldActivity worldActivity = this.LIZ;
                            if (worldActivity != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("xplay_");
                                sb.append(iOptInt);
                                sb.append('_');
                                sb.append(strOptString);
                                WorldActivity.j4(worldActivity, "进程启动失败", "启动进程失败，是否重新启动？", "重新启动", null, StringBuilderCache.release(sb), 24);
                            }
                        } else {
                            Intrinsics.checkNotNull(strOptString);
                            if (!StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "idc_not_available|3", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "idc_not_available|2", false, 2, (Object) null)) {
                                WorldActivity worldActivity2 = this.LIZ;
                                if (worldActivity2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("xplay_");
                                    sb2.append(iOptInt);
                                    sb2.append('_');
                                    sb2.append(strOptString);
                                    worldActivity2.l4("启动进程失败，请稍后再试", StringBuilderCache.release(sb2));
                                }
                            } else {
                                WorldActivity worldActivity3 = this.LIZ;
                                if (worldActivity3 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("xplay_");
                                    sb3.append(iOptInt);
                                    sb3.append('_');
                                    sb3.append(strOptString);
                                    worldActivity3.l4("当前地区暂不支持，抱歉", StringBuilderCache.release(sb3));
                                }
                            }
                        }
                    } else {
                        WorldActivity worldActivity4 = this.LIZ;
                        if (worldActivity4 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("xplay_");
                            sb4.append(iOptInt);
                            worldActivity4.l4("当前服务暂不可用，请稍后再试", StringBuilderCache.release(sb4));
                        }
                    }
                } else {
                    WorldActivity worldActivity5 = this.LIZ;
                    if (worldActivity5 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("xplay_");
                        sb5.append(iOptInt);
                        worldActivity5.l4("当前设备不支持此功能", StringBuilderCache.release(sb5));
                    }
                }
            } else {
                WorldActivity worldActivity6 = this.LIZ;
                if (worldActivity6 != null) {
                    WorldActivity.j4(worldActivity6, "进程启动失败", "启动进程失败，是否重新启动？", "重新启动", null, "xplay_data_null", 24);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "showReStartDialog", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("showReStartDialog error:");
            sb6.append(e.getMessage());
            LogUtil.LIZIZ("CloudWorldProxy", StringBuilderCache.release(sb6));
        }
        C12QO.LIZIZ(null, "Cloud game init failed");
    }

    @Override // X.C12QU
    public void onEngineEvent(C12QG event) {
        String str;
        long jOptLong;
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObject;
        String stateInfo;
        C12DX c12dx;
        IQueueToken iQueueToken;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        C12DX c12dx2;
        int rankTotal;
        int ranking;
        long waitTime;
        Object obj;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C19760912Dc.LIZ[event.LIZ.ordinal()]) {
            case 1:
            case 2:
                LJIILIIL();
                break;
            case 3:
                LJIILIIL();
                LJIIL(event.LIZIZ);
                break;
            case 4:
            case 5:
                LJIIL(event.LIZIZ);
                break;
            case 6:
                LogUtil.LJI("CloudWorldProxy", "first frame timeout detected");
                break;
            case 7:
                LJIILIIL();
                this.LJ = true;
                WorldTechMonitor.LIZ.setXPlayHasFirstFrame(true);
                LogUtil.LIZ("CloudWorldProxy", "receive xplay first frame");
                break;
            case 8:
                LJIIJ("网络断开，请重新进入", true);
                break;
            case 9:
                final Integer numValueOf3 = null;
                WorldActivity worldActivity = this.LIZ;
                if (worldActivity != null) {
                    WorldActivity.k4(worldActivity);
                }
                WorldTechMonitor.monitorException("xpaly_game_exit", String.valueOf(event.LIZIZ));
                Object obj2 = event.LIZIZ;
                if (obj2 != null) {
                    if ((obj2 instanceof JSONObject) && (jSONObject2 = (JSONObject) obj2) != null) {
                        numValueOf3 = Integer.valueOf(jSONObject2.optInt(MiPushCommandMessage.KEY_REASON));
                    }
                    if (numValueOf3 != null) {
                        if (numValueOf3.intValue() == 3) {
                            WorldActivity worldActivity2 = this.LIZ;
                            if (worldActivity2 != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("xplay_exit_");
                                sb.append(numValueOf3);
                                WorldActivity.j4(worldActivity2, "重启世界进程", "检测到长时间无操作导致进程退出，是否重新启动？", "重新启动", null, StringBuilderCache.release(sb), 24);
                                break;
                            }
                        } else if (numValueOf3.intValue() == 5) {
                            WorldActivity worldActivity3 = this.LIZ;
                            if (worldActivity3 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("xplay_exit_");
                                sb2.append(numValueOf3);
                                WorldActivity.j4(worldActivity3, "网络连接已断开", "检测到网络断线导致进程退出，是否重新启动？", "重新启动", null, StringBuilderCache.release(sb2), 24);
                                break;
                            }
                        } else if (numValueOf3.intValue() == 64) {
                            LJIIJ("你的账号已在别处进入世界", false);
                            HamletPool.LIZIZ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.0vi6
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("云游账号已在其他设备登录(xplay_exit_");
                                    sb3.append(numValueOf3);
                                    sb3.append(')');
                                    C12R8.LIZ(true, StringBuilderCache.release(sb3));
                                }
                            });
                            break;
                        }
                    }
                    WorldActivity worldActivity4 = this.LIZ;
                    if (worldActivity4 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("进程发生错误，是否重新启动？");
                        if (C12TL.LIZJ()) {
                            obj = event.LIZIZ;
                        } else {
                            obj = "";
                        }
                        sb3.append(obj);
                        String strRelease = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("xplay_exit_");
                        sb4.append(numValueOf3);
                        WorldActivity.j4(worldActivity4, "进程发生错误", strRelease, "重新启动", null, StringBuilderCache.release(sb4), 24);
                        break;
                    }
                }
                break;
            case 10:
                try {
                    jSONObject = new JSONObject(String.valueOf(event.LIZIZ));
                    iOptInt = jSONObject.optInt("ranking");
                    try {
                        jOptLong = jSONObject.optLong("waitTime");
                    } catch (Exception e) {
                        e = e;
                        jOptLong = 0;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jOptLong = 0;
                    iOptInt = 0;
                }
                try {
                    iOptInt2 = jSONObject.optInt("rank_total");
                } catch (Exception e3) {
                    e = e3;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onEngineEvent, XPLAY_QUEUE_FULL, parse json error:");
                        sb5.append(event.LIZIZ);
                        LogUtil.LIZIZ("CloudWorldProxy", StringBuilderCache.release(sb5));
                        iOptInt2 = 0;
                        C12QL.LIZ("xplayQueueFull", MapsKt__MapsKt.mapOf(TuplesKt.to("rankTotal", Integer.valueOf(iOptInt2)), TuplesKt.to("ranking", Integer.valueOf(iOptInt)), TuplesKt.to("waitTime", Long.valueOf(jOptLong))), null);
                        WorldTechMonitor.monitorException("xplay_queue_full", String.valueOf(event.LIZIZ));
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                        LogUtil.LIZJ("CloudWorldProxy", "onEngineEvent, XPLAY_QUEUE_FULL", e4);
                    }
                    C405550FoU.LIZIZ("launch_world");
                    C405550FoU.LIZIZ("launch_world_first_frame");
                    return;
                }
                C12QL.LIZ("xplayQueueFull", MapsKt__MapsKt.mapOf(TuplesKt.to("rankTotal", Integer.valueOf(iOptInt2)), TuplesKt.to("ranking", Integer.valueOf(iOptInt)), TuplesKt.to("waitTime", Long.valueOf(jOptLong))), null);
                WorldTechMonitor.monitorException("xplay_queue_full", String.valueOf(event.LIZIZ));
                C405550FoU.LIZIZ("launch_world");
                C405550FoU.LIZIZ("launch_world_first_frame");
            case 11:
                C12QL.LIZ("xplayQueueStart", null, null);
                break;
            case 12:
                C12DM c12dmLJIIJJI = LJIIJJI();
                if (c12dmLJIIJJI != null && (c12dx2 = c12dmLJIIJJI.LJIIZILJ) != null) {
                    IQueueToken iQueueToken2 = c12dx2.LIZ.LJIIJJI;
                    if (iQueueToken2 != null) {
                        rankTotal = iQueueToken2.getRankTotal();
                    } else {
                        rankTotal = 0;
                    }
                    numValueOf = Integer.valueOf(rankTotal);
                    IQueueToken iQueueToken3 = c12dx2.LIZ.LJIIJJI;
                    if (iQueueToken3 != null) {
                        ranking = iQueueToken3.getRanking();
                    } else {
                        ranking = 0;
                    }
                    numValueOf2 = Integer.valueOf(ranking);
                    IQueueToken iQueueToken4 = c12dx2.LIZ.LJIIJJI;
                    if (iQueueToken4 != null) {
                        waitTime = iQueueToken4.getWaitTime();
                    } else {
                        waitTime = 0;
                    }
                    lValueOf = Long.valueOf(waitTime);
                } else {
                    numValueOf = null;
                    numValueOf2 = null;
                    lValueOf = null;
                }
                C12QL.LIZ("xplayQueueUpdate", MapsKt__MapsKt.mapOf(TuplesKt.to("rankTotal", numValueOf), TuplesKt.to("ranking", numValueOf2), TuplesKt.to("waitTime", lValueOf)), null);
                break;
            case 13:
                C408140Fsf.LIZ("cloud");
                C12QL.LIZ("xplayQueueReady", null, null);
                break;
            case 14:
                C12DM c12dmLJIIJJI2 = LJIIJJI();
                if (c12dmLJIIJJI2 != null && (c12dx = c12dmLJIIJJI2.LJIIZILJ) != null && (iQueueToken = c12dx.LIZ.LJIIJJI) != null) {
                    stateInfo = iQueueToken.getStateInfo();
                } else {
                    stateInfo = null;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("queue error:");
                sb6.append(stateInfo);
                LJIIJ(StringBuilderCache.release(sb6), true);
                C12QL.LIZ("xplayQueueError", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", stateInfo)), null);
                WorldTechMonitor.monitorException("xplay_queue_error", stateInfo);
                break;
            case 15:
                try {
                    Object obj3 = event.LIZIZ;
                    if (obj3 != null) {
                        JSONObject jSONObject3 = new JSONObject(obj3.toString());
                        if (this.LIZLLL) {
                            this.LJII = 0L;
                        } else {
                            this.LJII = jSONObject3.optLong("receivedVideoBitrate");
                        }
                        double dOptDouble = jSONObject3.optDouble("videoRenderFrameRate");
                        double dOptDouble2 = jSONObject3.optDouble("videoRtt");
                        int iOptInt3 = jSONObject3.optInt("blockCount");
                        int iOptInt4 = jSONObject3.optInt("blockDuration");
                        C19793912Pu.LIZJ((int) dOptDouble2, iOptInt4);
                        float f = (float) dOptDouble;
                        C12RG.LIZ("fps").LJ(f, null);
                        if (C12TL.LIZJ() || C12TL.LIZIZ()) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("fps:");
                            try {
                                String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dOptDouble)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                sb7.append(str2);
                                LJIIIZ(StringBuilderCache.release(sb7));
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("vRtt[");
                                sb8.append(dOptDouble2);
                                sb8.append("ms],bc[");
                                sb8.append(iOptInt3);
                                sb8.append("],bd[");
                                sb8.append(iOptInt4);
                                sb8.append("ms]");
                                String text = StringBuilderCache.release(sb8);
                                Intrinsics.checkNotNullParameter(text, "text");
                                WorldActivity worldActivity5 = this.LIZ;
                                if (worldActivity5 != null) {
                                    View view = worldActivity5.e;
                                    if (view == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("debugInfoContainer");
                                        view = null;
                                    }
                                    if (view.getVisibility() != 0) {
                                        view.setVisibility(0);
                                    }
                                    TextView textView = worldActivity5.g;
                                    if (textView == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("logCallTextView");
                                        textView = null;
                                    }
                                    if (textView.getVisibility() != 0) {
                                        TextView textView2 = worldActivity5.g;
                                        if (textView2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("logCallTextView");
                                            textView2 = null;
                                        }
                                        textView2.setVisibility(0);
                                    }
                                    TextView textView3 = worldActivity5.g;
                                    if (textView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("logCallTextView");
                                        textView3 = null;
                                    }
                                    textView3.setText(text);
                                }
                            } catch (Exception e5) {
                                e = e5;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                                return;
                            }
                        }
                        String strLIZIZ = this.LJIIIIZZ.LIZIZ();
                        int iHashCode = strLIZIZ.hashCode();
                        if (iHashCode != -1646867447) {
                            if (iHashCode != 101609) {
                                if (iHashCode == 1286543167 && strLIZIZ.equals("block_time") && iOptInt4 > this.LJIIIIZZ.LIZ()) {
                                    C12QL.LJFF(0.0f, 0.0f, iOptInt4, 3);
                                    break;
                                }
                            } else if (strLIZIZ.equals("fps") && dOptDouble > 0.0d && dOptDouble < this.LJIIIIZZ.LIZLLL()) {
                                C12QL.LJFF(f, 0.0f, 0.0f, 6);
                                break;
                            }
                        } else if (strLIZIZ.equals("delay_time") && dOptDouble2 > this.LJIIIIZZ.LIZJ()) {
                            C12QL.LJFF(0.0f, (float) dOptDouble2, 0.0f, 5);
                            break;
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                break;
            case 16:
                try {
                    Object obj4 = event.LIZIZ;
                    if (obj4 != null) {
                        JSONObject jSONObject4 = new JSONObject(obj4.toString());
                        int iOptInt5 = jSONObject4.optInt("state");
                        int iOptInt6 = jSONObject4.optInt(MiPushCommandMessage.KEY_REASON);
                        if (iOptInt5 == 3) {
                            if (iOptInt6 == 1) {
                                LogUtil.LJI("CloudWorldProxy", "detected cloud game disconnect.");
                                WorldActivity worldActivity6 = this.LIZ;
                                if (worldActivity6 != null) {
                                    HamletPool.LIZJ(new C12RP(true, worldActivity6));
                                }
                                this.LIZLLL = true;
                                break;
                            }
                        } else if (iOptInt5 == 2) {
                            this.LIZLLL = false;
                            if (this.LIZJ) {
                                this.LIZJ = false;
                                LogUtil.LIZ("CloudWorldProxy", "cloud game firstConnection");
                            } else {
                                LogUtil.LIZ("CloudWorldProxy", "cloud game reconnect success");
                            }
                            LogUtil.LIZ("WorldState", "notifyUnitySyncWorldState");
                            VBridgeManager.call(VBridgeManager.TUNNEL_UNITY, "notifyUnitySyncWorldState", null, null);
                            break;
                        }
                    }
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
                WorldActivity worldActivity7 = this.LIZ;
                if (worldActivity7 != null) {
                    HamletPool.LIZJ(new C12RP(false, worldActivity7));
                    break;
                }
                break;
            case 19:
            case 20:
                WorldActivity worldActivity8 = this.LIZ;
                if (worldActivity8 != null) {
                    HamletPool.LIZJ(new C12RP(false, worldActivity8));
                }
                WorldActivity worldActivity9 = this.LIZ;
                if (worldActivity9 != null) {
                    WorldActivity.j4(worldActivity9, "网络连接已断开", "检测到网络断线导致进程退出，是否重新启动？", "重新启动", null, "xplay_RECONNECTION_FAIL", 24);
                    break;
                }
                break;
            case 21:
                try {
                    Object obj5 = event.LIZIZ;
                    if (obj5 != null) {
                        JSONObject jSONObject5 = (JSONObject) obj5;
                        long jOptLong2 = jSONObject5.optLong("displayDelay");
                        String strOptString = jSONObject5.optString("desc");
                        if (this.LIZLLL) {
                            this.LJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                        } else {
                            this.LJI = jOptLong2;
                        }
                        if (C12TL.LIZJ() || C12TL.LIZIZ()) {
                            long j = this.LJI;
                            Intrinsics.checkNotNull(strOptString);
                            WorldActivity worldActivity10 = this.LIZ;
                            if (worldActivity10 != null) {
                                TextView textView4 = worldActivity10.h;
                                if (textView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("displayDelay");
                                    textView4 = null;
                                }
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(strOptString);
                                sb9.append(':');
                                if (j > 999) {
                                    j = 999;
                                }
                                sb9.append(j);
                                sb9.append(" ms");
                                textView4.setText(StringBuilderCache.release(sb9));
                                break;
                            }
                        }
                    }
                } catch (Exception e8) {
                    CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                    LogUtil.LIZJ("CloudWorldProxy", "handle XPLAY_NETWORK_QUALITY_FLUCTUATED failed", e8);
                    return;
                }
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                try {
                    Object obj6 = event.LIZIZ;
                    if (obj6 != null) {
                        JSONObject jSONObject6 = (JSONObject) obj6;
                        boolean zOptBoolean = jSONObject6.optBoolean("is_landscape");
                        int iOptInt7 = jSONObject6.optInt("width");
                        int iOptInt8 = jSONObject6.optInt("height");
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("XPLAY_REMOTE_VIDEO_ROTATION_CHANGED, is_landscape:");
                        sb10.append(zOptBoolean);
                        sb10.append(", width:");
                        sb10.append(iOptInt7);
                        sb10.append(", height:");
                        sb10.append(iOptInt8);
                        LogUtil.LIZ("CloudWorldProxy", StringBuilderCache.release(sb10));
                        if (!zOptBoolean) {
                            str = "portrait";
                        } else {
                            str = "landscape";
                        }
                        C0WUJ.LIZ(-1, str);
                        break;
                    }
                } catch (Exception e9) {
                    CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ham.im.world.pro15.CloudWorldProxy", "onEngineEvent", "java/lang/Exception", ProfileManager.VERSION);
                    LogUtil.LIZJ("CloudWorldProxy", "handle XPLAY_REMOTE_VIDEO_ROTATION_CHANGED failed", e9);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudWorldProxy(WorldActivity worldActivity, WorldMetaData metadata) {
        super(worldActivity, metadata);
        Intrinsics.checkNotNullParameter(worldActivity, "worldActivity");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.LIZJ = true;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12QF c12qf = C12QE.LIZ;
        C12QF c12qf2 = (C12QF) settingsManager.getValueSafely("hamlet_world_stutter_to_sc_config", C12QF.class, c12qf);
        this.LJIIIIZZ = c12qf2 != null ? c12qf2 : c12qf;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.12CZ] */
    @Override // X.C12QU
    public final AbstractC19797012Qz LIZLLL(String gameUrl, String str) {
        Map<String, Object> innerExtra;
        String uid;
        String cloudGameId;
        WorldMetaData worldMetaData;
        String cloudGameId2;
        List listSplit$default;
        Object orNull;
        WorldMetaData worldMetaData2;
        String apkVersion;
        WorldMetaData worldMetaData3;
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) gameUrl, new String[]{"###"}, false, 0, 6, (Object) null);
        Pair[] pairArr = new Pair[1];
        String str2 = DeviceIdChangedRegisterKt.LIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("device_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C12EW c12ew = (C12EW) C12QK.LIZ(new ClientABTestKey((C12CZ) null, "hamlet_world_config_cloud_game_opt", C12EW.class));
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloudGameModel:");
        sb.append(c12ew);
        LogUtil.LIZ("CloudWorldProxy", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c12ew != null) {
            linkedHashMap.put("expect_fps", String.valueOf(c12ew.LIZ()));
            linkedHashMap.put("expect_resolution", c12ew.LIZJ());
            linkedHashMap.put("expect_kbps", String.valueOf(c12ew.LIZIZ()));
        }
        WorldActivity worldActivity = this.LIZ;
        ResUtil.INSTANCE.getClass();
        int i = ResUtil.LIZJ(worldActivity).widthPixels;
        int iLIZLLL = ResUtil.LIZLLL(this.LIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Cloud getEngineData, displayMetrics:[");
        sb2.append(i);
        sb2.append(',');
        sb2.append(iLIZLLL);
        sb2.append(']');
        LogUtil.LIZ("CloudWorldProxy", StringBuilderCache.release(sb2));
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, 2);
        Object objLIZ = C12QK.LIZ(new ClientABTestKey((C12CZ) new Object() { // from class: X.12CZ

            @SerializedName("rtc_pod")
            public final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

            @SerializedName("middleware")
            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

            public final List<String> LIZ() {
                return this.LIZIZ;
            }

            public final List<String> LIZIZ() {
                return this.LIZ;
            }
        }, "hamlet_world_client_exposure_ab_white_list", C12CZ.class));
        Intrinsics.checkNotNullExpressionValue(objLIZ, "getValueWithExposure(...)");
        C12CZ c12cz = (C12CZ) objLIZ;
        XplayExtraInfo xplayExtraInfo = this.LJIIIZ;
        if (xplayExtraInfo != null) {
            Map<String, Object> extra2Game = xplayExtraInfo.getExtra2Game();
            if (extra2Game != null) {
                mapMutableMapOf.putAll(extra2Game);
            }
            Map<String, Object> extra2Sever = xplayExtraInfo.getExtra2Sever();
            if (extra2Sever != null) {
                linkedHashMap.putAll(extra2Sever);
            }
            innerExtra = xplayExtraInfo.getInnerExtra();
            if (innerExtra == null) {
                innerExtra = null;
            }
            if (StringExtKt.isNotNullOrEmpty(xplayExtraInfo.getCore())) {
                orNull2 = xplayExtraInfo.getCore();
            }
        } else {
            innerExtra = null;
        }
        String str4 = (String) listSplit$default2.get(0);
        String str5 = (String) listSplit$default2.get(1);
        String str6 = (String) orNull2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(Constants.APP_ID, String.valueOf(C840820Wrt.LIZIZ()));
        String str7 = DeviceIdChangedRegisterKt.LIZ;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap2.put("device_id", str7);
        User userLIZJ = C1223300hpV.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        linkedHashMap2.put("user_id", uid);
        linkedHashMap2.put("client_version_name", C840820Wrt.LIZ().getVersionName());
        linkedHashMap2.put("client_version_code", String.valueOf(C840820Wrt.LIZ().getVersionCode()));
        linkedHashMap2.put("client_channel", C840820Wrt.LIZ().getChannel());
        C12QU c12qu = WorldActivityManager.LIZJ;
        if (c12qu == null || (worldMetaData3 = c12qu.LIZIZ) == null || (cloudGameId = worldMetaData3.getCloudGameId()) == null) {
            cloudGameId = "";
        }
        linkedHashMap2.put("cloud_game_id", cloudGameId);
        C12QU c12qu2 = WorldActivityManager.LIZJ;
        if (c12qu2 != null && (worldMetaData2 = c12qu2.LIZIZ) != null && (apkVersion = worldMetaData2.getApkVersion()) != null) {
            str3 = apkVersion;
        }
        linkedHashMap2.put("game_version", str3);
        C12QU c12qu3 = WorldActivityManager.LIZJ;
        if (c12qu3 != null && (worldMetaData = c12qu3.LIZIZ) != null && (cloudGameId2 = worldMetaData.getCloudGameId()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) cloudGameId2, new String[]{"###"}, false, 0, 6, (Object) null)) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1)) != null) {
            linkedHashMap2.put("cloud_game_channel", orNull);
        }
        for (Map.Entry entry : ((LinkedHashMap) C12QP.LIZ.LIZIZ()).entrySet()) {
            linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
        }
        List<String> listLIZIZ = c12cz.LIZIZ();
        List<String> listLIZ = c12cz.LIZ();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12QI c12qi = C12QD.LIZ;
        C12QI c12qi2 = (C12QI) settingsManager.getValueSafely("hamlet_world_recorder_config", C12QI.class, c12qi);
        if (c12qi2 != null) {
            c12qi = c12qi2;
        }
        return new CreateXplayEngineData(str4, str5, mapMutableMapOf, linkedHashMap, str6, iLIZLLL, i, linkedHashMap2, listLIZIZ, listLIZ, innerExtra, Integer.valueOf(c12qi.LIZ()), C12QM.LIZ().LJI());
    }
}
